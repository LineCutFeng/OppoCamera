package com.videoeditor.requestconverter.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

/* loaded from: classes4.dex */
public class JsonUtil {
    private static final String TAG = "JsonUtil";
    private static Gson sGson = new GsonBuilder().setPrettyPrinting().serializeSpecialFloatingPointValues().create();

    public static Gson getGson() {
        return sGson;
    }

    public static <T> T parseJson(String str, TypeToken<T> typeToken) {
        try {
            return (T) sGson.fromJson(str, typeToken.getType());
        } catch (Exception e) {
            Debugger.e(TAG, "parseJson, json = " + str + ", failed:", e);
            return null;
        }
    }

    public static String toJson(Object obj) {
        try {
            return sGson.toJson(obj);
        } catch (Exception e) {
            Debugger.e(TAG, "toJson, failed:", e);
            return "";
        }
    }
}
