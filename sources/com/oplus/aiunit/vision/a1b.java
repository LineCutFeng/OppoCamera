package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: IndividualImage.kt */
/* loaded from: classes9.dex */
public final class a1b {

    /* renamed from: a  reason: collision with root package name */
    public String f1749a;
    public String b;
    public long c;
    public long d;

    public a1b() {
        this(0);
    }

    public final long a() {
        return this.c;
    }

    public final long b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1b)) {
            return false;
        }
        a1b a1b = (a1b) obj;
        if (Intrinsics.areEqual(this.f1749a, a1b.f1749a) && Intrinsics.areEqual(this.b, a1b.b) && this.c == a1b.c && this.d == a1b.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        String str = this.f1749a;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = i * 31;
        String str2 = this.b;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return Long.hashCode(this.d) + u8b.a(this.c, (i3 + i2) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Image(\n            mime=");
        sb.append((Object) this.f1749a);
        sb.append(", semantic=");
        sb.append((Object) this.b);
        sb.append(", offset=");
        sb.append(this.c);
        sb.append(", size=");
        return tmc.a(sb, this.d, "\n            )");
    }

    public a1b(int i) {
        this.f1749a = null;
        this.b = null;
        this.c = 0;
        this.d = 0;
    }
}
