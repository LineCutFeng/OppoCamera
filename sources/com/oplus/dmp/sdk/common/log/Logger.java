package com.oplus.dmp.sdk.common.log;

import android.util.Log;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.d61;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public class Logger {
    private static final String EXCEPTION_NOT_INIT = "Logger is not initialized";
    private static ILogger sLoggerImpl;

    public static void d(String str, String str2, Object... objArr) {
        ILogger iLogger = sLoggerImpl;
        if (iLogger != null) {
            iLogger.d(str, str2, objArr);
            return;
        }
        throw new IllegalStateException(EXCEPTION_NOT_INIT);
    }

    public static void e(String str, String str2, Throwable th) {
        StringBuilder a2 = d61.a(str2, '\n');
        a2.append(Log.getStackTraceString(th));
        e(str, a2.toString(), new Object[0]);
    }

    public static void i(String str, String str2, Object... objArr) {
        ILogger iLogger = sLoggerImpl;
        if (iLogger != null) {
            iLogger.i(str, str2, objArr);
            return;
        }
        throw new IllegalStateException(EXCEPTION_NOT_INIT);
    }

    public static void init(boolean z) {
        init(new LogImpl(z));
    }

    public static String pii(Object obj) {
        if (obj == null) {
            return "null";
        }
        return "***";
    }

    public static void v(String str, String str2, Object... objArr) {
        ILogger iLogger = sLoggerImpl;
        if (iLogger != null) {
            iLogger.v(str, str2, objArr);
            return;
        }
        throw new IllegalStateException(EXCEPTION_NOT_INIT);
    }

    public static void w(String str, String str2, Throwable th) {
        StringBuilder a2 = d61.a(str2, '\n');
        a2.append(Log.getStackTraceString(th));
        w(str, a2.toString(), new Object[0]);
    }

    public static void init(@NonNull ILogger iLogger) {
        sLoggerImpl = iLogger;
    }

    public static void d(String str, Function0<String> function0, Object... objArr) {
        ILogger iLogger = sLoggerImpl;
        if (iLogger != null) {
            iLogger.d(str, function0.invoke(), objArr);
            return;
        }
        throw new IllegalStateException(EXCEPTION_NOT_INIT);
    }

    public static void e(String str, String str2, Object... objArr) {
        ILogger iLogger = sLoggerImpl;
        if (iLogger != null) {
            iLogger.e(str, str2, objArr);
            return;
        }
        throw new IllegalStateException(EXCEPTION_NOT_INIT);
    }

    public static void w(String str, String str2, Object... objArr) {
        ILogger iLogger = sLoggerImpl;
        if (iLogger != null) {
            iLogger.w(str, str2, objArr);
            return;
        }
        throw new IllegalStateException(EXCEPTION_NOT_INIT);
    }
}
