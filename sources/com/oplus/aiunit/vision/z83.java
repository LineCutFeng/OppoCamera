package com.oplus.aiunit.vision;

import java.util.Objects;

/* compiled from: CborObject.java */
/* loaded from: classes.dex */
public abstract class z83 {

    /* renamed from: a  reason: collision with root package name */
    public final int f12880a;
    public long b;

    public z83(int i, long j) {
        this.f12880a = i;
        a(j);
    }

    public final void a(long j) {
        boolean z;
        if (j < -1 || j > 2147483647L) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.b = j;
            return;
        }
        throw new IllegalArgumentException("the given tag value is considered invalid.");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof z83)) {
            return false;
        }
        z83 z83 = (z83) obj;
        if (this.b == z83.b && this.f12880a == z83.f12880a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f12880a), Long.valueOf(this.b));
    }
}
