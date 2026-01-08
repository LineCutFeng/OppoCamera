package com.oplus.aiunit.vision;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

/* compiled from: JsonUtil.java */
/* loaded from: classes11.dex */
public final class zdb {

    /* renamed from: a  reason: collision with root package name */
    public static final Gson f12952a = new GsonBuilder().setPrettyPrinting().serializeSpecialFloatingPointValues().create();

    public static <T> T a(String str, TypeToken<T> typeToken) {
        try {
            return (T) f12952a.fromJson(str, typeToken.getType());
        } catch (Exception e) {
            kg8.o("JsonUtil", "parseJson, json = " + str + ", failed:", e);
            return null;
        }
    }
}
