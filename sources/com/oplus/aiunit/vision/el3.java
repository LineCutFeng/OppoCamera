package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.cloudkit.libcommon.config.CloudLogLevel;
import com.heytap.cloudkit.libcommon.provider.CloudAcrossProcDataProvider;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.aiunit.vision.gn3;
import java.lang.reflect.Method;

/* compiled from: CloudKitLogUtil.java */
/* loaded from: classes6.dex */
public final class el3 {

    /* renamed from: a  reason: collision with root package name */
    public static CloudLogLevel f3734a = CloudLogLevel.LEVEL_NONE;
    public static boolean b = false;

    public static void a(String str, String str2) {
        if (e(CloudLogLevel.LEVEL_DEBUG)) {
            Log.d(c(str), str2);
        }
    }

    public static void b(String str, String str2) {
        if (e(CloudLogLevel.LEVEL_ERROR)) {
            Log.e(c(str), str2);
        }
        gn3 gn3 = gn3.a.f4663a;
        String c = c(str);
        if (gn3.a()) {
            gn3.b.e(c, str2);
        }
    }

    public static String c(String str) {
        return lda.b("CloudKitLog.", str);
    }

    public static void d(String str, String str2) {
        if (e(CloudLogLevel.LEVEL_INFO)) {
            Log.i(c(str), str2);
        }
        gn3 gn3 = gn3.a.f4663a;
        String c = c(str);
        if (gn3.a()) {
            gn3.b.i(c, str2);
        }
    }

    public static boolean e(CloudLogLevel cloudLogLevel) {
        if (!b) {
            CloudLogLevel cloudLogLevel2 = f3734a;
            if (cloudLogLevel2 != null && cloudLogLevel.logLevel >= cloudLogLevel2.logLevel) {
                return true;
            }
            return false;
        } else if (cloudLogLevel.logLevel >= CloudLogLevel.LEVEL_INFO.logLevel) {
            return true;
        } else {
            return false;
        }
    }

    public static void f(long j) {
        CloudDataType cloudDataType = CloudDataType.PUBLIC;
        ContentResolver a2 = jd3.a();
        if (a2 != null) {
            Bundle a3 = yn.a(CloudAcrossProcDataProvider.BUNDLE_KEY_SP_KEY, CloudAcrossProcDataProvider.CLOUD_SP_KEY_LAST_CHECK_REPORT_TS);
            a3.putString(CloudAcrossProcDataProvider.BUNDLE_KEY_SP_DATA_TYPE, cloudDataType.getType());
            a3.putLong(CloudAcrossProcDataProvider.BUNDLE_KEY_SP_VALUE, j);
            d("CloudAcrossProcSpMgr", "setLong, PId: " + Process.myPid() + ", key: cloudkit_key_last_log_check_report_ts, value: " + j + ", " + cloudDataType);
            jd3.l(a2, CloudAcrossProcDataProvider.METHOD_SET_LONG, a3, CloudAcrossProcDataProvider.METHOD_SET_LONG);
        }
    }

    public static void g(Context context) {
        Boolean bool;
        if (context == null || TextUtils.isEmpty("persist.sys.assert.panic")) {
            Log.e("CloudSysPropertiesUtil", "getBoolean failed. param exception. return default = false");
            bool = Boolean.FALSE;
        } else {
            boolean z = false;
            Class<?>[] clsArr = {String.class, Boolean.TYPE};
            Object[] objArr = {"persist.sys.assert.panic", Boolean.FALSE};
            if (TextUtils.isEmpty(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES) || TextUtils.isEmpty(CloudAcrossProcDataProvider.METHOD_GET_BOOLEAN)) {
                Log.e("CloudSysPropertiesUtil", "getBooleanInvokeMethod failed. param exception. return default = false");
            } else {
                try {
                    Class<?> loadClass = context.getClassLoader().loadClass(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES);
                    Method declaredMethod = loadClass.getDeclaredMethod(CloudAcrossProcDataProvider.METHOD_GET_BOOLEAN, clsArr);
                    declaredMethod.setAccessible(true);
                    z = ((Boolean) declaredMethod.invoke(loadClass, objArr)).booleanValue();
                } catch (Exception e) {
                    e.printStackTrace();
                    Log.e("CloudSysPropertiesUtil", "getBooleanInvokeMethod");
                }
            }
            bool = Boolean.valueOf(z);
        }
        b = bool.booleanValue();
    }

    public static void h(String str, String str2) {
        if (e(CloudLogLevel.LEVEL_WARNING)) {
            Log.w(c(str), str2);
        }
        gn3 gn3 = gn3.a.f4663a;
        String c = c(str);
        if (gn3.a()) {
            gn3.b.w(c, str2);
        }
    }
}
