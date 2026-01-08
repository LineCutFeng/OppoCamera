package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VirtualTexture.kt */
/* loaded from: classes9.dex */
public final class hnn implements ioa {

    /* renamed from: a  reason: collision with root package name */
    public final wyl f5151a;

    public hnn(wyl wyl) {
        Intrinsics.checkNotNullParameter(wyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        this.f5151a = wyl;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final Bitmap A(float f, boolean z) {
        return this.f5151a.A(f, z);
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void L() {
        this.f5151a.L();
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void V(int i) {
        this.f5151a.V(i);
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final ColorSpace g() {
        return this.f5151a.g;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final HardwareBuffer getBuffer() {
        return this.f5151a.getBuffer();
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final int getHeight() {
        return this.f5151a.j;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final TexConfig getTexConfig() {
        return this.f5151a.i;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final int getTextureId() {
        return this.f5151a.getTextureId();
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final int getWidth() {
        return this.f5151a.k;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final float h() {
        return this.f5151a.c;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final ColorSpace j() {
        return this.f5151a.b;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final wyl k() {
        return this.f5151a;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final int l() {
        return this.f5151a.h;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void load() {
        this.f5151a.load();
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void p() {
        this.f5151a.p();
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void s(ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(colorSpace, "<set-?>");
        wyl wyl = this.f5151a;
        wyl.getClass();
        Intrinsics.checkNotNullParameter(colorSpace, "<set-?>");
        wyl.g = colorSpace;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final boolean z() {
        return this.f5151a.z();
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final ioa O() {
        return this;
    }

    @Override // com.oplus.aiunit.vision.mka
    public final void a() {
    }

    @Override // com.oplus.aiunit.vision.oja
    public final void recycle() {
    }
}
