package com.oplus.gallery.photo_page.ui;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.jj5;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: FlowExt.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00028\u00012\u0006\u0010\u0004\u001a\u00028\u0000H@¨\u0006\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "R", "Lkotlinx/coroutines/flow/FlowCollector;", "data", "timing", "", "com/oplus/gallery/foundation/util/ext/FlowExtKt$activeWhen$1", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.PhotoFragment$trackEnter$$inlined$activeWhen$1", f = "PhotoFragment.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\ncom/oplus/gallery/foundation/util/ext/FlowExtKt$activeWhen$1\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n*L\n1#1,122:1\n284#2:123\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoFragment$trackEnter$$inlined$activeWhen$1 extends SuspendLambda implements Function4<FlowCollector<? super jj5>, jj5, PhotoPageManagementViewModel.PageTransitionState, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    public PhotoFragment$trackEnter$$inlined$activeWhen$1(Continuation continuation) {
        super(4, continuation);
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
            if (((PhotoPageManagementViewModel.PageTransitionState) this.L$2) == PhotoPageManagementViewModel.PageTransitionState.PRESENTED) {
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

    public final Object invoke(FlowCollector<? super jj5> flowCollector, jj5 jj5, PhotoPageManagementViewModel.PageTransitionState pageTransitionState, Continuation<? super Unit> continuation) {
        PhotoFragment$trackEnter$$inlined$activeWhen$1 photoFragment$trackEnter$$inlined$activeWhen$1 = new PhotoFragment$trackEnter$$inlined$activeWhen$1(continuation);
        photoFragment$trackEnter$$inlined$activeWhen$1.L$0 = flowCollector;
        photoFragment$trackEnter$$inlined$activeWhen$1.L$1 = jj5;
        photoFragment$trackEnter$$inlined$activeWhen$1.L$2 = pageTransitionState;
        return photoFragment$trackEnter$$inlined$activeWhen$1.invokeSuspend(Unit.INSTANCE);
    }
}
