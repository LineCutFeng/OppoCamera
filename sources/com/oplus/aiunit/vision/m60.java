package com.oplus.aiunit.vision;

/* compiled from: AiLightingParamsBean.kt */
/* loaded from: classes10.dex */
public final class m60 {

    /* renamed from: a  reason: collision with root package name */
    public final long f7055a;
    public final boolean b;

    public m60() {
        this(0, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m60)) {
            return false;
        }
        m60 m60 = (m60) obj;
        if (this.f7055a == m60.f7055a && this.b == m60.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Long.hashCode(this.f7055a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AiLightingParamsBean(timeout=");
        sb.append(this.f7055a);
        sb.append(", relightAgain=");
        return lg2.c(sb, this.b, ')');
    }

    public m60(long j, boolean z) {
        this.f7055a = j;
        this.b = z;
    }
}
