package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.oplus.anim.model.layer.Layer;
import com.oplus.anim.model.layer.a;

/* compiled from: ImageLayer.java */
/* loaded from: classes7.dex */
public final class fua extends a {
    public final lgb C = new lgb(3);
    public final Rect D = new Rect();
    public final Rect E = new Rect();
    @Nullable
    public final vz6 F;
    @Nullable
    public jan G;
    @Nullable
    public jan H;

    public fua(az6 az6, Layer layer) {
        super(az6, layer);
        vz6 vz6;
        ky6 ky6 = az6.f2156a;
        if (ky6 == null) {
            vz6 = null;
        } else {
            vz6 = ky6.d.get(layer.g);
        }
        this.F = vz6;
    }

    @Override // com.oplus.anim.model.layer.a, com.oplus.aiunit.vision.mw5
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        vz6 vz6 = this.F;
        if (vz6 != null) {
            float c = s9n.c();
            rectF.set(0.0f, 0.0f, ((float) vz6.f11496a) * c, ((float) vz6.b) * c);
            this.n.mapRect(rectF);
        }
    }

    @Override // com.oplus.anim.model.layer.a, com.oplus.aiunit.vision.yeb
    public final void f(@Nullable a07 a07, Object obj) {
        super.f(a07, obj);
        if (obj == cz6.K) {
            if (a07 == null) {
                this.G = null;
            } else {
                this.G = new jan(a07, null);
            }
        } else if (obj != cz6.N) {
        } else {
            if (a07 == null) {
                this.H = null;
            } else {
                this.H = new jan(a07, null);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x0116  */
    @Override // com.oplus.anim.model.layer.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k(@androidx.annotation.NonNull android.graphics.Canvas r16, android.graphics.Matrix r17, int r18) {
        /*
        // Method dump skipped, instructions count: 384
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fua.k(android.graphics.Canvas, android.graphics.Matrix, int):void");
    }
}
