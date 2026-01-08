package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;

/* compiled from: SyncSdkDeviceUtil.java */
/* loaded from: classes6.dex */
public final class mnl {
    public static boolean a(int i, Context context) {
        try {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(i);
            if (packagesForUid != null) {
                for (String str : packagesForUid) {
                    if (CloudDeviceInfoUtil.CLOUD_PACKAGE_NAME.equals(str)) {
                        return true;
                    }
                }
            }
        } catch (Exception e) {
            bw4.f(5, "DeviceUtil", "e:" + e);
        }
        return false;
    }

    public static boolean b(Context context) {
        boolean z;
        boolean z2 = false;
        try {
            try {
                context.getPackageManager().getPackageInfo(CloudDeviceInfoUtil.CLOUD_PACKAGE_NAME, 1);
                z = true;
            } catch (Exception unused) {
                z = false;
            }
            if (z && c(context)) {
                z2 = true;
            }
            bw4.f(3, "DeviceUtil", "cloudServiceLegal:" + z2);
        } catch (Exception e) {
            bw4.f(5, "DeviceUtil", "e:" + e);
        }
        return z2;
    }

    public static boolean c(Context context) {
        if (context != null && !TextUtils.isEmpty(CloudDeviceInfoUtil.CLOUD_PACKAGE_NAME)) {
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getPackageInfo(CloudDeviceInfoUtil.CLOUD_PACKAGE_NAME, 0).applicationInfo;
                if (!(applicationInfo == null || (applicationInfo.flags & 1) == 0)) {
                    Log.d("DeviceUtil", " com.heytap.cloud is system app");
                    return true;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("DeviceUtil", "isSystemApp NameNotFoundException, packageName is com.heytap.cloud return false");
                return false;
            }
        }
        Log.d("DeviceUtil", " com.heytap.cloud is not system app");
        return false;
    }
}
