package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.jj5;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: FlowExt.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u00022\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u0001H@¨\u0006\b"}, d2 = {"T1", "T2", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "data", "t1", "t2", "", "com/oplus/gallery/foundation/util/ext/FlowExtKt$activeWhen$2", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataWhenPresentAndIdle$2$invoke$$inlined$activeWhen$1", f = "PhotoDerivativeData.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\ncom/oplus/gallery/foundation/util/ext/FlowExtKt$activeWhen$2\n+ 2 PhotoDerivativeData.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/PhotoDerivativeData$diffedFocusViewDataWhenPresentAndIdle$2\n*L\n1#1,122:1\n97#2:123\n*E\n"})
/* loaded from: classes7.dex */
public final class PhotoDerivativeData$diffedFocusViewDataWhenPresentAndIdle$2$invoke$$inlined$activeWhen$1 extends SuspendLambda implements Function5<FlowCollector<? super jj5>, jj5, Integer, PhotoPageManagementViewModel.PageTransitionState, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    int label;

    public PhotoDerivativeData$diffedFocusViewDataWhenPresentAndIdle$2$invoke$$inlined$activeWhen$1(Continuation continuation) {
        super(5, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object obj2 = this.L$1;
            Object obj3 = this.L$2;
            PhotoPageManagementViewModel.PageTransitionState pageTransitionState = (PhotoPageManagementViewModel.PageTransitionState) this.L$3;
            if (((Number) obj3).intValue() == 0 && pageTransitionState == PhotoPageManagementViewModel.PageTransitionState.PRESENTED) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.label = 1;
                if (flowCollector.emit(obj2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(FlowCollector<? super jj5> flowCollector, jj5 jj5, Integer num, PhotoPageManagementViewModel.PageTransitionState pageTransitionState, Continuation<? super Unit> continuation) {
        PhotoDerivativeData$diffedFocusViewDataWhenPresentAndIdle$2$invoke$$inlined$activeWhen$1 photoDerivativeData$diffedFocusViewDataWhenPresentAndIdle$2$invoke$$inlined$activeWhen$1 = new PhotoDerivativeData$diffedFocusViewDataWhenPresentAndIdle$2$invoke$$inlined$activeWhen$1(continuation);
        photoDerivativeData$diffedFocusViewDataWhenPresentAndIdle$2$invoke$$inlined$activeWhen$1.L$0 = flowCollector;
        photoDerivativeData$diffedFocusViewDataWhenPresentAndIdle$2$invoke$$inlined$activeWhen$1.L$1 = jj5;
        photoDerivativeData$diffedFocusViewDataWhenPresentAndIdle$2$invoke$$inlined$activeWhen$1.L$2 = num;
        photoDerivativeData$diffedFocusViewDataWhenPresentAndIdle$2$invoke$$inlined$activeWhen$1.L$3 = pageTransitionState;
        return photoDerivativeData$diffedFocusViewDataWhenPresentAndIdle$2$invoke$$inlined$activeWhen$1.invokeSuspend(Unit.INSTANCE);
    }
}
