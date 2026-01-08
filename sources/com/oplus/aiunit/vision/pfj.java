package com.oplus.aiunit.vision;

/* compiled from: ParsingRecords.kt */
/* loaded from: classes8.dex */
public final class pfj {

    /* renamed from: a  reason: collision with root package name */
    public int f8487a;
    public int b;

    public pfj() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pfj)) {
            return false;
        }
        pfj pfj = (pfj) obj;
        if (this.f8487a == pfj.f8487a && this.b == pfj.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f8487a) * 31);
    }

    public final String toString() {
        return nx9.a("SceneRecord(width=", this.f8487a, ", height=", this.b, ")");
    }

    public pfj(int i) {
        this.f8487a = 0;
        this.b = 0;
    }
}
