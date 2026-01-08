package com.oplus.gallery.sharedalbumpage.ui;

import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.qol;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.support.appcompat.R$attr;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseSharedAlbumFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/BaseSharedAlbumFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment;", "<init>", "()V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public abstract class BaseSharedAlbumFragment extends TemplateFragment {

    /* compiled from: BaseSharedAlbumFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends n58 {
        public final /* synthetic */ BaseSharedAlbumFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseSharedAlbumFragment baseSharedAlbumFragment) {
            super(baseSharedAlbumFragment);
            this.b = baseSharedAlbumFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            this.b.O1(true);
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            int i;
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            BaseSharedAlbumFragment baseSharedAlbumFragment = this.b;
            if (z) {
                baseSharedAlbumFragment.q(baseSharedAlbumFragment.h3());
                hma.d(baseSharedAlbumFragment.Z2(), baseSharedAlbumFragment.getContext(), baseSharedAlbumFragment.P);
            }
            Insets d = qol.d(windowInsetsCompat, true);
            if (baseSharedAlbumFragment.W()) {
                i = d.bottom;
                baseSharedAlbumFragment.N1(COUIThemeUtils.getThemeAttrColor(baseSharedAlbumFragment.requireContext(), R$attr.couiColorBackgroundWithCard));
            } else {
                baseSharedAlbumFragment.N1(0);
                i = 0;
            }
            baseSharedAlbumFragment.I0(d.left, 0, d.right, i);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean g3() {
        return hma.j(Z2());
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new a(this);
    }
}
