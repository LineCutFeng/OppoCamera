package com.oplus.aiunit.vision;

import com.platform.account.net.exception.ReflectException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

/* compiled from: Reflect.java */
/* loaded from: classes4.dex */
public final class tmi {

    /* renamed from: a  reason: collision with root package name */
    public final Object f10421a;
    public final boolean b = true;

    /* compiled from: Reflect.java */
    /* loaded from: classes4.dex */
    public static class a {
    }

    public tmi(Class<?> cls) {
        this.f10421a = cls;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean b(java.lang.reflect.Method r5, java.lang.Class[] r6) {
        /*
            java.lang.String r0 = r5.getName()
            java.lang.String r1 = "getDeviceName"
            boolean r0 = r0.equals(r1)
            r1 = 0
            if (r0 == 0) goto L_0x003c
            java.lang.Class[] r5 = r5.getParameterTypes()
            int r0 = r5.length
            int r2 = r6.length
            r3 = 1
            if (r0 != r2) goto L_0x0038
            r0 = r1
        L_0x0017:
            int r2 = r6.length
            if (r0 >= r2) goto L_0x0036
            r2 = r6[r0]
            java.lang.Class<com.oplus.aiunit.vision.tmi$a> r4 = com.oplus.aiunit.vision.tmi.a.class
            if (r2 != r4) goto L_0x0021
            goto L_0x0033
        L_0x0021:
            r2 = r5[r0]
            java.lang.Class r2 = e(r2)
            r4 = r6[r0]
            java.lang.Class r4 = e(r4)
            boolean r2 = r2.isAssignableFrom(r4)
            if (r2 == 0) goto L_0x0038
        L_0x0033:
            int r0 = r0 + 1
            goto L_0x0017
        L_0x0036:
            r5 = r3
            goto L_0x0039
        L_0x0038:
            r5 = r1
        L_0x0039:
            if (r5 == 0) goto L_0x003c
            r1 = r3
        L_0x003c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tmi.b(java.lang.reflect.Method, java.lang.Class[]):boolean");
    }

    public static tmi c(Object obj, Method method, Object... objArr) {
        if (method != null) {
            try {
                if ((!Modifier.isPublic(method.getModifiers()) || !Modifier.isPublic(method.getDeclaringClass().getModifiers())) && !method.isAccessible()) {
                    method.setAccessible(true);
                }
            } catch (Exception e) {
                throw new ReflectException(e);
            }
        }
        if (method.getReturnType() != Void.TYPE) {
            return new tmi(method.invoke(obj, objArr));
        }
        method.invoke(obj, objArr);
        return new tmi(obj);
    }

    public static Class<?> e(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        if (!cls.isPrimitive()) {
            return cls;
        }
        if (Boolean.TYPE == cls) {
            return Boolean.class;
        }
        if (Integer.TYPE == cls) {
            return Integer.class;
        }
        if (Long.TYPE == cls) {
            return Long.class;
        }
        if (Short.TYPE == cls) {
            return Short.class;
        }
        if (Byte.TYPE == cls) {
            return Byte.class;
        }
        if (Double.TYPE == cls) {
            return Double.class;
        }
        if (Float.TYPE == cls) {
            return Float.class;
        }
        if (Character.TYPE == cls) {
            return Character.class;
        }
        if (Void.TYPE == cls) {
            return Void.class;
        }
        return cls;
    }

    public final tmi a(Object... objArr) {
        Class<?> cls;
        Method declaredMethod;
        Class<?> cls2;
        String str = "getDeviceName";
        Object obj = this.f10421a;
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj2 = objArr[i];
            if (obj2 == null) {
                cls2 = a.class;
            } else {
                cls2 = obj2.getClass();
            }
            clsArr[i] = cls2;
        }
        try {
            try {
                if (this.b) {
                    cls = (Class) obj;
                } else {
                    cls = obj.getClass();
                }
                try {
                    declaredMethod = cls.getMethod(str, clsArr);
                } catch (NoSuchMethodException unused) {
                    while (true) {
                        try {
                            declaredMethod = cls.getDeclaredMethod(str, clsArr);
                            break;
                        } catch (NoSuchMethodException unused2) {
                            cls = cls.getSuperclass();
                            if (cls == null) {
                                throw new NoSuchMethodException();
                            }
                        }
                    }
                }
                return c(obj, declaredMethod, objArr);
            } catch (NoSuchMethodException e) {
                throw new ReflectException(e);
            }
        } catch (NoSuchMethodException unused3) {
            return c(obj, d(clsArr), objArr);
        }
    }

    public final Method d(Class[] clsArr) {
        Class<?> cls;
        Class<?> cls2;
        Object obj = this.f10421a;
        boolean z = this.b;
        if (z) {
            cls = (Class) obj;
        } else {
            cls = obj.getClass();
        }
        Method[] methods = cls.getMethods();
        for (Method method : methods) {
            if (b(method, clsArr)) {
                return method;
            }
        }
        do {
            Method[] declaredMethods = cls.getDeclaredMethods();
            for (Method method2 : declaredMethods) {
                if (b(method2, clsArr)) {
                    return method2;
                }
            }
            cls = cls.getSuperclass();
        } while (cls != null);
        StringBuilder sb = new StringBuilder("No similar method getDeviceName with params ");
        sb.append(Arrays.toString(clsArr));
        sb.append(" could be found on type ");
        if (z) {
            cls2 = (Class) obj;
        } else {
            cls2 = obj.getClass();
        }
        sb.append(cls2);
        sb.append(".");
        throw new NoSuchMethodException(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tmi)) {
            return false;
        }
        return this.f10421a.equals(((tmi) obj).f10421a);
    }

    public final int hashCode() {
        return this.f10421a.hashCode();
    }

    public final String toString() {
        return this.f10421a.toString();
    }

    public tmi(Object obj) {
        this.f10421a = obj;
    }
}
