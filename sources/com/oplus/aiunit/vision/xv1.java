package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutalbum.ShortcutAlbumSetViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseShortcutRVSection.kt */
/* loaded from: classes8.dex */
public final class xv1 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ tv1<ShortcutAlbumSetViewModel> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xv1(tv1<ShortcutAlbumSetViewModel> tv1) {
        super(1);
        this.this$0 = tv1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0034  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(java.lang.Integer r5) {
        /*
            r4 = this;
            com.oplus.aiunit.vision.tv1<com.oplus.gallery.albumsetpage.shortcutalbum.ShortcutAlbumSetViewModel> r4 = r4.this$0
            com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter<com.oplus.gallery.basebiz.uikit.AlbumViewData, com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder<com.oplus.gallery.basebiz.uikit.AlbumViewData>> r0 = r4.g
            if (r0 == 0) goto L_0x0045
            r1 = 0
            if (r5 != 0) goto L_0x000a
            goto L_0x0011
        L_0x000a:
            int r2 = r5.intValue()
            r3 = -1
            if (r2 == r3) goto L_0x0035
        L_0x0011:
            com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter<com.oplus.gallery.basebiz.uikit.AlbumViewData, com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder<com.oplus.gallery.basebiz.uikit.AlbumViewData>> r4 = r4.g
            r2 = 1
            if (r4 == 0) goto L_0x0031
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r3 = r5.intValue()
            com.oplus.aiunit.vision.uln r4 = com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter.J(r4, r3)
            com.oplus.gallery.basebiz.uikit.AlbumViewData r4 = (com.oplus.gallery.basebiz.uikit.AlbumViewData) r4
            if (r4 == 0) goto L_0x0031
            int r4 = r4.getAlbumId()
            int r3 = com.oplus.aiunit.vision.pr4.s()
            if (r4 != r3) goto L_0x0031
            r4 = r2
            goto L_0x0032
        L_0x0031:
            r4 = r1
        L_0x0032:
            if (r4 == 0) goto L_0x0035
            r1 = r2
        L_0x0035:
            if (r1 == 0) goto L_0x0038
            goto L_0x0039
        L_0x0038:
            r0 = 0
        L_0x0039:
            if (r0 == 0) goto L_0x0045
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r4 = r5.intValue()
            r0.notifyItemChanged(r4)
        L_0x0045:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xv1.invoke(java.lang.Integer):void");
    }
}
