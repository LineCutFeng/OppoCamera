package com.oplus.aiunit.vision;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IGroupPhotoAbility.kt */
/* loaded from: classes9.dex */
public final class cwi implements zh8 {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f3023a;

    public cwi(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "faceInfo");
        this.f3023a = bArr;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cwi.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.groupphoto.ResolutionFaceResult");
        if (!Arrays.equals(this.f3023a, ((cwi) obj).f3023a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f3023a);
    }

    public final String toString() {
        return "ResolutionFaceResult(faceInfo=" + Arrays.toString(this.f3023a) + ')';
    }
}
