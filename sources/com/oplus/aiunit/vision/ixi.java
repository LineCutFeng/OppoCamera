package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: ResourceDecoderRegistry.java */
/* loaded from: classes5.dex */
public final class ixi {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f5670a = new ArrayList();
    public final HashMap b = new HashMap();

    /* compiled from: ResourceDecoderRegistry.java */
    /* loaded from: classes5.dex */
    public static class a<T, R> {

        /* renamed from: a  reason: collision with root package name */
        public final Class<T> f5671a;
        public final Class<R> b;
        public final hxi<T, R> c;

        public a(@NonNull Class<T> cls, @NonNull Class<R> cls2, hxi<T, R> hxi) {
            this.f5671a = cls;
            this.b = cls2;
            this.c = hxi;
        }
    }

    @NonNull
    public final synchronized List<a<?, ?>> a(@NonNull String str) {
        List<a<?, ?>> list;
        if (!this.f5670a.contains(str)) {
            this.f5670a.add(str);
        }
        list = (List) this.b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.b.put(str, list);
        }
        return list;
    }

    @NonNull
    public final synchronized ArrayList b(@NonNull Class cls, @NonNull Class cls2) {
        ArrayList arrayList;
        boolean z;
        arrayList = new ArrayList();
        Iterator it = this.f5670a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if (!aVar.f5671a.isAssignableFrom(cls) || !cls2.isAssignableFrom(aVar.b)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z && !arrayList.contains(aVar.b)) {
                        arrayList.add(aVar.b);
                    }
                }
            }
        }
        return arrayList;
    }
}
