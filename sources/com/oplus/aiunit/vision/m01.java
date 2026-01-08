package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import java.util.HashMap;

/* compiled from: ApkInfoUtil.java */
/* loaded from: classes11.dex */
public final class m01 {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap f6990a = new HashMap();

    @Nullable
    public static String a(Context context) {
        Application application = (Application) context.getApplicationContext();
        HashMap hashMap = f6990a;
        String str = (String) hashMap.get(application);
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = null;
        try {
            str2 = String.valueOf(context.getPackageManager().getApplicationInfo(c(context), 128).metaData.get("AppCode"));
            if (TextUtils.isEmpty(str2)) {
                Log.e("OplusTrack-".concat("ApkInfoUtil"), "AppCode not set. please read the document of OplusTrack SDK.");
            } else {
                hashMap.put(application, str2);
            }
        } catch (Exception e) {
            Log.e("OplusTrack-ApkInfoUtil", e.toString());
            e.printStackTrace();
        }
        return str2;
    }

    public static String b(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            return packageManager.getPackageInfo(context.getPackageName(), 0).applicationInfo.loadLabel(packageManager).toString();
        } catch (Exception e) {
            zzb.e("ApkInfoUtil", new q2i(e, 5));
            return "0";
        }
    }

    public static String c(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
        } catch (Exception e) {
            zzb.e("ApkInfoUtil", new rg0(e, 4));
            return "0";
        }
    }

    public static String d(Context context) {
        Exception e;
        String str = "0";
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            if (packageInfo == null) {
                return str;
            }
            String str2 = packageInfo.versionName;
            if (str2 == null) {
                return str;
            }
            try {
                fd3 fd3 = new fd3(packageInfo, 4);
                if (zzb.f13200a) {
                    Log.i("OplusTrack-ApkInfoUtil", (String) fd3.get());
                }
                return str2;
            } catch (Exception e2) {
                e = e2;
                str = str2;
                Log.e("OplusTrack-ApkInfoUtil", e.toString());
                return str;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }
}
