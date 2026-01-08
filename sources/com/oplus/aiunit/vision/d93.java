package com.oplus.aiunit.vision;

import java.util.Objects;

/* compiled from: CborTag.java */
/* loaded from: classes.dex */
public final class d93 extends z83 {
    public final long c;

    public d93(long j) {
        super(6, -1);
        this.c = j;
    }

    @Override // com.oplus.aiunit.vision.z83
    public final boolean equals(Object obj) {
        if (!(obj instanceof d93)) {
            return false;
        }
        d93 d93 = (d93) obj;
        if (!super.equals(obj) || this.c != d93.c) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.z83
    public final int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Long.valueOf(this.c));
    }

    public final String toString() {
        return tmc.a(new StringBuilder("Tag("), this.c, ")");
    }
}
