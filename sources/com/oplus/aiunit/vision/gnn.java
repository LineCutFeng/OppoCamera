package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VirtualTexture.kt */
/* loaded from: classes12.dex */
public final class gnn implements joa {

    /* renamed from: a  reason: collision with root package name */
    public final xyl f4670a;

    public gnn(zqa zqa) {
        Intrinsics.checkNotNullParameter(zqa, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        this.f4670a = zqa;
    }

    @Override // com.oplus.aiunit.vision.joa
    public final void b(boolean z) {
        this.f4670a.b(z);
    }

    @Override // com.oplus.aiunit.vision.joa
    public final void c() {
        this.f4670a.c();
    }

    @Override // com.oplus.aiunit.vision.joa
    public final ColorSpace g() {
        return this.f4670a.g;
    }

    @Override // com.oplus.aiunit.vision.joa
    public final int getHeight() {
        return this.f4670a.j;
    }

    @Override // com.oplus.aiunit.vision.joa
    public final TexConfig getTexConfig() {
        return this.f4670a.i;
    }

    @Override // com.oplus.aiunit.vision.joa
    public final int getTextureId() {
        return this.f4670a.getTextureId();
    }

    @Override // com.oplus.aiunit.vision.joa
    public final int getWidth() {
        return this.f4670a.k;
    }

    @Override // com.oplus.aiunit.vision.joa
    public final float h() {
        return this.f4670a.c;
    }

    @Override // com.oplus.aiunit.vision.joa
    public final int l() {
        return this.f4670a.h;
    }

    @Override // com.oplus.aiunit.vision.lka
    public final void a() {
    }

    @Override // com.oplus.aiunit.vision.nja
    public final void recycle() {
    }
}
