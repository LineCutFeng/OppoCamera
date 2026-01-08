package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.y9n;
import com.oplus.gallery.timelinepage.TimelineModule;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: TimelineModule.kt */
@DebugMetadata(c = "com.oplus.gallery.timelinepage.TimelineModule$onAppCreate$1$1", f = "TimelineModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class jcm extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TimelineModule this$0;

    /* compiled from: TimelineModule.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ TimelineModule this$0;

        /* compiled from: TimelineModule.kt */
        /* renamed from: com.oplus.aiunit.vision.jcm$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0269a extends Lambda implements Function0<Unit> {
            final /* synthetic */ TimelineModule this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0269a(TimelineModule timelineModule) {
                super(0);
                this.this$0 = timelineModule;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                rcm.f(this.this$0.f15340a);
                this.this$0.getClass();
                kg8.c("TimelineModule", 3, new hcm("onAppCreate"));
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new icm(null), 2, null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(TimelineModule timelineModule) {
            super(0);
            this.this$0 = timelineModule;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            qi8.b("onAppCreate.preload", new C0269a(this.this$0));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jcm(TimelineModule timelineModule, Continuation<? super jcm> continuation) {
        super(2, continuation);
        this.this$0 = timelineModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new jcm(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            z9n.e(y9n.a.d, new a(this.this$0));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((jcm) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
