package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: MultiClassKey.java */
/* loaded from: classes5.dex */
public final class fbd {

    /* renamed from: a  reason: collision with root package name */
    public Class<?> f4064a;
    public Class<?> b;
    public Class<?> c;

    public fbd() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fbd.class != obj.getClass()) {
            return false;
        }
        fbd fbd = (fbd) obj;
        if (this.f4064a.equals(fbd.f4064a) && this.b.equals(fbd.b) && l9n.b(this.c, fbd.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = (this.b.hashCode() + (this.f4064a.hashCode() * 31)) * 31;
        Class<?> cls = this.c;
        if (cls != null) {
            i = cls.hashCode();
        } else {
            i = 0;
        }
        return hashCode + i;
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.f4064a + ", second=" + this.b + '}';
    }

    public fbd(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        this.f4064a = cls;
        this.b = cls2;
        this.c = cls3;
    }
}
