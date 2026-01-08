package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ClipThumbnailDrawable.kt */
/* loaded from: classes8.dex */
public final class vc3 extends f5m {
    public RectF m;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vc3(Bitmap bitmap) {
        super(bitmap, 0);
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
    }

    @Override // com.oplus.aiunit.vision.f5m, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.save();
        RectF rectF = this.m;
        if (rectF != null) {
            canvas.clipOutRect(rectF);
        }
        super.draw(canvas);
        canvas.restore();
    }
}
