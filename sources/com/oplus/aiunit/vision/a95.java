package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DecoderFrame.kt */
/* loaded from: classes9.dex */
public final class a95 {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f1833a;
    public final Integer b;
    public final byte[] c;

    public a95() {
        this(null, 7);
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
        if (!Intrinsics.areEqual(a95.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.framework.editingability.codec.inter.DecoderFrame");
        a95 a95 = (a95) obj;
        if (!Intrinsics.areEqual(this.f1833a, a95.f1833a) || !Intrinsics.areEqual(this.b, a95.b)) {
            return false;
        }
        byte[] bArr = this.c;
        if (bArr != null) {
            byte[] bArr2 = a95.c;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (a95.c != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 0;
        Bitmap bitmap = this.f1833a;
        if (bitmap != null) {
            i = bitmap.hashCode();
        } else {
            i = 0;
        }
        int i4 = i * 31;
        Integer num = this.b;
        if (num != null) {
            i2 = num.intValue();
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        byte[] bArr = this.c;
        if (bArr != null) {
            i3 = Arrays.hashCode(bArr);
        }
        return i5 + i3;
    }

    public final String toString() {
        return "DecoderFrame(bitmap=" + this.f1833a + ", textureId=" + this.b + ", byteArray=" + Arrays.toString(this.c) + ')';
    }

    public a95(Bitmap bitmap, int i) {
        this.f1833a = (i & 1) != 0 ? null : bitmap;
        this.b = null;
        this.c = null;
    }
}
