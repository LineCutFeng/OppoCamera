package com.oplus.aiunit.vision;

import com.oplus.tblplayer.misc.IMediaFormat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PriorityScheduler.kt */
/* loaded from: classes10.dex */
public final class s0m {

    /* renamed from: a  reason: collision with root package name */
    public final String f9715a;
    public final int b;
    public final int c;
    public final int d;

    public s0m() {
        this(null, 0, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0m)) {
            return false;
        }
        s0m s0m = (s0m) obj;
        if (Intrinsics.areEqual(this.f9715a, s0m.f9715a) && this.b == s0m.b && this.c == s0m.c && this.d == s0m.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + l65.a(this.c, l65.a(this.b, this.f9715a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ThreadPoolConfig(threadName=");
        sb.append(this.f9715a);
        sb.append(", corePoolCount=");
        sb.append(this.b);
        sb.append(", maxPoolCount=");
        sb.append(this.c);
        sb.append(", priority=");
        return kj1.a(sb, this.d, ')');
    }

    public s0m(String str, int i, int i2) {
        str = (i2 & 1) != 0 ? IMediaFormat.KEY_PRIORITY : str;
        i = (i2 & 2) != 0 ? ((Number) tgc.f(Integer.valueOf(Runtime.getRuntime().availableProcessors() - 2), 5, 8)).intValue() : i;
        int i3 = 0;
        int i4 = (i2 & 4) != 0 ? i : 0;
        i3 = (i2 & 8) != 0 ? 10 : i3;
        Intrinsics.checkNotNullParameter(str, "threadName");
        this.f9715a = str;
        this.b = i;
        this.c = i4;
        this.d = i3;
    }
}
