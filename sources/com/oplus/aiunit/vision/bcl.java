package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.MeicamStickerEffect;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: StickerVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.sticker.StickerVM$updateStickerRequestTimeForFirstTime$1", f = "StickerVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class bcl extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ StickerItem $stickerItem;
    int label;
    final /* synthetic */ ibl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bcl(StickerItem stickerItem, ibl ibl, Continuation<? super bcl> continuation) {
        super(2, continuation);
        this.$stickerItem = stickerItem;
        this.this$0 = ibl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new bcl(this.$stickerItem, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        StickerItem stickerItem;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.$stickerItem.setRequestTime(Boxing.boxLong(System.currentTimeMillis()));
            ibl ibl = this.this$0;
            StickerItem stickerItem2 = this.$stickerItem;
            List<StickerItem> list = ibl.l;
            if (list != null) {
                i = list.size();
            } else {
                i = 0;
            }
            ual ual = ibl.f;
            if (i >= 15) {
                List<StickerItem> list2 = ibl.l;
                if (!(list2 == null || (stickerItem = (StickerItem) CollectionsKt.lastOrNull((List<? extends Object>) list2)) == null)) {
                    stickerItem.setRequestTime(0L);
                    List listOf = CollectionsKt.listOf((Object[]) new StickerItem[]{stickerItem2, stickerItem});
                    ual.getClass();
                    Intrinsics.checkNotNullParameter(listOf, "stickers");
                    ual.f10725a.b(listOf);
                }
            } else {
                ual.getClass();
                Intrinsics.checkNotNullParameter(stickerItem2, MeicamStickerEffect.JSON_TYPE_NAME);
                ual.f10725a.e(stickerItem2);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((bcl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
