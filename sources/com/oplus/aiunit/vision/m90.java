package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Looper;
import com.oplus.aiunit.core.AIUnit;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.callback.ConnectionCallback;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiUnitBaseFeature.kt */
@SourceDebugExtension({"SMAP\nAiUnitBaseFeature.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiUnitBaseFeature.kt\ncom/oplus/supertext/core/ai/base/AiUnitBaseFeature\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
/* loaded from: classes5.dex */
public abstract class m90<T extends FrameDetector<I, O>, I extends FrameInputSlot, O extends FrameOutputSlot, R, P1, P2> implements ConnectionCallback {

    /* renamed from: a  reason: collision with root package name */
    public final Context f7087a;
    public final Lazy b = LazyKt.lazy(new a(this));
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final AtomicBoolean e = new AtomicBoolean(false);
    public CountDownLatch f = new CountDownLatch(1);

    /* compiled from: AiUnitBaseFeature.kt */
    /* loaded from: classes5.dex */
    public static final class a extends Lambda implements Function0<T> {
        final /* synthetic */ m90<T, I, O, R, P1, P2> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(m90<T, I, O, R, P1, P2> m90) {
            super(0);
            this.this$0 = m90;
        }

        @Override // kotlin.jvm.functions.Function0
        public final T invoke() {
            return (T) this.this$0.c();
        }
    }

    public m90(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7087a = context;
    }

    public abstract void a(T t);

    public abstract Object b(FrameOutputSlot frameOutputSlot, Object obj);

    public abstract T c();

    public final Object d(Object obj) {
        FrameOutputSlot createOutputSlot;
        if (Intrinsics.areEqual(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            c0c.e("IAiUnitBaseFeature", "can't use AiUnit in main thread!");
            return null;
        }
        synchronized (this) {
            if (!this.d.get()) {
                try {
                    if (f() && i()) {
                        FrameInputSlot createInputSlot = e().createInputSlot();
                        Intrinsics.checkNotNull(createInputSlot);
                        h(createInputSlot, obj);
                        createOutputSlot = e().createOutputSlot();
                        ErrorCode process = e().process(createInputSlot, createOutputSlot);
                        if (ErrorCode.kErrorNone != process) {
                            c0c.e("IAiUnitBaseFeature", "AiUnit result error: " + process);
                        }
                    }
                } catch (Exception e) {
                    c0c.b("IAiUnitBaseFeature", "startProcess exception: " + e);
                }
            }
            createOutputSlot = null;
        }
        if (createOutputSlot != null) {
            return b(createOutputSlot, obj);
        }
        return null;
    }

    public final T e() {
        return (T) ((FrameDetector) this.b.getValue());
    }

    public final boolean f() {
        this.f = new CountDownLatch(1);
        AtomicBoolean atomicBoolean = this.e;
        atomicBoolean.set(false);
        AIUnit.Companion companion = AIUnit.Companion;
        Context applicationContext = this.f7087a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        companion.init(applicationContext, this, false);
        this.f.await(1, TimeUnit.SECONDS);
        return atomicBoolean.get();
    }

    public final synchronized void g() {
        if (!this.d.get()) {
            this.d.set(true);
            if (this.c.get()) {
                e().stop();
                this.c.set(false);
            }
        }
    }

    public abstract void h(FrameInputSlot frameInputSlot, Object obj);

    public final boolean i() {
        AtomicBoolean atomicBoolean = this.c;
        if (!atomicBoolean.get()) {
            T e = e();
            a(e);
            if (e.start() == 0) {
                atomicBoolean.set(true);
                return atomicBoolean.get();
            }
        }
        if (atomicBoolean.get() && !e().checkActive().booleanValue()) {
            c0c.e("IAiUnitBaseFeature", "AiUnit start when not active (has started)  restart");
            e().start();
        }
        return atomicBoolean.get();
    }

    @Override // com.oplus.aiunit.core.callback.ConnectionCallback
    public final void onServiceConnect() {
        this.e.set(true);
        this.f.countDown();
    }

    @Override // com.oplus.aiunit.core.callback.ConnectionCallback
    public final void onServiceConnectFailed(int i) {
        this.c.set(false);
        this.f.countDown();
    }

    @Override // com.oplus.aiunit.core.callback.ConnectionCallback
    public final void onServiceDisconnect() {
        super.onServiceDisconnect();
        this.c.set(false);
        this.f.countDown();
    }
}
