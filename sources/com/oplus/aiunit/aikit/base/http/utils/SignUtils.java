package com.oplus.aiunit.aikit.base.http.utils;

import com.heytap.httpdns.dnsList.AddressInfo;
import com.oplus.aiunit.aikit.base.utils.LogUtil;
import com.oplus.aiunit.vision.ydo;
import com.oplus.aiunit.vision.zm7;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import okhttp3.HttpUrl;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes6.dex */
public class SignUtils {
    private static final String TAG = "SignUtils";

    public static String getCompleteUrl(long j, String str, String str2, String str3, String str4, TreeMap<String, String> treeMap, String str5, String str6, String str7) {
        TreeMap treeMap2;
        String httpSign = getHttpSign(str6, str, j, str3, str4, null, str5, str7);
        if (httpSign.isEmpty()) {
            return "";
        }
        if (treeMap == null || treeMap.isEmpty()) {
            treeMap2 = new TreeMap();
        } else {
            treeMap2 = new TreeMap(Comparator.naturalOrder());
            treeMap2.putAll(treeMap);
        }
        treeMap2.put("appId", str6);
        treeMap2.put("once", str);
        treeMap2.put("signs", httpSign);
        treeMap2.put(AddressInfo.COLUMN_TIMESTAMP, String.valueOf(j));
        LogUtil.i(TAG, "params = " + treeMap2);
        HttpUrl parse = HttpUrl.parse(str2 + str3);
        Objects.requireNonNull(parse);
        HttpUrl.Builder newBuilder = parse.newBuilder();
        for (Map.Entry entry : treeMap2.entrySet()) {
            newBuilder.addQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return newBuilder.build().toString();
    }

    public static String getHttpSign(String str, String str2, long j, String str3, String str4, TreeMap<String, String> treeMap, String str5, String str6) {
        Exception e;
        String str7;
        String sb;
        StringBuilder b = zm7.b(str6, str3);
        if (treeMap == null || treeMap.isEmpty()) {
            ydo.a(b, "appId", str, "once", str2);
            b.append(AddressInfo.COLUMN_TIMESTAMP);
            b.append(j);
        } else {
            treeMap.put("appId", str);
            treeMap.put("once", str2);
            treeMap.put(AddressInfo.COLUMN_TIMESTAMP, String.valueOf(j));
            TreeMap treeMap2 = new TreeMap(new Comparator<String>() { // from class: com.oplus.aiunit.aikit.base.http.utils.SignUtils.1
                public int compare(String str8, String str9) {
                    return str8.substring(0, 1).compareTo(str9.substring(0, 1));
                }
            });
            treeMap2.putAll(treeMap);
            for (Map.Entry entry : treeMap2.entrySet()) {
                b.append((String) entry.getKey());
                b.append((String) entry.getValue());
            }
        }
        if (str4.equals("POST")) {
            b.append(str5);
        }
        b.append(str6);
        try {
            sb = b.toString();
        } catch (Exception e2) {
            e = e2;
            str7 = "";
        }
        try {
            LogUtil.d(TAG, "Before sign, signature.size =" + sb.length() + " ,signature= " + sb);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Before sign, signKey = ");
            sb2.append(str6);
            LogUtil.d(TAG, sb2.toString());
            str7 = sha256Encrypt(sb);
            LogUtil.d(TAG, "After sign, signature = " + str7);
            return str7;
        } catch (Exception e3) {
            e = e3;
            e.printStackTrace();
            return str7;
        }
    }

    public static String sha256Encrypt(String str) {
        try {
            byte[] digest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256).digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Cannot find SHA-256 algorithm", e);
        }
    }
}
