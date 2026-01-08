package com.oplus.aiunit.vision;

import android.content.Context;
import com.meicam.sdk.NvsStreamingContext;
import com.oplus.aiunit.vision.y11;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MeicamContextAliveCounter.kt */
/* loaded from: classes10.dex */
public final class rpc {

    /* renamed from: a  reason: collision with root package name */
    public static final rpc f9565a = new rpc();
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);
    public static Job c;
    public static volatile int d;
    public static volatile boolean e;

    /* compiled from: MeicamContextAliveCounter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(0 | 2 | 16 | 1 | 4 | 262144 | 65536);
        }
    }

    /* compiled from: MeicamContextAliveCounter.kt */
    @DebugMetadata(c = "com.oplus.gallery.standard_lib.codec.retriever.MeicamContextAliveCounter$tryCloseContext$1", f = "MeicamContextAliveCounter.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $tag;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$tag = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$tag, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(1000, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rpc rpc = rpc.f9565a;
            String str = this.$tag;
            rpc.getClass();
            if (rpc.d == 0) {
                StringBuilder a2 = yxh.a("[closeQuicklyIfIdle],called from ", str, " start close NvsStreamContext. ");
                a2.append(rpc.d);
                a2.append(' ');
                k3c.a(a2, rpc.e, "MeicamContextAliveCounter", null);
                rpc.e = true;
                NvsStreamingContext.getInstance().stop(4);
                NvsStreamingContext.close();
                rpc.e = false;
                StringBuilder a3 = yxh.a("[closeQuicklyIfIdle], called from ", str, " close NvsStreamContext success. ");
                a3.append(rpc.d);
                a3.append(' ');
                k3c.a(a3, rpc.e, "MeicamContextAliveCounter", null);
            } else {
                kg8.e("MeicamContextAliveCounter", "[closeQuicklyIfIdle], can't close NvsStreamingContext, the requestNvsContext method may be called duration", null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @JvmOverloads
    public final synchronized NvsStreamingContext a(Context context, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        if (e) {
            kg8.o("MeicamContextAliveCounter", "[requestContext] isClosing error!!! " + str + ", " + e + ", " + d, null);
            return null;
        }
        d++;
        Job job = c;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        c = null;
        StringBuilder sb = new StringBuilder("[requestContext] called from ");
        sb.append(str);
        sb.append(",flags:");
        Lazy lazy = b;
        sb.append(((Number) lazy.getValue()).intValue());
        kg8.b("MeicamContextAliveCounter", 3, sb.toString());
        NvsStreamingContext.setMaxIconReader(2);
        synchronized (v1c.class) {
            if (v1c.f11066a) {
                v1c.a();
                v1c.f11066a = false;
            }
            z = v1c.g;
        }
        if (z && ps7.g()) {
            NvsStreamingContext.setStreamingPoolSizeInByte(536870912);
        }
        return NvsStreamingContext.init(context, y11.e.a(), ((Number) lazy.getValue()).intValue());
    }

    public final synchronized void b(String str) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        d--;
        if (d == 0) {
            Job job = c;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            kg8.b("MeicamContextAliveCounter", 3, "[tryCloseContext] called from ".concat(str));
            c = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new b(str, null), 2, null);
        } else if (d < 0) {
            kg8.o("MeicamContextAliveCounter", "[tryCloseContext] close error because alive count less than 0", new IllegalStateException("[tryCloseContext] and [requestContext] method calls do not match"));
        } else {
            kg8.b("MeicamContextAliveCounter", 3, "[tryCloseContext] can't close, because context is used");
        }
    }

    public final Object c(Context context, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("MeicamVideoEditSpecEngine", TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(function1, "block");
        NvsStreamingContext a2 = a(context, "MeicamVideoEditSpecEngine");
        if (a2 == null) {
            kg8.s("MeicamContextAliveCounter", 3, null, spc.INSTANCE, 4);
            return null;
        }
        try {
            return function1.invoke(a2);
        } finally {
            b("MeicamVideoEditSpecEngine");
        }
    }
}
