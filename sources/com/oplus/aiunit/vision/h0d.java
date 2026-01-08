package com.oplus.aiunit.vision;

import java.lang.reflect.Method;
import java.util.Comparator;

/* compiled from: MethodSorter.java */
/* loaded from: classes3.dex */
public final class h0d {

    /* renamed from: a  reason: collision with root package name */
    public static final a f4879a = new a();
    public static final b b = new b();

    /* compiled from: MethodSorter.java */
    /* loaded from: classes3.dex */
    public static class a implements Comparator<Method> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(Method method, Method method2) {
            Method method3 = method;
            Method method4 = method2;
            int hashCode = method3.getName().hashCode();
            int hashCode2 = method4.getName().hashCode();
            if (hashCode == hashCode2) {
                int compareTo = method3.getName().compareTo(method4.getName());
                if (compareTo != 0) {
                    return compareTo;
                }
                return method3.toString().compareTo(method4.toString());
            } else if (hashCode < hashCode2) {
                return -1;
            } else {
                return 1;
            }
        }
    }

    /* compiled from: MethodSorter.java */
    /* loaded from: classes3.dex */
    public static class b implements Comparator<Method> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(Method method, Method method2) {
            Method method3 = method;
            Method method4 = method2;
            int compareTo = method3.getName().compareTo(method4.getName());
            if (compareTo != 0) {
                return compareTo;
            }
            return method3.toString().compareTo(method4.toString());
        }
    }
}
