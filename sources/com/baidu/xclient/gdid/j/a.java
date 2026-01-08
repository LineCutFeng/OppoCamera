package com.baidu.xclient.gdid.j;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes5.dex */
public class a {
    public static String a(Context context) {
        try {
            String c = com.baidu.mshield.b.b.a.c(context);
            if (TextUtils.isEmpty(c)) {
                return com.baidu.mshield.b.b.a.b(context);
            }
            return c;
        } catch (Throwable th) {
            d.a(th);
            return "";
        }
    }
}
