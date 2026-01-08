package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: BreakpadUtil.kt */
/* loaded from: classes7.dex */
public final class ad2 {

    /* renamed from: a  reason: collision with root package name */
    public final String f1871a;
    public final Long b;

    public ad2(String str, Long l) {
        this.f1871a = str;
        this.b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ad2)) {
            return false;
        }
        ad2 ad2 = (ad2) obj;
        if (Intrinsics.areEqual(this.f1871a, ad2.f1871a) && Intrinsics.areEqual(this.b, ad2.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        String str = this.f1871a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = i * 31;
        Long l = this.b;
        if (l != null) {
            i2 = l.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "BreakpadTombstone(filePath=" + this.f1871a + ", dateModifiedInSec=" + this.b + ')';
    }
}
