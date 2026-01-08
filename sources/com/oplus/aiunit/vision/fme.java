package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OutputData.kt */
/* loaded from: classes10.dex */
public final class fme {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f4208a;
    public final Bitmap b;
    public final UHdrMetadataPack c;
    public final Integer d;

    public fme() {
        this(null, null, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fme)) {
            return false;
        }
        fme fme = (fme) obj;
        if (Intrinsics.areEqual(this.f4208a, fme.f4208a) && Intrinsics.areEqual(this.b, fme.b) && Intrinsics.areEqual(this.c, fme.c) && Intrinsics.areEqual(this.d, fme.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        Bitmap bitmap = this.f4208a;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int i5 = i * 31;
        Bitmap bitmap2 = this.b;
        if (bitmap2 == null) {
            i2 = 0;
        } else {
            i2 = bitmap2.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        UHdrMetadataPack uHdrMetadataPack = this.c;
        if (uHdrMetadataPack == null) {
            i3 = 0;
        } else {
            i3 = uHdrMetadataPack.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        Integer num = this.d;
        if (num != null) {
            i4 = num.hashCode();
        }
        return i7 + i4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutputData(contentBitmap=");
        sb.append(this.f4208a);
        sb.append(", gainmap=");
        sb.append(this.b);
        sb.append(", uHdrMetadataPack=");
        sb.append(this.c);
        sb.append(", resultCode=");
        return wr3.b(sb, this.d, ')');
    }

    public fme(Bitmap bitmap, Bitmap bitmap2, UHdrMetadataPack uHdrMetadataPack, Integer num) {
        this.f4208a = bitmap;
        this.b = bitmap2;
        this.c = uHdrMetadataPack;
        this.d = num;
    }
}
