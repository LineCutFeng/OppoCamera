package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoSlotLoadingProxy.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoSlotLoadingProxy$initPendingReleaseTaskCleaner$1", f = "PhotoSlotLoadingProxy.kt", i = {}, l = {1326}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class xvg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ vvg this$0;

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Ref.IntRef f12290a;
        public final /* synthetic */ vvg b;

        public a(Ref.IntRef intRef, vvg vvg) {
            this.f12290a = intRef;
            this.b = vvg;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            int intValue = ((Number) obj).intValue();
            Ref.IntRef intRef = this.f12290a;
            int i = intRef.element;
            vvg vvg = this.b;
            if (i == 2 && intValue == 1) {
                vvg.A(null);
            } else if (intValue == 0) {
                vvg.A(null);
            }
            intRef.element = intValue;
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xvg(vvg vvg, Continuation<? super xvg> continuation) {
        super(2, continuation);
        this.this$0 = vvg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xvg(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.IntRef intRef = new Ref.IntRef();
            MutableStateFlow<Integer> mutableStateFlow = this.this$0.b.S().w;
            a aVar = new a(intRef, this.this$0);
            this.label = 1;
            if (mutableStateFlow.collect(aVar, this) == coroutine_suspended) {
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
        return ((xvg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
