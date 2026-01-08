package com.oplus.gallery.collagepage.ui.details;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.aiunit.vision.b84;
import com.oplus.aiunit.vision.c84;
import com.oplus.aiunit.vision.e84;
import com.oplus.aiunit.vision.f84;
import com.oplus.aiunit.vision.h84;
import com.oplus.aiunit.vision.i84;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.t58;
import com.oplus.gallery.collagepage.R$bool;
import com.oplus.gallery.collagepage.R$color;
import com.oplus.gallery.collagepage.R$id;
import com.oplus.gallery.collagepage.R$layout;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.foundation.ui.BaseUiFragment;
import com.oplus.gallery.foundation.ui.UILog;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: CollageDetailsMenuFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/collagepage/ui/details/CollageDetailsMenuFragment;", "Lcom/oplus/gallery/foundation/ui/BaseUiFragment;", "<init>", "()V", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCollageDetailsMenuFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageDetailsMenuFragment.kt\ncom/oplus/gallery/collagepage/ui/details/CollageDetailsMenuFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,101:1\n78#2,5:102\n*S KotlinDebug\n*F\n+ 1 CollageDetailsMenuFragment.kt\ncom/oplus/gallery/collagepage/ui/details/CollageDetailsMenuFragment\n*L\n38#1:102,5\n*E\n"})
/* loaded from: classes8.dex */
public final class CollageDetailsMenuFragment extends BaseUiFragment {
    public static final /* synthetic */ int f = 0;
    public final Lazy e = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(CollageViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.collagepage.ui.details.CollageDetailsMenuFragment$special$$inlined$activityViewModels$default$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new Function0<ViewModelProvider.Factory>(this) { // from class: com.oplus.gallery.collagepage.ui.details.CollageDetailsMenuFragment$special$$inlined$activityViewModels$default$2
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return t58.b(this.$this_activityViewModels, "requireActivity()");
        }
    });

    /* compiled from: CollageDetailsMenuFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends n58 {
        public final /* synthetic */ CollageDetailsMenuFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CollageDetailsMenuFragment collageDetailsMenuFragment) {
            super(collageDetailsMenuFragment);
            this.b = collageDetailsMenuFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            WindowInsetsControllerCompat insetsController;
            CollageDetailsMenuFragment collageDetailsMenuFragment = this.b;
            collageDetailsMenuFragment.N0();
            collageDetailsMenuFragment.t();
            collageDetailsMenuFragment.P1(2);
            collageDetailsMenuFragment.q(false);
            SystemBarController.Impl impl = collageDetailsMenuFragment.d.f14017a.b;
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(impl, systemBarController.f14020a, "setNaviBarAppearance");
            Window window = systemBarController.f14020a;
            if (!(window == null || (insetsController = WindowCompat.getInsetsController(window, window.getDecorView())) == null || !insetsController.isAppearanceLightNavigationBars())) {
                UILog.b(systemBarController.c, "setNaviBarAppearance: isLight=false");
                insetsController.setAppearanceLightNavigationBars(false);
            }
            collageDetailsMenuFragment.N1(0);
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            boolean z2 = true;
            Insets d = qol.d(windowInsetsCompat, true);
            int i = d.left;
            int i2 = d.right;
            int i3 = d.bottom;
            CollageDetailsMenuFragment collageDetailsMenuFragment = this.b;
            collageDetailsMenuFragment.I0(i, 0, i2, i3);
            if (d.left <= 0 && d.right <= 0 && d.bottom <= 0) {
                z2 = false;
            }
            collageDetailsMenuFragment.O1(z2);
            Context context = collageDetailsMenuFragment.getContext();
            if (context != null) {
                collageDetailsMenuFragment.getClass();
                if (context.getResources().getBoolean(R$bool.collagepage_use_split_layout)) {
                    collageDetailsMenuFragment.N1(0);
                } else {
                    collageDetailsMenuFragment.N1(context.getColor(R$color.collage_bottom_menu_bg_color));
                }
            }
        }
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new a(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R$layout.fragment_collage_details_menu, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return inflate;
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        CollageDetailsMenuPagerAdapter collageDetailsMenuPagerAdapter = new CollageDetailsMenuPagerAdapter(childFragmentManager, lifecycle);
        i84 i84 = (i84) ((CollageViewModel) this.e.getValue()).n.getValue();
        b84 b84 = new b84(this);
        c84 c84 = new c84(this);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(i84, "viewModel");
        Intrinsics.checkNotNullParameter(collageDetailsMenuPagerAdapter, "pagerAdapter");
        Intrinsics.checkNotNullParameter(b84, "onCancelClick");
        Intrinsics.checkNotNullParameter(c84, "onDoneClick");
        ((COUIButton) view.findViewById(R$id.collage_details_menu_cancel)).setOnClickListener(new e84(b84, 0));
        ((COUIButton) view.findViewById(R$id.collage_details_menu_done)).setOnClickListener(new f84(c84, 0));
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) view.findViewById(R$id.view_pager);
        cOUIViewPager2.setUserInputEnabled(false);
        cOUIViewPager2.setAdapter(collageDetailsMenuPagerAdapter);
        cOUIViewPager2.setCurrentItem(i84.b.getValue().intValue());
        view.findViewById(R$id.collage_box_placeholder).addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.oplus.aiunit.vision.g84
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                i84 i842 = i84.this;
                Intrinsics.checkNotNullParameter(i842, "$viewModel");
                zf4 zf4 = (zf4) i842.f5381a.p.getValue();
                zf4.b.r3(i, i2, i3, i4);
                zf4.a();
            }
        });
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new h84(this, i84, cOUIViewPager2, null), 3, null);
    }
}
