package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.scan.flaw.FlawDetectFlag;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DetectItem.kt */
/* loaded from: classes9.dex */
public final class p28 {

    /* renamed from: a  reason: collision with root package name */
    public final FlawDetectFlag f8320a;
    public final FlawDetectFlag b;
    public final FlawDetectFlag c;
    public final FlawDetectFlag d;
    public final FlawDetectFlag e;
    public final FlawDetectFlag f;

    public p28(FlawDetectFlag flawDetectFlag, FlawDetectFlag flawDetectFlag2, FlawDetectFlag flawDetectFlag3, FlawDetectFlag flawDetectFlag4, FlawDetectFlag flawDetectFlag5, FlawDetectFlag flawDetectFlag6) {
        Intrinsics.checkNotNullParameter(flawDetectFlag, "deblurFlag");
        Intrinsics.checkNotNullParameter(flawDetectFlag2, "passerbyFlag");
        Intrinsics.checkNotNullParameter(flawDetectFlag3, "dereflectionFlag");
        Intrinsics.checkNotNullParameter(flawDetectFlag4, "imageQualityEnhanceFlag");
        Intrinsics.checkNotNullParameter(flawDetectFlag5, "bestTakeFlag");
        Intrinsics.checkNotNullParameter(flawDetectFlag6, "aiLightingFlag");
        this.f8320a = flawDetectFlag;
        this.b = flawDetectFlag2;
        this.c = flawDetectFlag3;
        this.d = flawDetectFlag4;
        this.e = flawDetectFlag5;
        this.f = flawDetectFlag6;
    }

    public final boolean equals(Object obj) {
        p28 p28;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof p28) && this.f8320a == (p28 = (p28) obj).f8320a && this.b == p28.b && this.c == p28.c && this.d == p28.d && this.e == p28.e && this.f == p28.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.d.hashCode();
        int hashCode4 = this.e.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + (this.f8320a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "FlawDetectResult(deblurFlag=" + this.f8320a + ", passerbyFlag=" + this.b + ", dereflectionFlag=" + this.c + ", imageQualityEnhanceFlag=" + this.d + ", bestTakeFlag=" + this.e + ", aiLightingFlag=" + this.f + ')';
    }
}
