package com.platform.usercenter.tools.os;

import android.content.Context;
import com.platform.usercenter.basic.provider.UCCommonXor8Provider;
import com.platform.usercenter.basic.provider.UCSystemInfoXor8Provider;
import com.platform.usercenter.tools.device.UCDeviceInfoUtil;

/* loaded from: classes4.dex */
public class UCRuntimeEnvironment {
    public static boolean isOrange = false;
    public static boolean isRed = false;
    private static boolean mHasInit = false;
    public static int mRomVersionCode = 0;
    public static String regionMark = "CN";
    public static boolean sIsExp;

    public static String getXBusinessSystem() {
        if (isOrange) {
            return UCCommonXor8Provider.getBrandOrangeUppercase();
        }
        if (isRed) {
            return UCCommonXor8Provider.getBrandRed();
        }
        return UCCommonXor8Provider.getBrandGreenUppercase();
    }

    public static void init(Context context) {
        boolean z;
        boolean z2;
        if (!mHasInit) {
            boolean z3 = true;
            mHasInit = true;
            mRomVersionCode = UCOSVersionUtil.getOSVersionCode();
            isOrange = UCDeviceInfoUtil.isOrange();
            isRed = UCDeviceInfoUtil.isRed(context);
            regionMark = UCDeviceInfoUtil.getRegionMark();
            boolean isRedExpOS = isRedExpOS();
            int i = mRomVersionCode;
            if (i > 18) {
                z2 = !"CN".equalsIgnoreCase(regionMark);
                z = false;
            } else {
                if (i <= 9 ? "US".equalsIgnoreCase(SystemPropertyUtils.get(UCSystemInfoXor8Provider.expPropertySystemNameXor8(), "")) || isRedExpOS : context.getPackageManager().hasSystemFeature(UCSystemInfoXor8Provider.getExpSystemFeatureNameXor8()) || isRedExpOS) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = false;
            }
            if (!isRedExpOS && !z && !z2) {
                z3 = false;
            }
            sIsExp = z3;
        }
    }

    private static boolean isRedExpOS() {
        return "OverSeas".equalsIgnoreCase(SystemPropertyUtils.get("persist.sys.oem.region", ""));
    }
}
