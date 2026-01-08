package com.baidu.mshield.b.a;

import android.os.Build;
import android.os.Process;
import com.baidu.mshield.b.c.a;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;

/* compiled from: ProcessUtils.java */
/* loaded from: classes.dex */
public class e {
    public static String a() {
        try {
            String[] strArr = Build.SUPPORTED_ABIS;
            StringBuilder sb = new StringBuilder();
            for (String str : strArr) {
                sb.append(str);
                sb.append(FileHighlighter.PARAMS_DIVIDER);
            }
            String sb2 = sb.toString();
            return sb2.substring(0, sb2.length() - 1);
        } catch (Throwable th) {
            a.a(th);
            return "";
        }
    }

    public static int b() {
        try {
            return Runtime.getRuntime().availableProcessors();
        } catch (Throwable th) {
            a.a(th);
            return 0;
        }
    }

    public static boolean c() {
        return Process.is64Bit();
    }
}
