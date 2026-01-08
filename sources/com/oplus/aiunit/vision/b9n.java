package com.oplus.aiunit.vision;

/* compiled from: EventBus.kt */
/* loaded from: classes8.dex */
public final class b9n {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f2272a;

    public b9n(boolean z) {
        this.f2272a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof b9n) && this.f2272a == ((b9n) obj).f2272a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2272a);
    }

    public final String toString() {
        return lg2.c(new StringBuilder("UserOpPermittedEvent(isOpPermitted="), this.f2272a, ')');
    }
}
