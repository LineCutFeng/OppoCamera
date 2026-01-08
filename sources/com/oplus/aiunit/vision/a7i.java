package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: IProgressChanger.kt */
/* loaded from: classes9.dex */
public final class a7i<T> {

    /* renamed from: a  reason: collision with root package name */
    public final T f1817a;
    public final float b;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Boolean */
    /* JADX WARN: Multi-variable type inference failed */
    public a7i(Boolean bool, float f) {
        this.f1817a = bool;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a7i)) {
            return false;
        }
        a7i a7i = (a7i) obj;
        if (Intrinsics.areEqual(this.f1817a, a7i.f1817a) && Float.compare(this.b, a7i.b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        T t = this.f1817a;
        if (t == null) {
            i = 0;
        } else {
            i = t.hashCode();
        }
        return Float.hashCode(this.b) + (i * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressValue(target=");
        sb.append(this.f1817a);
        sb.append(", progress=");
        return tue.b(sb, this.b, ')');
    }
}
