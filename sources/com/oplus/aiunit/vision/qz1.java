package com.oplus.aiunit.vision;

import android.content.Intent;
import android.content.IntentFilter;

/* compiled from: BatteryStatusUtil.java */
/* loaded from: classes9.dex */
public final class qz1 {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f9218a = fo7.h("debug.gallery.scan.power.test", false);
    public static final boolean b = fo7.h("debug.gallery.charging", false);
    public static boolean c = false;

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x006f, code lost:
        if (r1 != null) goto L_0x0071;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static float a(android.content.Context r8) {
        /*
            boolean r0 = com.oplus.aiunit.vision.qz1.f9218a
            r1 = 0
            java.lang.String r2 = "BatteryStatusUtil"
            r3 = 0
            if (r0 == 0) goto L_0x0036
            java.lang.String r8 = "debug.gallery.scan.power.level"
            int r8 = com.oplus.aiunit.vision.fo7.j(r8, r3)
            r0 = 100
            if (r8 <= r0) goto L_0x0014
            r3 = r0
            goto L_0x0018
        L_0x0014:
            if (r8 >= 0) goto L_0x0017
            goto L_0x0018
        L_0x0017:
            r3 = r8
        L_0x0018:
            float r8 = (float) r3
            r0 = 1120403456(0x42c80000, float:100.0)
            float r8 = r8 / r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "getTestPowerLevel, level: "
            r0.<init>(r4)
            r0.append(r3)
            java.lang.String r3 = ", result: "
            r0.append(r3)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            com.oplus.aiunit.vision.kg8.e(r2, r0, r1)
            return r8
        L_0x0036:
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r4 = "android.intent.action.BATTERY_CHANGED"
            r0.<init>(r4)
            android.content.Intent r8 = r8.registerReceiver(r1, r0)
            r0 = 0
            if (r8 != 0) goto L_0x004a
            java.lang.String r8 = "getCurrentBatteryPercent, intent is null!"
            com.oplus.aiunit.vision.kg8.K(r2, r8, r1)
            return r0
        L_0x004a:
            java.lang.String r1 = "status"
            r2 = 1
            int r1 = com.oplus.aiunit.vision.p7b.d(r2, r8, r1)
            r4 = -1
            java.lang.String r5 = "plugged"
            int r5 = com.oplus.aiunit.vision.p7b.d(r4, r8, r5)
            r6 = 2
            if (r1 == r6) goto L_0x0071
            r7 = 5
            if (r1 == r7) goto L_0x0071
            if (r5 == r2) goto L_0x006e
            if (r5 == r6) goto L_0x006e
            r1 = 4
            if (r5 == r1) goto L_0x006e
            r1 = 8
            if (r5 != r1) goto L_0x006c
            goto L_0x006e
        L_0x006c:
            r1 = r3
            goto L_0x006f
        L_0x006e:
            r1 = r2
        L_0x006f:
            if (r1 == 0) goto L_0x0072
        L_0x0071:
            r3 = r2
        L_0x0072:
            com.oplus.aiunit.vision.qz1.c = r3
            java.lang.String r1 = "level"
            int r1 = com.oplus.aiunit.vision.p7b.d(r4, r8, r1)
            java.lang.String r2 = "scale"
            int r8 = com.oplus.aiunit.vision.p7b.d(r4, r8, r2)
            if (r1 <= 0) goto L_0x0088
            if (r8 <= 0) goto L_0x0088
            float r0 = (float) r1
            float r8 = (float) r8
            float r0 = r0 / r8
        L_0x0088:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qz1.a(android.content.Context):float");
    }

    public static boolean b() {
        float a2 = a(zt4.f13129a);
        boolean z = false;
        if (c(false) || a2 > 0.2f) {
            z = true;
        }
        if (!z) {
            kg8.d("BatteryStatusUtil", "isBatteryAllowStart, condition unmet. low power:" + a2);
        }
        return z;
    }

    public static boolean c(boolean z) {
        int i;
        boolean z2;
        if (f9218a) {
            return b;
        }
        if (z) {
            Intent registerReceiver = zt4.f13129a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int i2 = -1;
            if (registerReceiver != null) {
                int d = p7b.d(-1, registerReceiver, "status");
                i = p7b.d(-1, registerReceiver, "plugged");
                i2 = d;
            } else {
                i = -1;
            }
            boolean z3 = true;
            if (!(i2 == 2 || i2 == 5)) {
                if (i == 1 || i == 2 || i == 4 || i == 8) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    z3 = false;
                }
            }
            c = z3;
            StringBuilder sb = new StringBuilder("freshBatteryChargingState, mIsBatteryCharging: ");
            sb.append(c);
            sb.append(", status: ");
            sb.append(i2);
            sb.append(", plugged: ");
            d3c.a(sb, i, "BatteryStatusUtil", null);
        }
        return c;
    }
}
