package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkCode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkInfo.kt */
/* loaded from: classes9.dex */
public final class pqn {

    /* renamed from: a  reason: collision with root package name */
    public boolean f8620a;
    public WatermarkCode b;
    public String c;
    public RectF d;
    public Bitmap e;
    public Bitmap f;
    public final RectF g;

    public pqn(boolean z, WatermarkCode watermarkCode, String str, RectF rectF, Bitmap bitmap, Bitmap bitmap2, RectF rectF2) {
        this.f8620a = z;
        this.b = watermarkCode;
        this.c = str;
        this.d = rectF;
        this.e = bitmap;
        this.f = bitmap2;
        this.g = rectF2;
    }

    public final Bitmap a() {
        return this.e;
    }

    public final RectF b() {
        return this.d;
    }

    public final boolean c() {
        return this.f8620a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pqn)) {
            return false;
        }
        pqn pqn = (pqn) obj;
        if (this.f8620a == pqn.f8620a && this.b == pqn.b && Intrinsics.areEqual(this.c, pqn.c) && Intrinsics.areEqual(this.d, pqn.d) && Intrinsics.areEqual(this.e, pqn.e) && Intrinsics.areEqual(this.f, pqn.f) && Intrinsics.areEqual(this.g, pqn.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int hashCode = Boolean.hashCode(this.f8620a) * 31;
        WatermarkCode watermarkCode = this.b;
        int i6 = 0;
        if (watermarkCode == null) {
            i = 0;
        } else {
            i = watermarkCode.hashCode();
        }
        int i7 = (hashCode + i) * 31;
        String str = this.c;
        if (str == null) {
            i2 = 0;
        } else {
            i2 = str.hashCode();
        }
        int i8 = (i7 + i2) * 31;
        RectF rectF = this.d;
        if (rectF == null) {
            i3 = 0;
        } else {
            i3 = rectF.hashCode();
        }
        int i9 = (i8 + i3) * 31;
        Bitmap bitmap = this.e;
        if (bitmap == null) {
            i4 = 0;
        } else {
            i4 = bitmap.hashCode();
        }
        int i10 = (i9 + i4) * 31;
        Bitmap bitmap2 = this.f;
        if (bitmap2 == null) {
            i5 = 0;
        } else {
            i5 = bitmap2.hashCode();
        }
        int i11 = (i10 + i5) * 31;
        RectF rectF2 = this.g;
        if (rectF2 != null) {
            i6 = rectF2.hashCode();
        }
        return i11 + i6;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatermarkEditResult(isSuccess=");
        sb.append(this.f8620a);
        sb.append(", code=");
        sb.append(this.b);
        sb.append(", errorMsg=");
        sb.append(this.c);
        sb.append(", displayRectF=");
        sb.append(this.d);
        sb.append(", bitmap=");
        sb.append(this.e);
        sb.append(", transparentBgBitmap=");
        sb.append(this.f);
        sb.append(", imageDisplayRectF=");
        return ou8.a(sb, this.g, ')');
    }

    public /* synthetic */ pqn(boolean z, WatermarkCode watermarkCode, String str, RectF rectF, Bitmap bitmap, Bitmap bitmap2, RectF rectF2, int i) {
        this(z, (i & 2) != 0 ? null : watermarkCode, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : rectF, (i & 16) != 0 ? null : bitmap, (i & 32) != 0 ? null : bitmap2, (i & 64) != 0 ? null : rectF2);
    }
}
