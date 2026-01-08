package com.oplus.pay.opensdk.model.request;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.ikd;
import java.util.Random;

@Keep
/* loaded from: classes11.dex */
public class BaseRequest {
    public Long timestamp = Long.valueOf(System.currentTimeMillis());
    public int nonce = new Random().nextInt();
    public String appKey = "2033";
    @ikd
    public String sign = null;
}
