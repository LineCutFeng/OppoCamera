package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionMyAlbumTitleViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nSelectionMyAlbumTitleViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionMyAlbumTitleViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionMyAlbumTitleViewDataBinding\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,58:1\n147#2,8:59\n262#2,2:67\n*S KotlinDebug\n*F\n+ 1 SelectionMyAlbumTitleViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionMyAlbumTitleViewDataBinding\n*L\n48#1:59,8\n56#1:67,2\n*E\n"})
/* loaded from: classes8.dex */
public final class itj extends bob<uln> {
    public View f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public itj(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder baseViewHolder, int i, uln uln) {
        Intrinsics.checkNotNullParameter((BaseListViewHolder) baseViewHolder, "itemViewHolder");
    }

    @Override // com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.album_set_my_albums_title, viewGroup, false);
        this.f = inflate.findViewById(R$id.flTitle);
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }
}
