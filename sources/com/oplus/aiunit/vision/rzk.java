package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.model.layer.a;

/* compiled from: SolidLayer.java */
/* loaded from: classes.dex */
public final class rzk extends a {
    public final Layer C;
    @Nullable
    public kan D;
    public final mgb z;
    public final RectF y = new RectF();
    public final float[] A = new float[8];
    public final Path B = new Path();

    public rzk(g1c g1c, Layer layer) {
        super(g1c, layer);
        mgb mgb = new mgb();
        this.z = mgb;
        this.C = layer;
        mgb.setAlpha(0);
        mgb.setStyle(Paint.Style.FILL);
        mgb.setColor(layer.l);
    }

    @Override // com.airbnb.lottie.model.layer.a, com.oplus.aiunit.vision.nw5
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        RectF rectF2 = this.y;
        Layer layer = this.C;
        rectF2.set(0.0f, 0.0f, (float) layer.j, (float) layer.k);
        this.l.mapRect(rectF2);
        rectF.set(rectF2);
    }

    @Override // com.airbnb.lottie.model.layer.a, com.oplus.aiunit.vision.zeb
    public final void g(@Nullable r1c r1c, Object obj) {
        super.g(r1c, obj);
        if (obj != m1c.E) {
            return;
        }
        if (r1c == null) {
            this.D = null;
        } else {
            this.D = new kan(r1c, null);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public final void j(Canvas canvas, Matrix matrix, int i) {
        int i2;
        Layer layer = this.C;
        int alpha = Color.alpha(layer.l);
        if (alpha != 0) {
            oq1<Integer, Integer> oq1 = this.u.j;
            if (oq1 == null) {
                i2 = 100;
            } else {
                i2 = oq1.f().intValue();
            }
            int i3 = (int) ((((((float) alpha) / 255.0f) * ((float) i2)) / 100.0f) * (((float) i) / 255.0f) * 255.0f);
            mgb mgb = this.z;
            mgb.setAlpha(i3);
            kan kan = this.D;
            if (kan != null) {
                mgb.setColorFilter((ColorFilter) kan.f());
            }
            if (i3 > 0) {
                float[] fArr = this.A;
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                float f = (float) layer.j;
                fArr[2] = f;
                fArr[3] = 0.0f;
                fArr[4] = f;
                float f2 = (float) layer.k;
                fArr[5] = f2;
                fArr[6] = 0.0f;
                fArr[7] = f2;
                matrix.mapPoints(fArr);
                Path path = this.B;
                path.reset();
                path.moveTo(fArr[0], fArr[1]);
                path.lineTo(fArr[2], fArr[3]);
                path.lineTo(fArr[4], fArr[5]);
                path.lineTo(fArr[6], fArr[7]);
                path.lineTo(fArr[0], fArr[1]);
                path.close();
                canvas.drawPath(path, mgb);
            }
        }
    }
}
