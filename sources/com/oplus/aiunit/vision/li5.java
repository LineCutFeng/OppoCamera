package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DiffResult.kt */
/* loaded from: classes9.dex */
public final class li5 {

    /* renamed from: a  reason: collision with root package name */
    public final long f6778a;
    public final long b;
    public final List<ki5> c;

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.ki5> */
    /* JADX WARN: Multi-variable type inference failed */
    public li5(long j, long j2, List<? extends ki5> list) {
        Intrinsics.checkNotNullParameter(list, "diffEvents");
        this.f6778a = j;
        this.b = j2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof li5)) {
            return false;
        }
        li5 li5 = (li5) obj;
        if (this.f6778a == li5.f6778a && this.b == li5.b && Intrinsics.areEqual(this.c, li5.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + u8b.a(this.b, Long.hashCode(this.f6778a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiffResult(oldVersion=");
        sb.append(this.f6778a);
        sb.append(", newVersion=");
        sb.append(this.b);
        sb.append(", diffEvents=");
        return irl.a(sb, this.c, ')');
    }
}
