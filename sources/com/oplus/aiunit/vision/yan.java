package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Size;
import com.oplus.ocs.camera.ipusdk.processunit.BaseProcessUnitSDK;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.regex.Pattern;

/* compiled from: VendorConfigure.java */
/* loaded from: classes11.dex */
public final class yan {

    /* renamed from: a  reason: collision with root package name */
    public static final Pattern f12474a = Pattern.compile("^(?<zoomRatio>\\d+(\\.\\d+)?)(\\((?<focalLength>\\d+)\\))?$");

    /* compiled from: VendorConfigure.java */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes11.dex */
    public @interface a {

        /* renamed from: a  reason: collision with root package name */
        public static final int[] f12475a = {64, 360, 7872, 2912};
    }

    public static int[] a(String str, int[] iArr) {
        int[] iArr2;
        String c = c(str);
        if (!TextUtils.isEmpty(c)) {
            String[] split = c.split(",");
            int length = split.length;
            iArr2 = new int[length];
            for (int i = 0; i < length; i++) {
                iArr2[i] = Integer.parseInt(split[i]);
            }
        } else {
            iArr2 = null;
        }
        if (iArr2 == null || iArr2.length <= 0) {
            return iArr;
        }
        return iArr2;
    }

    public static boolean b(String str) {
        String c = c(str);
        if (c != null && Integer.parseInt(c) > 0) {
            return true;
        }
        return false;
    }

    public static String c(String str) {
        return BaseProcessUnitSDK.getVendorTagConfig(str);
    }

    public static Size d(String str) {
        if (TextUtils.isEmpty(str)) {
            return new Size(0, 0);
        }
        String lowerCase = str.toLowerCase();
        if (!lowerCase.contains("x")) {
            return null;
        }
        String[] split = lowerCase.split("x");
        if (split.length == 2) {
            return new Size(Integer.parseInt(split[0]), Integer.parseInt(split[1]));
        }
        return null;
    }
}
