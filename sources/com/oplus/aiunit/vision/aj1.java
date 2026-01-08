package com.oplus.aiunit.vision;

/* compiled from: IBaseBRComponent.kt */
/* loaded from: classes9.dex */
public final class aj1 {

    /* renamed from: a  reason: collision with root package name */
    public final long f1949a;
    public final int b;

    public aj1(long j, int i) {
        this.f1949a = j;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aj1)) {
            return false;
        }
        aj1 aj1 = (aj1) obj;
        if (this.f1949a == aj1.f1949a && this.b == aj1.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Long.hashCode(this.f1949a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BRComponentInfo(previewSize=");
        sb.append(this.f1949a);
        sb.append(", previewCount=");
        return kj1.a(sb, this.b, ')');
    }
}
