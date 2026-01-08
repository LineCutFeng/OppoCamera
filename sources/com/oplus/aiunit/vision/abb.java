package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.j62;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ItemCacheKey.kt */
/* loaded from: classes8.dex */
public final class abb {

    /* renamed from: a  reason: collision with root package name */
    public final j62.a f1850a;
    public final int b;
    public final long c;
    public final int d;
    public final int e;

    public abb(j62.a aVar, int i, long j, int i2, int i3) {
        Intrinsics.checkNotNullParameter(aVar, "type");
        this.f1850a = aVar;
        this.b = i;
        this.c = j;
        this.d = i2;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof abb)) {
            return false;
        }
        abb abb = (abb) obj;
        if (Intrinsics.areEqual(this.f1850a, abb.f1850a) && this.b == abb.b && this.c == abb.c && this.d == abb.d && this.e == abb.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + l65.a(this.d, u8b.a(this.c, l65.a(this.b, this.f1850a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ItemKey{");
        sb.append(this.f1850a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        long j = this.c;
        sb.append(j);
        sb.append(", mediaId:");
        sb.append((int) j);
        sb.append(", blockInNode:");
        sb.append(this.d);
        sb.append(", idxInNode:");
        return kj1.a(sb, this.e, '}');
    }
}
