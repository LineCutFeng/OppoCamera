package com.oplus.aiunit.vision;

import android.util.Log;
import com.heytap.cloudkit.libcommon.provider.CloudAcrossProcDataProvider;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;

/* compiled from: LogUtil.java */
/* loaded from: classes.dex */
public final class a0c {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f1740a;

    static {
        boolean z;
        boolean c = c("persist.sys.assert.panic");
        boolean c2 = c("persist.sys.assert.enable");
        if (c || c2) {
            z = true;
        } else {
            z = false;
        }
        f1740a = z;
    }

    public static void a(String str, String str2) {
        if (f1740a) {
            Log.d("crypto-android-sdk", str + EventType.EventAssociationExtra.JOINT + str2);
        }
    }

    public static void b(String str, String str2) {
        if (f1740a) {
            Log.e("crypto-android-sdk", str + EventType.EventAssociationExtra.JOINT + str2);
        }
    }

    public static boolean c(String str) {
        try {
            Class<?> cls = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES);
            Object invoke = cls.getMethod(CloudAcrossProcDataProvider.METHOD_GET_BOOLEAN, String.class, Boolean.TYPE).invoke(cls, str, Boolean.FALSE);
            if (invoke != null) {
                return ((Boolean) invoke).booleanValue();
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void d(String str, String str2) {
        if (f1740a) {
            Log.w("crypto-android-sdk", str + EventType.EventAssociationExtra.JOINT + str2);
        }
    }
}
