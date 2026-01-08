package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.photoeditor.common.drawable.b;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StickerDrawable.kt */
/* loaded from: classes10.dex */
public final class w9l extends b {
    public final Context A;
    public final wk4 B;
    public final Matrix C;
    public final Drawable D;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w9l(Context context, Matrix matrix, Drawable drawable, wk4 wk4) {
        super(context, matrix, drawable, wk4);
        Intrinsics.checkNotNullParameter(wk4, "size");
        this.A = context;
        this.B = wk4;
        this.C = matrix;
        this.D = drawable;
        this.e = 0.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w9l)) {
            return false;
        }
        w9l w9l = (w9l) obj;
        if (Intrinsics.areEqual(this.A, w9l.A) && Intrinsics.areEqual(this.B, w9l.B) && Intrinsics.areEqual(this.C, w9l.C) && Intrinsics.areEqual(this.D, w9l.D)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 0;
        Context context = this.A;
        if (context == null) {
            i = 0;
        } else {
            i = context.hashCode();
        }
        int hashCode = (this.B.hashCode() + (i * 31)) * 31;
        Matrix matrix = this.C;
        if (matrix == null) {
            i2 = 0;
        } else {
            i2 = matrix.hashCode();
        }
        int i4 = (hashCode + i2) * 31;
        Drawable drawable = this.D;
        if (drawable != null) {
            i3 = drawable.hashCode();
        }
        return i4 + i3;
    }

    public final String toString() {
        return "StickerDrawable(context=" + this.A + ", size=" + this.B + ", matrix=" + this.C + ", drawable=" + this.D + ')';
    }
}
