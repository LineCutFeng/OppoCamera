package com.platform.usercenter.common.util;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.nearx.cloudconfig.AreaHostServiceKt;
import com.heytap.usercenter.accountsdk.helper.AccountHelper;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.epl;
import com.oplus.aiunit.vision.l01;
import com.oplus.aiunit.vision.o2n;

/* loaded from: classes4.dex */
public class AcDeviceUtil {
    public static final String DEFAULT_REGION = "CN";
    public static final String TAG = "UCDeviceInfoUtil";

    private static String getAfterSaleRegion() {
        String str = AcSystemPropertyUtils.get(AcSystemInfoXor8Provider.regionMarkGreenOldSystemName(), "CN");
        if (AreaHostServiceKt.OC.equalsIgnoreCase(str)) {
            return "CN";
        }
        return str;
    }

    public static String getRegionMark() {
        String str = AcSystemPropertyUtils.get(AcSystemInfoXor8Provider.regionMarkGreenSystemName(), "CN");
        if (TextUtils.isEmpty(str)) {
            return getAfterSaleRegion();
        }
        if (AreaHostServiceKt.OC.equalsIgnoreCase(str)) {
            return "CN";
        }
        return str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x004b, code lost:
        if (r2 == false) goto L_0x004e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x004e, code lost:
        r6 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0032, code lost:
        if (r2 == false) goto L_0x004e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean isExp(android.content.Context r6) {
        /*
            int r0 = com.oplus.aiunit.vision.lbd.e()
            java.lang.String r1 = com.oplus.aiunit.vision.o2n.d()
            boolean r2 = isRedExpOS()
            r3 = 18
            r4 = 1
            r5 = 0
            if (r0 <= r3) goto L_0x001c
            java.lang.String r6 = "CN"
            boolean r6 = r6.equalsIgnoreCase(r1)
            r6 = r6 ^ r4
            r0 = r6
            r6 = r5
            goto L_0x0052
        L_0x001c:
            r1 = 9
            if (r0 <= r1) goto L_0x0035
            android.content.pm.PackageManager r6 = r6.getPackageManager()
            java.lang.String r0 = com.oplus.aiunit.vision.s2n.f9740a
            java.lang.String r0 = "gxxg&~mz{agf&mpx"
            java.lang.String r0 = com.oplus.aiunit.vision.e7j.h(r0)
            boolean r6 = r6.hasSystemFeature(r0)
            if (r6 != 0) goto L_0x0050
            if (r2 == 0) goto L_0x004e
            goto L_0x0050
        L_0x0035:
            java.lang.String r6 = com.oplus.aiunit.vision.s2n.f9740a
            java.lang.String r6 = "zg&gxxg&~mz{agf"
            java.lang.String r6 = com.oplus.aiunit.vision.e7j.h(r6)
            java.lang.String r0 = ""
            java.lang.String r6 = com.oplus.aiunit.vision.epl.a(r6, r0)
            java.lang.String r0 = "US"
            boolean r6 = r0.equalsIgnoreCase(r6)
            if (r6 != 0) goto L_0x0050
            if (r2 == 0) goto L_0x004e
            goto L_0x0050
        L_0x004e:
            r6 = r5
            goto L_0x0051
        L_0x0050:
            r6 = r4
        L_0x0051:
            r0 = r5
        L_0x0052:
            if (r2 != 0) goto L_0x005a
            if (r6 != 0) goto L_0x005a
            if (r0 == 0) goto L_0x0059
            goto L_0x005a
        L_0x0059:
            r4 = r5
        L_0x005a:
            java.lang.String r1 = "isExp = "
            java.lang.String r3 = ", isRedExp = "
            java.lang.String r5 = ", isGreenOrOrangeExp = "
            java.lang.StringBuilder r1 = com.oplus.aiunit.vision.nx9.b(r1, r4, r3, r2, r5)
            r1.append(r6)
            java.lang.String r6 = ", isRegionExp = "
            r1.append(r6)
            r1.append(r0)
            java.lang.String r6 = r1.toString()
            java.lang.String r0 = "UCDeviceInfoUtil"
            com.platform.usercenter.common.util.AcLogUtil.d(r0, r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.platform.usercenter.common.util.AcDeviceUtil.isExp(android.content.Context):boolean");
    }

    public static boolean isOverseaOp(Context context) {
        if (!isRed(context) || !isExp(context) || l01.a(context, e7j.h(AccountHelper.OP_ACCOUNT_PACKAGE_NAME_XOR8)) < 82800) {
            return false;
        }
        return true;
    }

    public static boolean isRed(Context context) {
        return o2n.f(context);
    }

    private static boolean isRedExpOS() {
        return "OverSeas".equalsIgnoreCase(epl.a("persist.sys.oem.region", ""));
    }
}
