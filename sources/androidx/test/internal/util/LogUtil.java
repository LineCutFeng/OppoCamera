package androidx.test.internal.util;

import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.test.internal.util.ProcSummary;
import com.oplus.aiunit.vision.fq;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public final class LogUtil {
    private static volatile String myProcName;

    /* loaded from: classes.dex */
    public interface Supplier<T> {
        T get();
    }

    private static boolean isLoggable(String str, int i) {
        if (str.length() > 23) {
            str = str.substring(0, 22);
        }
        return Log.isLoggable(str, i);
    }

    public static void logDebug(String str, String str2, Object... objArr) {
        logDebug(str, new Supplier(str2) { // from class: androidx.test.internal.util.LogUtil$$ExternalSyntheticLambda1
            public /* synthetic */ String f$0;

            {
                this.f$0 = r1;
            }

            @Override // androidx.test.internal.util.LogUtil.Supplier
            public final Object get() {
                return LogUtil.lambda$logDebug$0(this.f$0);
            }
        }, objArr);
    }

    public static void logDebugWithProcess(String str, String str2, Object... objArr) {
        logDebug(str, new Supplier(str2) { // from class: androidx.test.internal.util.LogUtil$$ExternalSyntheticLambda0
            public /* synthetic */ String f$0;

            {
                this.f$0 = r1;
            }

            @Override // androidx.test.internal.util.LogUtil.Supplier
            public final Object get() {
                return fq.a(this.f$0, " in ", LogUtil.procName());
            }
        }, objArr);
    }

    private static final String procName() {
        String str;
        String str2 = myProcName;
        if (str2 != null) {
            return str2;
        }
        try {
            str = ProcSummary.summarize("self").cmdline;
        } catch (ProcSummary.SummaryException unused) {
            str = "unknown";
        }
        if (str.length() <= 64 || !str.contains("-classpath")) {
            return str;
        }
        return "robolectric";
    }

    private static void logDebug(String str, Supplier<String> supplier, Object... objArr) {
        if (isLoggable(str, 3)) {
            Log.d(str, String.format(supplier.get(), objArr));
        }
    }

    public static /* synthetic */ String lambda$logDebug$0(String str) {
        return str;
    }
}
