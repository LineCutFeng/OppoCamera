package com.oplus.aiunit.vision;

import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LabelBean.kt */
/* loaded from: classes9.dex */
public final class ihb {

    /* renamed from: a  reason: collision with root package name */
    public final int f5499a;
    public final String b;
    public String c;
    public int d;

    public ihb(int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "label");
        Intrinsics.checkNotNullParameter(str2, "displayName");
        this.f5499a = i;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof ihb) && this.f5499a == ((ihb) obj).f5499a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.b) + (Objects.hashCode(Integer.valueOf(this.f5499a)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LabelBean(labelId=");
        sb.append(this.f5499a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", displayName=");
        return q15.a(sb, this.c, ')');
    }
}
