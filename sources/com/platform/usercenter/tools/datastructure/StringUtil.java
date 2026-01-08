package com.platform.usercenter.tools.datastructure;

import android.text.TextUtils;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.io.UnsupportedEncodingException;

/* loaded from: classes4.dex */
public final class StringUtil {
    public static final String EMPTY_STRING = "";

    private StringUtil() {
    }

    public static String escapeSpecialCharForUrlSegments(String str) {
        return str.replace(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, "%20").replace("[", "%5B").replace("]", "%5D").replace("|", "%7C");
    }

    public static String getUTF8String(byte[] bArr) {
        return bArr == null ? "" : getUTF8String(bArr, 0, bArr.length);
    }

    public static boolean isEmpty(String str) {
        return TextUtils.isEmpty(str);
    }

    public static boolean isEmptyOrNull(String str) {
        if (str == null || "".equals(str) || "null".equals(str)) {
            return true;
        }
        return false;
    }

    public static String subString(String str, int i) {
        if (TextUtils.isEmpty(str) || str.length() < i) {
            return str;
        }
        return TextUtils.substring(str, 0, i - 1);
    }

    public static String value(String str) {
        if (str != null) {
            return String.format("'%s'", str);
        }
        return str;
    }

    public static String getUTF8String(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            return "";
        }
        try {
            return new String(bArr, i, i2, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }
}
