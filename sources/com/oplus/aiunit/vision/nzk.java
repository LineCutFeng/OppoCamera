package com.oplus.aiunit.vision;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SnapFaceKeyPoint.kt */
/* loaded from: classes9.dex */
public final class nzk {

    /* renamed from: a  reason: collision with root package name */
    public final int[] f7849a;
    public final int[] b;
    public final boolean[] c;

    public nzk(int[] iArr, int[] iArr2, boolean[] zArr) {
        Intrinsics.checkNotNullParameter(iArr, "keyPointX");
        Intrinsics.checkNotNullParameter(iArr2, "keyPointY");
        Intrinsics.checkNotNullParameter(zArr, "inter");
        this.f7849a = iArr;
        this.b = iArr2;
        this.c = zArr;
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
        if (!Intrinsics.areEqual(nzk.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.groupphoto.faceinfo.SnapFaceKeyPoint");
        nzk nzk = (nzk) obj;
        if (Arrays.equals(this.f7849a, nzk.f7849a) && Arrays.equals(this.b, nzk.b) && Arrays.equals(this.c, nzk.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.b);
        return Arrays.hashCode(this.c) + ((hashCode + (Arrays.hashCode(this.f7849a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SnapFaceKeyPoint(keyPointX=");
        dl2.b(this.f7849a, sb, ", keyPointY=");
        dl2.b(this.b, sb, ", inter=");
        sb.append(Arrays.toString(this.c));
        sb.append(')');
        return sb.toString();
    }
}
