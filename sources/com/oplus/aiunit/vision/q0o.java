package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkTypeGroupData.kt */
/* loaded from: classes10.dex */
public final class q0o {

    /* renamed from: a  reason: collision with root package name */
    public final String f8772a;
    public final String b;
    public final CharSequence c;
    public final List<pzn> d;

    public q0o(String str, String str2, CharSequence charSequence, List<pzn> list) {
        Intrinsics.checkNotNullParameter(list, "styles");
        this.f8772a = str;
        this.b = str2;
        this.c = charSequence;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0o)) {
            return false;
        }
        q0o q0o = (q0o) obj;
        if (Intrinsics.areEqual(this.f8772a, q0o.f8772a) && Intrinsics.areEqual(this.b, q0o.b) && Intrinsics.areEqual(this.c, q0o.c) && Intrinsics.areEqual(this.d, q0o.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 0;
        String str = this.f8772a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i4 = i * 31;
        String str2 = this.b;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            i3 = charSequence.hashCode();
        }
        return this.d.hashCode() + ((i5 + i3) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatermarkTypeGroupData(seriesId=");
        sb.append(this.f8772a);
        sb.append(", buttonId=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append((Object) this.c);
        sb.append(", styles=");
        return irl.a(sb, this.d, ')');
    }

    public q0o() {
        this("", "", null, new ArrayList());
    }
}
