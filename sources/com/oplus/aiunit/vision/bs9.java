package com.oplus.aiunit.vision;

import android.util.Log;
import java.util.HashMap;

/* compiled from: HdrLog.java */
/* loaded from: classes11.dex */
public final class bs9 {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f2496a = true;
    public static final HashMap<String, String> b = new HashMap<>();

    public static void a(String str) {
        Log.e(b(), str);
    }

    public static String b() {
        HashMap<String, String> hashMap = b;
        if (hashMap.get("HdrTransform") == null) {
            hashMap.put("HdrTransform", String.format("%s", "HdrTransform"));
        }
        return hashMap.get("HdrTransform");
    }

    public static void c(String str) {
        if (f2496a) {
            Log.i(b(), str);
        }
    }

    public static void d(String str) {
        Log.w(b(), str);
    }
}
