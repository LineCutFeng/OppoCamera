package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: SaveResult.kt */
/* loaded from: classes10.dex */
public final class lcj {

    /* renamed from: a  reason: collision with root package name */
    public final int f6709a;
    public final String b;
    public final fjd c;

    public lcj(int i, String str, fjd fjd, int i2) {
        str = (i2 & 2) != 0 ? null : str;
        fjd = (i2 & 4) != 0 ? null : fjd;
        this.f6709a = i;
        this.b = str;
        this.c = fjd;
    }

    public final boolean equals(Object obj) {
        lcj lcj;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof lcj) && this.f6709a == (lcj = (lcj) obj).f6709a && Intrinsics.areEqual(this.b, lcj.b) && Intrinsics.areEqual(this.c, lcj.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.f6709a) * 31;
        int i2 = 0;
        String str = this.b;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (hashCode + i) * 31;
        fjd fjd = this.c;
        if (fjd != null) {
            i2 = fjd.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "SaveResult(resultCode=" + this.f6709a + ", resultDesc=" + this.b + ", newFileInfo=" + this.c + ')';
    }
}
