package com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.tablayout.COUITabLayoutMediator;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter;
import com.oplus.aiunit.vision.en5;
import com.oplus.aiunit.vision.eok;
import com.oplus.aiunit.vision.gao;
import com.oplus.aiunit.vision.gn5;
import com.oplus.aiunit.vision.rim;
import com.oplus.aiunit.vision.rug;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizeContentFragment;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizePanelFragment;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.support.panel.R$dimen;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DiySizePanelFragment.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0007B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/aiidphoto/size/panel/DiySizePanelFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/oplus/gallery/standard_lib/ui/panel/PanelFragment$c;", "Lcom/oplus/gallery/pictureeditorpage/app/aiidphoto/size/panel/DiySizeContentFragment$a;", "Lcom/oplus/aiunit/vision/gao$b;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nDiySizePanelFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiySizePanelFragment.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/size/panel/DiySizePanelFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,322:1\n329#2,4:323\n329#2,4:327\n329#2,4:331\n*S KotlinDebug\n*F\n+ 1 DiySizePanelFragment.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/size/panel/DiySizePanelFragment\n*L\n253#1:323,4\n262#1:327,4\n85#1:331,4\n*E\n"})
/* loaded from: classes10.dex */
public final class DiySizePanelFragment extends Fragment implements PanelFragment.c, DiySizeContentFragment.a, gao.b {
    public static final /* synthetic */ int o = 0;
    public final rug d;
    public a e;
    public String[] f;
    public PanelFragment g;
    public COUITabLayout h;
    public DiySizeContentFragment i;
    public DiySizeContentFragment j;
    public COUIViewPager2 k;
    public int l;
    public gao m;
    public final en5 n;

    /* compiled from: DiySizePanelFragment.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void a();

        void b(rug rug);
    }

    public DiySizePanelFragment(rug rug, a aVar) {
        this.d = rug;
        this.e = aVar;
        this.n = new en5(this);
    }

    public static final Bundle M1(DiySizePanelFragment diySizePanelFragment, int i) {
        int i2;
        int i3;
        diySizePanelFragment.getClass();
        Bundle bundle = new Bundle();
        int i4 = 0;
        rug rug = diySizePanelFragment.d;
        if (rug != null) {
            i2 = rug.c;
        } else {
            i2 = 0;
        }
        bundle.putInt("args_width", i2);
        if (rug != null) {
            i3 = rug.d;
        } else {
            i3 = 0;
        }
        bundle.putInt("args_height", i3);
        if (rug != null) {
            i4 = rug.e;
        }
        bundle.putInt("args_size", i4);
        bundle.putInt("args_type", i);
        return bundle;
    }

    @Override // com.oplus.aiunit.vision.gao.b
    public final void E(boolean z) {
        a aVar = this.e;
        if (aVar != null) {
            aVar.a();
        }
        PanelFragment panelFragment = this.g;
        if (panelFragment != null) {
            panelFragment.dismiss();
        }
        this.e = null;
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizeContentFragment.a
    public final void H0(boolean z, boolean z2) {
        PanelFragment panelFragment = this.g;
        if (panelFragment != null) {
            panelFragment.setMenuItemEnabled(z, PanelFragment.DEFAULT_MENU_RIGHT_ITEM_ID);
        }
        PanelFragment panelFragment2 = this.g;
        if (panelFragment2 != null) {
            panelFragment2.setPreventDismissEnable(z2);
        }
        PanelFragment panelFragment3 = this.g;
        if (panelFragment3 != null) {
            panelFragment3.setPreventDismissTrigger(z2);
        }
    }

    public final DiySizeContentFragment N1() {
        DiySizeContentFragment diySizeContentFragment;
        String str;
        if (this.l == 0) {
            diySizeContentFragment = this.i;
            if (diySizeContentFragment == null) {
                str = "pixelFragment";
                Intrinsics.throwUninitializedPropertyAccessException(str);
                return null;
            }
            return diySizeContentFragment;
        }
        diySizeContentFragment = this.j;
        if (diySizeContentFragment == null) {
            str = "millimeterFragment";
            Intrinsics.throwUninitializedPropertyAccessException(str);
            return null;
        }
        return diySizeContentFragment;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        if (configuration.orientation != 2 || !COUIResponsiveUtils.isSmallScreenDp(configuration.screenHeightDp)) {
            COUIViewPager2 cOUIViewPager2 = this.k;
            if (cOUIViewPager2 != null) {
                ViewGroup.LayoutParams layoutParams = cOUIViewPager2.getLayoutParams();
                if (layoutParams != null) {
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.height = -2;
                    cOUIViewPager2.setLayoutParams(layoutParams2);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            return;
        }
        COUIViewPager2 cOUIViewPager22 = this.k;
        if (cOUIViewPager22 != null) {
            ViewGroup.LayoutParams layoutParams3 = cOUIViewPager22.getLayoutParams();
            if (layoutParams3 != null) {
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_bottom_sheet_margin_bottom_smallland_default) + getResources().getDimensionPixelSize(com.support.toolbar.R$dimen.toolbar_min_height);
                COUITabLayout cOUITabLayout = this.h;
                if (cOUITabLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    cOUITabLayout = null;
                }
                layoutParams4.height = ResourceUtils.a(getContext(), (float) configuration.screenHeightDp) - (cOUITabLayout.getHeight() + dimensionPixelSize);
                cOUIViewPager22.setLayoutParams(layoutParams4);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        gao gao;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            gao = gao.c(activity.getPackageName(), activity.getClass().getName());
        } else {
            gao = null;
        }
        this.m = gao;
        if (gao != null) {
            gao.e(this);
        }
        String string = getResources().getString(R$string.picture3d_aiidphoto_pixel);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getResources().getString(R$string.picture3d_aiidphoto_millimeter);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.f = new String[]{string, string2};
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R$layout.picture3d_panel_size_tab_dialog, viewGroup, false);
        Intrinsics.checkNotNull(inflate);
        View findViewById = inflate.findViewById(R$id.tab_layout);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        COUITabLayout cOUITabLayout = (COUITabLayout) findViewById;
        this.h = cOUITabLayout;
        COUITabLayout cOUITabLayout2 = null;
        if (cOUITabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            cOUITabLayout = null;
        }
        cOUITabLayout.setTabMode(1);
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) inflate.findViewById(R$id.viewpager);
        cOUIViewPager2.setOffscreenPageLimit(1);
        cOUIViewPager2.setAdapter(new COUIFragmentStateAdapter() { // from class: com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizePanelFragment$initViewPager$1$1
            @Override // com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter
            public final Fragment createFragment(int i2) {
                DiySizePanelFragment diySizePanelFragment = DiySizePanelFragment.this;
                if (i2 == 0) {
                    DiySizeContentFragment diySizeContentFragment = new DiySizeContentFragment();
                    diySizePanelFragment.i = diySizeContentFragment;
                    diySizeContentFragment.setArguments(DiySizePanelFragment.M1(diySizePanelFragment, 0));
                    DiySizeContentFragment diySizeContentFragment2 = diySizePanelFragment.i;
                    if (diySizeContentFragment2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pixelFragment");
                        diySizeContentFragment2 = null;
                    }
                    diySizeContentFragment2.getClass();
                    Intrinsics.checkNotNullParameter(diySizePanelFragment, "listener");
                    diySizeContentFragment2.l = diySizePanelFragment;
                    DiySizeContentFragment diySizeContentFragment3 = diySizePanelFragment.i;
                    if (diySizeContentFragment3 != null) {
                        return diySizeContentFragment3;
                    }
                    Intrinsics.throwUninitializedPropertyAccessException("pixelFragment");
                    return null;
                } else if (i2 != 1) {
                    return new DiySizeContentFragment();
                } else {
                    DiySizeContentFragment diySizeContentFragment4 = new DiySizeContentFragment();
                    diySizePanelFragment.j = diySizeContentFragment4;
                    diySizeContentFragment4.setArguments(DiySizePanelFragment.M1(diySizePanelFragment, 1));
                    DiySizeContentFragment diySizeContentFragment5 = diySizePanelFragment.j;
                    if (diySizeContentFragment5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("millimeterFragment");
                        diySizeContentFragment5 = null;
                    }
                    diySizeContentFragment5.getClass();
                    Intrinsics.checkNotNullParameter(diySizePanelFragment, "listener");
                    diySizeContentFragment5.l = diySizePanelFragment;
                    DiySizeContentFragment diySizeContentFragment6 = diySizePanelFragment.j;
                    if (diySizeContentFragment6 != null) {
                        return diySizeContentFragment6;
                    }
                    Intrinsics.throwUninitializedPropertyAccessException("millimeterFragment");
                    return null;
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                String[] strArr = DiySizePanelFragment.this.f;
                if (strArr == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabNames");
                    strArr = null;
                }
                return strArr.length;
            }
        });
        rug rug = this.d;
        if (rug == null || rug.b != 0) {
            i = 0;
        } else {
            i = 1;
        }
        int i2 = 1 ^ i;
        cOUIViewPager2.setCurrentItem(i2, false);
        this.l = i2;
        cOUIViewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizePanelFragment$initViewPager$1$2
            /* JADX WARNING: Code restructure failed: missing block: B:16:0x002c, code lost:
                if (r1 == null) goto L_0x0034;
             */
            /* JADX WARNING: Removed duplicated region for block: B:15:0x002a  */
            /* JADX WARNING: Removed duplicated region for block: B:17:0x002f  */
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void onPageSelected(int r6) {
                /*
                    r5 = this;
                    int r0 = com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizePanelFragment.o
                    com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizePanelFragment r0 = com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizePanelFragment.this
                    com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizeContentFragment r1 = r0.N1()
                    r1.X1()
                    int r1 = r0.l
                    if (r6 == r1) goto L_0x003e
                    r2 = 0
                    java.lang.String r3 = "pixelFragment"
                    java.lang.String r4 = "millimeterFragment"
                    if (r1 != 0) goto L_0x001c
                    com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizeContentFragment r1 = r0.i
                    if (r1 != 0) goto L_0x0025
                    r1 = r3
                    goto L_0x0021
                L_0x001c:
                    com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizeContentFragment r1 = r0.j
                    if (r1 != 0) goto L_0x0025
                    r1 = r4
                L_0x0021:
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                    r1 = r2
                L_0x0025:
                    r1.U1()
                    if (r6 != 0) goto L_0x002f
                    com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizeContentFragment r1 = r0.i
                    if (r1 != 0) goto L_0x0038
                    goto L_0x0034
                L_0x002f:
                    com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizeContentFragment r1 = r0.j
                    if (r1 != 0) goto L_0x0038
                    r3 = r4
                L_0x0034:
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                    goto L_0x0039
                L_0x0038:
                    r2 = r1
                L_0x0039:
                    r2.U1()
                    r0.l = r6
                L_0x003e:
                    super.onPageSelected(r6)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizePanelFragment$initViewPager$1$2.onPageSelected(int):void");
            }
        });
        COUITabLayout cOUITabLayout3 = this.h;
        if (cOUITabLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        } else {
            cOUITabLayout2 = cOUITabLayout3;
        }
        new COUITabLayoutMediator(cOUITabLayout2, cOUIViewPager2, new eok(this, 3)).attach();
        cOUIViewPager2.getViewTreeObserver().addOnGlobalLayoutListener(this.n);
        this.k = cOUIViewPager2;
        PanelFragment panelFragment = this.g;
        if (panelFragment != null) {
            panelFragment.setDragViewVisibility(4);
            panelFragment.setMenuLeftBtnListener(new MenuItem.OnMenuItemClickListener(panelFragment) { // from class: com.oplus.aiunit.vision.fn5
                public final /* synthetic */ PanelFragment b;

                {
                    this.b = r2;
                }

                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    int i3 = DiySizePanelFragment.o;
                    DiySizePanelFragment diySizePanelFragment = DiySizePanelFragment.this;
                    Intrinsics.checkNotNullParameter(diySizePanelFragment, "this$0");
                    PanelFragment panelFragment2 = this.b;
                    Intrinsics.checkNotNullParameter(panelFragment2, "$this_apply");
                    Intrinsics.checkNotNullParameter(menuItem, "it");
                    DiySizePanelFragment.a aVar = diySizePanelFragment.e;
                    if (aVar != null) {
                        aVar.a();
                    }
                    panelFragment2.dismiss();
                    return true;
                }
            });
            panelFragment.setMenuRightBtnListener(new gn5(this, 0));
        }
        PanelFragment panelFragment2 = this.g;
        if (panelFragment2 != null) {
            panelFragment2.setMenuItemEnabled(false, PanelFragment.DEFAULT_MENU_RIGHT_ITEM_ID);
        }
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        ViewTreeObserver viewTreeObserver;
        super.onDestroy();
        gao gao = this.m;
        if (gao != null) {
            gao.f(this);
        }
        this.m = null;
        COUIViewPager2 cOUIViewPager2 = this.k;
        if (cOUIViewPager2 != null && (viewTreeObserver = cOUIViewPager2.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.n);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        COUIViewPager2 cOUIViewPager2 = this.k;
        if (cOUIViewPager2 != null) {
            cOUIViewPager2.post(new rim(this, 5));
        }
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelFragment.c
    public final void s1(PanelFragment panelFragment) {
        Intrinsics.checkNotNullParameter(panelFragment, "panelFragment");
        this.g = panelFragment;
    }

    public DiySizePanelFragment() {
        this(null, null);
    }
}
