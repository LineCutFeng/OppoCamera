package com.platform.usercenter.common.util;

import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.Keep;
import java.nio.charset.StandardCharsets;

@Keep
/* loaded from: classes4.dex */
public class AcBase64Helper {
    private static final String TAG = "Base64Helper";

    public static String base64Decode(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            return new String(Base64.decode(str, 0), StandardCharsets.UTF_8);
        } catch (Exception e) {
            AcLogUtil.e(TAG, "" + e);
            return "";
        }
    }
}
