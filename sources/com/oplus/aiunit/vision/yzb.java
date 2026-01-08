package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.andes.photos.kit.utils.LogLevel;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: LogUtil.java */
/* loaded from: classes7.dex */
public final class yzb {

    /* renamed from: a  reason: collision with root package name */
    public static b f12778a = new a();
    public static LogLevel b = LogLevel.LOG_LEVEL_INFO;
    public static final AtomicBoolean c = new AtomicBoolean(false);

    /* compiled from: LogUtil.java */
    /* loaded from: classes7.dex */
    public static class a implements b {
        @Override // com.oplus.aiunit.vision.yzb.b
        public final void d(String str, String str2) {
            Log.d(str, str2);
        }

        @Override // com.oplus.aiunit.vision.yzb.b
        public final void e(String str, String str2) {
            Log.e(str, str2);
        }

        @Override // com.oplus.aiunit.vision.yzb.b
        public final void i(String str, String str2) {
            Log.i(str, str2);
        }

        @Override // com.oplus.aiunit.vision.yzb.b
        public final void w(String str, String str2) {
            Log.w(str, str2);
        }

        @Override // com.oplus.aiunit.vision.yzb.b
        public final void e(String str, String str2, Throwable th) {
            Log.e(str, str2, th);
        }

        @Override // com.oplus.aiunit.vision.yzb.b
        public final void w(String str, String str2, Throwable th) {
            Log.w(str, str2, th);
        }
    }

    /* compiled from: LogUtil.java */
    /* loaded from: classes7.dex */
    public interface b {
        void d(String str, String str2);

        void e(String str, String str2);

        void e(String str, String str2, Throwable th);

        void i(String str, String str2);

        void w(String str, String str2);

        void w(String str, String str2, Throwable th);
    }

    public static void a(String str, String str2) {
        if (b.getLogLevel() <= LogLevel.LOG_LEVEL_DEBUG.getLogLevel()) {
            f12778a.d(e(str), str2);
        }
    }

    public static void b(String str, String str2) {
        if (b.getLogLevel() <= LogLevel.LOG_LEVEL_ERROR.getLogLevel()) {
            f12778a.e(e(str), str2);
        }
    }

    public static void c(String str, String str2, Throwable th) {
        if (b.getLogLevel() <= LogLevel.LOG_LEVEL_ERROR.getLogLevel()) {
            f12778a.e(e(str), str2, th);
        }
    }

    public static String d(long j) {
        return String.format(Locale.getDefault(), "%s: %d", "costTime", Long.valueOf(j));
    }

    public static String e(String str) {
        return "SearchKit.".concat(str);
    }

    public static String f(long j) {
        return d(System.currentTimeMillis() - j);
    }

    public static void g(String str, String str2) {
        if (b.getLogLevel() <= LogLevel.LOG_LEVEL_INFO.getLogLevel()) {
            f12778a.i(e(str), str2);
        }
    }

    public static void h(String str, String str2) {
        if (b.getLogLevel() <= LogLevel.LOG_LEVEL_WARN.getLogLevel()) {
            f12778a.w(e(str), str2);
        }
    }

    public static void i(String str, String str2, Throwable th) {
        if (b.getLogLevel() <= LogLevel.LOG_LEVEL_WARN.getLogLevel()) {
            f12778a.w(e(str), str2, th);
        }
    }
}
