package com.oplus.aiunit.vision;

import androidx.graphics.opengl.GLRenderer;
import com.oplus.gallery.photoeditor.renderer.RendererAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditingSurfaceView.kt */
/* loaded from: classes10.dex */
public final class v96 extends Lambda implements Function0<String> {
    final /* synthetic */ GLRenderer $glRenderer;
    final /* synthetic */ RendererAdapter $rendererAdapter;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v96(GLRenderer gLRenderer, RendererAdapter rendererAdapter) {
        super(0);
        this.$glRenderer = gLRenderer;
        this.$rendererAdapter = rendererAdapter;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "initGlConfig, glRenderer:" + this.$glRenderer + "， rendererAdapter:" + this.$rendererAdapter;
    }
}
