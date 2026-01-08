package com.oplus.aiunit.vision;

import android.util.Size;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: GifSynthesisPreviewUIController.kt */
/* loaded from: classes10.dex */
public final class g49 extends Lambda implements Function2<String, Size, Unit> {
    final /* synthetic */ GifSynthesisViewModel $this_apply;
    final /* synthetic */ e49 this$0;

    /* compiled from: GifSynthesisPreviewUIController.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.GifSynthesisPreviewUIController$onSaveClicked$1$3$1", f = "GifSynthesisPreviewUIController.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Size $size;
        final /* synthetic */ GifSynthesisViewModel $this_apply;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(GifSynthesisViewModel gifSynthesisViewModel, Size size, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$this_apply = gifSynthesisViewModel;
            this.$size = size;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$this_apply, this.$size, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                GifSynthesisViewModel gifSynthesisViewModel = this.$this_apply;
                Size size = this.$size;
                this.label = 1;
                if (gifSynthesisViewModel.S(size, this) == coroutine_suspended) {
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
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g49(GifSynthesisViewModel gifSynthesisViewModel, e49 e49) {
        super(2);
        this.$this_apply = gifSynthesisViewModel;
        this.this$0 = e49;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Size size) {
        invoke(str, size);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, Size size) {
        Intrinsics.checkNotNullParameter(str, "chooseType");
        Intrinsics.checkNotNullParameter(size, "size");
        GifSynthesisViewModel gifSynthesisViewModel = this.$this_apply;
        gifSynthesisViewModel.getClass();
        Intrinsics.checkNotNullParameter(str, "type");
        gifSynthesisViewModel.f = str;
        e49 e49 = this.this$0;
        int i = e49.S;
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(e49.d.r0()), null, null, new a(this.$this_apply, size, null), 3, null);
    }
}
