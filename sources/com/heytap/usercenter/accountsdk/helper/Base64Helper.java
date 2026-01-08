package com.heytap.usercenter.accountsdk.helper;

import android.text.TextUtils;
import android.util.Base64;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.tools.log.UCLogUtil;

@Keep
/* loaded from: classes6.dex */
public class Base64Helper {
    private static final String TAG = "Base64Helper";

    public static String base64Decode(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            return new String(Base64.decode(str, 0), "UTF-8");
        } catch (Exception e) {
            UCLogUtil.e(TAG, "" + e);
            return "";
        }
    }

    public static String base64Encode(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            return new String(Base64.encode(str.getBytes(), 0), "UTF-8");
        } catch (Exception e) {
            UCLogUtil.e(TAG, "" + e);
            return "";
        }
    }
}
