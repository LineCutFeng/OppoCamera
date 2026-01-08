package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.foundation.util.ext.DrawType;
import com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GridDrawable.kt */
/* loaded from: classes10.dex */
public final class k99 extends h6j {
    public final Drawable[][] o;
    public final float p;
    public final float q;

    public k99(Drawable[][] drawableArr, Drawable drawable, float f, float f2, float f3, float f4, int i) {
        super(null, drawable, 0.0f, f3, f4, i, DrawType.CENTER_CROP, PsExtractor.VIDEO_STREAM_MASK);
        this.o = drawableArr;
        this.p = f;
        this.q = f2;
    }

    @Override // com.oplus.aiunit.vision.h6j, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
        Drawable[][] drawableArr = this.o;
        if (drawableArr != null) {
            canvas.save();
            float f = this.p;
            float f2 = ((float) 2) * f;
            float f3 = this.q;
            float height = ((((float) getBounds().height()) - f2) - (((float) (drawableArr.length - 1)) * f3)) / ((float) drawableArr.length);
            canvas.translate(f, f);
            for (Drawable[] drawableArr2 : drawableArr) {
                canvas.save();
                float width = ((((float) getBounds().width()) - f2) - (((float) (drawableArr2.length - 1)) * f3)) / ((float) drawableArr2.length);
                for (Drawable drawable : drawableArr2) {
                    wv5.b(canvas, drawable, width, height);
                    canvas.translate(f3 + width, 0.0f);
                }
                canvas.restore();
                canvas.translate(0.0f, f3 + height);
            }
            canvas.restore();
        }
    }
}
