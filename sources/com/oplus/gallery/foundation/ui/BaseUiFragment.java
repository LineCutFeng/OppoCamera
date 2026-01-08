package com.oplus.gallery.foundation.ui;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.ColorInt;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.m58;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.obe;
import com.oplus.aiunit.vision.qol;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController;
import com.oplus.gallery.foundation.ui.systembar.MockNavigationBar;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import com.oplus.gallery.foundation.ui.systembar.b;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseUiFragment.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/foundation/ui/BaseUiFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/oplus/gallery/foundation/ui/systembar/b;", "Lcom/oplus/gallery/foundation/ui/systembar/FragmentSystemBarController$a;", "Lcom/oplus/aiunit/vision/obe;", "<init>", "()V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class BaseUiFragment extends Fragment implements b, FragmentSystemBarController.a, obe {
    public final /* synthetic */ FragmentSystemBarController d = new FragmentSystemBarController();

    @Override // com.oplus.aiunit.vision.bna
    public final int B(boolean z) {
        return this.d.B(z);
    }

    @Override // com.oplus.gallery.foundation.ui.systembar.b
    public final void I0(int i, int i2, int i3, int i4) {
        this.d.I0(i, i2, i3, i4);
    }

    public final int M1(boolean z) {
        return this.d.d(z);
    }

    @Override // com.oplus.aiunit.vision.una
    public final void N0() {
        this.d.N0();
    }

    public final void N1(@ColorInt int i) {
        FragmentSystemBarController fragmentSystemBarController = this.d;
        MockNavigationBar mockNavigationBar = fragmentSystemBarController.f;
        if (mockNavigationBar != null) {
            fragmentSystemBarController.y(0);
            mockNavigationBar.setBackgroundColor(i);
        }
    }

    @Override // com.oplus.aiunit.vision.zda
    public final int O0(boolean z) {
        return this.d.O0(z);
    }

    public final void O1(boolean z) {
        Context context;
        View view;
        ViewGroup viewGroup;
        FragmentSystemBarController fragmentSystemBarController = this.d;
        Fragment fragment = fragmentSystemBarController.b;
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        if (context == null) {
            UILog.f13995a.e("FragmentSystemBarController", "setMockNavigationBarEnable. fragment:<" + fragmentSystemBarController.c() + "> not attached to a context.", null);
            return;
        }
        Fragment fragment2 = fragmentSystemBarController.b;
        if (fragment2 != null) {
            view = fragment2.getView();
        } else {
            view = null;
        }
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            UILog.f13995a.e("FragmentSystemBarController", "setMockNavigationBarEnable. fragment:<" + fragmentSystemBarController.c() + ">, contentView not created.", null);
            return;
        }
        if (!z) {
            viewGroup.removeView(fragmentSystemBarController.f);
            fragmentSystemBarController.f = null;
        } else if (fragmentSystemBarController.f == null) {
            Fragment fragment3 = fragmentSystemBarController.b;
            Intrinsics.checkNotNull(fragment3);
            Context requireContext = fragment3.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            MockNavigationBar mockNavigationBar = new MockNavigationBar(requireContext, null, 6, 0);
            fragmentSystemBarController.f = mockNavigationBar;
            viewGroup.addView(mockNavigationBar);
        }
        UILog.b("FragmentSystemBarController", "setMockNavigationBarEnable. fragment:<" + fragmentSystemBarController.c() + ">, enable=" + z + ", mockNaviBar=" + fragmentSystemBarController.f);
    }

    public final void P1(int i) {
        this.d.f14017a.b.d(2);
    }

    public final void Q1() {
        SystemBarController.Impl impl = this.d.f14017a.b;
        SystemBarController systemBarController = SystemBarController.this;
        qol.a(impl, systemBarController.f14020a, "showNaviBar");
        Window window = systemBarController.f14020a;
        if (window != null) {
            UILog.b(systemBarController.c, "showNaviBar. ");
            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
            if (insetsController != null) {
                insetsController.show(WindowInsetsCompat.Type.navigationBars());
            }
        }
    }

    public final void R1() {
        SystemBarController.Impl impl = this.d.f14017a.b;
        SystemBarController systemBarController = SystemBarController.this;
        qol.a(impl, systemBarController.f14020a, "showStatusBar");
        Window window = systemBarController.f14020a;
        if (window != null) {
            UILog.b(systemBarController.c, "showStatusBar. ");
            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
            if (insetsController != null) {
                insetsController.show(WindowInsetsCompat.Type.statusBars());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.una
    public final boolean W() {
        return this.d.W();
    }

    @Override // com.oplus.aiunit.vision.obe
    public void Y0(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
    }

    @Override // com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public n58 i() {
        return new n58(this);
    }

    @Override // com.oplus.aiunit.vision.zda
    public final int i1(boolean z) {
        return this.d.i1(z);
    }

    @Override // com.oplus.aiunit.vision.zda
    public final int k1(boolean z) {
        return this.d.k1(z);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        Context context;
        View view;
        WindowInsetsCompat rootWindowInsets;
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        Intrinsics.checkNotNullParameter(configuration, "config");
        FragmentSystemBarController fragmentSystemBarController = this.d;
        fragmentSystemBarController.getClass();
        Intrinsics.checkNotNullParameter(configuration, "config");
        Fragment fragment = fragmentSystemBarController.b;
        if (!(fragment == null || fragment.getContext() == null)) {
            Fragment fragment2 = fragmentSystemBarController.b;
            if (fragment2 != null) {
                context = fragment2.getContext();
            } else {
                context = null;
            }
            boolean isNightMode = COUIDarkModeUtil.isNightMode(context);
            if (fragmentSystemBarController.g != isNightMode) {
                fragmentSystemBarController.g = isNightMode;
                UILog.b("FragmentSystemBarController", "onConfigChangedForSystemBar. <" + fragmentSystemBarController.c() + "> dark mode changed, isDarkMode=" + fragmentSystemBarController.g);
                Fragment fragment3 = fragmentSystemBarController.b;
                if (!(fragment3 == null || (view = fragment3.getView()) == null || (rootWindowInsets = ViewCompat.getRootWindowInsets(view.getRootView())) == null)) {
                    Intrinsics.checkNotNull(rootWindowInsets);
                    fragmentSystemBarController.b(rootWindowInsets);
                }
            }
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Intrinsics.checkNotNullParameter(this, "listener");
        FragmentSystemBarController fragmentSystemBarController = this.d;
        fragmentSystemBarController.getClass();
        Intrinsics.checkNotNullParameter(this, "listener");
        fragmentSystemBarController.e.remove(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        FragmentActivity activity;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Intrinsics.checkNotNullParameter(this, "fragment");
        Intrinsics.checkNotNullParameter(this, "styleGetter");
        FragmentSystemBarController fragmentSystemBarController = this.d;
        fragmentSystemBarController.getClass();
        Intrinsics.checkNotNullParameter(this, "fragment");
        Intrinsics.checkNotNullParameter(this, "styleGetter");
        View view2 = getView();
        if (view2 != null) {
            fragmentSystemBarController.b = this;
            fragmentSystemBarController.g = COUIDarkModeUtil.isNightMode(getContext());
            Fragment fragment = fragmentSystemBarController.b;
            if (!(fragment == null || (lifecycle = fragment.getLifecycle()) == null)) {
                lifecycle.addObserver(fragmentSystemBarController);
            }
            Fragment fragment2 = fragmentSystemBarController.b;
            if (fragment2 == null || (activity = fragment2.getActivity()) == null) {
                window = null;
            } else {
                window = activity.getWindow();
            }
            SystemBarController systemBarController = fragmentSystemBarController.f14017a;
            systemBarController.f14020a = window;
            String c = fragmentSystemBarController.c();
            Intrinsics.checkNotNullParameter(c, TriggerEvent.NOTIFICATION_TAG);
            Intrinsics.checkNotNullParameter(c, TriggerEvent.NOTIFICATION_TAG);
            systemBarController.c = lda.b("SystemBarController.", c);
            i().a();
            ViewCompat.setOnApplyWindowInsetsListener(view2, new m58(fragmentSystemBarController));
            fragmentSystemBarController.c = this;
        }
        Intrinsics.checkNotNullParameter(this, "listener");
        Intrinsics.checkNotNullParameter(this, "listener");
        ArrayList<obe> arrayList = fragmentSystemBarController.e;
        if (arrayList.contains(this)) {
            UILog.b("FragmentSystemBarController", "registerSystemBarChangeListener. <" + fragmentSystemBarController.c() + "> already added.");
            return;
        }
        arrayList.add(this);
    }

    @Override // com.oplus.aiunit.vision.bna
    public final void q(boolean z) {
        this.d.q(z);
    }

    @Override // com.oplus.aiunit.vision.bna
    public final void t() {
        this.d.t();
    }

    @Override // com.oplus.aiunit.vision.zda
    public final void y(@ColorInt int i) {
        this.d.y(i);
    }
}
