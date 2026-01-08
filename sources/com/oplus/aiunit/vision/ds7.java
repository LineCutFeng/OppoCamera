package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.oplus.tbluniformeditor.common.opengl2.GlUtil;
import com.oplus.tbluniformeditor.common.opengl2.canvas.GlCanvas;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GlCanvas.kt */
/* loaded from: classes12.dex */
public abstract class ds7 extends GlCanvas<es7> {
    public final es7 b;
    public final Lazy c = LazyKt.lazy(a.INSTANCE);

    /* compiled from: GlCanvas.kt */
    @SourceDebugExtension({"SMAP\nGlCanvas.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlCanvas.kt\ncom/oplus/tbluniformeditor/common/opengl2/canvas/FboGlCanvas$fboId$2\n+ 2 GlProgram.kt\ncom/oplus/tbluniformeditor/common/opengl2/program/GlProgramKt\n*L\n1#1,272:1\n518#2:273\n*S KotlinDebug\n*F\n+ 1 GlCanvas.kt\ncom/oplus/tbluniformeditor/common/opengl2/canvas/FboGlCanvas$fboId$2\n*L\n171#1:273\n*E\n"})
    /* loaded from: classes12.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            return Integer.valueOf(iArr[0]);
        }
    }

    public ds7(es7 es7) {
        Intrinsics.checkNotNullParameter(es7, "key");
        this.b = es7;
    }

    public final void d(joa joa) {
        boolean z;
        Intrinsics.checkNotNullParameter(joa, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        GLES20.glBindFramebuffer(36160, ((Number) this.c.getValue()).intValue());
        GLES20.glFramebufferTexture2D(36160, 36064, joa.l(), joa.getTextureId(), 0);
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            z = true;
        } else {
            z = false;
        }
        String str = "bindFBO: Buffer binding failed! " + GLES20.glGetError();
        if (!z) {
            cj0.f("GlUtil", str, null);
        }
        GlUtil.a();
        es7 es7 = this.b;
        GLES20.glViewport(0, 0, es7.b, es7.c);
        GlUtil.a();
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        GlUtil.a();
        e();
        GLES20.glBindFramebuffer(36160, 0);
        GlUtil.a();
    }

    public abstract void e();

    @Override // com.oplus.tbluniformeditor.common.opengl2.canvas.GlCanvas, com.oplus.aiunit.vision.nja
    public final void recycle() {
        GLES20.glDeleteFramebuffers(1, new int[]{((Number) this.c.getValue()).intValue()}, 0);
    }
}
