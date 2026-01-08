package com.oplus.aiunit.vision;

/* compiled from: VVMBusBroker.kt */
/* loaded from: classes9.dex */
public final class zf2 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f12968a;

    public zf2() {
        this(false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof zf2) && this.f12968a == ((zf2) obj).f12968a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f12968a);
    }

    public final String toString() {
        return lg2.c(new StringBuilder("BrokerConfig(allowTopicReuse="), this.f12968a, ')');
    }

    public zf2(boolean z) {
        this.f12968a = z;
    }
}
