package com.oplus.aiunit.vision;

/* compiled from: LocalHdrInfoStruct.kt */
/* loaded from: classes9.dex */
public final class qvb {

    /* renamed from: a  reason: collision with root package name */
    public float f9184a;
    public float b;
    public float c;
    public float d;

    public qvb() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qvb)) {
            return false;
        }
        qvb qvb = (qvb) obj;
        if (Float.compare(this.f9184a, qvb.f9184a) == 0 && Float.compare(this.b, qvb.b) == 0 && Float.compare(this.c, qvb.c) == 0 && Float.compare(this.d, qvb.d) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + ym4.a(this.c, ym4.a(this.b, Float.hashCode(this.f9184a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocalHdrInfoData(version=");
        sb.append(this.f9184a);
        sb.append(", length=");
        sb.append(this.b);
        sb.append(", metaSize=");
        sb.append(this.c);
        sb.append(", offset=");
        return tue.b(sb, this.d, ')');
    }

    public qvb(int i) {
        this.f9184a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
    }
}
