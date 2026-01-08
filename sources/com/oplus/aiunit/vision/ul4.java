package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GslbHandler.kt */
/* loaded from: classes6.dex */
public final class ul4 {

    /* renamed from: a  reason: collision with root package name */
    public final int f10847a;
    public final long b;
    public final List<String> c;

    public ul4(int i, long j, List<String> list) {
        this.f10847a = i;
        this.b = j;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        ul4 ul4;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ul4) || this.f10847a != (ul4 = (ul4) obj).f10847a || this.b != ul4.b || !Intrinsics.areEqual(this.c, ul4.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        long j = this.b;
        int i2 = ((this.f10847a * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<String> list = this.c;
        if (list != null) {
            i = list.hashCode();
        } else {
            i = 0;
        }
        return i2 + i;
    }

    public final String toString() {
        return "CommandInfo(cmd=" + this.f10847a + ", version=" + this.b + ", args=" + this.c + ")";
    }
}
