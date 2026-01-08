package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import android.opengl.GLES20;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EmptyTexture.kt */
/* loaded from: classes9.dex */
public final class g77 implements ioa {

    /* renamed from: a  reason: collision with root package name */
    public final int f4447a;

    public g77(int i) {
        this.f4447a = i;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final Bitmap A(float f, boolean z) {
        throw new IllegalArgumentException("EmptyTexture cannot call this method!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final ioa O() {
        throw new IllegalArgumentException("EmptyTexture cannot call this method!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void V(int i) {
        GLES20.glActiveTexture(i + 33984);
        GLES20.glBindTexture(this.f4447a, 0);
        GlUtil.a();
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final ColorSpace g() {
        throw new IllegalArgumentException("EmptyTexture cannot call this field!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final HardwareBuffer getBuffer() {
        throw new IllegalArgumentException("EmptyTexture cannot call this field!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final int getHeight() {
        throw new IllegalArgumentException("EmptyTexture cannot call this field!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final TexConfig getTexConfig() {
        throw new IllegalArgumentException("EmptyTexture cannot call this field!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final int getTextureId() {
        throw new IllegalArgumentException("EmptyTexture cannot call this field!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final int getWidth() {
        throw new IllegalArgumentException("EmptyTexture cannot call this field!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final float h() {
        throw new IllegalArgumentException("EmptyTexture cannot call this field!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final ColorSpace j() {
        throw new IllegalArgumentException("EmptyTexture cannot call this field!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final wyl k() {
        throw new IllegalArgumentException("EmptyTexture cannot call this method!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final int l() {
        return this.f4447a;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void s(ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(colorSpace, "value");
        throw new IllegalArgumentException("EmptyTexture cannot call this field!");
    }

    public final String toString() {
        return cic.a(new StringBuilder("EmptyTexture(texTarget="), this.f4447a, ", canUse=true)");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final boolean z() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void L() {
    }

    @Override // com.oplus.aiunit.vision.mka
    public final void a() {
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void load() {
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void p() {
    }

    @Override // com.oplus.aiunit.vision.oja
    public final void recycle() {
    }
}
