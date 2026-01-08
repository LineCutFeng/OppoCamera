package com.oplus.aiunit.vision;

/* compiled from: AIFuncPermissionObserver.kt */
/* loaded from: classes10.dex */
public final class hc {

    /* renamed from: a  reason: collision with root package name */
    public final int f5011a;
    public final int b;

    public hc(int i, int i2) {
        this.f5011a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        hc hcVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof hc) && this.f5011a == (hcVar = (hc) obj).f5011a && this.b == hcVar.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f5011a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AIFuncPermissionResId(privacyPermissionId=");
        sb.append(this.f5011a);
        sb.append(", networkPermissionId=");
        return kj1.a(sb, this.b, ')');
    }
}
