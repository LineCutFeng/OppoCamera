package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: LocationInfo.kt */
/* loaded from: classes10.dex */
public final class kyb {

    /* renamed from: a  reason: collision with root package name */
    public final String f6534a;
    public final String b;

    public kyb(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "path");
        this.f6534a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kyb)) {
            return false;
        }
        kyb kyb = (kyb) obj;
        if (Intrinsics.areEqual(this.f6534a, kyb.f6534a) && Intrinsics.areEqual(this.b, kyb.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f6534a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocationInfo(name=");
        sb.append(this.f6534a);
        sb.append(", path=");
        return q15.a(sb, this.b, ')');
    }
}
