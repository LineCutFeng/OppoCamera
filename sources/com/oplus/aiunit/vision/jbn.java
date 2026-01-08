package com.oplus.aiunit.vision;

import com.oplus.os.OplusBuild;

/* compiled from: VersionUtils.java */
/* loaded from: classes4.dex */
public final class jbn {
    public static synchronized boolean a() {
        boolean z;
        synchronized (jbn.class) {
            z = false;
            try {
                if (OplusBuild.getOplusOSVERSION() >= 22) {
                    z = true;
                }
            } catch (Throwable th) {
                try {
                    n0c.b("VersionUtils", "Get OsVersion Exception : " + th.toString(), new Object[0]);
                    return false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return z;
    }
}
