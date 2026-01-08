package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MsgTexture.kt */
/* loaded from: classes12.dex */
public final class ead implements joa {

    /* renamed from: a  reason: collision with root package name */
    public final int f3602a;
    public final int b;
    public final TexConfig c;
    public final float d = 1.0f;
    public final int e = 3553;
    public final ColorSpace f;

    public ead(int i, int i2, ColorSpace colorSpace, TexConfig texConfig) {
        Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
        Intrinsics.checkNotNullParameter(texConfig, "texConfig");
        this.f3602a = i;
        this.b = i2;
        this.c = texConfig;
        this.f = colorSpace;
        texConfig.getByteSize();
    }

    @Override // com.oplus.aiunit.vision.joa
    public final ColorSpace g() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.joa
    public final int getHeight() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.joa
    public final TexConfig getTexConfig() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.joa
    public final int getTextureId() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.joa
    public final int getWidth() {
        return this.f3602a;
    }

    @Override // com.oplus.aiunit.vision.joa
    public final float h() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.joa
    public final int l() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.lka
    public final void a() {
    }

    @Override // com.oplus.aiunit.vision.joa
    public final void c() {
    }

    @Override // com.oplus.aiunit.vision.nja
    public final void recycle() {
    }

    @Override // com.oplus.aiunit.vision.joa
    public final void b(boolean z) {
    }
}
