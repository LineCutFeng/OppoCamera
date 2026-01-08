package com.oplus.gallery.sharedalbumpage.ui;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.tablayout.COUITabLayoutMediator;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.aiunit.vision.pnk;
import com.oplus.aiunit.vision.yim;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$layout;
import com.oplus.gallery.sharedalbumpage.ui.adapter.SharedAlbumTabFragmentAdapter;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseSharedAlbumTabFragment.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/BaseSharedAlbumTabFragment;", "Lcom/oplus/gallery/sharedalbumpage/ui/BaseSharedAlbumFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment$a;", "<init>", "()V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseSharedAlbumTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseSharedAlbumTabFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/BaseSharedAlbumTabFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,152:1\n1#2:153\n*E\n"})
/* loaded from: classes10.dex */
public abstract class BaseSharedAlbumTabFragment extends BaseSharedAlbumFragment implements TemplateFragment.a {
    public static final /* synthetic */ int g0 = 0;
    public View d0;
    public COUITabLayout e0;
    public COUIViewPager2 f0;

    public abstract ArrayList<String> B3();

    public abstract ArrayList<Integer> C3();

    public abstract int D3();

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void E1(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void E3(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ArrayList<Integer> C3 = C3();
        ArrayList<String> B3 = B3();
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        SharedAlbumTabFragmentAdapter sharedAlbumTabFragmentAdapter = new SharedAlbumTabFragmentAdapter(childFragmentManager, lifecycle, C3, B3);
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) view.findViewById(R$id.view_pager);
        cOUIViewPager2.getChildAt(0).setNestedScrollingEnabled(false);
        cOUIViewPager2.setAdapter(sharedAlbumTabFragmentAdapter);
        cOUIViewPager2.setSaveEnabled(false);
        this.f0 = cOUIViewPager2;
        COUITabLayout cOUITabLayout = (COUITabLayout) view.findViewById(R$id.tab_layout);
        cOUITabLayout.setTabMode(1);
        this.e0 = cOUITabLayout;
        COUIViewPager2 cOUIViewPager22 = this.f0;
        if (cOUIViewPager22 != null && cOUITabLayout != null) {
            new COUITabLayoutMediator(cOUITabLayout, cOUIViewPager22, new pnk(C3)).attach();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void L0() {
        TemplateFragment.w3(this, this.F);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        this.d0 = view.findViewById(com.oplus.gallery.basebiz.R$id.divider);
        E3(view);
        yim.b(this, true, 2, null, null, 28);
        TemplateFragment.G2(this);
        setTitle(getString(D3()));
        x(false);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int Y2() {
        return D3();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.fragment_shared_album_tab_layout;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void f1(boolean z) {
        COUIToolbar cOUIToolbar = this.F;
        if (cOUIToolbar != null) {
            cOUIToolbar.setIsTitleCenterStyle(false);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        TemplateFragment.G2(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void setSubtitle(CharSequence charSequence) {
        COUIToolbar cOUIToolbar = this.F;
        if (cOUIToolbar != null) {
            cOUIToolbar.setSubtitle(charSequence);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void setTitle(CharSequence charSequence) {
        COUIToolbar cOUIToolbar = this.F;
        if (cOUIToolbar != null) {
            cOUIToolbar.setTitle(charSequence);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void x(boolean z) {
        int i;
        View view = this.d0;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void V(int i) {
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment.a
    public final void h(boolean z) {
    }
}
