package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ListItemInfo.kt */
/* loaded from: classes9.dex */
public final class wnb {

    /* renamed from: a  reason: collision with root package name */
    public final String f11781a;
    public final String b;
    public boolean c;
    public final String d;

    public wnb(String str, String str2, boolean z, String str3) {
        cx7.a(str, "title", str2, "description", str3, "key");
        this.f11781a = str;
        this.b = str2;
        this.c = z;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wnb)) {
            return false;
        }
        wnb wnb = (wnb) obj;
        if (Intrinsics.areEqual(this.f11781a, wnb.f11781a) && Intrinsics.areEqual(this.b, wnb.b) && this.c == wnb.c && Intrinsics.areEqual(this.d, wnb.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + rd5.a(this.c, nl.b(this.b, this.f11781a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListItemInfo(title=");
        sb.append(this.f11781a);
        sb.append(", description=");
        sb.append(this.b);
        sb.append(", isChecked=");
        sb.append(this.c);
        sb.append(", key=");
        return q15.a(sb, this.d, ')');
    }
}
