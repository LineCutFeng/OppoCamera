package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.components.PlaybackState;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageLivePhotoToolViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.menu.CollageLivePhotoToolViewBinder$bind$1$1$3$1$1", f = "CollageLivePhotoToolViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ib4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $it;
    final /* synthetic */ pb4 $viewModel;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ib4(boolean z, pb4 pb4, Continuation<? super ib4> continuation) {
        super(2, continuation);
        this.$it = z;
        this.$viewModel = pb4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ib4(this.$it, this.$viewModel, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$it) {
                pb4 pb4 = this.$viewModel;
                if (!pb4.d) {
                    pb4.d = true;
                    if (pb4.f.getValue().booleanValue()) {
                        PlaybackState playbackState = PlaybackState.Resume;
                        CollageViewModel collageViewModel = pb4.f8410a;
                        collageViewModel.T(playbackState);
                        boolean z = ((pb4) collageViewModel.d.getValue()).d;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ib4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
