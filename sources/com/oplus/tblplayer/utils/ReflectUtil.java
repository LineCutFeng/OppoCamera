package com.oplus.tblplayer.utils;

import android.util.Log;
import com.oplus.aiunit.vision.df1;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public class ReflectUtil {
    private static final String TAG = "ReflectUtil";

    public static boolean checkIsType(Class<?> cls, Object obj) {
        if (obj == null || cls == null) {
            return false;
        }
        return cls.isAssignableFrom(obj.getClass());
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:25:0x0005 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:19:0x0007 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:27:0x0005 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v8, types: [T, java.lang.Object] */
    public static <T> T getConstField(String str, Class<T> cls, String str2) {
        Object obj;
        try {
            T cls2 = Class.forName(str);
            while (cls2 != 0) {
                try {
                    Field field = ((Class) cls2).getField(str2);
                    field.setAccessible(true);
                    obj = field.get(null);
                } catch (NoSuchFieldException unused) {
                    cls2 = (T) cls2.getSuperclass();
                } catch (Throwable unused2) {
                    return null;
                }
                if (obj == null || !cls.isInstance(obj)) {
                    cls2 = (T) ((Class) cls2).getSuperclass();
                } else {
                    cls2 = cls.cast(obj);
                    return cls2;
                }
            }
        } catch (Exception e) {
            df1.a(e, new StringBuilder("getConstField: "), TAG);
        }
        return null;
    }

    public static Object getDeclaredInstance(Class<?> cls, Class<?>[] clsArr, Object... objArr) {
        try {
            Constructor<?> declaredConstructor = cls.getDeclaredConstructor(clsArr);
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(objArr);
        } catch (Exception e) {
            df1.a(e, new StringBuilder("getDeclaredInstance: "), TAG);
            return null;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x0004 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x0007 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:24:0x0004 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    public static <T> T getField(Object obj, Class<T> cls, String str) {
        Object obj2;
        Class<?> cls2 = obj.getClass();
        while (cls2 != null) {
            try {
                Field declaredField = cls2.getDeclaredField(str);
                declaredField.setAccessible(true);
                obj2 = declaredField.get(obj);
            } catch (NoSuchFieldException unused) {
                cls2 = cls2.getSuperclass();
            } catch (Throwable unused2) {
                return null;
            }
            if (obj2 == null || !cls.isInstance(obj2)) {
                cls2 = cls2.getSuperclass();
            } else {
                obj = cls.cast(obj2);
                return obj;
            }
        }
        return null;
    }

    public static Object getInstance(String str, Class<?>[] clsArr, Object... objArr) {
        try {
            return Class.forName(str).getConstructor(clsArr).newInstance(objArr);
        } catch (Exception e) {
            df1.a(e, new StringBuilder("getInstance: "), TAG);
            return null;
        }
    }

    public static Object invoke(String str, Object obj, String str2, Class<?>[] clsArr, Object... objArr) {
        return invoke(Class.forName(str), obj, str2, clsArr, objArr);
    }

    public static Object invokeNoException(String str, Object obj, String str2, Class<?>[] clsArr, Object... objArr) {
        try {
            return invokeNoException(Class.forName(str), obj, str2, clsArr, objArr);
        } catch (ClassNotFoundException e) {
            Log.e(TAG, "invokeNoException: " + e.getMessage());
            return null;
        }
    }

    public static <T> void setField(Object obj, Class<T> cls, String str, Object obj2) {
        for (Class<?> cls2 = obj.getClass(); cls2 != null; cls2 = cls2.getSuperclass()) {
            try {
                Field declaredField = cls2.getDeclaredField(str);
                declaredField.setAccessible(true);
                declaredField.set(obj, obj2);
                return;
            } catch (NoSuchFieldException unused) {
            } catch (Throwable th) {
                Log.e(TAG, "setField: " + th.getMessage());
                return;
            }
        }
    }

    public static boolean checkIsType(String str, Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return checkIsType(Class.forName(str), obj);
        } catch (ClassNotFoundException e) {
            Log.e(TAG, "checkIsType: " + e.getMessage());
            return false;
        }
    }

    public static Object invoke(Class<?> cls, Object obj, String str, Class<?>[] clsArr, Object... objArr) {
        Method method = cls.getMethod(str, clsArr);
        method.setAccessible(true);
        return method.invoke(obj, objArr);
    }

    public static Object invokeNoException(Class<?> cls, Object obj, String str, Class<?>[] clsArr, Object... objArr) {
        try {
            return invoke(cls, obj, str, clsArr, objArr);
        } catch (Exception e) {
            df1.a(e, new StringBuilder("invokeNoException: "), TAG);
            return null;
        }
    }
}
