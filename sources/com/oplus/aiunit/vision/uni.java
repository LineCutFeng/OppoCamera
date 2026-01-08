package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: RelationShip.kt */
/* loaded from: classes8.dex */
public final class uni {

    /* renamed from: a  reason: collision with root package name */
    public final String f10899a;
    public final int b;

    public uni(String str, int i) {
        this.f10899a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uni)) {
            return false;
        }
        uni uni = (uni) obj;
        if (Intrinsics.areEqual(this.f10899a, uni.f10899a) && this.b == uni.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        String str = this.f10899a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return Integer.hashCode(this.b) + (i * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelationShip(customRelation=");
        sb.append(this.f10899a);
        sb.append(", relationType=");
        return kj1.a(sb, this.b, ')');
    }
}
