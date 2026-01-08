package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.cardlist.COUICardListHelper;
import com.oplus.gallery.albumsetpage.R$dimen;
import com.oplus.gallery.albumsetpage.albumset.entry.MediaAlbumViewData;
import com.oplus.gallery.albumsetpage.albumset.view.MediaAlbumItemView;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditShortcutFooterItemViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class y56 extends bob<MediaAlbumViewData> {
    public static final /* synthetic */ int i = 0;
    public final Function4<? super Integer, ? super AlbumViewData, ? super EditGroupType, ? super View, Unit> f;
    public ConstraintLayout g;
    public MediaAlbumItemView h;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y56(Context context, Function4<? super Integer, ? super AlbumViewData, ? super EditGroupType, ? super View, Unit> function4) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = function4;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new y56(context, this.f);
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder baseViewHolder, int i2, uln uln) {
        MediaAlbumViewData mediaAlbumViewData = (MediaAlbumViewData) uln;
        Intrinsics.checkNotNullParameter((BaseListViewHolder) baseViewHolder, "itemViewHolder");
        ConstraintLayout constraintLayout = this.g;
        if (constraintLayout != null && mediaAlbumViewData != null) {
            MediaAlbumItemView mediaAlbumItemView = this.h;
            if (mediaAlbumItemView != null) {
                mediaAlbumItemView.setItemDividerVisibility(mediaAlbumViewData.isShowItemDivider());
                COUICardListHelper.setItemCardBackground(mediaAlbumItemView, mediaAlbumViewData.getPositionInGroup());
                mediaAlbumItemView.a(mediaAlbumViewData.getMediaEntry());
            }
            boolean h = x76.h(mediaAlbumViewData);
            String title = mediaAlbumViewData.getTitle();
            if (title == null) {
                title = "";
            }
            d36.a(constraintLayout, h, title, false, 0);
            constraintLayout.setTag(new Pair(mediaAlbumViewData, Integer.valueOf(i2)));
        }
    }

    @Override // com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i2) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        int dimensionPixelSize = this.f4837a.getResources().getDimensionPixelSize(R$dimen.my_album_chip_group_height);
        ConstraintLayout constraintLayout = new ConstraintLayout(viewGroup.getContext());
        this.g = constraintLayout;
        constraintLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, dimensionPixelSize));
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        MediaAlbumItemView mediaAlbumItemView = new MediaAlbumItemView(context, null, 0, 14, 0);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, dimensionPixelSize);
        layoutParams.startToStart = 0;
        layoutParams.endToEnd = 0;
        layoutParams.topToTop = 0;
        mediaAlbumItemView.setMarginHorizontal(0);
        mediaAlbumItemView.setLayoutParams(layoutParams);
        this.h = mediaAlbumItemView;
        constraintLayout.addView(mediaAlbumItemView);
        Function4<? super Integer, ? super AlbumViewData, ? super EditGroupType, ? super View, Unit> function4 = this.f;
        if (function4 != null) {
            constraintLayout.setOnClickListener(new f1f(1, constraintLayout, function4));
        }
        return constraintLayout;
    }
}
