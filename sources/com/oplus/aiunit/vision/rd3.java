package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;

/* compiled from: CloudBaseUtils.java */
/* loaded from: classes6.dex */
public final class rd3 {

    /* renamed from: a  reason: collision with root package name */
    public static String f9380a = "";

    public static String a(Context context) {
        String str;
        if (context == null) {
            bw4.c("CloudBaseUtils", "getCloudPackageName. context == null");
            return null;
        } else if (b(context, CloudDeviceInfoUtil.CLOUD_PACKAGE_NAME)) {
            return CloudDeviceInfoUtil.CLOUD_PACKAGE_NAME;
        } else {
            if (!TextUtils.isEmpty(f9380a)) {
                str = f9380a;
            } else {
                StringBuilder a2 = wdo.a("soroloc");
                str = "com." + ((Object) a2.reverse()) + ".cloud";
                f9380a = str;
            }
            if (b(context, str)) {
                return str;
            }
            return "";
        }
    }

    public static boolean b(Context context, String str) {
        try {
            context.getPackageManager().getPackageInfo(str, 1);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            bw4.c("CloudBaseUtils", "isPackageInstalled failed. error = " + e.getMessage());
            return false;
        }
    }
}
