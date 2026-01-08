package com.oplus.aiunit.vision;

/* compiled from: IqaQualityNode.kt */
/* loaded from: classes9.dex */
public final class vab {

    /* renamed from: a  reason: collision with root package name */
    public final int f11164a;
    public final float b;

    public vab(int i, float f) {
        this.f11164a = i;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        vab vab;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof vab) && this.f11164a == (vab = (vab) obj).f11164a && Float.compare(this.b, vab.b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Integer.hashCode(this.f11164a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IqaQualityNode(topLabelId=");
        sb.append(this.f11164a);
        sb.append(", avg=");
        return tue.b(sb, this.b, ')');
    }
}
