package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.lang.reflect.Field;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReflectUtil.kt */
/* loaded from: classes6.dex */
public final class umi {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f10884a = new Object();
    public static final HashMap<String, Class<?>> b = new HashMap<>();
    public static final HashMap<String, Field> c = new HashMap<>();

    static {
        new HashMap();
        new HashMap();
    }

    public static Class a(String str) {
        if (!TextUtils.isEmpty(str)) {
            HashMap<String, Class<?>> hashMap = b;
            Class<?> cls = hashMap.get(str);
            if (cls != null) {
                return cls;
            }
            synchronized (f10884a) {
                Class<?> cls2 = hashMap.get(str);
                if (cls2 != null) {
                    return cls2;
                }
                Class<?> cls3 = Class.forName(str);
                hashMap.put(str, cls3);
                return cls3;
            }
        }
        throw new IllegalArgumentException("class name is empty when get class, not allowed!");
    }

    public static Field b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("class name or field name is empty when get field, not allowed!");
        }
        String a2 = eq.a(str, str2);
        HashMap<String, Field> hashMap = c;
        Field field = hashMap.get(a2);
        if (field != null) {
            return field;
        }
        synchronized (f10884a) {
            Field field2 = hashMap.get(a2);
            if (field2 != null) {
                return field2;
            }
            Field declaredField = a(str).getDeclaredField(str2);
            if (declaredField != null) {
                declaredField.setAccessible(true);
                hashMap.put(a2, declaredField);
            }
            Unit unit = Unit.INSTANCE;
            return declaredField;
        }
    }

    public static Object c(Class cls, Object obj, String str) {
        Intrinsics.checkParameterIsNotNull(cls, "clazz");
        Intrinsics.checkParameterIsNotNull(str, "fieldName");
        Intrinsics.checkParameterIsNotNull(obj, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        String name = cls.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "clazz.name");
        Intrinsics.checkParameterIsNotNull(name, "className");
        Intrinsics.checkParameterIsNotNull(str, "fieldName");
        Intrinsics.checkParameterIsNotNull(obj, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        Field b2 = b(name, str);
        if (b2 != null) {
            return b2.get(obj);
        }
        return null;
    }

    public static void d(Class cls, Object obj, String str, Object obj2) {
        Intrinsics.checkParameterIsNotNull(cls, "clazz");
        Intrinsics.checkParameterIsNotNull(str, "fieldName");
        Intrinsics.checkParameterIsNotNull(obj, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        Intrinsics.checkParameterIsNotNull(obj2, "value");
        String name = cls.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "clazz.name");
        Intrinsics.checkParameterIsNotNull(name, "className");
        Intrinsics.checkParameterIsNotNull(str, "fieldName");
        Intrinsics.checkParameterIsNotNull(obj, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        Intrinsics.checkParameterIsNotNull(obj2, "value");
        Field b2 = b(name, str);
        if (b2 != null) {
            b2.set(obj, obj2);
        }
    }
}
