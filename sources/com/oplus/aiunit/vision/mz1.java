package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BatchProcess.kt */
/* loaded from: classes10.dex */
public abstract class mz1<T> {

    /* renamed from: a  reason: collision with root package name */
    public final List<T> f7386a;
    public final int b;
    public boolean c;

    /* compiled from: BatchProcess.kt */
    /* loaded from: classes10.dex */
    public static final class a {
        @JvmStatic
        public static void a(List list, int i, Function1 function1) {
            boolean z;
            Intrinsics.checkNotNullParameter(function1, "batchMethod");
            List list2 = list;
            int i2 = 0;
            if (list2 == null || list2.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (list.size() > i) {
                    List b = b(0, i, list);
                    while (!b.isEmpty()) {
                        kg8.e("BatchProcess", "doPagination total size=" + list.size() + " pageItems.size=" + b.size(), null);
                        function1.invoke(b);
                        i2++;
                        b = b(i2, i, list);
                    }
                    return;
                }
                kg8.e("BatchProcess", "doPagination total size=" + list.size(), null);
                function1.invoke(list);
            }
        }

        @JvmStatic
        public static List b(int i, int i2, List list) {
            Intrinsics.checkNotNullParameter(list, "list");
            if (i2 <= 0) {
                i2 = 100;
            }
            int size = list.size();
            int i3 = i * i2;
            if (i3 >= size) {
                return CollectionsKt.emptyList();
            }
            if (size <= i2) {
                return list;
            }
            int i4 = (i + 1) * i2;
            if (i4 <= size) {
                size = i4;
            }
            ArrayList arrayList = new ArrayList();
            while (i3 < size) {
                arrayList.add(list.get(i3));
                i3++;
            }
            return arrayList;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends T> */
    /* JADX WARN: Multi-variable type inference failed */
    public mz1(List<? extends T> list, int i) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.f7386a = list;
        this.b = i <= 0 ? 100 : i;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r9v0, resolved type: com.oplus.aiunit.vision.mz1<T> */
    /* JADX WARN: Multi-variable type inference failed */
    public final List<T> a() {
        List<T> list = this.f7386a;
        if (list.isEmpty()) {
            kg8.e("BatchProcess", "process,empty", null);
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i = this.b;
        if (size > i) {
            int i2 = 0;
            List b = a.b(0, i, list);
            int i3 = 0;
            while (!b.isEmpty()) {
                if (this.c) {
                    return arrayList;
                }
                i2 += b.size();
                List b2 = b(b);
                if (!b2.isEmpty()) {
                    arrayList.addAll(b2);
                }
                i3++;
                b = a.b(i3, i, list);
            }
            kg8.e("BatchProcess", "process, mData.size=" + list.size() + ", count=" + i2, null);
        } else {
            arrayList.addAll(b(list));
        }
        return arrayList;
    }

    public abstract List<T> b(List<? extends T> list);
}
