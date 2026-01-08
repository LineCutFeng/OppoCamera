package com.baidu.lbsapi.auth;

import android.util.Log;
import com.oplus.backup.sdk.common.utils.Constants;

/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f547a = false;
    private static String b = "BaiduApiAuth";

    public static String a() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[2];
        return stackTraceElement.getFileName() + "[" + stackTraceElement.getLineNumber() + "]";
    }

    public static void b(String str) {
        if (Thread.currentThread().getStackTrace().length != 0) {
            Log.i(b, str);
        }
    }

    public static void c(String str) {
        if (f547a && Thread.currentThread().getStackTrace().length != 0) {
            String str2 = b;
            Log.e(str2, a() + Constants.DataMigration.SPLIT_TAG + str);
        }
    }

    public static void a(String str) {
        if (f547a && Thread.currentThread().getStackTrace().length != 0) {
            String str2 = b;
            Log.d(str2, a() + Constants.DataMigration.SPLIT_TAG + str);
        }
    }
}
