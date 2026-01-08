package com.baidu.xclient.gdid.j;

import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import com.oplus.aiunit.vision.mu4;

/* loaded from: classes5.dex */
public class c {
    public static String a(String str, String str2, StringBuilder sb) {
        if (!a(str2) && !TextUtils.isEmpty(str2)) {
            return str2;
        }
        a(sb, str, str2);
        return "";
    }

    public static void a(StringBuilder sb, String str, String str2) {
        if (sb.length() != 0) {
            sb.append("_");
        }
        mu4.c(sb, str, ProxyConfig.MATCH_ALL_SCHEMES, str2);
    }

    public static boolean a(String str) {
        return "-1000".equals(str) || "-1001".equals(str);
    }
}
