package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MsgTexture.kt */
/* loaded from: classes9.dex */
public final class fad implements ioa {

    /* renamed from: a  reason: collision with root package name */
    public final int f4053a;
    public final int b;
    public final ColorSpace c;
    public final TexConfig d;
    public final float e = 1.0f;
    public final int f = 3553;
    public ColorSpace g;

    public fad(int i, int i2, ColorSpace colorSpace, TexConfig texConfig) {
        Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
        Intrinsics.checkNotNullParameter(texConfig, "texConfig");
        this.f4053a = i;
        this.b = i2;
        this.c = colorSpace;
        this.d = texConfig;
        this.g = colorSpace;
        texConfig.getByteSize();
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final Bitmap A(float f, boolean z) {
        throw new IllegalArgumentException("MsgTexture cannot call is method!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void L() {
        throw new IllegalArgumentException("MsgTexture cannot call is method!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final ioa O() {
        throw new IllegalArgumentException("MsgTexture cannot call is method!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final ColorSpace g() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final HardwareBuffer getBuffer() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final int getHeight() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final TexConfig getTexConfig() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final int getTextureId() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final int getWidth() {
        return this.f4053a;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final float h() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final ColorSpace j() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final wyl k() {
        throw new IllegalArgumentException("MsgTexture cannot call is method!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final int l() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void p() {
        throw new IllegalArgumentException("MsgTexture cannot call is method!");
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void s(ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(colorSpace, "<set-?>");
        this.g = colorSpace;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final boolean z() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.mka
    public final void a() {
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void load() {
    }

    @Override // com.oplus.aiunit.vision.oja
    public final void recycle() {
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void V(int i) {
    }
}
