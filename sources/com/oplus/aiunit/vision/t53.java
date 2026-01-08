package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardCaseBannerInfo.kt */
/* loaded from: classes8.dex */
public final class t53 extends g8d {
    public final int g;
    public final boolean h;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t53(int i, boolean z, y53 y53, boolean z2) {
        super(z, y53);
        Intrinsics.checkNotNullParameter(y53, "data");
        this.g = i;
        this.h = z2;
    }

    @Override // com.oplus.aiunit.vision.g8d
    public final boolean equals(Object obj) {
        t53 t53;
        if ((obj instanceof t53) && this.f4466a == (t53 = (t53) obj).f4466a && this.c == t53.c && this.d == t53.d && this.e == t53.e && this.f == t53.f && this.g == t53.g) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.g8d
    public final int hashCode() {
        return (((((((((Boolean.hashCode(this.f4466a) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g;
    }

    @Override // com.oplus.aiunit.vision.g8d
    public final String toString() {
        StringBuilder sb = new StringBuilder("CardCaseBannerInfo(shouldShowGuide=");
        sb.append(this.f4466a);
        sb.append(", certificates=");
        sb.append(this.c);
        sb.append(", bankCards=");
        sb.append(this.d);
        sb.append(", bills=");
        sb.append(this.e);
        sb.append(", healthCares=");
        sb.append(this.f);
        sb.append(", position = ");
        sb.append(this.g);
        sb.append(", diffEnable=");
        return lg2.c(sb, this.h, ')');
    }
}
