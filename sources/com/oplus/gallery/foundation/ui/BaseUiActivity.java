package com.oplus.gallery.foundation.ui;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.ColorInt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.obe;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.z3b;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import com.oplus.gallery.foundation.ui.systembar.a;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseUiActivity.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/foundation/ui/BaseUiActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/oplus/gallery/foundation/ui/systembar/a;", "Lcom/oplus/gallery/foundation/ui/systembar/ActivitySystemBarController$a;", "Lcom/oplus/aiunit/vision/obe;", "<init>", "()V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class BaseUiActivity extends AppCompatActivity implements a, ActivitySystemBarController.a, obe {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ActivitySystemBarController f13991a = new ActivitySystemBarController();

    @Override // com.oplus.aiunit.vision.bna
    public final int B(boolean z) {
        return this.f13991a.B(z);
    }

    public final int F(boolean z) {
        SystemBarController.Impl impl = this.f13991a.f14016a.b;
        SystemBarController systemBarController = SystemBarController.this;
        qol.a(impl, systemBarController.f14020a, "rightNaviBarHeight");
        Window window = systemBarController.f14020a;
        if (window == null) {
            return 0;
        }
        window.getDecorView();
        return impl.k1(z) + impl.O0(z);
    }

    public final int G(boolean z) {
        return this.f13991a.e(z);
    }

    public final void H(obe obe) {
        Intrinsics.checkNotNullParameter(obe, "listener");
        ActivitySystemBarController activitySystemBarController = this.f13991a;
        activitySystemBarController.getClass();
        Intrinsics.checkNotNullParameter(obe, "listener");
        ArrayList<obe> arrayList = activitySystemBarController.e;
        if (arrayList.contains(obe)) {
            UILog.b("ActivitySystemBarController", "registerSystemBarChangeListener. <" + activitySystemBarController.c() + "> already added.");
            return;
        }
        arrayList.add(obe);
    }

    public final void I(boolean z) {
        WindowInsetsControllerCompat insetsController;
        SystemBarController.Impl impl = this.f13991a.f14016a.b;
        SystemBarController systemBarController = SystemBarController.this;
        qol.a(impl, systemBarController.f14020a, "setNaviBarAppearance");
        Window window = systemBarController.f14020a;
        if (window != null && (insetsController = WindowCompat.getInsetsController(window, window.getDecorView())) != null && insetsController.isAppearanceLightNavigationBars() != z) {
            String str = systemBarController.c;
            UILog.b(str, "setNaviBarAppearance: isLight=" + z);
            insetsController.setAppearanceLightNavigationBars(z);
        }
    }

    public final void I0(int i, int i2, int i3, int i4) {
        ViewGroup d = this.f13991a.d();
        if (d.getLeft() != i || d.getTop() != i2 || d.getRight() != i3 || d.getBottom() != i4) {
            d.setPadding(i, i2, i3, i4);
        }
    }

    public final void J() {
        SystemBarController.Impl impl = this.f13991a.f14016a.b;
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

    public final void K(obe obe) {
        Intrinsics.checkNotNullParameter(obe, "listener");
        ActivitySystemBarController activitySystemBarController = this.f13991a;
        activitySystemBarController.getClass();
        Intrinsics.checkNotNullParameter(obe, "listener");
        activitySystemBarController.e.remove(obe);
    }

    @Override // com.oplus.aiunit.vision.una
    public final void N0() {
        this.f13991a.N0();
    }

    @Override // com.oplus.aiunit.vision.zda
    public final int O0(boolean z) {
        return this.f13991a.O0(z);
    }

    @Override // com.oplus.aiunit.vision.una
    public final boolean W() {
        return this.f13991a.W();
    }

    @Override // com.oplus.aiunit.vision.obe
    public void Y0(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
    }

    @Override // com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public hma i() {
        return new hma();
    }

    @Override // com.oplus.aiunit.vision.zda
    public final int i1(boolean z) {
        return this.f13991a.i1(z);
    }

    @Override // com.oplus.aiunit.vision.zda
    public final int k1(boolean z) {
        return this.f13991a.k1(z);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        Intrinsics.checkNotNullParameter(configuration, "config");
        ActivitySystemBarController activitySystemBarController = this.f13991a;
        activitySystemBarController.getClass();
        Intrinsics.checkNotNullParameter(configuration, "config");
        AppCompatActivity appCompatActivity = activitySystemBarController.b;
        if (appCompatActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("innerActivity");
            appCompatActivity = null;
        }
        boolean isNightMode = COUIDarkModeUtil.isNightMode(appCompatActivity);
        if (activitySystemBarController.f != isNightMode) {
            activitySystemBarController.f = isNightMode;
            UILog.b("ActivitySystemBarController", "onConfigChangedForSystemBar. <" + activitySystemBarController.c() + "> dark mode changed, isDarkMode=" + activitySystemBarController.f);
            WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(activitySystemBarController.d());
            if (rootWindowInsets != null) {
                activitySystemBarController.b(rootWindowInsets);
            }
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intrinsics.checkNotNullParameter(this, "activity");
        Intrinsics.checkNotNullParameter(this, "styleGetter");
        ActivitySystemBarController activitySystemBarController = this.f13991a;
        activitySystemBarController.getClass();
        Intrinsics.checkNotNullParameter(this, "activity");
        Intrinsics.checkNotNullParameter(this, "styleGetter");
        activitySystemBarController.c = this;
        activitySystemBarController.b = this;
        getLifecycle().addObserver(activitySystemBarController);
        AppCompatActivity appCompatActivity = activitySystemBarController.b;
        ActivitySystemBarController.a aVar = null;
        if (appCompatActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("innerActivity");
            appCompatActivity = null;
        }
        activitySystemBarController.f = COUIDarkModeUtil.isNightMode(appCompatActivity);
        Window window = getWindow();
        SystemBarController systemBarController = activitySystemBarController.f14016a;
        systemBarController.f14020a = window;
        String c = activitySystemBarController.c();
        Intrinsics.checkNotNullParameter(c, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(c, TriggerEvent.NOTIFICATION_TAG);
        systemBarController.c = lda.b("SystemBarController.", c);
        ActivitySystemBarController.a aVar2 = activitySystemBarController.c;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("innerSystemBarStyleGetter");
        } else {
            aVar = aVar2;
        }
        aVar.i().n();
        ViewCompat.setOnApplyWindowInsetsListener(activitySystemBarController.d(), new z3b(activitySystemBarController));
        H(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        K(this);
    }

    @Override // com.oplus.aiunit.vision.bna
    public final void q(boolean z) {
        this.f13991a.q(z);
    }

    @Override // com.oplus.aiunit.vision.bna
    public final void t() {
        this.f13991a.t();
    }

    @Override // com.oplus.aiunit.vision.zda
    public final void y(@ColorInt int i) {
        this.f13991a.y(i);
    }
}
