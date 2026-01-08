package com.oplus.gallery.foundation.ui.systembar;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n4o;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.una;
import com.oplus.aiunit.vision.x3o;
import com.oplus.gallery.foundation.ui.UILog;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SystemBarController.kt */
/* loaded from: classes9.dex */
public final class SystemBarController implements una {

    /* renamed from: a  reason: collision with root package name */
    public Window f14020a;
    public String c = "SystemBarController";
    public final Impl b = new Impl();

    /* compiled from: SystemBarController.kt */
    /* loaded from: classes9.dex */
    public class Impl implements una {

        /* renamed from: a  reason: collision with root package name */
        public WindowInsetsAnimationRunnable f14021a;

        /* compiled from: SystemBarController.kt */
        /* loaded from: classes9.dex */
        public final class WindowInsetsAnimationRunnable implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            public final WindowInsetsControllerCompat f14022a;
            public final x3o b;
            public final /* synthetic */ Impl c;

            /* compiled from: SystemBarController.kt */
            /* loaded from: classes9.dex */
            public static final class a extends Lambda implements Function0<String> {
                final /* synthetic */ WindowInsetsAnimationRunnable this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(WindowInsetsAnimationRunnable windowInsetsAnimationRunnable) {
                    super(0);
                    this.this$0 = windowInsetsAnimationRunnable;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[run] visibility of navigation bar not change , skip anim , is visible " + this.this$0.b.f11959a;
                }
            }

            public WindowInsetsAnimationRunnable(Impl impl, WindowInsetsControllerCompat windowInsetsControllerCompat, x3o x3o) {
                Intrinsics.checkNotNullParameter(windowInsetsControllerCompat, "windowInsetsControllerCompat");
                Intrinsics.checkNotNullParameter(x3o, "windowInsetsAnimator");
                this.c = impl;
                this.f14022a = windowInsetsControllerCompat;
                this.b = x3o;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Impl impl = this.c;
                if (impl.b() == this.b.f11959a) {
                    kg8.P("SystemBarController", null, new a(this), 2);
                    return;
                }
                Impl.a(impl, true);
                this.f14022a.controlWindowInsetsAnimation(WindowInsetsCompat.Type.navigationBars(), 0, null, null, new SystemBarController$Impl$WindowInsetsAnimationRunnable$run$2(this, impl));
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public Impl() {
        }

        public static final void a(Impl impl, boolean z) {
            Window window = SystemBarController.this.f14020a;
            if (window != null) {
                Context context = window.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                n4o.e(context, window.getInsetsController(), z);
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:16:0x0042, code lost:
            if (r4.isInMultiWindowMode() == true) goto L_0x0046;
         */
        @Override // com.oplus.aiunit.vision.bna
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final int B(boolean r5) {
            /*
                r4 = this;
                com.oplus.gallery.foundation.ui.systembar.SystemBarController r0 = com.oplus.gallery.foundation.ui.systembar.SystemBarController.this
                android.view.Window r1 = r0.f14020a
                java.lang.String r2 = "statusBarHeight"
                com.oplus.aiunit.vision.qol.a(r4, r1, r2)
                android.view.Window r4 = r0.f14020a
                r0 = 0
                if (r4 != 0) goto L_0x0010
                return r0
            L_0x0010:
                android.view.View r1 = r4.getDecorView()
                java.lang.String r3 = "getDecorView(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
                com.oplus.aiunit.vision.qol.f(r1, r2)
                android.view.View r1 = r1.getRootView()
                androidx.core.view.WindowInsetsCompat r1 = androidx.core.view.ViewCompat.getRootWindowInsets(r1)
                if (r1 == 0) goto L_0x002b
                int r5 = com.oplus.aiunit.vision.qol.e(r1, r5)
                goto L_0x002c
            L_0x002b:
                r5 = r0
            L_0x002c:
                if (r5 > 0) goto L_0x0077
                android.content.Context r4 = r4.getContext()
                boolean r1 = r4 instanceof android.app.Activity
                r2 = 0
                if (r1 == 0) goto L_0x003a
                android.app.Activity r4 = (android.app.Activity) r4
                goto L_0x003b
            L_0x003a:
                r4 = r2
            L_0x003b:
                if (r4 == 0) goto L_0x0045
                boolean r4 = r4.isInMultiWindowMode()
                r1 = 1
                if (r4 != r1) goto L_0x0045
                goto L_0x0046
            L_0x0045:
                r1 = r0
            L_0x0046:
                if (r1 == 0) goto L_0x0077
                android.content.Context r4 = com.oplus.aiunit.vision.zt4.f13129a
                if (r4 == 0) goto L_0x004e
                r2 = r4
                goto L_0x0053
            L_0x004e:
                java.lang.String r4 = "context"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            L_0x0053:
                if (r2 == 0) goto L_0x0076
                android.content.Context r4 = r2.getApplicationContext()
                android.content.res.Resources r4 = r4.getResources()
                java.lang.String r5 = "android"
                java.lang.String r1 = "status_bar_height"
                java.lang.String r3 = "dimen"
                int r4 = r4.getIdentifier(r1, r3, r5)
                if (r4 <= 0) goto L_0x0076
                android.content.Context r5 = r2.getApplicationContext()
                android.content.res.Resources r5 = r5.getResources()
                int r0 = r5.getDimensionPixelSize(r4)
            L_0x0076:
                r5 = r0
            L_0x0077:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.ui.systembar.SystemBarController.Impl.B(boolean):int");
        }

        @Override // com.oplus.aiunit.vision.una
        public final void N0() {
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(this, systemBarController.f14020a, "setImmersiveSystemBar");
            Window window = systemBarController.f14020a;
            if (window != null) {
                WindowCompat.setDecorFitsSystemWindows(window, false);
                qol.a(this, systemBarController.f14020a, "setStatusBarColor");
                Window window2 = systemBarController.f14020a;
                if (window2 != null) {
                    window2.setStatusBarColor(0);
                    window2.setStatusBarContrastEnforced(false);
                }
                d(1);
            }
        }

        @Override // com.oplus.aiunit.vision.zda
        public final int O0(boolean z) {
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(this, systemBarController.f14020a, "leftNaviBarHeight");
            Window window = systemBarController.f14020a;
            if (window == null) {
                return 0;
            }
            View decorView = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
            Intrinsics.checkNotNullParameter(decorView, "<this>");
            qol.f(decorView, "leftNaviBarHeight");
            WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(decorView.getRootView());
            if (rootWindowInsets == null) {
                return 0;
            }
            Intrinsics.checkNotNullParameter(rootWindowInsets, "<this>");
            return qol.d(rootWindowInsets, z).left;
        }

        @Override // com.oplus.aiunit.vision.una
        public final boolean W() {
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(this, systemBarController.f14020a, "hasVirtualKey");
            Window window = systemBarController.f14020a;
            if (window == null) {
                return false;
            }
            View decorView = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
            return qol.b(decorView);
        }

        public final boolean b() {
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(this, systemBarController.f14020a, "isNaviBarVisible");
            Window window = systemBarController.f14020a;
            if (window == null) {
                return true;
            }
            View decorView = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
            Intrinsics.checkNotNullParameter(decorView, "<this>");
            qol.f(decorView, "isNaviBarVisible");
            WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(decorView.getRootView());
            if (rootWindowInsets != null) {
                return rootWindowInsets.isVisible(WindowInsetsCompat.Type.navigationBars());
            }
            return true;
        }

        public final int c(boolean z) {
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(this, systemBarController.f14020a, "naviBarHeight");
            Window window = systemBarController.f14020a;
            if (window == null) {
                return 0;
            }
            View decorView = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
            Intrinsics.checkNotNullParameter(decorView, "<this>");
            qol.f(decorView, "naviBarHeight");
            WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(decorView.getRootView());
            if (rootWindowInsets != null) {
                return qol.c(rootWindowInsets, z);
            }
            return 0;
        }

        public final void d(int i) {
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(this, systemBarController.f14020a, "setSystemBarBehavior");
            Window window = systemBarController.f14020a;
            if (window != null) {
                qi8.d("getDecorView");
                View decorView = window.getDecorView();
                Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
                qi8.g();
                WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, decorView);
                if (insetsController != null) {
                    insetsController.setSystemBarsBehavior(i);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.zda
        public final int i1(boolean z) {
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(this, systemBarController.f14020a, "bottomNaviBarHeight");
            Window window = systemBarController.f14020a;
            if (window == null) {
                return 0;
            }
            View decorView = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
            Intrinsics.checkNotNullParameter(decorView, "<this>");
            qol.f(decorView, "bottomNaviBarHeight");
            WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(decorView.getRootView());
            if (rootWindowInsets == null) {
                return 0;
            }
            Intrinsics.checkNotNullParameter(rootWindowInsets, "<this>");
            return qol.d(rootWindowInsets, z).bottom;
        }

        @Override // com.oplus.aiunit.vision.zda
        public final int k1(boolean z) {
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(this, systemBarController.f14020a, "rightNaviBarHeight");
            Window window = systemBarController.f14020a;
            if (window == null) {
                return 0;
            }
            View decorView = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
            Intrinsics.checkNotNullParameter(decorView, "<this>");
            qol.f(decorView, "rightNaviBarHeight");
            WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(decorView.getRootView());
            if (rootWindowInsets == null) {
                return 0;
            }
            Intrinsics.checkNotNullParameter(rootWindowInsets, "<this>");
            return qol.d(rootWindowInsets, z).right;
        }

        @Override // com.oplus.aiunit.vision.bna
        public final void q(boolean z) {
            WindowInsetsControllerCompat insetsController;
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(this, systemBarController.f14020a, "setStatusBarAppearance");
            Window window = systemBarController.f14020a;
            if (window != null && (insetsController = WindowCompat.getInsetsController(window, window.getDecorView())) != null && insetsController.isAppearanceLightStatusBars() != z) {
                String str = systemBarController.c;
                UILog.b(str, "setStatusBarAppearance: isLight=" + z);
                insetsController.setAppearanceLightStatusBars(z);
            }
        }

        @Override // com.oplus.aiunit.vision.bna
        public final void t() {
            Activity activity;
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(this, systemBarController.f14020a, "hideStatusBar");
            Window window = systemBarController.f14020a;
            if (window != null) {
                Context context = window.getContext();
                if (context instanceof Activity) {
                    activity = (Activity) context;
                } else {
                    activity = null;
                }
                boolean z = false;
                if (activity != null && activity.isInMultiWindowMode()) {
                    z = true;
                }
                if (z) {
                    UILog.b(systemBarController.c, "hideStatusBar. isInMultiWindowMode, skip");
                    return;
                }
                UILog.b(systemBarController.c, "hideStatusBar. ");
                WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
                if (insetsController != null) {
                    insetsController.hide(WindowInsetsCompat.Type.statusBars());
                }
            }
        }

        @Override // com.oplus.aiunit.vision.zda
        public final void y(int i) {
            int i2;
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(this, systemBarController.f14020a, "getNaviBarColor");
            Window window = systemBarController.f14020a;
            boolean z = false;
            if (window == null) {
                i2 = 0;
            } else {
                i2 = window.getNavigationBarColor();
            }
            if (i2 != i) {
                qol.a(this, systemBarController.f14020a, "setNaviBarColor");
                Window window2 = systemBarController.f14020a;
                if (window2 != null) {
                    window2.setNavigationBarColor(i);
                    if (Build.VERSION.SDK_INT >= 35) {
                        window2.setNavigationBarContrastEnforced(false);
                        return;
                    }
                    if (i != 0) {
                        z = true;
                    }
                    window2.setNavigationBarContrastEnforced(z);
                }
            }
        }
    }

    public SystemBarController(Window window) {
        this.f14020a = window;
    }

    @Override // com.oplus.aiunit.vision.bna
    public final int B(boolean z) {
        return this.b.B(z);
    }

    @Override // com.oplus.aiunit.vision.una
    public final void N0() {
        this.b.N0();
    }

    @Override // com.oplus.aiunit.vision.zda
    public final int O0(boolean z) {
        return this.b.O0(z);
    }

    @Override // com.oplus.aiunit.vision.una
    public final boolean W() {
        return this.b.W();
    }

    public final void a() {
        Activity activity;
        boolean z;
        Impl impl = this.b;
        SystemBarController systemBarController = SystemBarController.this;
        qol.a(impl, systemBarController.f14020a, "hideNaviBar");
        Window window = systemBarController.f14020a;
        if (window != null) {
            Context context = window.getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            if (activity == null || !activity.isInMultiWindowMode()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                UILog.b(systemBarController.c, "hideNaviBar. isInMultiWindowMode, skip");
                return;
            }
            UILog.b(systemBarController.c, "hideNaviBar. ");
            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
            if (insetsController != null) {
                insetsController.hide(WindowInsetsCompat.Type.navigationBars());
                insetsController.setSystemBarsBehavior(1);
            }
        }
    }

    public final int b(boolean z) {
        return this.b.c(z);
    }

    @Override // com.oplus.aiunit.vision.zda
    public final int i1(boolean z) {
        return this.b.i1(z);
    }

    @Override // com.oplus.aiunit.vision.zda
    public final int k1(boolean z) {
        return this.b.k1(z);
    }

    @Override // com.oplus.aiunit.vision.bna
    public final void q(boolean z) {
        this.b.q(z);
    }

    @Override // com.oplus.aiunit.vision.bna
    public final void t() {
        this.b.t();
    }

    @Override // com.oplus.aiunit.vision.zda
    public final void y(int i) {
        this.b.y(i);
    }
}
