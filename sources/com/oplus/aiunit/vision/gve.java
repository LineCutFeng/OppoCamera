package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;

/* compiled from: PaySdkUtil.java */
/* loaded from: classes11.dex */
public final class gve {
    public static String a(Context context) {
        String str = eve.c;
        if (b(context, str)) {
            return str;
        }
        String str2 = eve.d;
        if (b(context, str2)) {
            return str2;
        }
        String str3 = eve.e;
        if (b(context, str3)) {
            return str3;
        }
        return "";
    }

    public static boolean b(Context context, String str) {
        PackageInfo packageInfo;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            dve.a("Not Installed : " + str);
            packageInfo = null;
        }
        if (packageInfo == null) {
            return false;
        }
        return true;
    }
}
