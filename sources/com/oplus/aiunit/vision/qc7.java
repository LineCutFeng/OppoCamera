package com.oplus.aiunit.vision;

/* compiled from: EventTimer.kt */
/* loaded from: classes11.dex */
public final class qc7 {

    /* renamed from: a  reason: collision with root package name */
    public long f8921a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qc7)) {
            return false;
        }
        qc7 qc7 = (qc7) obj;
        qc7.getClass();
        if (this.f8921a == qc7.f8921a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8921a) + (Long.hashCode(0) * 31);
    }

    public final String toString() {
        return tmc.a(new StringBuilder("EventTimer(startTime=0, endTime="), this.f8921a, ")");
    }
}
