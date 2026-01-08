package com.oplus.area;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.c61;

@Keep
/* loaded from: classes7.dex */
public class PayUrlTransl {
    private static final int[] biz = {127, 112, 101, 120, 103, 116, 97, 112, 104, 63, 122, 116, 122, 116};
    private static final int[] statistic = {99, 116, 97, 126, 99, 101, 63, 126, 97, 112, 104, 63, 121, 116, 104, 101, 112, 97, 124, 126, 115, 120};

    private static final String getBizEncryptUrl() {
        return c61.a(c61.f2655a, biz, c61.c);
    }

    private static final String getStatisticEncryptUrl() {
        return c61.a(c61.f2655a, statistic, c61.b);
    }

    public static final String getStatisticUrl(AreaCode areaCode) {
        if (areaCode == AreaCode.CN) {
            return getStatisticEncryptUrl();
        }
        return "";
    }

    public static final String getUrl(AreaCode areaCode) {
        if (areaCode == AreaCode.CN) {
            return getBizEncryptUrl();
        }
        return "";
    }
}
