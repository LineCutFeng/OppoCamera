package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: AvInfo.kt */
/* loaded from: classes10.dex */
public final class gh1 {

    /* renamed from: a  reason: collision with root package name */
    public final fgn f4582a;
    public final yb1 b;

    public gh1(fgn fgn, yb1 yb1) {
        Intrinsics.checkNotNullParameter(fgn, "videoInfo");
        Intrinsics.checkNotNullParameter(yb1, "audioInfo");
        this.f4582a = fgn;
        this.b = yb1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gh1)) {
            return false;
        }
        gh1 gh1 = (gh1) obj;
        if (Intrinsics.areEqual(this.f4582a, gh1.f4582a) && Intrinsics.areEqual(this.b, gh1.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f4582a.hashCode() * 31);
    }

    public final String toString() {
        return "AvInfo(videoInfo=" + this.f4582a + ", audioInfo=" + this.b + ')';
    }
}
