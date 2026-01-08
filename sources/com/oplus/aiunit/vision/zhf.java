package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.oplus.gallery.foundation.ui.UILog;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSectionMode;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class zhf extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoContainerSection this$0;

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setupSystemBar] canPerformSystemStatusOperation false, PhotoPagerSectionMode is Multiple";
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ e $decorationState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(e eVar) {
            super(0);
            this.$decorationState = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setupSystemBar] no need to hideNaviBar, cause decoration=" + this.$decorationState + FilenameUtils.EXTENSION_SEPARATOR;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zhf(PhotoContainerSection photoContainerSection) {
        super(0);
        this.this$0 = photoContainerSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoPagerSectionMode photoPagerSectionMode;
        boolean z;
        View decorView;
        View decorView2;
        WindowInsetsControllerCompat insetsController;
        PhotoContainerSection photoContainerSection = this.this$0;
        PhotoPagerSection t0 = photoContainerSection.t0();
        if (t0 == null || (photoPagerSectionMode = lpg.a(t0)) == null) {
            photoPagerSectionMode = PhotoPagerSectionMode.SINGLE;
        }
        int i = PhotoContainerSection.a.f14417a[photoPagerSectionMode.ordinal()];
        boolean z2 = true;
        if (i == 1) {
            z = true;
        } else if (i == 2) {
            z = photoContainerSection.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        if (!z) {
            kg8.c("PhotoContainerSection", 3, a.INSTANCE);
            return;
        }
        FragmentActivity activity = ((PhotoFragment) this.this$0.f13946a.w1()).getActivity();
        if (activity != null) {
            PhotoContainerSection photoContainerSection2 = this.this$0;
            activity.getWindow().getDecorView().setSystemUiVisibility(1536);
            activity.getWindow().setUiOptions(1);
            boolean z3 = PhotoContainerSection.c0(photoContainerSection2).S().z.getValue() instanceof e.c;
            PhotoMenuSection s0 = photoContainerSection2.s0();
            Pair<Boolean, Boolean> o0 = s0 != null ? s0.o0() : null;
            boolean z4 = photoContainerSection2.D().S().f.b.getValue().f.f9685a;
            boolean booleanValue = o0 != null ? o0.getFirst().booleanValue() : false;
            boolean j = brf.j(photoContainerSection2.D().I());
            boolean z5 = j ? z4 : z4 && z3 && !booleanValue;
            SystemBarController.Impl impl = photoContainerSection2.Y().d.f14017a.b;
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(impl, systemBarController.f14020a, "setStatusBarColor");
            Window window = systemBarController.f14020a;
            if (window != null) {
                window.setStatusBarColor(0);
                window.setStatusBarContrastEnforced(false);
            }
            photoContainerSection2.Y().q(z5);
            boolean z6 = z4 && z3 && !(o0 != null ? o0.getSecond().booleanValue() : false);
            photoContainerSection2.Y().y(0);
            SystemBarController.Impl impl2 = photoContainerSection2.Y().d.f14017a.b;
            SystemBarController systemBarController2 = SystemBarController.this;
            qol.a(impl2, systemBarController2.f14020a, "setNaviBarAppearance");
            Window window2 = systemBarController2.f14020a;
            if (!(window2 == null || (insetsController = WindowCompat.getInsetsController(window2, window2.getDecorView())) == null || insetsController.isAppearanceLightNavigationBars() == z6)) {
                UILog.b(systemBarController2.c, "setNaviBarAppearance: isLight=" + z6);
                insetsController.setAppearanceLightNavigationBars(z6);
            }
            e value = photoContainerSection2.D().S().z.getValue();
            if (j) {
                if (photoContainerSection2.x0()) {
                    PhotoContainerSection.e0(photoContainerSection2);
                } else {
                    photoContainerSection2.v0();
                }
                PhotoFragment Y = photoContainerSection2.Y();
                y3o y3o = (y3o) photoContainerSection2.B.getValue();
                SystemBarController.Impl impl3 = Y.d.f14017a.b;
                SystemBarController systemBarController3 = SystemBarController.this;
                qol.a(impl3, systemBarController3.f14020a, "animateNaviBar");
                Window window3 = systemBarController3.f14020a;
                if (window3 != null) {
                    Context context = window3.getContext();
                    Activity activity2 = context instanceof Activity ? (Activity) context : null;
                    if (activity2 == null || !activity2.isInMultiWindowMode()) {
                        z2 = false;
                    }
                    if (z2) {
                        UILog.b(systemBarController3.c, "animateNaviBar. isInMultiWindowMode, skip");
                        return;
                    }
                    WindowInsetsControllerCompat insetsController2 = WindowCompat.getInsetsController(window3, window3.getDecorView());
                    Intrinsics.checkNotNullExpressionValue(insetsController2, "getInsetsController(...)");
                    if (y3o != null) {
                        kg8.e("SystemBarController", "[animateNaviBar] showNaviBar == " + y3o.f11959a, null);
                        kg8.e("SystemBarController", "[showOrHideNaviBar] visible=" + impl3.b(), null);
                        SystemBarController.Impl.WindowInsetsAnimationRunnable windowInsetsAnimationRunnable = new SystemBarController.Impl.WindowInsetsAnimationRunnable(impl3, insetsController2, y3o);
                        Window window4 = systemBarController3.f14020a;
                        if (!(window4 == null || (decorView2 = window4.getDecorView()) == null)) {
                            decorView2.removeCallbacks(impl3.f14021a);
                        }
                        impl3.f14021a = windowInsetsAnimationRunnable;
                        Window window5 = systemBarController3.f14020a;
                        if (window5 != null && (decorView = window5.getDecorView()) != null) {
                            decorView.postDelayed(impl3.f14021a, 200);
                        }
                    }
                }
            } else if (value instanceof e.c) {
                PhotoContainerSection.e0(photoContainerSection2);
            } else if (!(value instanceof e.b)) {
            } else {
                if (((e.b) value).c) {
                    photoContainerSection2.v0();
                } else {
                    kg8.c("PhotoContainerSection", 3, new b(value));
                }
            }
        }
    }
}
