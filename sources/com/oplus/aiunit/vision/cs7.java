package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import com.oplus.gallery.foundation.opengl2.canvas.GlCanvas;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GlCanvas.kt */
/* loaded from: classes9.dex */
public abstract class cs7 extends GlCanvas<fs7> {
    public static final /* synthetic */ int d = 0;
    public final fs7 b;
    public final Lazy c = LazyKt.lazy(b.INSTANCE);

    /* compiled from: GlCanvas.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ ioa $texture;
        final /* synthetic */ cs7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(cs7 cs7, ioa ioa) {
            super(0);
            this.this$0 = cs7;
            this.$texture = ioa;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            cs7 cs7 = this.this$0;
            int i = cs7.d;
            GLES20.glBindFramebuffer(36160, ((Number) cs7.c.getValue()).intValue());
            GLES20.glFramebufferTexture2D(36160, 36064, this.$texture.l(), this.$texture.getTextureId(), 0);
            boolean z = GLES20.glCheckFramebufferStatus(36160) == 36053;
            GlUtil.b(z, "bindFBO: Buffer binding failed! " + GLES20.glGetError());
            GlUtil.a();
            fs7 fs7 = this.this$0.b;
            GLES20.glViewport(0, 0, fs7.b, fs7.c);
            GlUtil.a();
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
            GlUtil.a();
            this.this$0.e();
            GLES20.glBindFramebuffer(36160, 0);
            GlUtil.a();
        }
    }

    /* compiled from: GlCanvas.kt */
    @SourceDebugExtension({"SMAP\nGlCanvas.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlCanvas.kt\ncom/oplus/gallery/foundation/opengl2/canvas/FboGlCanvas$fboId$2\n+ 2 GlProgram.kt\ncom/oplus/gallery/foundation/opengl2/program/GlProgramKt\n*L\n1#1,275:1\n520#2:276\n*S KotlinDebug\n*F\n+ 1 GlCanvas.kt\ncom/oplus/gallery/foundation/opengl2/canvas/FboGlCanvas$fboId$2\n*L\n173#1:276\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            return Integer.valueOf(iArr[0]);
        }
    }

    public cs7(fs7 fs7) {
        Intrinsics.checkNotNullParameter(fs7, "key");
        this.b = fs7;
    }

    /* Return type fixed from 'com.oplus.aiunit.vision.hz2' to match base method */
    @Override // com.oplus.gallery.foundation.opengl2.canvas.GlCanvas
    public final /* bridge */ /* synthetic */ fs7 b() {
        return this.b;
    }

    public final void d(ioa ioa) {
        Intrinsics.checkNotNullParameter(ioa, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        qi8.b("FboGlCanvas.draw", new a(this, ioa));
    }

    public abstract void e();

    @Override // com.oplus.gallery.foundation.opengl2.canvas.GlCanvas, com.oplus.aiunit.vision.oja
    public final void recycle() {
        GLES20.glDeleteFramebuffers(1, new int[]{((Number) this.c.getValue()).intValue()}, 0);
    }
}
