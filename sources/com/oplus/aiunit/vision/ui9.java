package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import com.oplus.aiunit.vision.d07;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GxHandlerThread.kt */
@SourceDebugExtension({"SMAP\nGxHandlerThread.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GxHandlerThread.kt\ncom/oplus/gallery/cobox/gfx/runtime/runner/GxHandlerThread\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1#2:162\n*E\n"})
/* loaded from: classes8.dex */
public final class ui9 extends HandlerThread {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f10822a;

    /* compiled from: GxHandlerThread.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[run] gxRuntime bound";
        }
    }

    /* compiled from: GxHandlerThread.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[run] gxRuntime closed";
        }
    }

    static {
        new AtomicLong();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ui9(String str, d07.a aVar) {
        super(str, 0);
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str, "name");
        this.f10822a = LazyKt.lazy(new ti9(aVar, null));
    }

    public final xj9 a() {
        if (getState() != Thread.State.NEW) {
            return (xj9) this.f10822a.getValue();
        }
        throw new IllegalStateException(eq.a(getName(), " not alive! Runtime must be called after start"));
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        new Handler(getLooper());
    }

    @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
    public final void run() {
        Lazy lazy = this.f10822a;
        ((xj9) lazy.getValue()).J4().b();
        cj.a(getName(), a.INSTANCE);
        try {
            super.run();
        } finally {
            ((xj9) lazy.getValue()).close();
            cj.a(getName(), b.INSTANCE);
        }
    }
}
