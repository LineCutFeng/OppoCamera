package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IUhdrTask.kt */
/* loaded from: classes11.dex */
public final class r3n {

    /* renamed from: a  reason: collision with root package name */
    public final int f9268a;
    public int b;
    public Bitmap c;
    public IHdrMetadataPack d = null;

    public r3n(int i, int i2, Bitmap bitmap) {
        this.f9268a = i;
        this.b = i2;
        this.c = bitmap;
    }

    public final IHdrMetadataPack a() {
        return this.d;
    }

    public final Bitmap b() {
        return this.c;
    }

    public final void c(int i) {
        this.b = i;
    }

    public final void d(UHdrMetadataPack uHdrMetadataPack) {
        this.d = uHdrMetadataPack;
    }

    public final void e(Bitmap bitmap) {
        this.c = bitmap;
    }

    public final boolean equals(Object obj) {
        r3n r3n;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof r3n) && this.f9268a == (r3n = (r3n) obj).f9268a && this.b == r3n.b && Intrinsics.areEqual(this.c, r3n.c) && Intrinsics.areEqual(this.d, r3n.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = l65.a(this.b, Integer.hashCode(this.f9268a) * 31, 31);
        Bitmap bitmap = this.c;
        int i2 = 0;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int i3 = (a2 + i) * 31;
        IHdrMetadataPack iHdrMetadataPack = this.d;
        if (iHdrMetadataPack != null) {
            i2 = iHdrMetadataPack.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "UhdrOutputData(taskType=" + this.f9268a + ", message=" + this.b + ", uhdrBitmap=" + this.c + ", metadataPack=" + this.d + ')';
    }
}
