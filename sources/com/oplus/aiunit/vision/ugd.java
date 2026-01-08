package com.oplus.aiunit.vision;

import android.content.Context;
import android.provider.Settings;
import android.view.Display;
import android.view.WindowManager;
import com.oplus.gallery.foundation.uikit.systembar.NavigationMode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NavigationBarBehaviorS.kt */
/* loaded from: classes9.dex */
public final class ugd extends es1 {
    @Override // com.oplus.aiunit.vision.aea
    public final Integer a(Context context) {
        WindowManager windowManager;
        Display defaultDisplay;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("window");
        if (systemService instanceof WindowManager) {
            windowManager = (WindowManager) systemService;
        } else {
            windowManager = null;
        }
        if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return null;
        }
        return Integer.valueOf(defaultDisplay.getDisplayId());
    }

    @Override // com.oplus.aiunit.vision.aea
    public final boolean b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Settings.Secure.getInt(context.getContentResolver(), "manual_hide_navigationbar", 0) == 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.aea
    public final int c(Context context, NavigationMode navigationMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(navigationMode, "navigationMode");
        return vgd.a(context);
    }

    @Override // com.oplus.aiunit.vision.aea
    public final NavigationMode getNavigationMode() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        int i = Settings.Secure.getInt(context.getContentResolver(), "navigation_mode", 0);
        if (i == 0) {
            return NavigationMode.VIRTUAL_KEY;
        }
        if (i == 1) {
            return NavigationMode.VIRTUAL_KEY;
        }
        if (i != 2) {
            return NavigationMode.VIRTUAL_KEY;
        }
        return NavigationMode.GESTURE;
    }
}
