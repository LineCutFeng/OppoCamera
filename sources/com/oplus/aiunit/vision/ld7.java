package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: TaskConfigStrategy.kt */
/* loaded from: classes9.dex */
public final class ld7 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f6716a;
    public final int b;
    public final String c;

    public ld7() {
        this(false, null, 7);
    }

    public final boolean equals(Object obj) {
        ld7 ld7;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ld7) && this.f6716a == (ld7 = (ld7) obj).f6716a && this.b == ld7.b && Intrinsics.areEqual(this.c, ld7.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + l65.a(this.b, Boolean.hashCode(this.f6716a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExecutorConfig(hasPrivateExecutor=");
        sb.append(this.f6716a);
        sb.append(", threadCount=");
        sb.append(this.b);
        sb.append(", executorOwner=");
        return q15.a(sb, this.c, ')');
    }

    public ld7(boolean z, String str, int i) {
        int i2 = 0;
        z = (i & 1) != 0 ? false : z;
        i2 = (i & 2) != 0 ? 1 : i2;
        str = (i & 4) != 0 ? "" : str;
        Intrinsics.checkNotNullParameter(str, "executorOwner");
        this.f6716a = z;
        this.b = i2;
        this.c = str;
    }
}
