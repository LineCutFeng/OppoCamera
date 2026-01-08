package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: StickerViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel$deleteCustomSticker$1", f = "StickerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ccl extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ StickerItem $stickerItem;
    int label;
    final /* synthetic */ StickerViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ccl(String str, StickerViewModel stickerViewModel, StickerItem stickerItem, Continuation<? super ccl> continuation) {
        super(2, continuation);
        this.$filePath = str;
        this.this$0 = stickerViewModel;
        this.$stickerItem = stickerItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ccl(this.$filePath, this.this$0, this.$stickerItem, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (pv7.n(this.$filePath)) {
                ual ual = this.this$0.b;
                ual.f10725a.p(this.$stickerItem.getId());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ccl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
