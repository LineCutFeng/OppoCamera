package com.coui.appcompat.baseview.util;

import android.app.Activity;
import android.content.Context;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.core.view.WindowInsetsControllerCompat;
import com.coui.appcompat.baseview.util.SystemBarUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.panel.COUIPanelMultiWindowUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SystemBarUtil.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/coui/appcompat/baseview/util/SystemBarUtil;", "", "()V", "NAVIGATION_BAR_KEY", "", "NAV_STATE_SWIPE_SIDE_GESTURE", "", "NAV_STATE_SWIPE_UP_GESTURE", "fixNavigationBarPadding", "", "activity", "Landroid/app/Activity;", "insets", "Landroid/view/WindowInsets;", "getStatusBarView", "Landroid/view/View;", "context", "Landroid/content/Context;", "isGestureNavigation", "", "setStatusBarTransparentAndBlackFont", "coui-support-component_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SystemBarUtil {
    public static final SystemBarUtil INSTANCE = new SystemBarUtil();
    private static final String NAVIGATION_BAR_KEY = "hide_navigationbar_enable";
    private static final int NAV_STATE_SWIPE_SIDE_GESTURE = 3;
    private static final int NAV_STATE_SWIPE_UP_GESTURE = 2;

    private SystemBarUtil() {
    }

    @JvmStatic
    private static final void fixNavigationBarPadding(Activity activity, WindowInsets windowInsets) {
        int i = windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom;
        if (isGestureNavigation(activity)) {
            i = 0;
        }
        activity.findViewById(16908290).setPadding(0, 0, 0, i);
    }

    @JvmStatic
    public static final View getStatusBarView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int statusBarHeight = COUIPanelMultiWindowUtils.getStatusBarHeight(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, statusBarHeight));
        return imageView;
    }

    @JvmStatic
    public static final boolean isGestureNavigation(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = Settings.Secure.getInt(context.getContentResolver(), NAVIGATION_BAR_KEY, 0);
        if (i == 2 || i == 3) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void setStatusBarTransparentAndBlackFont(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        window.setDecorFitsSystemWindows(false);
        window.setNavigationBarContrastEnforced(false);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.layoutInDisplayCutoutMode = 3;
        window.setAttributes(attributes);
        window.getDecorView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener(activity) { // from class: com.oplus.aiunit.vision.rol

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Activity f9562a;

            {
                this.f9562a = r1;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return SystemBarUtil.setStatusBarTransparentAndBlackFont$lambda$2$lambda$1(this.f9562a, view, windowInsets);
            }
        });
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        new WindowInsetsControllerCompat(activity.getWindow(), window.getDecorView()).setAppearanceLightStatusBars(!COUIDarkModeUtil.isNightMode(activity));
    }

    /* access modifiers changed from: private */
    public static final WindowInsets setStatusBarTransparentAndBlackFont$lambda$2$lambda$1(Activity activity, View view, WindowInsets windowInsets) {
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(windowInsets, "insets");
        fixNavigationBarPadding(activity, windowInsets);
        return windowInsets;
    }
}
