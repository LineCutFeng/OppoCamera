package com.oplus.aiunit.vision;

import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IGroupPhotoAbility.kt */
/* loaded from: classes9.dex */
public final class mn7 {

    /* renamed from: a  reason: collision with root package name */
    public byte[] f7242a;
    public List<in7> b;
    public byte[] c;

    public mn7() {
        this(null);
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
        if (!Intrinsics.areEqual(mn7.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.groupphoto.FaceDataPack");
        mn7 mn7 = (mn7) obj;
        byte[] bArr = this.f7242a;
        if (bArr != null) {
            byte[] bArr2 = mn7.f7242a;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (mn7.f7242a != null) {
            return false;
        }
        if (!Intrinsics.areEqual(this.b, mn7.b)) {
            return false;
        }
        byte[] bArr3 = this.c;
        if (bArr3 != null) {
            byte[] bArr4 = mn7.c;
            if (bArr4 == null || !Arrays.equals(bArr3, bArr4)) {
                return false;
            }
        } else if (mn7.c != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int i2;
        byte[] bArr = this.f7242a;
        int i3 = 0;
        if (bArr != null) {
            i = Arrays.hashCode(bArr);
        } else {
            i = 0;
        }
        int i4 = i * 31;
        List<in7> list = this.b;
        if (list != null) {
            i2 = list.hashCode();
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        byte[] bArr2 = this.c;
        if (bArr2 != null) {
            i3 = Arrays.hashCode(bArr2);
        }
        return i5 + i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FaceDataPack(faceUltraData=");
        tb.b(this.f7242a, sb, ", genFaceData=");
        sb.append(this.b);
        sb.append(", genFaceUltraData=");
        sb.append(Arrays.toString(this.c));
        sb.append(')');
        return sb.toString();
    }

    public mn7(Object obj) {
        this.f7242a = null;
        this.b = null;
        this.c = null;
    }
}
