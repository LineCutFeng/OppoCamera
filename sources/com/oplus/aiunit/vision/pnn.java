package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.PowerManager;

/* compiled from: WakeLockUtil.java */
/* loaded from: classes9.dex */
public final class pnn {

    /* renamed from: a  reason: collision with root package name */
    public static PowerManager.WakeLock f8583a;

    public static void a(Context context, String str) {
        StringBuilder a2 = yxh.a("acquireWakeLock, tag:", str, ", currentLock:");
        a2.append(f8583a);
        kg8.K("WakeLockUtil", a2.toString(), null);
        if (f8583a == null) {
            PowerManager.WakeLock newWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, context.getClass().getCanonicalName() + "." + str);
            f8583a = newWakeLock;
            if (newWakeLock != null) {
                newWakeLock.acquire();
            }
        }
    }

    public static void b() {
        kg8.I("WakeLockUtil", "releaseWakeLock, currentLock:" + f8583a);
        PowerManager.WakeLock wakeLock = f8583a;
        if (wakeLock != null && wakeLock.isHeld()) {
            f8583a.release();
            f8583a = null;
        }
    }
}
