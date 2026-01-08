package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.graphics.SurfaceTexture;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OesRawTexture.kt */
/* loaded from: classes9.dex */
public final class jvd extends ifi {
    public final String q = "OesRawTexture";
    public SurfaceTexture r;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jvd(int i, int i2, TexConfig texConfig, ColorSpace colorSpace) {
        super(i, i2, colorSpace, texConfig, 36197, 16);
        Intrinsics.checkNotNullParameter(texConfig, "texConfig");
        Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
    }

    @Override // com.oplus.aiunit.vision.wyl, com.oplus.aiunit.vision.mka
    public final void a() {
        SurfaceTexture m = m();
        if (m != null) {
            m.setOnFrameAvailableListener(null);
        }
        SurfaceTexture m2 = m();
        if (m2 != null) {
            m2.release();
        }
        this.r = null;
        super.a();
    }

    @Override // com.oplus.aiunit.vision.ifi, com.oplus.aiunit.vision.gna
    public final String getTag() {
        return this.q;
    }

    @Override // com.oplus.aiunit.vision.ifi, com.oplus.aiunit.vision.wyl, com.oplus.aiunit.vision.ioa
    public final void load() {
        super.load();
        SurfaceTexture m = m();
        if (m != null) {
            m.updateTexImage();
        }
        GlUtil.a();
    }

    public final SurfaceTexture m() {
        if (this.r == null && getTextureId() != 0) {
            this.r = new SurfaceTexture(getTextureId());
        }
        return this.r;
    }

    @Override // com.oplus.aiunit.vision.wyl, com.oplus.aiunit.vision.oja
    public final void recycle() {
        SurfaceTexture m = m();
        if (m != null) {
            m.setOnFrameAvailableListener(null);
        }
        SurfaceTexture m2 = m();
        if (m2 != null) {
            m2.release();
        }
        this.r = null;
        super.recycle();
    }
}
