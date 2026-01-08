package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StickerRecentManagementDialog.kt */
@SourceDebugExtension({"SMAP\nStickerRecentManagementDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerRecentManagementDialog.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/ui/StickerRecentManagementDialog$showDeleteConfirmDialog$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,132:1\n1774#2,4:133\n*S KotlinDebug\n*F\n+ 1 StickerRecentManagementDialog.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/ui/StickerRecentManagementDialog$showDeleteConfirmDialog$1\n*L\n88#1:133,4\n*E\n"})
/* loaded from: classes10.dex */
public final class pal extends Lambda implements Function1<zal, Unit> {
    final /* synthetic */ Ref.IntRef $deletedCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pal(Ref.IntRef intRef) {
        super(1);
        this.$deletedCount = intRef;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(zal zal) {
        invoke(zal);
        return Unit.INSTANCE;
    }

    public final void invoke(zal zal) {
        List<StickerItem> list;
        Ref.IntRef intRef = this.$deletedCount;
        int i = 0;
        if (!(zal == null || (list = zal.b) == null)) {
            List<StickerItem> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (StickerItem stickerItem : list2) {
                    if (stickerItem.isSelected() && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        intRef.element = i;
    }
}
