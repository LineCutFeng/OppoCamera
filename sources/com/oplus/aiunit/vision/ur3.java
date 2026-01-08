package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.UserManager;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.platform.usercenter.tools.device.OpenIDHelper;

/* compiled from: CloudStdIdUtil.java */
/* loaded from: classes6.dex */
public final class ur3 {

    /* renamed from: a  reason: collision with root package name */
    public static volatile String f10942a = "";
    public static volatile String b = "";

    @WorkerThread
    public static String a(Context context) {
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        s8l.c(context);
        if (s8l.d()) {
            b = mhc.f(4, OpenIDHelper.DUID);
        }
        if (b != null) {
            return b;
        }
        return "";
    }

    @WorkerThread
    public static String b(Context context) {
        String str;
        SharedPreferences d;
        SharedPreferences d2 = d(context);
        if (d2 != null && d2.contains("EN_GD")) {
            str = w83.e(d2.getString("EN_GD", ""));
        } else {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        s8l.c(context);
        if (s8l.d()) {
            str = mhc.f(16, OpenIDHelper.GUID);
            if (!TextUtils.isEmpty(str) && (d = d(context)) != null) {
                d.edit().putString("EN_GD", w83.e(str)).commit();
            }
        }
        if (str != null) {
            return str;
        }
        return "";
    }

    @WorkerThread
    public static String c(Context context) {
        if (!TextUtils.isEmpty(f10942a)) {
            return f10942a;
        }
        s8l.c(context);
        if (s8l.d()) {
            f10942a = mhc.f(8, OpenIDHelper.OUID);
        }
        if (f10942a != null) {
            return f10942a;
        }
        return "";
    }

    public static SharedPreferences d(Context context) {
        boolean z;
        UserManager userManager = (UserManager) context.getSystemService(UserManager.class);
        if (userManager != null) {
            z = userManager.isUserUnlocked();
        } else {
            z = true;
        }
        if (z) {
            el3.b("CloudStdIdUtil", "isUserUnlocked true");
        }
        if (!z) {
            return null;
        }
        String a2 = zp3.a();
        return context.getSharedPreferences(a2 + "_CloudKit_StdIds", 0);
    }
}
