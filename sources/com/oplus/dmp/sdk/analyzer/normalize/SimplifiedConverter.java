package com.oplus.dmp.sdk.analyzer.normalize;

import com.oplus.aiunit.vision.fq;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.dmp.sdk.common.utils.StringUtils;
import java.util.HashMap;

/* loaded from: classes5.dex */
public class SimplifiedConverter {
    public static final String TAG = "SimplifiedConverter";
    private HashMap<String, String> mTraditionalSimplifiedTable;

    public SimplifiedConverter(HashMap<String, String> hashMap) {
        this.mTraditionalSimplifiedTable = hashMap;
    }

    public String toSimple(String str) {
        String str2 = TAG;
        Logger.d(str2, "entry toSimple", new Object[0]);
        HashMap<String, String> hashMap = this.mTraditionalSimplifiedTable;
        if (hashMap == null || hashMap.isEmpty()) {
            Logger.i(str2, "Simplified-Traditional table is empty", new Object[0]);
            return str;
        } else if (str == null || StringUtils.isEmpty(str)) {
            Logger.i(str2, "str is empty", new Object[0]);
            return str;
        } else {
            StringBuilder sb = new StringBuilder();
            int length = str.length();
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                String substring = str.substring(i, i2);
                if (this.mTraditionalSimplifiedTable.containsKey(substring)) {
                    String str3 = this.mTraditionalSimplifiedTable.get(substring);
                    sb.append(str3);
                    Logger.d(TAG, fq.a(substring, " convert to :", str3), new Object[0]);
                } else {
                    sb.append(substring);
                }
                i = i2;
            }
            return sb.toString();
        }
    }
}
