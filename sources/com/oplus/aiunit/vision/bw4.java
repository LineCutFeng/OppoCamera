package com.oplus.aiunit.vision;

import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: CoroutineDebugging.kt */
@SourceDebugExtension({"SMAP\nCoroutineDebugging.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineDebugging.kt\n_COROUTINE/CoroutineDebuggingKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,66:1\n1#2:67\n*E\n"})
/* loaded from: classes.dex */
public final class bw4 {
    public static final StackTraceElement a(String str, Exception exc) {
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        return new StackTraceElement("_COROUTINE.".concat(str), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
    }

    public static void b(String str, String str2) {
        f(2, str, str2);
    }

    public static void c(String str, String str2) {
        f(5, str, str2);
    }

    public static tt7 d(long j, String str, boolean z) {
        tt7 tt7;
        boolean z2;
        tt7 tt72;
        if (TextUtils.isEmpty(str)) {
            tt7 = null;
            kg8.K("SaveFileRule", "getSaveDirectory, mSourcePath=null, return", null);
        } else {
            tt7 = new tt7(str).n();
            Intrinsics.checkNotNullExpressionValue(tt7, "getParentFile(...)");
            if (!z && m65.I(j)) {
                tt7 n = tt7.n().n();
                Intrinsics.checkNotNullExpressionValue(n, "getParentFile(...)");
                tt7 = n;
            }
            String f = tt7.f();
            String g = OplusEnvironment.g();
            String e = OplusEnvironment.e();
            String b = OplusEnvironment.b(f);
            if (g == null || g.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                Intrinsics.checkNotNull(f);
                if (!(StringsKt__StringsJVMKt.startsWith$default(f, g, false, 2, null))) {
                    if (!TextUtils.isEmpty(e)) {
                        Intrinsics.checkNotNull(e);
                        if (StringsKt__StringsJVMKt.startsWith$default(f, e, false, 2, null)) {
                            tt72 = new tt7(new Regex(e).replaceFirst(f, g));
                            tt7 = tt72;
                        }
                    }
                    if (!TextUtils.isEmpty("/storage/emulated/999")) {
                        Intrinsics.checkNotNull("/storage/emulated/999");
                        if (StringsKt__StringsJVMKt.startsWith$default(f, "/storage/emulated/999", false, 2, null)) {
                            tt72 = new tt7(new Regex("/storage/emulated/999").replaceFirst(f, g));
                            tt7 = tt72;
                        }
                    }
                    if (!TextUtils.isEmpty(b)) {
                        Intrinsics.checkNotNull(b);
                        if (StringsKt__StringsJVMKt.startsWith$default(f, b, false, 2, null)) {
                            tt72 = new tt7(new Regex(b).replaceFirst(f, g));
                            tt7 = tt72;
                        }
                    }
                }
            }
        }
        if (tt7 != null && !tt7.e()) {
            pv7.r(tt7);
        }
        if (tt7 != null) {
            return tt7;
        }
        tt7 tt73 = new tt7(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getPath() + "/Camera");
        pv7.r(tt73);
        return tt73;
    }

    public static void e(String str, String str2) {
        f(3, str, str2);
    }

    public static void f(int i, String str, String str2) {
        String concat = "Cloud.".concat(str);
        if (1 == i) {
            Log.v(concat, str2);
        } else if (2 == i) {
            Log.d(concat, str2);
        } else if (3 == i) {
            Log.i(concat, str2);
        } else if (4 == i) {
            Log.w(concat, str2);
        } else if (5 == i) {
            Log.e(concat, str2);
        }
    }

    public static void g(String str, String str2) {
        f(4, str, str2);
    }
}
