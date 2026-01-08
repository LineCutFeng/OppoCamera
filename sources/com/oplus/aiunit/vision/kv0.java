package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimState.kt */
/* loaded from: classes8.dex */
public final class kv0<T> {

    /* renamed from: a  reason: collision with root package name */
    public T f6478a;
    public T b;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Float */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Float */
    /* JADX WARN: Multi-variable type inference failed */
    public kv0(Float f, Float f2) {
        this.f6478a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kv0)) {
            return false;
        }
        kv0 kv0 = (kv0) obj;
        if (Intrinsics.areEqual(this.f6478a, kv0.f6478a) && Intrinsics.areEqual(this.b, kv0.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        T t = this.f6478a;
        int i2 = 0;
        if (t == null) {
            i = 0;
        } else {
            i = t.hashCode();
        }
        int i3 = i * 31;
        T t2 = this.b;
        if (t2 != null) {
            i2 = t2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimParam(start=");
        sb.append(this.f6478a);
        sb.append(", end=");
        return hsd.a(sb, this.b, ')');
    }
}
