package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ImageSpan;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlignTextImageSpan.kt */
/* loaded from: classes9.dex */
public final class mo0 extends ImageSpan {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mo0(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Unit unit;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, MasterWatermarkJsonReader.ElementChild.PAINT);
        if (getDrawable() != null) {
            canvas.save();
            float f2 = (float) 2;
            canvas.translate(f, (((float) (i5 - i3)) / f2) - (((float) getDrawable().getBounds().height()) / f2));
            getDrawable().draw(canvas);
            canvas.restore();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.o("AlignTextImageSpan", "draw, getDrawable return null", null);
            super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
        }
    }
}
