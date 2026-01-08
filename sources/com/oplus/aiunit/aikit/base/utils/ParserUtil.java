package com.oplus.aiunit.aikit.base.utils;

import com.google.gson.Gson;
import com.oplus.aiunit.core.FramePackage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ParserUtil {
    public static final ParserUtil INSTANCE = new ParserUtil();
    private static final String TAG = "ParserUtil";

    private ParserUtil() {
    }

    @JvmStatic
    public static final <T> T getDataFromFramePackage(FramePackage framePackage, Class<T> cls) {
        Intrinsics.checkNotNullParameter(framePackage, "framePackage");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        return (T) getDataFromJson(framePackage.getParamStr("package::json_source"), cls);
    }

    @JvmStatic
    public static final <T> T getDataFromJson(String str, Class<T> cls) {
        boolean z;
        Intrinsics.checkNotNullParameter(cls, "clazz");
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LogUtil.e(TAG, "jsonSource is empty or null");
            return null;
        }
        try {
            T t = (T) new Gson().fromJson(str, (Class<Object>) cls);
            if (t != null) {
                LogUtil.d(TAG, "json parsing successful, result: " + t);
            } else {
                LogUtil.w(TAG, "json parsing returned null for class: ".concat(cls.getSimpleName()));
            }
            return t;
        } catch (Exception e) {
            e.printStackTrace();
            String simpleName = cls.getSimpleName();
            String message = e.getMessage();
            LogUtil.e(TAG, "Failed to parse JSON for class " + simpleName + ": " + message);
            throw e;
        }
    }

    @JvmStatic
    public static final <T> String toJsonString(T t) {
        if (t == null) {
            return "";
        }
        String json = new Gson().toJson(t);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
