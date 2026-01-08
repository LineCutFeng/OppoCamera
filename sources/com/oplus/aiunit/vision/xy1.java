package com.oplus.aiunit.vision;

import android.util.SparseArray;

/* compiled from: BasicBaseObject.java */
/* loaded from: classes9.dex */
public abstract class xy1 extends az1 implements ls1 {
    public final SparseArray<a> r = new SparseArray<>();

    /* compiled from: BasicBaseObject.java */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public volatile boolean f12318a;
        public final m7i<?> b;
        public int c;
        public volatile Object d;
        public int e;

        public a(m7i<?> m7i) {
            this.b = m7i;
        }
    }

    public xy1() {
        new SparseArray();
    }

    public abstract <TValue> TValue b(m7i<TValue> m7i);

    public final boolean c(a aVar, Object obj, Object obj2) {
        boolean z;
        if (obj != null) {
            z = !obj.equals(obj2);
        } else if (obj2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        aVar.e++;
        aVar.c++;
        try {
            aVar.getClass();
            return true;
        } finally {
            aVar.c--;
        }
    }
}
