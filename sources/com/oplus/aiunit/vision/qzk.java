package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.oplus.anim.model.layer.Layer;
import com.oplus.anim.model.layer.a;

/* compiled from: SolidLayer.java */
/* loaded from: classes7.dex */
public final class qzk extends a {
    public final lgb D;
    public final Layer G;
    @Nullable
    public jan H;
    public final RectF C = new RectF();
    public final float[] E = new float[8];
    public final Path F = new Path();

    public qzk(az6 az6, Layer layer) {
        super(az6, layer);
        lgb lgb = new lgb();
        this.D = lgb;
        this.G = layer;
        lgb.setAlpha(0);
        lgb.setStyle(Paint.Style.FILL);
        lgb.setColor(layer.l);
    }

    @Override // com.oplus.anim.model.layer.a, com.oplus.aiunit.vision.mw5
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        RectF rectF2 = this.C;
        Layer layer = this.G;
        rectF2.set(0.0f, 0.0f, (float) layer.j, (float) layer.k);
        this.n.mapRect(rectF2);
        rectF.set(rectF2);
    }

    @Override // com.oplus.anim.model.layer.a, com.oplus.aiunit.vision.yeb
    public final void f(@Nullable a07 a07, Object obj) {
        super.f(a07, obj);
        if (obj != cz6.K) {
            return;
        }
        if (a07 == null) {
            this.H = null;
        } else {
            this.H = new jan(a07, null);
        }
    }

    @Override // com.oplus.anim.model.layer.a
    public final void k(Canvas canvas, Matrix matrix, int i) {
        int i2;
        Layer layer = this.G;
        int alpha = Color.alpha(layer.l);
        if (alpha != 0) {
            pq1<Integer, Integer> pq1 = this.w.j;
            if (pq1 == null) {
                i2 = 100;
            } else {
                i2 = pq1.f().intValue();
            }
            int i3 = (int) ((((((float) alpha) / 255.0f) * ((float) i2)) / 100.0f) * (((float) i) / 255.0f) * 255.0f);
            lgb lgb = this.D;
            lgb.setAlpha(i3);
            jan jan = this.H;
            if (jan != null) {
                lgb.setColorFilter((ColorFilter) jan.f());
            }
            if (i3 > 0) {
                float[] fArr = this.E;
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
                Path path = this.F;
                path.reset();
                path.moveTo(fArr[0], fArr[1]);
                path.lineTo(fArr[2], fArr[3]);
                path.lineTo(fArr[4], fArr[5]);
                path.lineTo(fArr[6], fArr[7]);
                path.lineTo(fArr[0], fArr[1]);
                path.close();
                canvas.drawPath(path, lgb);
            }
        }
    }
}
