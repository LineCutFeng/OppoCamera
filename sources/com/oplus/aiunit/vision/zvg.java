package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vvg;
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

/* compiled from: PhotoSlotLoadingProxy.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoSlotLoadingProxy$initPendingReleaseTaskCleaner$2", f = "PhotoSlotLoadingProxy.kt", i = {}, l = {1348}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class zvg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ vvg this$0;

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vvg f13155a;

        public a(vvg vvg) {
            this.f13155a = vvg;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            jj5 jj5 = (jj5) obj;
            vvg vvg = this.f13155a;
            int g = e7j.g(vvg.b.H());
            vvg.g gVar = vvg.g;
            if (gVar != null && Math.abs(g - gVar.f11435a) > 1) {
                kg8.H("PhotoSlotLoadingProxy", 3, new yvg(gVar, g));
                vvg.A(null);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zvg(vvg vvg, Continuation<? super zvg> continuation) {
        super(2, continuation);
        this.this$0 = vvg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new zvg(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            a aVar = new a(this.this$0);
            this.label = 1;
            if (((Flow) this.this$0.b.H().r().f14559a.getValue()).collect(aVar, this) == coroutine_suspended) {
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
        return ((zvg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
