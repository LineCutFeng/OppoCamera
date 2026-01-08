package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.language.Soundex;

/* compiled from: HdrVM.kt */
/* loaded from: classes10.dex */
public final class oo9 {

    /* renamed from: a  reason: collision with root package name */
    public final up9 f8138a;
    public final up9 b;
    public final Bitmap c;
    public final Bitmap d;

    public oo9(up9 up9, up9 up92) {
        Bitmap bitmap;
        this.f8138a = up9;
        this.b = up92;
        Bitmap bitmap2 = null;
        if (up9 != null) {
            bitmap = up9.f10921a;
        } else {
            bitmap = null;
        }
        this.c = bitmap;
        this.d = up92 != null ? up92.f10921a : bitmap2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oo9)) {
            return false;
        }
        oo9 oo9 = (oo9) obj;
        if (Intrinsics.areEqual(this.f8138a, oo9.f8138a) && Intrinsics.areEqual(this.b, oo9.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        up9 up9 = this.f8138a;
        if (up9 == null) {
            i = 0;
        } else {
            i = up9.hashCode();
        }
        int i3 = i * 31;
        up9 up92 = this.b;
        if (up92 != null) {
            i2 = up92.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        Integer num;
        Integer num2;
        Integer num3;
        StringBuilder sb = new StringBuilder("previewImage:(");
        Integer num4 = null;
        Bitmap bitmap = this.c;
        if (bitmap != null) {
            num = Integer.valueOf(bitmap.getWidth());
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(Soundex.SILENT_MARKER);
        if (bitmap != null) {
            num2 = Integer.valueOf(bitmap.getHeight());
        } else {
            num2 = null;
        }
        sb.append(num2);
        sb.append("),current(");
        Bitmap bitmap2 = this.d;
        if (bitmap2 != null) {
            num3 = Integer.valueOf(bitmap2.getWidth());
        } else {
            num3 = null;
        }
        sb.append(num3);
        sb.append(Soundex.SILENT_MARKER);
        if (bitmap2 != null) {
            num4 = Integer.valueOf(bitmap2.getHeight());
        }
        return wr3.b(sb, num4, ')');
    }
}
