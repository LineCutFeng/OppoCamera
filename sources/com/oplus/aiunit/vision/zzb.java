package com.oplus.aiunit.vision;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LogUtil.java */
/* loaded from: classes11.dex */
public final class zzb {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f13200a = false;

    public static float a(float f) {
        if (f <= 0.04045f) {
            return f / 12.92f;
        }
        return (float) Math.pow((double) ((f + 0.055f) / 1.055f), 2.4000000953674316d);
    }

    public static float b(float f) {
        if (f <= 0.0031308f) {
            return f * 12.92f;
        }
        return (float) ((Math.pow((double) f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static final void c(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setRotation(0.0f);
        view.setRotationX(0.0f);
        view.setRotationY(0.0f);
        view.setPivotX(((float) view.getMeasuredWidth()) / 2.0f);
        view.setPivotY(((float) view.getMeasuredHeight()) / 2.0f);
        ViewPropertyAnimator animate = view.animate();
        animate.setInterpolator(null);
        animate.setStartDelay(0);
    }

    public static void d(String str, @NonNull bkl bkl) {
        if (f13200a) {
            Log.d("OplusTrack-".concat(str), (String) bkl.get());
        }
    }

    public static void e(String str, @NonNull bkl bkl) {
        Log.e("OplusTrack-".concat(str), (String) bkl.get());
    }

    public static int f(float f, int i, int i2) {
        if (i == i2) {
            return i;
        }
        float f2 = ((float) ((i >> 24) & 255)) / 255.0f;
        float a2 = a(((float) ((i >> 16) & 255)) / 255.0f);
        float a3 = a(((float) ((i >> 8) & 255)) / 255.0f);
        float a4 = a(((float) (i & 255)) / 255.0f);
        float a5 = a(((float) ((i2 >> 16) & 255)) / 255.0f);
        float a6 = a(((float) ((i2 >> 8) & 255)) / 255.0f);
        float a7 = a(((float) (i2 & 255)) / 255.0f);
        float a8 = kw5.a(((float) ((i2 >> 24) & 255)) / 255.0f, f2, f, f2);
        float a9 = kw5.a(a5, a2, f, a2);
        float a10 = kw5.a(a6, a3, f, a3);
        float a11 = kw5.a(a7, a4, f, a4);
        int round = Math.round(b(a9) * 255.0f) << 16;
        return Math.round(b(a11) * 255.0f) | round | (Math.round(a8 * 255.0f) << 24) | (Math.round(b(a10) * 255.0f) << 8);
    }

    public static String g() {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) m21.f7015a.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return "0";
            }
            String upperCase = activeNetworkInfo.getTypeName().toUpperCase();
            if (!"MOBILE".equalsIgnoreCase(upperCase)) {
                return upperCase;
            }
            String extraInfo = activeNetworkInfo.getExtraInfo();
            if (!TextUtils.isEmpty(extraInfo)) {
                return extraInfo.toUpperCase();
            }
            return upperCase;
        } catch (Exception e) {
            jn3.a("NetInfoHelper", e.toString());
            return "0";
        }
    }

    public static String h(String str) {
        try {
            Object invoke = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES).getDeclaredMethod("get", String.class, String.class).invoke(null, str, "");
            if (invoke != null) {
                return (String) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void i(String str, @NonNull bkl bkl) {
        Log.w("OplusTrack-".concat(str), (String) bkl.get());
    }
}
