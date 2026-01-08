package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collection;
import javolution.context.LogContext;
import javolution.text.TextBuilder;
import javolution.util.FastComparator;
import javolution.util.FastMap;
import javolution.util.FastSet;
import okhttp3.HttpUrl;

/* compiled from: Reflection.java */
/* loaded from: classes4.dex */
public abstract class wmi {

    /* renamed from: a  reason: collision with root package name */
    public static volatile c f11764a = new c();
    public static final Object[] b = new Object[0];

    /* compiled from: Reflection.java */
    /* loaded from: classes4.dex */
    public static class a extends br4 {
        public a() {
            super(c.class);
        }
    }

    /* compiled from: Reflection.java */
    /* loaded from: classes4.dex */
    public interface b {
    }

    /* compiled from: Reflection.java */
    /* loaded from: classes4.dex */
    public static final class c extends wmi {
        public final FastMap c = new FastMap().shared();
        public final Collection d = new FastSet().shared();
        public final FastMap e = new FastMap().shared().setKeyComparator(FastComparator.LEXICAL);

        /* compiled from: Reflection.java */
        /* loaded from: classes4.dex */
        public static abstract class a implements b {

            /* renamed from: a  reason: collision with root package name */
            public final Class[] f11765a;

            public a(Class[] clsArr) {
                this.f11765a = clsArr;
            }

            public abstract Object a(Object[] objArr);
        }

        /* compiled from: Reflection.java */
        /* loaded from: classes4.dex */
        public static abstract class b implements d {

            /* renamed from: a  reason: collision with root package name */
            public final Class[] f11766a;

            public b(Class[] clsArr) {
                this.f11766a = clsArr;
            }

            public abstract Object a(Object obj, Object[] objArr);

            public final Object b(Object obj) {
                Class[] clsArr = this.f11766a;
                if (clsArr.length == 0) {
                    return a(obj, wmi.b);
                }
                throw new IllegalArgumentException("Expected number of parameters is " + clsArr.length);
            }

            public final Object c(Object obj, Object obj2) {
                Class[] clsArr = this.f11766a;
                if (clsArr.length == 1) {
                    return a(obj, new Object[]{obj2});
                }
                throw new IllegalArgumentException("Expected number of parameters is " + clsArr.length);
            }
        }

        /* compiled from: Reflection.java */
        /* renamed from: com.oplus.aiunit.vision.wmi$c$c  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public final class C0539c extends a {
            public final Constructor b;
            public final String c = "junit.framework.AssertionFailedError(String)";

            public C0539c(Constructor constructor) {
                super(constructor.getParameterTypes());
                this.b = constructor;
            }

            @Override // com.oplus.aiunit.vision.wmi.c.a
            public final Object a(Object[] objArr) {
                String str = this.c;
                try {
                    return this.b.newInstance(objArr);
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(if3.a("Illegal access error for ", str, " constructor"), e);
                } catch (InstantiationException e2) {
                    throw new RuntimeException(if3.a("Instantiation error for ", str, " constructor"), e2);
                } catch (InvocationTargetException e3) {
                    if (e3.getCause() instanceof RuntimeException) {
                        throw ((RuntimeException) e3.getCause());
                    }
                    throw new RuntimeException(if3.a("Invocation exception  for ", str, " constructor"), (InvocationTargetException) e3.getCause());
                }
            }

            public final String toString() {
                return vdo.a(new StringBuilder(), this.c, " constructor");
            }
        }

        /* compiled from: Reflection.java */
        /* loaded from: classes4.dex */
        public final class d extends b {
            public final Method b;
            public final String c;

            public d(Method method, String str) {
                super(method.getParameterTypes());
                this.b = method;
                this.c = str;
            }

            @Override // com.oplus.aiunit.vision.wmi.c.b
            public final Object a(Object obj, Object[] objArr) {
                String str = this.c;
                try {
                    return this.b.invoke(obj, objArr);
                } catch (IllegalAccessException unused) {
                    throw new IllegalAccessError(if3.a("Illegal access error for ", str, " method"));
                } catch (InvocationTargetException e) {
                    if (e.getCause() instanceof RuntimeException) {
                        throw ((RuntimeException) e.getCause());
                    }
                    throw new RuntimeException(if3.a("Invocation exception for ", str, " method"), (InvocationTargetException) e.getCause());
                }
            }

            public final String toString() {
                return vdo.a(new StringBuilder(), this.c, " method");
            }
        }

        public static String e(String str) {
            if (str.equals("boolean")) {
                return "Z";
            }
            if (str.equals("byte")) {
                return "B";
            }
            if (str.equals("char")) {
                return "C";
            }
            if (str.equals("short")) {
                return ExifInterface.LATITUDE_SOUTH;
            }
            if (str.equals("int")) {
                return "I";
            }
            if (str.equals(PluginConfig.XML_TAG_LONG)) {
                return "J";
            }
            if (str.equals("float")) {
                return Const.IPU_FILTER_RANG_TYPE_DEFAULT;
            }
            if (str.equals(PluginConfig.XML_TAG_DOUBLE)) {
                return "D";
            }
            return if3.a("L", str, Constants.DataMigration.SPLIT_TAG);
        }

        @Override // com.oplus.aiunit.vision.wmi
        public final Class a(CharSequence charSequence) {
            FastMap fastMap = this.e;
            Class<?> cls = (Class) fastMap.get(charSequence);
            if (cls == null) {
                String obj = charSequence.toString();
                try {
                    cls = Class.forName(obj);
                } catch (ClassNotFoundException unused) {
                    cls = null;
                    for (ClassLoader classLoader : this.d) {
                        try {
                            cls = Class.forName(obj, true, classLoader);
                        } catch (ClassNotFoundException unused2) {
                        }
                    }
                }
                if (cls != null) {
                    fastMap.put(obj, cls);
                }
            }
            return cls;
        }

        public final Class c(String str) {
            int indexOf = str.indexOf(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            if (indexOf >= 0) {
                if (str.indexOf("[][]") < 0) {
                    return b("[" + e(str.substring(0, indexOf)));
                } else if (str.indexOf("[][][]") < 0) {
                    return b("[[" + e(str.substring(0, indexOf)));
                } else if (str.indexOf("[][][][]") < 0) {
                    return b("[[[" + e(str.substring(0, indexOf)));
                } else {
                    throw new UnsupportedOperationException("The maximum array dimension is 3");
                }
            } else if (str.equals("boolean")) {
                return Boolean.TYPE;
            } else {
                if (str.equals("byte")) {
                    return Byte.TYPE;
                }
                if (str.equals("char")) {
                    return Character.TYPE;
                }
                if (str.equals("short")) {
                    return Short.TYPE;
                }
                if (str.equals("int")) {
                    return Integer.TYPE;
                }
                if (str.equals(PluginConfig.XML_TAG_LONG)) {
                    return Long.TYPE;
                }
                if (str.equals("float")) {
                    return Float.TYPE;
                }
                if (str.equals(PluginConfig.XML_TAG_DOUBLE)) {
                    return Double.TYPE;
                }
                return b(str);
            }
        }

        public final Class[] d(String str) {
            String trim = str.trim();
            if (trim.length() == 0) {
                return new Class[0];
            }
            int i = 0;
            int i2 = 0;
            while (true) {
                int indexOf = trim.indexOf(44, i);
                int i3 = indexOf + 1;
                if (indexOf < 0) {
                    break;
                }
                i2++;
                i = i3;
            }
            Class[] clsArr = new Class[i2 + 1];
            int i4 = 0;
            for (int i5 = 0; i5 < i2; i5++) {
                int indexOf2 = trim.indexOf(44, i4);
                Class c = c(trim.substring(i4, indexOf2).trim());
                clsArr[i5] = c;
                if (c == null) {
                    return null;
                }
                i4 = indexOf2 + 1;
            }
            Class c2 = c(trim.substring(i4).trim());
            clsArr[i2] = c2;
            if (c2 == null) {
                return null;
            }
            return clsArr;
        }

        public final Object f(Class cls, Class cls2, boolean z) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
            } catch (ClassNotFoundException e) {
                LogContext.error((Throwable) e);
            }
            return g(cls, cls2, z);
        }

        public final Object g(Class cls, Class cls2, boolean z) {
            Object obj;
            FastMap fastMap = (FastMap) this.c.get(cls);
            if (!(fastMap == null || (obj = fastMap.get(cls2)) == null)) {
                return obj;
            }
            if (!z) {
                return null;
            }
            for (Class<?> cls3 : cls.getInterfaces()) {
                Object g = g(cls3, cls2, false);
                if (g != null) {
                    return g;
                }
            }
            Class superclass = cls.getSuperclass();
            if (superclass != null) {
                return g(superclass, cls2, z);
            }
            return null;
        }

        public final d h(String str) {
            int indexOf = str.indexOf(40) + 1;
            if (indexOf >= 0) {
                int indexOf2 = str.indexOf(41);
                if (indexOf2 >= 0) {
                    int lastIndexOf = str.substring(0, indexOf).lastIndexOf(46) + 1;
                    try {
                        Class b2 = b(str.substring(0, lastIndexOf - 1));
                        if (b2 == null) {
                            return null;
                        }
                        String substring = str.substring(lastIndexOf, indexOf - 1);
                        Class<?>[] d2 = d(str.substring(indexOf, indexOf2));
                        if (d2 == null) {
                            return null;
                        }
                        return new d(b2.getMethod(substring, d2), str);
                    } catch (Throwable unused) {
                        LogContext.warning((CharSequence) "Reflection not supported (Reflection.getMethod(String)");
                        return null;
                    }
                } else {
                    throw new IllegalArgumentException("Parenthesis ')' not found");
                }
            } else {
                throw new IllegalArgumentException("Parenthesis '(' not found");
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0030, code lost:
            r1 = new javolution.util.FastMap();
            r3.c.put(r5, r1);
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void i(java.lang.Object r4, java.lang.Class r5, java.lang.Class r6) {
            /*
                r3 = this;
                java.lang.String r0 = "Field of type "
                monitor-enter(r5)
                javolution.util.FastMap r1 = r3.c     // Catch: all -> 0x003f
                java.lang.Object r1 = r1.get(r5)     // Catch: all -> 0x003f
                javolution.util.FastMap r1 = (javolution.util.FastMap) r1     // Catch: all -> 0x003f
                if (r1 == 0) goto L_0x002e
                boolean r2 = r1.containsKey(r6)     // Catch: all -> 0x003f
                if (r2 != 0) goto L_0x0014
                goto L_0x002e
            L_0x0014:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch: all -> 0x003f
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x003f
                r4.<init>(r0)     // Catch: all -> 0x003f
                r4.append(r6)     // Catch: all -> 0x003f
                java.lang.String r6 = " already attached to class "
                r4.append(r6)     // Catch: all -> 0x003f
                r4.append(r5)     // Catch: all -> 0x003f
                java.lang.String r4 = r4.toString()     // Catch: all -> 0x003f
                r3.<init>(r4)     // Catch: all -> 0x003f
                throw r3     // Catch: all -> 0x003f
            L_0x002e:
                if (r1 != 0) goto L_0x003a
                javolution.util.FastMap r1 = new javolution.util.FastMap     // Catch: all -> 0x003f
                r1.<init>()     // Catch: all -> 0x003f
                javolution.util.FastMap r3 = r3.c     // Catch: all -> 0x003f
                r3.put(r5, r1)     // Catch: all -> 0x003f
            L_0x003a:
                r1.put(r6, r4)     // Catch: all -> 0x003f
                monitor-exit(r5)     // Catch: all -> 0x003f
                return
            L_0x003f:
                r3 = move-exception
                monitor-exit(r5)     // Catch: all -> 0x003f
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wmi.c.i(java.lang.Object, java.lang.Class, java.lang.Class):void");
        }
    }

    /* compiled from: Reflection.java */
    /* loaded from: classes4.dex */
    public interface d {
    }

    static {
        new a();
    }

    public abstract Class a(CharSequence charSequence);

    public final Class b(String str) {
        if (str instanceof CharSequence) {
            return a(str);
        }
        TextBuilder newInstance = TextBuilder.newInstance();
        try {
            newInstance.append(str);
            return a(newInstance);
        } finally {
            TextBuilder.recycle(newInstance);
        }
    }
}
