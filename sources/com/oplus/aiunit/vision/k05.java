package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import android.opengl.GLES30;
import com.oplus.aiunit.vision.ioa;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;

/* compiled from: CuboidTexture.kt */
/* loaded from: classes9.dex */
public final class k05 extends wyl {
    public final float[] p;
    public final String q = "CuboidTexture";

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public k05(float[] r11, com.oplus.gallery.foundation.opengl2.texture.TexConfig r12) {
        /*
            r10 = this;
            r1 = 64
            r2 = 64
            r3 = 64
            android.graphics.ColorSpace r8 = com.oplus.aiunit.vision.yk4.j()
            r5 = 32879(0x806f, float:4.6073E-41)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "colorSpace"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "texConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            com.oplus.aiunit.vision.ovl r9 = new com.oplus.aiunit.vision.ovl
            r6 = 32
            r7 = 0
            r0 = r9
            r4 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r12 = 8
            r0 = 1065353216(0x3f800000, float:1.0)
            r10.<init>(r9, r8, r0, r12)
            r10.p = r11
            java.lang.String r11 = "CuboidTexture"
            r10.q = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k05.<init>(float[], com.oplus.gallery.foundation.opengl2.texture.TexConfig):void");
    }

    @Override // com.oplus.aiunit.vision.gna
    public final String getTag() {
        return this.q;
    }

    @Override // com.oplus.aiunit.vision.wyl, com.oplus.aiunit.vision.ioa
    public final void load() {
        if (!this.n) {
            this.e.getValue().load();
            int i = this.h;
            int i2 = this.k;
            int i3 = this.j;
            int i4 = this.l;
            TexConfig texConfig = this.i;
            GLES30.glTexSubImage3D(i, 0, 0, 0, 0, i2, i3, i4, ioa.a.a(ioa.a.b(texConfig)), ioa.a.c(texConfig), t61.c(this.p));
            GlUtil.a();
            GLES20.glFlush();
            this.n = true;
        }
    }
}
