package com.oplus.ocs.base.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.oplus.ocs.base.common.constant.InternalClientConstants;

@Keep
/* loaded from: classes11.dex */
public class ServiceCheck {
    private static final String TAG = "ServiceCheck";

    public static boolean check(Context context, String str) {
        int i;
        if (context == null || TextUtils.isEmpty(str)) {
            CapabilityBaseLog.e(TAG, "ServiceCheck check context or packageName is null");
            return false;
        }
        try {
            i = context.getPackageManager().getApplicationInfo(str, 128).uid;
        } catch (PackageManager.NameNotFoundException unused) {
            CapabilityBaseLog.e(TAG, String.format("%s not found", str));
            i = 0;
        }
        if (i != 0) {
            return true;
        }
        return false;
    }

    @Deprecated
    public static boolean checkInternal(Context context) {
        return checkInternal(context, InternalClientConstants.OCS_SERVICE_PACKAGE_NAME_NEW);
    }

    @Deprecated
    public static boolean checkInternalOptimize(Context context) {
        return checkInternalOptimize(context, InternalClientConstants.OCS_SERVICE_PACKAGE_NAME_NEW);
    }

    public static boolean checkInternal(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            CapabilityBaseLog.e(TAG, "ServiceCheck checkInternal context or packageName is null");
            return false;
        }
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(str, 128).metaData;
            if (bundle == null || !bundle.containsKey(InternalClientConstants.OCS_SERVICE_INTERNAL) || bundle.getInt(InternalClientConstants.OCS_SERVICE_INTERNAL, 0) != 1) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            CapabilityBaseLog.e(TAG, String.format("Unable to fetch metadata from teh manifest %s", e.getMessage()));
            return false;
        }
    }

    public static boolean checkInternalOptimize(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            CapabilityBaseLog.e(TAG, "ServiceCheck checkInternalOptimize context or packageName is null");
            return false;
        }
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(str, 128).metaData;
            if (bundle == null || !bundle.containsKey(InternalClientConstants.OCS_SERVICE_INTERNAL) || !bundle.containsKey(InternalClientConstants.OCS_SERVICE_OPTIMIZE)) {
                return false;
            }
            int i = bundle.getInt(InternalClientConstants.OCS_SERVICE_INTERNAL, 0);
            int i2 = bundle.getInt(InternalClientConstants.OCS_SERVICE_OPTIMIZE, 0);
            if (i == 1 && i2 == 1) {
                return true;
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            CapabilityBaseLog.e(TAG, String.format("Unable to fetch metadata from teh manifest %s", e.getMessage()));
            return false;
        }
    }
}
