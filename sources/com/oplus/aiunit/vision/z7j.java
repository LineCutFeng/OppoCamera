package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: RuntimePermissionUtils.java */
/* loaded from: classes9.dex */
public final class z7j {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f12874a = {"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.ACCESS_MEDIA_LOCATION"};
    public static boolean b = true;
    public static volatile Boolean c = Boolean.FALSE;
    public static boolean d = false;

    public static String[] a(Context context) {
        ArrayList arrayList = new ArrayList();
        String[] strArr = f12874a;
        qi8.d("getNecessaryPermissionNotGranted");
        for (String str : strArr) {
            if (context.checkSelfPermission(str) != 0) {
                arrayList.add(str);
            }
        }
        qi8.g();
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static void b(Activity activity, String... strArr) {
        Intent intent;
        boolean b2 = voe.b("com.oplus.securitypermission", "navigateToAppPermissions");
        kg8.d("RuntimePermissionUtils", "goSystemSettingsPermissionPage, goToAppPermissions = " + b2);
        String packageName = activity.getPackageName();
        if (b2) {
            intent = new Intent("oplus.intent.action.PERMISSION_APP_DETAIL");
            Bundle bundle = new Bundle();
            if (strArr != null) {
                bundle.putStringArrayList("permissionList", new ArrayList<>(Arrays.asList(strArr)));
            }
            bundle.putString("packageName", packageName);
            intent.putExtras(bundle);
        } else {
            intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", packageName, null));
        }
        activity.startActivity(intent);
    }

    public static boolean c() {
        if (c.booleanValue()) {
            return c.booleanValue();
        }
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (ps7.h()) {
                c = Boolean.valueOf(Environment.isExternalStorageManager());
            } else {
                c = Boolean.TRUE;
            }
            StringBuilder sb = new StringBuilder(" hasManageExternalStorage = ");
            sb.append(c);
            sb.append(",cost time = ");
            kg8 kg8 = kg8.f6299a;
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            kg8.d("RuntimePermissionUtils", sb.toString());
        } catch (Throwable th) {
            kg8.o("RuntimePermissionUtils", "initManageExternalStorageStatus", th);
        }
        return c.booleanValue();
    }

    public static boolean d(Context context) {
        String[] strArr = f12874a;
        qi8.d("isRequestPermissionAllGranted");
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= 3) {
                z = true;
                break;
            } else if (context.checkSelfPermission(strArr[i]) != 0) {
                break;
            } else {
                i++;
            }
        }
        qi8.g();
        return z;
    }

    public static boolean e() {
        if (!d) {
            b = r8j.b(zt4.f13129a, null, "pref_runtime_permission_alert_first_show", true);
            d = true;
        }
        return b;
    }
}
