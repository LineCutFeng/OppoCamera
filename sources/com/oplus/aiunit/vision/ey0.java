package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.j3a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreviewAnimationProperties.kt */
/* loaded from: classes9.dex */
public final class ey0<T> implements j3a<T> {

    /* renamed from: a  reason: collision with root package name */
    public final T f3889a;
    public final T b;
    public final T c;

    public ey0(T t, T t2, T t3) {
        this.f3889a = t;
        this.b = t2;
        this.c = t3;
    }

    @Override // com.oplus.aiunit.vision.j3a
    public final T a() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.j3a
    public final T b() {
        return this.f3889a;
    }

    @Override // com.oplus.aiunit.vision.j3a
    public final boolean c() {
        return j3a.a.a(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ey0)) {
            return false;
        }
        ey0 ey0 = (ey0) obj;
        if (Intrinsics.areEqual(this.f3889a, ey0.f3889a) && Intrinsics.areEqual(this.b, ey0.b) && Intrinsics.areEqual(this.c, ey0.c)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.j3a
    public final T getDefault() {
        return this.c;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 0;
        T t = this.f3889a;
        if (t == null) {
            i = 0;
        } else {
            i = t.hashCode();
        }
        int i4 = i * 31;
        T t2 = this.b;
        if (t2 == null) {
            i2 = 0;
        } else {
            i2 = t2.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        T t3 = this.c;
        if (t3 != null) {
            i3 = t3.hashCode();
        }
        return i5 + i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimationProperty(current=");
        sb.append(this.f3889a);
        sb.append(", final=");
        sb.append(this.b);
        sb.append(", default=");
        return hsd.a(sb, this.c, ')');
    }
}
