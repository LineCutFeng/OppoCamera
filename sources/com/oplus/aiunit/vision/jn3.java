package com.oplus.aiunit.vision;

import android.util.Log;
import com.platform.account.net.log.CloudLogLevel;

/* compiled from: CloudNetRequestLog.java */
/* loaded from: classes4.dex */
public final class jn3 {

    /* renamed from: a  reason: collision with root package name */
    public static CloudLogLevel f5961a = CloudLogLevel.LEVEL_NONE;
    public static boolean b = false;

    public static void a(String str, String str2) {
        if (d(CloudLogLevel.LEVEL_ERROR)) {
            Log.e(b(str), str2);
        }
    }

    public static String b(String str) {
        return lda.b("CloudNetRequestLog.", str);
    }

    public static void c(String str, String str2) {
        if (d(CloudLogLevel.LEVEL_INFO)) {
            Log.i(b(str), str2);
        }
    }

    public static boolean d(CloudLogLevel cloudLogLevel) {
        if (!b) {
            CloudLogLevel cloudLogLevel2 = f5961a;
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

    public static void e(String str, String str2) {
        if (d(CloudLogLevel.LEVEL_WARNING)) {
            Log.w(b(str), str2);
        }
    }
}
