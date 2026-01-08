package com.oplus.aiunit.vision;

import java.lang.reflect.InvocationTargetException;

/* compiled from: ManifestParser.java */
@Deprecated
/* loaded from: classes5.dex */
public final class n5c {
    public static y69 a(String str) {
        Class cls;
        Class cls2;
        Class cls3;
        Class cls4;
        try {
            try {
                Object newInstance = Class.forName(str).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                if (newInstance instanceof y69) {
                    return (y69) newInstance;
                }
                throw new RuntimeException(k35.a("Expected instanceof GlideModule, but found: ", newInstance));
            } catch (IllegalAccessException e) {
                b(cls2, e);
                throw null;
            } catch (InstantiationException e2) {
                b(cls, e2);
                throw null;
            } catch (NoSuchMethodException e3) {
                b(cls3, e3);
                throw null;
            } catch (InvocationTargetException e4) {
                b(cls4, e4);
                throw null;
            }
        } catch (ClassNotFoundException e5) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e5);
        }
    }

    public static void b(Class cls, ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException(bdj.b("Unable to instantiate GlideModule implementation for ", cls), reflectiveOperationException);
    }
}
