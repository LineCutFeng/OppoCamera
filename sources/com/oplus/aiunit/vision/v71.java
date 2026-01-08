package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: AvClip.kt */
/* loaded from: classes9.dex */
public final class v71 {

    /* renamed from: a  reason: collision with root package name */
    public final sg1 f11118a;
    public final fhm b;
    public final fhm c;

    public v71(sg1 sg1, fhm fhm, fhm fhm2) {
        Intrinsics.checkNotNullParameter(sg1, "asset");
        Intrinsics.checkNotNullParameter(fhm, "start");
        Intrinsics.checkNotNullParameter(fhm2, "end");
        this.f11118a = sg1;
        this.b = fhm;
        this.c = fhm2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v71)) {
            return false;
        }
        v71 v71 = (v71) obj;
        if (Intrinsics.areEqual(this.f11118a, v71.f11118a) && Intrinsics.areEqual(this.b, v71.b) && Intrinsics.areEqual(this.c, v71.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (this.f11118a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "AssetRef(asset=" + this.f11118a + ", start=" + this.b + ", end=" + this.c + ')';
    }
}
