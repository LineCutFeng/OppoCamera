package com.oplus.gallery.foundation.util.systemcore;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import com.oplus.aiunit.vision.xxb;
import com.oplus.aiunit.vision.zt4;

/* loaded from: classes9.dex */
public final class ResourceUtils {

    /* renamed from: a  reason: collision with root package name */
    public static String f14069a = "zh_cn";

    /* loaded from: classes9.dex */
    public enum ResType {
        TYPE_COLOR,
        TYPE_DIMENSION
    }

    public static int a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int[] b(int i, Context context) {
        TypedArray obtainTypedArray = context.getResources().obtainTypedArray(i);
        int length = obtainTypedArray.length();
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = obtainTypedArray.getResourceId(i2, 0);
        }
        obtainTypedArray.recycle();
        return iArr;
    }

    public static boolean c() {
        return TextUtils.equals(f14069a, "zh_cn");
    }

    public static boolean d() {
        return TextUtils.equals(f14069a, "zh_tw");
    }

    public static boolean e(Context context) {
        if (context != null && context.getResources().getConfiguration().getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    public static void f() {
        if (xxb.d(zt4.f13129a)) {
            f14069a = "zh_cn";
        } else if (xxb.k(zt4.f13129a)) {
            f14069a = "zh_tw";
        } else {
            f14069a = "en";
        }
    }
}
