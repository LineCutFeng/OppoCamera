package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.R$string;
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

/* compiled from: CloudConfigUtils.kt */
/* loaded from: classes9.dex */
public final class ve3 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $onSuccess;

    /* compiled from: CloudConfigUtils.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> $onSuccess;

        /* compiled from: CloudConfigUtils.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.config.CloudConfigUtils$openCloudSyncAndOptimizeStorage$1$1$1", f = "CloudConfigUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.ve3$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0513a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;

            public C0513a(Continuation<? super C0513a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0513a(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    kim.g(R$string.cloudsync_switch_open_toast);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0513a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0) {
            super(0);
            this.$onSuccess = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new C0513a(null), 2, null);
            this.$onSuccess.invoke();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ve3(Function0<Unit> function0) {
        super(0);
        this.$onSuccess = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        qkl qkl = qkl.f9039a;
        a aVar = new a(this.$onSuccess);
        qkl.getClass();
        qkl.h(aVar, true);
    }
}
