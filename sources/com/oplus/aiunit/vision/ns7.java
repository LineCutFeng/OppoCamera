package com.oplus.aiunit.vision;

/* compiled from: FeatureResultEntity.kt */
/* loaded from: classes8.dex */
public final class ns7 {

    /* renamed from: a  reason: collision with root package name */
    public final float f7746a;
    public final boolean b;
    public final int c;

    public ns7(float f, int i, boolean z) {
        this.f7746a = f;
        this.b = z;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ns7)) {
            return false;
        }
        ns7 ns7 = (ns7) obj;
        if (Float.compare(this.f7746a, ns7.f7746a) == 0 && this.b == ns7.b && this.c == ns7.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + rd5.a(this.b, Float.hashCode(this.f7746a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FeatureResultEntity(ratingAll=");
        sb.append(this.f7746a);
        sb.append(", isInVideo=");
        sb.append(this.b);
        sb.append(", tagId=");
        return kj1.a(sb, this.c, ')');
    }
}
