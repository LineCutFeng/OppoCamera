package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.foundation.util.ext.DrawType;
import com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CircleDrawable.kt */
/* loaded from: classes10.dex */
public final class qb3 extends h6j {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qb3(Drawable drawable, Drawable drawable2, float f, float f2, int i, DrawType drawType) {
        super(drawable, drawable2, f, 0.0f, f2, i, drawType, PsExtractor.VIDEO_STREAM_MASK);
        Intrinsics.checkNotNullParameter(drawType, "drawType");
    }

    @Override // com.oplus.aiunit.vision.h6j
    public final float a() {
        return ((float) Math.min(getBounds().width(), getBounds().height())) / ((float) 2);
    }

    @Override // com.oplus.aiunit.vision.h6j
    public final Path b() {
        Path path = new Path();
        float f = (float) 2;
        path.addCircle(((float) getBounds().width()) / f, ((float) getBounds().height()) / f, a(), Path.Direction.CW);
        return path;
    }

    @Override // com.oplus.aiunit.vision.h6j
    public final void c(float f) {
    }
}
