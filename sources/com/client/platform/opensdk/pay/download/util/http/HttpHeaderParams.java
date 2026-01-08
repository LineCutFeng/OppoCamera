package com.client.platform.opensdk.pay.download.util.http;

import android.os.Build;
import com.oplus.aiunit.vision.fu;
import com.oplus.aiunit.vision.ydo;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes5.dex */
public class HttpHeaderParams {
    private static final String ACCEPT_LANGUAGE = "Accept-Language";
    private static final String API_VERSION = "Api-Version";
    private static final String MAC_ADDRESS = "Mac-Address";
    private static final String ROM_VERSION = "Rom-Version";
    private static final String USER_AGENT = "User-Agent";

    private static String filterHeader(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            try {
                char charAt = str.charAt(i);
                if (charAt > 31 && charAt < 127) {
                    sb.append(charAt);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return sb.toString();
    }

    public static String getApiVersion() {
        try {
            return String.valueOf(Build.VERSION.SDK_INT);
        } catch (Exception unused) {
            return "";
        }
    }

    public static HashMap<String, String> getHeaderParams() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("User-Agent", filterHeader(getUserAgent("", "", "")));
        hashMap.put(API_VERSION, filterHeader(getApiVersion()));
        hashMap.put(ROM_VERSION, "0");
        hashMap.put(MAC_ADDRESS, "0");
        hashMap.put("Accept-Language", getLanguageTag());
        return hashMap;
    }

    public static String getLanguageTag() {
        String languageTag = Locale.getDefault().toLanguageTag();
        if ("id-ID".equalsIgnoreCase(languageTag)) {
            return "in-ID";
        }
        return languageTag;
    }

    public static String getUserAgent(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append(Build.BRAND);
        sb.append("/");
        sb.append(Build.MODEL.replaceAll("　", ""));
        sb.append("/");
        ydo.a(sb, Build.VERSION.RELEASE, "/", str, "/");
        return fu.a(sb, str2, "/", str3, "/000000000000000/");
    }
}
