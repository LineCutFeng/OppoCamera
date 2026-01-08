package com.oplus.aiunit.vision;

import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;

/* compiled from: RefreshRateUtils.java */
/* loaded from: classes9.dex */
public final class zmi {

    /* renamed from: a  reason: collision with root package name */
    public static int f13060a;
    public static int b;
    public static Display.Mode c;
    public static Display.Mode d;
    public static Display.Mode e;

    @Deprecated
    public static void a(FragmentActivity fragmentActivity, float f) {
        Window window;
        if (fragmentActivity != null && (window = fragmentActivity.getWindow()) != null) {
            Display.Mode mode = e;
            if (Float.compare(60.0f, f) == 0) {
                Display.Mode mode2 = c;
                if (mode2 != null) {
                    mode = mode2;
                } else {
                    kg8.e("RefreshRateUtils", " sPlayMode == null ,refreshRate: " + f, null);
                }
            }
            Display.Mode mode3 = d;
            if (mode3 != null && mode == mode3) {
                kg8.e("RefreshRateUtils", "setDeviceRefreshRate, mode == sCurrentMode.getModeId(): " + d.getModeId(), null);
            } else if (mode != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (attributes.preferredDisplayModeId != mode.getModeId()) {
                    int modeId = mode.getModeId();
                    boolean z = false;
                    if (f == 0.0f) {
                        modeId = 0;
                    }
                    attributes.preferredDisplayModeId = modeId;
                    if (!fragmentActivity.isFinishing() && !fragmentActivity.isRestricted() && !fragmentActivity.isDestroyed()) {
                        z = true;
                    }
                    if (z && fragmentActivity.getWindow() != null && fragmentActivity.getWindow().getDecorView() != null) {
                        try {
                            fragmentActivity.getWindowManager().updateViewLayout(fragmentActivity.getWindow().getDecorView(), attributes);
                            d = mode;
                            kg8.e("RefreshRateUtils", "setDeviceRefreshRate : " + f + " mode: " + mode, null);
                        } catch (Exception e2) {
                            mq1.b("setDeviceRefreshRate error: ", e2, "RefreshRateUtils", null);
                        }
                    }
                }
            }
        }
    }

    @Deprecated
    public static void b(BaseActivity baseActivity) {
        boolean z;
        if (baseActivity != null) {
            Display.Mode mode = baseActivity.getWindowManager().getDefaultDisplay().getMode();
            if (!(f13060a == mode.getPhysicalHeight() && b == mode.getPhysicalWidth())) {
                f13060a = mode.getPhysicalHeight();
                b = mode.getPhysicalWidth();
                Display.Mode[] supportedModes = baseActivity.getWindowManager().getDefaultDisplay().getSupportedModes();
                if (supportedModes != null) {
                    for (Display.Mode mode2 : supportedModes) {
                        boolean z2 = true;
                        if (mode2.getPhysicalHeight() == mode.getPhysicalHeight() && mode2.getPhysicalWidth() == mode.getPhysicalWidth()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Display.Mode mode3 = e;
                        if ((mode3 == null || mode3.getRefreshRate() < mode2.getRefreshRate()) && z) {
                            e = mode2;
                        }
                        if (Math.abs(mode2.getRefreshRate() - 60.0f) >= 1.0f) {
                            z2 = false;
                        }
                        if (z2 && z) {
                            c = mode2;
                        }
                    }
                    if (c == null) {
                        kg8.o("RefreshRateUtils", " VideoSupportRefreshMode not found", null);
                    }
                }
            }
        }
    }
}
