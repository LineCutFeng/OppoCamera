package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StickerRecentManagementDialog.kt */
@SourceDebugExtension({"SMAP\nStickerRecentManagementDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerRecentManagementDialog.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/ui/StickerRecentManagementDialog$onSelectChange$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,132:1\n1774#2,4:133\n*S KotlinDebug\n*F\n+ 1 StickerRecentManagementDialog.kt\ncom/oplus/gallery/photoeditor/editingvvm/sticker/ui/StickerRecentManagementDialog$onSelectChange$1\n*L\n49#1:133,4\n*E\n"})
/* loaded from: classes10.dex */
public final class oal extends Lambda implements Function1<zal, Unit> {
    final /* synthetic */ qal this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oal(qal qal) {
        super(1);
        this.this$0 = qal;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(zal zal) {
        invoke(zal);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00a3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.aiunit.vision.zal r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L_0x00a8
            com.oplus.aiunit.vision.qal r6 = r6.this$0
            java.util.List<com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem> r7 = r7.b
            r0 = r7
            java.util.Collection r0 = (java.util.Collection) r0
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0016
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0014
            goto L_0x0016
        L_0x0014:
            r0 = r2
            goto L_0x0017
        L_0x0016:
            r0 = r1
        L_0x0017:
            if (r0 == 0) goto L_0x001c
            r6.dismiss()
        L_0x001c:
            if (r7 == 0) goto L_0x004e
            r0 = r7
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r3 = r0 instanceof java.util.Collection
            if (r3 == 0) goto L_0x002f
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x002f
            goto L_0x004e
        L_0x002f:
            java.util.Iterator r0 = r0.iterator()
            r3 = r2
        L_0x0034:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x004f
            java.lang.Object r4 = r0.next()
            com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem r4 = (com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem) r4
            boolean r4 = r4.isSelected()
            if (r4 == 0) goto L_0x0034
            int r3 = r3 + 1
            if (r3 >= 0) goto L_0x0034
            kotlin.collections.CollectionsKt.throwCountOverflow()
            goto L_0x0034
        L_0x004e:
            r3 = r2
        L_0x004f:
            android.content.Context r0 = r6.getContext()
            android.content.res.Resources r0 = r0.getResources()
            int r4 = com.oplus.gallery.photoeditor.R$string.picture3d_title_select_sticker
            java.lang.String r0 = r0.getString(r4)
            java.lang.String r4 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            if (r3 <= 0) goto L_0x007f
            android.content.Context r0 = r6.getContext()
            android.content.res.Resources r0 = r0.getResources()
            int r4 = com.oplus.gallery.basebiz.R$plurals.base_title_has_select
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r0 = r0.getQuantityString(r4, r3, r5)
            java.lang.String r4 = "getQuantityString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
        L_0x007f:
            android.widget.TextView r4 = r6.q
            if (r4 != 0) goto L_0x0084
            goto L_0x008c
        L_0x0084:
            if (r3 == 0) goto L_0x0088
            r5 = r1
            goto L_0x0089
        L_0x0088:
            r5 = r2
        L_0x0089:
            r4.setEnabled(r5)
        L_0x008c:
            com.coui.appcompat.toolbar.COUIToolbar r4 = r6.k
            if (r4 != 0) goto L_0x0091
            goto L_0x0094
        L_0x0091:
            r4.setTitle(r0)
        L_0x0094:
            if (r7 == 0) goto L_0x009d
            int r7 = r7.size()
            if (r3 != r7) goto L_0x009d
            goto L_0x009e
        L_0x009d:
            r1 = r2
        L_0x009e:
            android.widget.ImageView r7 = r6.o
            if (r7 != 0) goto L_0x00a3
            goto L_0x00a6
        L_0x00a3:
            r7.setSelected(r1)
        L_0x00a6:
            r6.u = r1
        L_0x00a8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.oal.invoke(com.oplus.aiunit.vision.zal):void");
    }
}
