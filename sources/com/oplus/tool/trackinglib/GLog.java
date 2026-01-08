package com.oplus.tool.trackinglib;

import android.util.Log;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GLog.kt */
/* loaded from: classes4.dex */
public final class GLog {

    /* renamed from: a  reason: collision with root package name */
    public static final LogEnum f16206a = LogEnum.Release;

    /* compiled from: GLog.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/tool/trackinglib/GLog$LogEnum;", "", "", "<init>", "(Ljava/lang/String;I)V", "Debug", "Release", "LogNone", "trackinglib_release"}, k = 1, mv = {1, 6, 0})
    /* loaded from: classes4.dex */
    public static final class LogEnum extends Enum<LogEnum> {
        public static final LogEnum Debug = new a("Debug", 0);
        public static final LogEnum Release = new b("Release", 1);
        public static final LogEnum LogNone = new LogEnum("LogNone", 2);
        private static final /* synthetic */ LogEnum[] $VALUES = $values();

        /* compiled from: GLog.kt */
        /* loaded from: classes4.dex */
        public static final class a extends LogEnum {
            /* JADX WARN: Incorrect args count in method signature: ()V */
            public a(String str, int i) {
                super(str, i, null);
            }

            @Override // com.oplus.tool.trackinglib.GLog.LogEnum
            public void d(String str, String str2, Throwable th) {
                Log.d(str, Intrinsics.stringPlus(str2, GLog.a(th)));
            }

            @Override // com.oplus.tool.trackinglib.GLog.LogEnum
            public void e(String str, String str2, Throwable th) {
                Log.e(str, Intrinsics.stringPlus(str2, GLog.a(th)));
            }

            @Override // com.oplus.tool.trackinglib.GLog.LogEnum
            public void i(String str, String str2, Throwable th) {
                Log.i(str, Intrinsics.stringPlus(str2, GLog.a(th)));
            }

            @Override // com.oplus.tool.trackinglib.GLog.LogEnum
            public void v(String str, String str2, Throwable th) {
                Log.v(str, Intrinsics.stringPlus(str2, GLog.a(th)));
            }

            @Override // com.oplus.tool.trackinglib.GLog.LogEnum
            public void w(String str, String str2, Throwable th) {
                Log.w(str, Intrinsics.stringPlus(str2, GLog.a(th)));
            }
        }

        /* compiled from: GLog.kt */
        /* loaded from: classes4.dex */
        public static final class b extends LogEnum {
            /* JADX WARN: Incorrect args count in method signature: ()V */
            public b(String str, int i) {
                super(str, i, null);
            }

            @Override // com.oplus.tool.trackinglib.GLog.LogEnum
            public void e(String str, String str2, Throwable th) {
                Log.e(str, Intrinsics.stringPlus(str2, GLog.a(th)));
            }

            @Override // com.oplus.tool.trackinglib.GLog.LogEnum
            public void w(String str, String str2, Throwable th) {
                Log.w(str, Intrinsics.stringPlus(str2, GLog.a(th)));
            }
        }

        private static final /* synthetic */ LogEnum[] $values() {
            return new LogEnum[]{Debug, Release, LogNone};
        }

        public /* synthetic */ LogEnum(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i);
        }

        public static LogEnum valueOf(String str) {
            return (LogEnum) Enum.valueOf(LogEnum.class, str);
        }

        public static LogEnum[] values() {
            return (LogEnum[]) $VALUES.clone();
        }

        public void d(String str, String str2, Throwable th) {
            Intrinsics.checkNotNullParameter(this, "this");
        }

        public void e(String str, String str2, Throwable th) {
            Intrinsics.checkNotNullParameter(this, "this");
        }

        public long getTime(long j) {
            Intrinsics.checkNotNullParameter(this, "this");
            return System.currentTimeMillis() - j;
        }

        public void i(String str, String str2, Throwable th) {
            Intrinsics.checkNotNullParameter(this, "this");
        }

        public void v(String str, String str2, Throwable th) {
            Intrinsics.checkNotNullParameter(this, "this");
        }

        public void w(String str, String str2, Throwable th) {
            Intrinsics.checkNotNullParameter(this, "this");
        }

        private LogEnum(String str, int i) {
        }
    }

    public static final String a(Throwable th) {
        if (th != null) {
            StringBuilder sb = new StringBuilder();
            sb.append((Object) th.getMessage());
            sb.append(' ');
            StackTraceElement[] stackTrace = th.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "it.stackTrace");
            sb.append(ArraysKt.getOrNull(stackTrace, 0));
            String sb2 = sb.toString();
            if (sb2 != null) {
                return sb2;
            }
        }
        return "";
    }

    @JvmStatic
    public static final void b(String str, Exception exc) {
        f16206a.w("PrivacyAllowListParser", str, exc);
    }
}
