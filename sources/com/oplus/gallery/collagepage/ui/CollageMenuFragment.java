package com.oplus.gallery.collagepage.ui;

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
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.t58;
import com.oplus.gallery.collagepage.R$bool;
import com.oplus.gallery.collagepage.R$color;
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

/* compiled from: CollageMenuFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/collagepage/ui/CollageMenuFragment;", "Lcom/oplus/gallery/foundation/ui/BaseUiFragment;", "<init>", "()V", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCollageMenuFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageMenuFragment.kt\ncom/oplus/gallery/collagepage/ui/CollageMenuFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,270:1\n78#2,5:271\n1#3:276\n*S KotlinDebug\n*F\n+ 1 CollageMenuFragment.kt\ncom/oplus/gallery/collagepage/ui/CollageMenuFragment\n*L\n66#1:271,5\n*E\n"})
/* loaded from: classes8.dex */
public final class CollageMenuFragment extends BaseUiFragment {
    public static final /* synthetic */ int f = 0;
    public final Lazy e = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(CollageViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.collagepage.ui.CollageMenuFragment$special$$inlined$activityViewModels$default$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new Function0<ViewModelProvider.Factory>(this) { // from class: com.oplus.gallery.collagepage.ui.CollageMenuFragment$special$$inlined$activityViewModels$default$2
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return t58.b(this.$this_activityViewModels, "requireActivity()");
        }
    });

    /* compiled from: CollageMenuFragment.kt */
    @SourceDebugExtension({"SMAP\nCollageMenuFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageMenuFragment.kt\ncom/oplus/gallery/collagepage/ui/CollageMenuFragment$getSystemBarStyle$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,270:1\n1#2:271\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends n58 {
        public final /* synthetic */ CollageMenuFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CollageMenuFragment collageMenuFragment) {
            super(collageMenuFragment);
            this.b = collageMenuFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            WindowInsetsControllerCompat insetsController;
            CollageMenuFragment collageMenuFragment = this.b;
            collageMenuFragment.N0();
            collageMenuFragment.t();
            collageMenuFragment.P1(2);
            collageMenuFragment.q(false);
            SystemBarController.Impl impl = collageMenuFragment.d.f14017a.b;
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(impl, systemBarController.f14020a, "setNaviBarAppearance");
            Window window = systemBarController.f14020a;
            if (!(window == null || (insetsController = WindowCompat.getInsetsController(window, window.getDecorView())) == null || !insetsController.isAppearanceLightNavigationBars())) {
                UILog.b(systemBarController.c, "setNaviBarAppearance: isLight=false");
                insetsController.setAppearanceLightNavigationBars(false);
            }
            Context context = collageMenuFragment.getContext();
            if (context != null) {
                collageMenuFragment.N1(context.getColor(R$color.collage_bottom_menu_bg_color));
            }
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
            CollageMenuFragment collageMenuFragment = this.b;
            collageMenuFragment.I0(i, 0, i2, i3);
            if (d.left <= 0 && d.right <= 0 && d.bottom <= 0) {
                z2 = false;
            }
            collageMenuFragment.O1(z2);
            Context context = collageMenuFragment.getContext();
            if (context == null) {
                return;
            }
            if (context.getResources().getBoolean(R$bool.collagepage_use_split_layout)) {
                collageMenuFragment.N1(0);
            } else {
                collageMenuFragment.N1(context.getColor(R$color.collage_bottom_menu_bg_color));
            }
        }
    }

    public final CollageViewModel S1() {
        return (CollageViewModel) this.e.getValue();
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new a(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R$layout.fragment_collage_menu, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return inflate;
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [int, boolean] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onViewCreated(android.view.View r33, android.os.Bundle r34) {
        /*
        // Method dump skipped, instructions count: 1170
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.collagepage.ui.CollageMenuFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }
}
