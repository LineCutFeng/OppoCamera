package com.oplus.aiunit.vision;

import android.util.Log;
import com.heytap.cloudkit.libcommon.provider.CloudAcrossProcDataProvider;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;

/* compiled from: SDKLog.java */
/* loaded from: classes7.dex */
public final class m8j {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f7082a;
    public static Boolean b;
    public static Boolean c;

    static {
        try {
            Class<?> cls = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES);
            f7082a = ((Boolean) cls.getMethod(CloudAcrossProcDataProvider.METHOD_GET_BOOLEAN, String.class, Boolean.TYPE).invoke(cls, "persist.sys.assert.panic", Boolean.FALSE)).booleanValue();
        } catch (Throwable th) {
            c("DeepThinkerSDK", "static init", th);
        }
    }

    public static void a(String str, String str2) {
        if (!f7082a) {
            if (b == null) {
                b = Boolean.valueOf(Log.isLoggable("DeepThinkerSDK", 3));
            }
            if (!b.booleanValue()) {
                return;
            }
        }
        Log.d("DeepThinkerSDK", "[APP] " + str + ": " + str2);
    }

    public static void b(String str, String str2) {
        Log.e("DeepThinkerSDK", "[APP] " + str + ": " + str2);
    }

    public static void c(String str, String str2, Throwable th) {
        StringBuilder a2 = xdo.a("[APP] ", str, EventType.EventAssociationExtra.JOINT, str2, " , ");
        a2.append(th);
        Log.e("DeepThinkerSDK", a2.toString());
    }

    public static void d(String str, String str2) {
        if (!f7082a) {
            if (c == null) {
                c = Boolean.valueOf(Log.isLoggable("DeepThinkerSDK", 4));
            }
            if (!c.booleanValue()) {
                return;
            }
        }
        Log.i("DeepThinkerSDK", "[APP] " + str + ": " + str2);
    }

    public static void e(String str) {
        if (b == null) {
            b = Boolean.valueOf(Log.isLoggable("DeepThinkerSDK", 3));
        }
        if (b.booleanValue()) {
            Log.v("DeepThinkerSDK", "[APP] ResidenceLabel: " + str);
        }
    }

    public static void f(String str) {
        Log.w("DeepThinkerSDK", "[APP] ".concat(str));
    }

    public static void g(String str, String str2) {
        Log.w("DeepThinkerSDK", "[APP] " + str + ": " + str2);
    }
}
