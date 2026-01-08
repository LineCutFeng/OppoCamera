package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.opengl.GLES20;
import com.oplus.gallery.photoeditor.editingvvm.blur.BlurEntry;

/* compiled from: BlurTextureJob.java */
/* loaded from: classes10.dex */
public final class c82 extends nri {
    public float e;
    public float f;
    public float g;
    public final RectF h = new RectF();
    public final BlurEntry i;

    public c82(yyl yyl, gri gri, BlurEntry blurEntry) {
        super(yyl, gri);
        this.i = blurEntry;
    }

    @Override // com.oplus.aiunit.vision.nri
    public final boolean c() {
        BlurEntry blurEntry = this.i;
        if (blurEntry == null || blurEntry.g == null) {
            kg8.I("BlurTextureJob", "checkParam fail! mEntry is null or imageRect is null! mEntry = " + blurEntry);
            return false;
        }
        this.e = blurEntry.c;
        this.f = blurEntry.d;
        this.g = blurEntry.e;
        Math.toRadians((double) blurEntry.f);
        RectF rectF = this.h;
        rectF.set(blurEntry.g);
        blurEntry.getClass();
        if (!rectF.isEmpty() && this.e > 0.0f) {
            float f = this.f;
            if (f >= 0.0f && f <= 1.0f) {
                float f2 = this.g;
                if (f2 >= 0.0f && f2 <= 1.0f) {
                    return true;
                }
            }
        }
        kg8.I("BlurTextureJob", "checkParam fail!, imageRect = " + rectF + ", centerX = " + this.f + ", centerY = " + this.g + ", width = " + this.e);
        return false;
    }

    @Override // com.oplus.aiunit.vision.nri
    public final void d() {
        super.d();
    }

    @Override // com.oplus.aiunit.vision.nri
    public final void e() {
        super.e();
        if (!this.d) {
            this.b.getClass();
            GLES20.glBlendFunc(1, 771);
        }
    }

    public c82(yyl yyl, gri gri, BlurEntry blurEntry, int i) {
        super(yyl, gri, 0);
        this.i = blurEntry;
    }
}
