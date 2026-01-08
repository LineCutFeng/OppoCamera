package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IGroupPhotoAbility.kt */
/* loaded from: classes9.dex */
public final class pbj {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f8421a;
    public final byte[] b;
    public final byte[] c;

    public pbj(Bitmap bitmap, byte[] bArr, byte[] bArr2) {
        Intrinsics.checkNotNullParameter(bitmap, "srcMainImage");
        this.f8421a = bitmap;
        this.b = bArr;
        this.c = bArr2;
    }

    public final byte[] a() {
        return this.c;
    }

    public final byte[] b() {
        return this.b;
    }

    public final Bitmap c() {
        return this.f8421a;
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
        if (!Intrinsics.areEqual(pbj.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.groupphoto.SaveImageDataParams");
        pbj pbj = (pbj) obj;
        if (!Intrinsics.areEqual(this.f8421a, pbj.f8421a)) {
            return false;
        }
        byte[] bArr = this.b;
        if (bArr != null) {
            byte[] bArr2 = pbj.b;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (pbj.b != null) {
            return false;
        }
        byte[] bArr3 = this.c;
        if (bArr3 != null) {
            byte[] bArr4 = pbj.c;
            if (bArr4 == null || !Arrays.equals(bArr3, bArr4)) {
                return false;
            }
        } else if (pbj.c != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f8421a.hashCode() * 31;
        int i2 = 0;
        byte[] bArr = this.b;
        if (bArr != null) {
            i = Arrays.hashCode(bArr);
        } else {
            i = 0;
        }
        int i3 = (hashCode + i) * 31;
        byte[] bArr2 = this.c;
        if (bArr2 != null) {
            i2 = Arrays.hashCode(bArr2);
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SaveImageDataParams(srcMainImage=");
        sb.append(this.f8421a);
        sb.append(", srcLegacySubImage=");
        tb.b(this.b, sb, ", srcCompatSubImage=");
        sb.append(Arrays.toString(this.c));
        sb.append(')');
        return sb.toString();
    }
}
