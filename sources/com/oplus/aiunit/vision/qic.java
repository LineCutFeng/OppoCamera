package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaCodecDetector.kt */
/* loaded from: classes9.dex */
public final class qic {

    /* renamed from: a  reason: collision with root package name */
    public final int f9004a;
    public final Integer b;

    public /* synthetic */ qic() {
        this(2, null);
    }

    public final boolean equals(Object obj) {
        qic qic;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof qic) && this.f9004a == (qic = (qic) obj).f9004a && Intrinsics.areEqual(this.b, qic.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.f9004a) * 31;
        Integer num = this.b;
        if (num == null) {
            i = 0;
        } else {
            i = num.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaCodecFilterDetailInfo(profile=");
        sb.append(this.f9004a);
        sb.append(", colorFormat=");
        return wr3.b(sb, this.b, ')');
    }

    public qic(int i, Integer num) {
        this.f9004a = i;
        this.b = num;
    }
}
