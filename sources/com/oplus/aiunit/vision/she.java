package com.oplus.aiunit.vision;

/* compiled from: OplusRational.java */
/* loaded from: classes9.dex */
public final class she {

    /* renamed from: a  reason: collision with root package name */
    public final long f9930a;
    public final long b;

    public she(long j, long j2) {
        if (j2 > 4294967295L || j > 4294967295L) {
            long j3 = j;
            long j4 = j2;
            while (j4 != 0) {
                long j5 = j3 % j4;
                j3 = j4;
                j4 = j5;
            }
            long abs = Math.abs(j3);
            this.f9930a = j / abs;
            this.b = j2 / abs;
            return;
        }
        this.f9930a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof she)) {
            return false;
        }
        she she = (she) obj;
        if (this.f9930a == she.f9930a && this.b == she.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public final String toString() {
        return this.f9930a + "/" + this.b;
    }
}
