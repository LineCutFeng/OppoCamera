package com.oplus.stdmpp.pixelatesdk.util;

import com.google.gson.Gson;

/* loaded from: classes11.dex */
public class JsonUtil {
    private static Gson gson = new Gson();

    public static <T> T fromJson(String str, Class<T> cls) {
        return (T) gson.fromJson(str, (Class<Object>) cls);
    }

    public static String toJson(Object obj) {
        return gson.toJson(obj);
    }
}
