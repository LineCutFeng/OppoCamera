package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.opengl2.canvas.GlCanvas;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlCanvas.kt */
/* loaded from: classes9.dex */
public abstract class dgj extends GlCanvas<p8j> {
    public final p8j b;

    public dgj(p8j p8j) {
        Intrinsics.checkNotNullParameter(p8j, "key");
        this.b = p8j;
    }

    /* Return type fixed from 'com.oplus.aiunit.vision.hz2' to match base method */
    @Override // com.oplus.gallery.foundation.opengl2.canvas.GlCanvas
    public final /* bridge */ /* synthetic */ p8j b() {
        return this.b;
    }

    public abstract void d();
}
