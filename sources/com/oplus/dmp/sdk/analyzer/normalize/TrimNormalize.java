package com.oplus.dmp.sdk.analyzer.normalize;

import android.text.TextUtils;
import com.oplus.dmp.sdk.common.log.Logger;

/* loaded from: classes5.dex */
public class TrimNormalize implements INormalize {
    private static final String TAG = "TrimNormalize";

    @Override // com.oplus.dmp.sdk.analyzer.normalize.INormalize
    public String normalize(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.trim();
        }
        Logger.d(TAG, "str is empty", new Object[0]);
        return str;
    }
}
