package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: StickerVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.sticker.StickerVM$deleteCustomSticker$1$1", f = "StickerVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class jbl extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ StickerItem $stickerItem;
    int label;
    final /* synthetic */ ibl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jbl(String str, ibl ibl, StickerItem stickerItem, Continuation<? super jbl> continuation) {
        super(2, continuation);
        this.$filePath = str;
        this.this$0 = ibl;
        this.$stickerItem = stickerItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new jbl(this.$filePath, this.this$0, this.$stickerItem, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (pv7.n(this.$filePath)) {
                ual ual = this.this$0.f;
                ual.f10725a.p(this.$stickerItem.getId());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((jbl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
