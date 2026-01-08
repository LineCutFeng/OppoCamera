package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: TranscoderRegistry.java */
/* loaded from: classes5.dex */
public final class nom {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f7687a = new ArrayList();

    /* compiled from: TranscoderRegistry.java */
    /* loaded from: classes5.dex */
    public static final class a<Z, R> {

        /* renamed from: a  reason: collision with root package name */
        public final Class<Z> f7688a;
        public final Class<R> b;
        public final dyi<Z, R> c;

        public a(@NonNull Class<Z> cls, @NonNull Class<R> cls2, @NonNull dyi<Z, R> dyi) {
            this.f7688a = cls;
            this.b = cls2;
            this.c = dyi;
        }
    }

    @NonNull
    public final synchronized ArrayList a(@NonNull Class cls, @NonNull Class cls2) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        Iterator it = this.f7687a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!aVar.f7688a.isAssignableFrom(cls) || !cls2.isAssignableFrom(aVar.b)) {
                z = false;
            } else {
                z = true;
            }
            if (z && !arrayList.contains(aVar.b)) {
                arrayList.add(aVar.b);
            }
        }
        return arrayList;
    }
}
