package com.oplus.gallery.foundation.ui;

import android.util.Log;
import com.oplus.aiunit.vision.wdo;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UILog.kt */
/* loaded from: classes9.dex */
public final class UILog {

    /* renamed from: a  reason: collision with root package name */
    public static LogEnum f13995a = LogEnum.Release;

    /* compiled from: UILog.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/foundation/ui/UILog$LogEnum;", "", "", "<init>", "(Ljava/lang/String;I)V", "Debug", "Release", "LogNone", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes9.dex */
    public static final class LogEnum extends Enum<LogEnum> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LogEnum[] $VALUES;
        public static final LogEnum Debug = new a("Debug", 0);
        public static final LogEnum Release = new b("Release", 1);
        public static final LogEnum LogNone = new LogEnum("LogNone", 2);

        /* compiled from: UILog.kt */
        /* loaded from: classes9.dex */
        public static final class a extends LogEnum {
            /* JADX WARN: Incorrect args count in method signature: ()V */
            public a(String str, int i) {
                super(str, i, null);
            }

            @Override // com.oplus.gallery.foundation.ui.UILog.LogEnum
            public void d(String str, String str2, Throwable th) {
                StringBuilder a2 = wdo.a(str2);
                a2.append(UILog.a(th));
                Log.d(str, a2.toString());
            }

            @Override // com.oplus.gallery.foundation.ui.UILog.LogEnum
            public void e(String str, String str2, Throwable th) {
                StringBuilder a2 = wdo.a(str2);
                a2.append(UILog.a(th));
                Log.e(str, a2.toString());
            }

            @Override // com.oplus.gallery.foundation.ui.UILog.LogEnum
            public void i(String str, String str2, Throwable th) {
                StringBuilder a2 = wdo.a(str2);
                a2.append(UILog.a(th));
                Log.i(str, a2.toString());
            }

            @Override // com.oplus.gallery.foundation.ui.UILog.LogEnum
            public void v(String str, String str2, Throwable th) {
                StringBuilder a2 = wdo.a(str2);
                a2.append(UILog.a(th));
                Log.v(str, a2.toString());
            }

            @Override // com.oplus.gallery.foundation.ui.UILog.LogEnum
            public void w(String str, String str2, Throwable th) {
                StringBuilder a2 = wdo.a(str2);
                a2.append(UILog.a(th));
                Log.w(str, a2.toString());
            }
        }

        /* compiled from: UILog.kt */
        /* loaded from: classes9.dex */
        public static final class b extends LogEnum {
            /* JADX WARN: Incorrect args count in method signature: ()V */
            public b(String str, int i) {
                super(str, i, null);
            }

            @Override // com.oplus.gallery.foundation.ui.UILog.LogEnum
            public void e(String str, String str2, Throwable th) {
                StringBuilder a2 = wdo.a(str2);
                a2.append(UILog.a(th));
                Log.e(str, a2.toString());
            }

            @Override // com.oplus.gallery.foundation.ui.UILog.LogEnum
            public void w(String str, String str2, Throwable th) {
                StringBuilder a2 = wdo.a(str2);
                a2.append(UILog.a(th));
                Log.w(str, a2.toString());
            }
        }

        private static final /* synthetic */ LogEnum[] $values() {
            return new LogEnum[]{Debug, Release, LogNone};
        }

        static {
            LogEnum[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        public /* synthetic */ LogEnum(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i);
        }

        public static EnumEntries<LogEnum> getEntries() {
            return $ENTRIES;
        }

        public static LogEnum valueOf(String str) {
            return (LogEnum) Enum.valueOf(LogEnum.class, str);
        }

        public static LogEnum[] values() {
            return (LogEnum[]) $VALUES.clone();
        }

        public long getTime(long j) {
            return System.currentTimeMillis() - j;
        }

        private LogEnum(String str, int i) {
        }

        public void d(String str, String str2, Throwable th) {
        }

        public void e(String str, String str2, Throwable th) {
        }

        public void i(String str, String str2, Throwable th) {
        }

        public void v(String str, String str2, Throwable th) {
        }

        public void w(String str, String str2, Throwable th) {
        }
    }

    public static final String a(Throwable th) {
        if (th != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(th.getMessage());
            sb.append(' ');
            StackTraceElement[] stackTrace = th.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            sb.append(ArraysKt.getOrNull(stackTrace, 0));
            String sb2 = sb.toString();
            if (sb2 != null) {
                return sb2;
            }
        }
        return "";
    }

    @JvmStatic
    public static final void b(String str, String str2) {
        f13995a.d(str, str2, null);
    }
}
