package com.accountservice;

import android.content.Context;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import com.platform.usercenter.account.ams.ipc.RequestConstant;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.util.AcAppHelper;
import com.platform.usercenter.common.util.AcLogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcAccountUtils.java */
/* loaded from: classes.dex */
public class b0 {
    public static int a(Context context) {
        String str;
        try {
            d0 d0Var = d0.f424a;
            Intrinsics.checkNotNullParameter(context, "context");
            if (d0.f424a.c(context)) {
                str = d0.e;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                AcLogUtil.e("AcAccountUtils", "ac pkg is old version, not support");
                return 0;
            }
            Bundle metaInfo = AcAppHelper.getMetaInfo(context, str);
            if (metaInfo == null || AcConstants.METADATA_SUPPORT_SETTINGS_LOGIN.equals(metaInfo.getString(AcConstants.METADATA_SETTINGS_LOGIN_STATUS))) {
                return Settings.System.getInt(context.getContentResolver(), RequestConstant.SETTING_KEY_LOGIN);
            }
            AcLogUtil.e("AcAccountUtils", "isAccountLogin uc version not support");
            return 0;
        } catch (Throwable th) {
            AcLogUtil.e("AcAccountUtils", "get login status error: " + th);
            return 0;
        }
    }
}
