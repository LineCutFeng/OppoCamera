package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.PhotoFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.PhotoFragment$trackEnter$1", f = "PhotoFragment.kt", i = {}, l = {289}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class ksf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Flow<jj5> $dataTimingFlow;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PhotoFragment this$0;

    /* compiled from: PhotoFragment.kt */
    /* loaded from: classes9.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CoroutineScope f6454a;
        public final /* synthetic */ PhotoFragment b;

        public a(CoroutineScope coroutineScope, PhotoFragment photoFragment) {
            this.f6454a = coroutineScope;
            this.b = photoFragment;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            jj5 jj5 = (jj5) obj;
            qi8.c(isf.INSTANCE, new jsf(this.b));
            CoroutineScopeKt.cancel$default(this.f6454a, null, 1, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ksf(Flow<jj5> flow, PhotoFragment photoFragment, Continuation<? super ksf> continuation) {
        super(2, continuation);
        this.$dataTimingFlow = flow;
        this.this$0 = photoFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ksf ksf = new ksf(this.$dataTimingFlow, this.this$0, continuation);
        ksf.L$0 = obj;
        return ksf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<jj5> flow = this.$dataTimingFlow;
            a aVar = new a((CoroutineScope) this.L$0, this.this$0);
            this.label = 1;
            if (u38.b(flow, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ksf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
