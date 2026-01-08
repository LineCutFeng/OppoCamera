package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ea4;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: CollageFloatActionBarViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.menu.CollageFloatActionBarViewModel$2", f = "CollageFloatActionBarViewModel.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class da4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ea4 this$0;

    /* compiled from: CollageFloatActionBarViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ea4 f3172a;

        public a(ea4 ea4) {
            this.f3172a = ea4;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            pa4 pa4 = (pa4) obj;
            Lazy<Long> lazy = ea4.k;
            ea4 ea4 = this.f3172a;
            ea4.getClass();
            kg8.c("CollageFloatActionBarViewModel", 3, new ia4(pa4));
            ea4.i = ea4.c.a(ea4.i, null, null, 0, false, pa4, 15);
            ea4.a("onPopoutModelDownloadProgressChanged");
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public da4(ea4 ea4, Continuation<? super da4> continuation) {
        super(2, continuation);
        this.this$0 = ea4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new da4(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow receiveAsFlow = FlowKt.receiveAsFlow(this.this$0.f3596a.K().t);
            a aVar = new a(this.this$0);
            this.label = 1;
            if (receiveAsFlow.collect(aVar, this) == coroutine_suspended) {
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
        return ((da4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
