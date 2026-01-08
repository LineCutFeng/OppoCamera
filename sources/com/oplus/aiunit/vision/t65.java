package com.oplus.aiunit.vision;

import com.google.gson.Gson;
import com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DateUtil.java */
/* loaded from: classes.dex */
public final class t65 {
    public static final LinkedHashMap a(m9b m9b, String str, ArrayList arrayList, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(m9b, "extendData");
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(arrayList, "valueList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Const.KEY_BEAUTY_EXTEND_VERSION, Float.valueOf(m9b.c));
        linkedHashMap.put(Const.KEY_BEAUTY_EXTEND_FACE_INFO_VERSION, Integer.valueOf(m9b.d));
        linkedHashMap.put(Const.KEY_BEAUTY_EXTEND_FACE_BEAUTY_VERSION, Integer.valueOf(m9b.e));
        linkedHashMap.put(Const.KEY_BEAUTY_EXTEND_CAP_MODE, Integer.valueOf(m9b.f));
        linkedHashMap.put(Const.KEY_BEAUTY_EXTEND_CAMERA_ID, Integer.valueOf(m9b.g));
        linkedHashMap.put(Const.KEY_BEAUTY_EXTEND_LOGIC_CAMERA_ID, Integer.valueOf(m9b.h));
        linkedHashMap.put(Const.KEY_BEAUTY_EXTEND_ISO, Integer.valueOf(m9b.i));
        linkedHashMap.put(Const.KEY_BEAUTY_EXTEND_COLOR_TEMPERATURE, Integer.valueOf(m9b.j));
        linkedHashMap.put(Const.KEY_BEAUTY_EXTEND_BEAUTY_TYPE, Integer.valueOf(m9b.k));
        linkedHashMap.put(Const.KEY_BEAUTY_EXTEND_FACE_LUMA, Integer.valueOf(m9b.l));
        linkedHashMap.put(Const.KEY_BEAUTY_EXTEND_ZOOM_RATIO, Float.valueOf(m9b.m));
        linkedHashMap.put(Const.KEY_BEAUTY_EXTEND_FACE_LUMA_RATIO, Float.valueOf(m9b.n));
        linkedHashMap.put(Const.KEY_BEAUTY_EXTEND_ORIENTATION, Integer.valueOf(m9b.o));
        linkedHashMap.put(Const.KEY_BEAUTY_EXTEND_FACE_BEAUTY_STRATEGY, Integer.valueOf(m9b.p));
        linkedHashMap.put(Const.KEY_BEAUTY_EXTEND_SENSOR_NAME, m9b.q);
        linkedHashMap.put(Const.IPU_BEAUTY_EFFECT_PARAM, arrayList);
        linkedHashMap.put(Const.IPU_BEAUTY_EFFECT_SELECT_TYPE, str);
        if (bi8.f2380a) {
            z = ((Boolean) ci8.o1.getValue()).booleanValue();
        } else {
            z = false;
        }
        linkedHashMap.put(Const.IPU_BEAUTY_DEBUG, Boolean.valueOf(z));
        linkedHashMap.put(Const.IPU_BEAUTY_INPUT_FUNCTION_TYPE, Integer.valueOf(i));
        return linkedHashMap;
    }

    public static final boolean b(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return true;
        }
        return false;
    }

    public static Object c(Class cls, String str) {
        try {
            return new Gson().fromJson(str, (Class<Object>) cls);
        } catch (Exception e) {
            s65.a(e, new StringBuilder("parseJson2 --e:"), "CloudGsonUtil");
            return null;
        }
    }

    public static String d(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return new Gson().toJson(obj);
        } catch (Exception e) {
            s65.a(e, new StringBuilder("toString--e:"), "CloudGsonUtil");
            return null;
        }
    }
}
