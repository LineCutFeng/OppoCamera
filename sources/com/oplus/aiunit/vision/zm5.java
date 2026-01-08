package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.aiunit.vision.tdj;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.List;

/* compiled from: DisputingInterceptor.java */
/* loaded from: classes11.dex */
public class zm5 implements w7b<ix2, String> {

    /* renamed from: a  reason: collision with root package name */
    public final gho f13055a;

    public zm5(gho gho) {
        this.f13055a = gho;
    }

    public static boolean d(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            if (str.equalsIgnoreCase(str2)) {
                return true;
            }
            for (String str3 : str2.split(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR)) {
                if (str.equalsIgnoreCase(str3)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static <T> boolean e(List<T> list) {
        if (list == null || list.isEmpty()) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00d0, code lost:
        if (r7.d() != false) goto L_0x00dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00da, code lost:
        if (android.text.TextUtils.isEmpty(r7.c()) != false) goto L_0x00e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00e0, code lost:
        return r7.c();
     */
    /* renamed from: b */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String a(com.oplus.aiunit.vision.w7b.a<com.oplus.aiunit.vision.ix2, java.lang.String> r13) {
        /*
        // Method dump skipped, instructions count: 460
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zm5.a(com.oplus.aiunit.vision.w7b$a):java.lang.String");
    }

    public boolean c(ix2 ix2, String str) {
        if (d(str, ix2.f) || d(str, ix2.e) || d(str, ix2.d) || d(str, ix2.c) || d(str, ix2.b) || d(str, ix2.f5666a)) {
            return true;
        }
        return false;
    }

    public String f(tdj.b bVar) {
        return (String) bVar.a((ix2) bVar.c);
    }
}
