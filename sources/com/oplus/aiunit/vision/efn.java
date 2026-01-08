package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoFilterEffect.kt */
/* loaded from: classes10.dex */
public final class efn {

    /* renamed from: a  reason: collision with root package name */
    public final String f3668a;
    public final float b;
    public final String c;

    public efn(String str, float f, String str2) {
        Intrinsics.checkNotNullParameter(str, "filterFilePath");
        Intrinsics.checkNotNullParameter(str2, "name");
        this.f3668a = str;
        this.b = f;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof efn)) {
            return false;
        }
        efn efn = (efn) obj;
        if (Intrinsics.areEqual(this.f3668a, efn.f3668a) && Float.compare(this.b, efn.b) == 0 && Intrinsics.areEqual(this.c, efn.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ym4.a(this.b, this.f3668a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "filterPath = " + this.f3668a + ", name = " + this.c + ", intensity = " + this.b;
    }
}
