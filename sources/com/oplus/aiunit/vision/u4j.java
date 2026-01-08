package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.iu4;
import com.oplus.aiunit.vision.rg2;
import com.oplus.aiunit.vision.yv2;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* compiled from: Retrofit.java */
/* loaded from: classes3.dex */
public final class u4j {
    public final Call.Factory b;
    public final HttpUrl c;
    public final List<iu4.a> d;
    public final List<yv2.a> e;
    public final Executor f;

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f10640a = new ConcurrentHashMap();
    public final boolean g = false;

    /* compiled from: Retrofit.java */
    /* loaded from: classes3.dex */
    public class a implements InvocationHandler {

        /* renamed from: a  reason: collision with root package name */
        public final abh f10641a = abh.c;
        public final Object[] b = new Object[0];
        public final /* synthetic */ Class c;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(Class cls) {
            this.c = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            boolean z;
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (objArr == null) {
                objArr = this.b;
            }
            abh abh = this.f10641a;
            if (!abh.f1852a || !method.isDefault()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return abh.b(method, this.c, obj, objArr);
            }
            return u4j.this.c(method).a(objArr);
        }
    }

    /* compiled from: Retrofit.java */
    /* loaded from: classes3.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final abh f10642a;
        public Call.Factory b;
        public HttpUrl c;
        public final ArrayList d = new ArrayList();
        public final ArrayList e = new ArrayList();

        public b() {
            abh abh = abh.c;
            this.f10642a = abh;
        }

        public final void a(yv2.a aVar) {
            ArrayList arrayList = this.e;
            Objects.requireNonNull(aVar, "factory == null");
            arrayList.add(aVar);
        }

        public final void b(iu4.a aVar) {
            ArrayList arrayList = this.d;
            Objects.requireNonNull(aVar, "factory == null");
            arrayList.add(aVar);
        }

        public final void c(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            HttpUrl httpUrl = HttpUrl.get(str);
            Objects.requireNonNull(httpUrl, "baseUrl == null");
            List<String> pathSegments = httpUrl.pathSegments();
            if ("".equals(pathSegments.get(pathSegments.size() - 1))) {
                this.c = httpUrl;
                return;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + httpUrl);
        }

        public final u4j d() {
            List list;
            List list2;
            if (this.c != null) {
                Call.Factory factory = this.b;
                if (factory == null) {
                    factory = new OkHttpClient();
                }
                abh abh = this.f10642a;
                Executor a2 = abh.a();
                ArrayList arrayList = new ArrayList(this.e);
                abh.getClass();
                p95 p95 = new p95(a2);
                boolean z = abh.f1852a;
                if (z) {
                    list = Arrays.asList(en4.f3765a, p95);
                } else {
                    list = Collections.singletonList(p95);
                }
                arrayList.addAll(list);
                ArrayList arrayList2 = this.d;
                ArrayList arrayList3 = new ArrayList(arrayList2.size() + 1 + (z ? 1 : 0));
                arrayList3.add(new rg2());
                arrayList3.addAll(arrayList2);
                if (z) {
                    list2 = Collections.singletonList(tie.f10362a);
                } else {
                    list2 = Collections.emptyList();
                }
                arrayList3.addAll(list2);
                return new u4j(factory, this.c, Collections.unmodifiableList(arrayList3), Collections.unmodifiableList(arrayList), a2);
            }
            throw new IllegalStateException("Base URL required.");
        }

        public final void e(OkHttpClient okHttpClient) {
            Objects.requireNonNull(okHttpClient, "client == null");
            this.b = okHttpClient;
        }
    }

    public u4j(Call.Factory factory, HttpUrl httpUrl, List list, List list2, Executor executor) {
        this.b = factory;
        this.c = httpUrl;
        this.d = list;
        this.e = list2;
        this.f = executor;
    }

    public final yv2<?, ?> a(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List<yv2.a> list = this.e;
        int indexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i = indexOf; i < size; i++) {
            yv2<?, ?> yv2 = list.get(i).get(type, annotationArr, this);
            if (yv2 != null) {
                return yv2;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n");
        sb.append("  Tried:");
        int size2 = list.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(list.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public final <T> T b(Class<T> cls) {
        boolean z;
        if (cls.isInterface()) {
            ArrayDeque arrayDeque = new ArrayDeque(1);
            arrayDeque.add(cls);
            while (!arrayDeque.isEmpty()) {
                Class<T> cls2 = (Class) arrayDeque.removeFirst();
                if (cls2.getTypeParameters().length != 0) {
                    StringBuilder sb = new StringBuilder("Type parameters are unsupported on ");
                    sb.append(cls2.getName());
                    if (cls2 != cls) {
                        sb.append(" which is an interface of ");
                        sb.append(cls.getName());
                    }
                    throw new IllegalArgumentException(sb.toString());
                }
                Collections.addAll(arrayDeque, cls2.getInterfaces());
            }
            if (this.g) {
                abh abh = abh.c;
                Method[] declaredMethods = cls.getDeclaredMethods();
                for (Method method : declaredMethods) {
                    if (!abh.f1852a || !method.isDefault()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z && !Modifier.isStatic(method.getModifiers())) {
                        c(method);
                    }
                }
            }
            return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(cls));
        }
        throw new IllegalArgumentException("API declarations must be interfaces.");
    }

    public final izj<?> c(Method method) {
        izj<?> izj;
        izj<?> izj2 = (izj) this.f10640a.get(method);
        if (izj2 != null) {
            return izj2;
        }
        synchronized (this.f10640a) {
            izj = (izj) this.f10640a.get(method);
            if (izj == null) {
                izj = izj.b(this, method);
                this.f10640a.put(method, izj);
            }
        }
        return izj;
    }

    public final <T> iu4<T, RequestBody> d(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        List<iu4.a> list = this.d;
        int indexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i = indexOf; i < size; i++) {
            iu4<T, RequestBody> iu4 = (iu4<T, RequestBody>) list.get(i).requestBodyConverter(type, annotationArr, annotationArr2, this);
            if (iu4 != null) {
                return iu4;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(list.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public final <T> iu4<ResponseBody, T> e(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List<iu4.a> list = this.d;
        int indexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i = indexOf; i < size; i++) {
            iu4<ResponseBody, T> iu4 = (iu4<ResponseBody, T>) list.get(i).responseBodyConverter(type, annotationArr, this);
            if (iu4 != null) {
                return iu4;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n");
        sb.append("  Tried:");
        int size2 = list.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(list.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public final <T> iu4<T, String> f(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        List<iu4.a> list = this.d;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            iu4<T, String> iu4 = (iu4<T, String>) list.get(i).stringConverter(type, annotationArr, this);
            if (iu4 != null) {
                return iu4;
            }
        }
        return rg2.d.f9462a;
    }
}
