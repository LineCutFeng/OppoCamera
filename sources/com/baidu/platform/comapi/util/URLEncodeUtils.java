package com.baidu.platform.comapi.util;

import com.baidu.platform.comjni.JNIBaseApi;

/* loaded from: classes.dex */
public final class URLEncodeUtils extends JNIBaseApi {
    public static String generateSign(int i, String str) {
        if (i == 1) {
            return nativeMD5Sign(str);
        }
        if (i == 2) {
            return nativeWebSign(str);
        }
        if (i == 3) {
            return nativeOperSign(str);
        }
        return "";
    }

    public static String getMD5String(String str) {
        return MD5.getMD5String(str);
    }

    public static String getUrlParamsSign(String str) {
        return nativeGetUrlParamsSign(str);
    }

    private static native String nativeGetUrlParamsSign(String str);

    private static native String nativeMD5Sign(String str);

    private static native String nativeOperSign(String str);

    private static native String nativeUrlEncode(String str);

    private static native String nativeWebSign(String str);

    public static String urlEncode(String str) {
        return nativeUrlEncode(str);
    }
}
