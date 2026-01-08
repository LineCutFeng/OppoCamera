package com.platform.usercenter.common.bean;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.eq;
import com.platform.usercenter.common.util.AcMD5Util;
import com.platform.usercenter.common.util.AcNoSign;
import com.platform.usercenter.common.util.AcSignHelper;

@Keep
/* loaded from: classes4.dex */
public class AcBaseRequestBean {
    @AcNoSign
    private static final String ADD = "&";
    @AcNoSign
    private static final String BIZK_SECRET = "6CyfIPKEDKF0RIR3fdtFsQ==";
    @AcNoSign
    public String sign;
    public long timestamp = System.currentTimeMillis();

    private String addKey(String str) {
        if (!TextUtils.isEmpty(str) && !str.endsWith("&")) {
            str = str.concat("&");
        }
        return eq.a(str, "key=6CyfIPKEDKF0RIR3fdtFsQ==");
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void signMethod() {
        this.sign = AcMD5Util.md5Hex(addKey(AcSignHelper.signWithAnnotation(this)));
    }
}
