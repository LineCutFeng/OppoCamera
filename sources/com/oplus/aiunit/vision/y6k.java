package com.oplus.aiunit.vision;

/* compiled from: EventBus.kt */
/* loaded from: classes8.dex */
public final class y6k {

    /* renamed from: a  reason: collision with root package name */
    public final int f12432a;

    public y6k(int i) {
        this.f12432a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof y6k) && this.f12432a == ((y6k) obj).f12432a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12432a);
    }

    public final String toString() {
        return kj1.a(new StringBuilder("ShareExitEvent(resultCode="), this.f12432a, ')');
    }
}
