package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: StickerVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.sticker.StickerVM$getAllStickerItemsByCategory$2", f = "StickerVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nStickerVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/StickerVM$getAllStickerItemsByCategory$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1076:1\n1855#2,2:1077\n*S KotlinDebug\n*F\n+ 1 StickerVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/StickerVM$getAllStickerItemsByCategory$2\n*L\n879#1:1077,2\n*E\n"})
/* loaded from: classes10.dex */
public final class obl extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<List<StickerItem>> $allStickerItem;
    int label;
    final /* synthetic */ ibl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public obl(List<List<StickerItem>> list, ibl ibl, Continuation<? super obl> continuation) {
        super(2, continuation);
        this.$allStickerItem = list;
        this.this$0 = ibl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new obl(this.$allStickerItem, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.$allStickerItem.add(0, this.this$0.f.f10725a.k());
            ArrayList<v9l> m = this.this$0.f.b.m();
            List<List<StickerItem>> list = this.$allStickerItem;
            for (v9l v9l : m) {
                list.add(v9l.b);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((obl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
