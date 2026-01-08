package com.oplus.aiunit.vision;

import android.os.Handler;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ClassMethodCache.kt */
@SourceDebugExtension({"SMAP\nClassMethodCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassMethodCache.kt\ncom/oplus/gallery/bus_lib/finders/ClassMethodCache\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n3792#2:39\n4307#2,2:40\n1620#3,3:42\n*S KotlinDebug\n*F\n+ 1 ClassMethodCache.kt\ncom/oplus/gallery/bus_lib/finders/ClassMethodCache\n*L\n29#1:39\n29#1:40,2\n31#1:42,3\n*E\n"})
/* loaded from: classes8.dex */
public final class wb3 {

    /* renamed from: a  reason: collision with root package name */
    public static final wb3 f11629a = new wb3();
    public static final HashMap<Class<?>, HashSet<g0d>> b = new HashMap<>();

    public final synchronized HashSet a(Class cls) {
        HashSet<g0d> hashSet;
        Intrinsics.checkNotNullParameter(cls, "clazz");
        hashSet = b.get(cls);
        if (hashSet == null) {
            Method[] declaredMethods = cls.getDeclaredMethods();
            Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
            ArrayList arrayList = new ArrayList();
            for (Method method : declaredMethods) {
                Handler handler = gh2.f4583a;
                Intrinsics.checkNotNull(method);
                if (gh2.a(method)) {
                    arrayList.add(method);
                }
            }
            hashSet = new HashSet<>();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Method method2 = (Method) it.next();
                Annotation annotation = method2.getAnnotation(ogl.class);
                Intrinsics.checkNotNull(annotation);
                ogl ogl = (ogl) annotation;
                Intrinsics.checkNotNull(method2);
                hashSet.add(new g0d(method2, ogl.supportSticky(), ogl.threadType()));
            }
            b.put(cls, hashSet);
        }
        return hashSet;
    }
}
