package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Base64;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: EraseBrandUtil.java */
/* loaded from: classes.dex */
public final class jfo {

    /* renamed from: a  reason: collision with root package name */
    public static final ConcurrentHashMap f5879a = new ConcurrentHashMap(16);
    public static final String b = a("T1BQTw==");
    public static final String c = a("b3Bwbw==");
    public static final String d = a("UmVhbG1l");
    public static final String e = a("T25lUGx1cw==");
    public static final String f = a("b25lcGx1cw==");
    public static final String g = a("T3BsdXNPUw==");
    public static final String h = a("SHlkcm9nZW4gT1Mg");
    public static final String i = a("T3h5Z2VuIE9TIA==");

    static {
        a("T3Bwbw==");
        a("cmVhbG1l");
        a("Q29sb3JPUw==");
        a("Q09MT1JPUw==");
        a("Y29sb3Jvcw==");
        a("Y29sb3JPUw==");
        a("Y29sb3I=");
        a("Q29sb3JCdWlsZA==");
    }

    public static String a(String str) {
        ConcurrentHashMap concurrentHashMap = f5879a;
        String str2 = (String) concurrentHashMap.get(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        String str3 = new String(Base64.decode(str.getBytes(), 0));
        concurrentHashMap.put(str, str3);
        return str3;
    }
}
