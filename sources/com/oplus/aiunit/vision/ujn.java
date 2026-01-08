package com.oplus.aiunit.vision;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoTransformStruct.kt */
/* loaded from: classes9.dex */
public final class ujn {

    /* renamed from: a  reason: collision with root package name */
    public final int[] f10839a;
    public final int[] b;

    public ujn(int[] iArr, int[] iArr2) {
        Intrinsics.checkNotNullParameter(iArr, "hlgGamma");
        Intrinsics.checkNotNullParameter(iArr2, "srgbGamma");
        this.f10839a = iArr;
        this.b = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ujn)) {
            return false;
        }
        ujn ujn = (ujn) obj;
        if (Intrinsics.areEqual(this.f10839a, ujn.f10839a) && Intrinsics.areEqual(this.b, ujn.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Arrays.hashCode(this.f10839a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoTransformData(hlgGamma=");
        dl2.b(this.f10839a, sb, ", srgbGamma=");
        sb.append(Arrays.toString(this.b));
        sb.append(')');
        return sb.toString();
    }
}
