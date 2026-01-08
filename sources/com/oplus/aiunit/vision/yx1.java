package com.oplus.aiunit.vision;

import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.albumsetpage.travel.ui.BaseTravelChipAlbumSetFragment;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import com.oplus.gallery.foundation.ui.systembar.b;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseTravelChipAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class yx1 extends BaseListFragment<wmc, AlbumViewData>.a {
    public final /* synthetic */ BaseTravelChipAlbumSetFragment d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yx1(BaseTravelChipAlbumSetFragment baseTravelChipAlbumSetFragment) {
        super(true);
        this.d = baseTravelChipAlbumSetFragment;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment.a, com.oplus.aiunit.vision.n58
    public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        super.b(windowInsetsCompat, z);
        Fragment fragment = this.f7440a;
        Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.oplus.gallery.foundation.ui.systembar.IFragmentSystemBarController");
        b bVar = (b) fragment;
        Insets d = qol.d(windowInsetsCompat, true);
        int i3 = 0;
        if (bVar.W()) {
            i = d.bottom;
        } else {
            i = 0;
        }
        bVar.I0(d.left, d.top, d.right, i);
        BaseTravelChipAlbumSetFragment baseTravelChipAlbumSetFragment = this.d;
        if (z) {
            baseTravelChipAlbumSetFragment.q(baseTravelChipAlbumSetFragment.h3());
            hma.d(baseTravelChipAlbumSetFragment.Z2(), baseTravelChipAlbumSetFragment.getContext(), baseTravelChipAlbumSetFragment.P);
        }
        Insets d2 = qol.d(windowInsetsCompat, true);
        int i4 = BaseTravelChipAlbumSetFragment.M0;
        int dimensionPixelSize = baseTravelChipAlbumSetFragment.getResources().getDimensionPixelSize(R$dimen.common_bottom_navigation_menu_height);
        if (baseTravelChipAlbumSetFragment.d3()) {
            i2 = dimensionPixelSize + d2.bottom;
        } else if (baseTravelChipAlbumSetFragment.e3()) {
            i2 = dimensionPixelSize + baseTravelChipAlbumSetFragment.getResources().getDimensionPixelSize(R$dimen.main_tab_bottom_bar_margin_bottom_extra);
        } else {
            i2 = d2.bottom;
        }
        int dimensionPixelSize2 = baseTravelChipAlbumSetFragment.getResources().getDimensionPixelSize(R$dimen.main_album_fragment_recycler_view_padding_bottom);
        if (baseTravelChipAlbumSetFragment.W()) {
            i3 = baseTravelChipAlbumSetFragment.getResources().getDimensionPixelSize(R$dimen.main_album_fragment_recycler_view_padding_bottom_extra);
        }
        RecyclerView recyclerView = baseTravelChipAlbumSetFragment.j0;
        if (recyclerView != null) {
            recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), i2 + dimensionPixelSize2 + i3);
        }
    }
}
