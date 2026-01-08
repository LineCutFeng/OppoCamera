package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: LatLngParser.java */
/* loaded from: classes9.dex */
public abstract class ikb {
    public static float[] a() {
        return new float[]{Float.NaN, Float.NaN};
    }

    public static float[] b(String str) {
        String[] strArr;
        String str2;
        float[] a2 = a();
        if (!TextUtils.isEmpty(str)) {
            String str3 = null;
            if (TextUtils.isEmpty(str)) {
                strArr = null;
            } else {
                ArrayList arrayList = new ArrayList();
                char[] charArray = str.toCharArray();
                for (int i = 0; i < charArray.length; i++) {
                    char c = charArray[i];
                    if (c == '+' || c == '-') {
                        arrayList.add(Integer.valueOf(i));
                    }
                }
                strArr = new String[arrayList.size()];
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    } else if (i2 == arrayList.size() - 1) {
                        strArr[i2] = str.substring(((Integer) arrayList.get(i2)).intValue());
                        break;
                    } else {
                        int i3 = i2 + 1;
                        strArr[i2] = str.substring(((Integer) arrayList.get(i2)).intValue(), ((Integer) arrayList.get(i3)).intValue());
                        i2 = i3;
                    }
                }
            }
            if (strArr == null) {
                return a2;
            }
            if (strArr.length >= 2) {
                boolean isEmpty = TextUtils.isEmpty(strArr[0]);
                int i4 = (isEmpty ? 1 : 0) + 1;
                str3 = strArr[isEmpty ? 1 : 0];
                str2 = strArr[i4];
            } else {
                str2 = null;
            }
            if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str2)) {
                kg8.I("LatLngParser", "parseVideoLocationStr, video has no location.");
            } else {
                int lastIndexOf = str2.lastIndexOf(47);
                if (lastIndexOf == str2.length() - 1) {
                    str2 = str2.substring(0, lastIndexOf);
                }
                a2[0] = Float.parseFloat(str3);
                a2[1] = Float.parseFloat(str2);
            }
        }
        return a2;
    }
}
