package com.oplus.aiunit.vision;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLES30;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.oplus.aiunit.vision.m4a;
import com.oplus.tbluniformeditor.common.gl.OpenGlUtil;
import com.oplus.tbluniformeditor.plugins.ipufilter.bean.BasicToneSourceImpl;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.charset.Charset;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* compiled from: BasicToneLmtLutRenderer.kt */
@SourceDebugExtension({"SMAP\nBasicToneLmtLutRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicToneLmtLutRenderer.kt\ncom/oplus/tbluniformeditor/basictone/function/BasicToneLmtLutRenderer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n1#2:182\n*E\n"})
/* loaded from: classes.dex */
public final class ez1 extends in1 {
    public final Context h;
    public int i = -1;
    public int j = -1;
    public int k = -1;
    public int l = -1;
    public int m = -1;

    public ez1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = context;
    }

    @Override // com.oplus.aiunit.vision.l4a
    public final void a(int i, int i2, int i3, BasicToneSourceImpl basicToneSourceImpl) {
        boolean z;
        Intrinsics.checkNotNullParameter(basicToneSourceImpl, "basicToneSource");
        m4a.a baseToneInfo = basicToneSourceImpl.getBaseToneInfo();
        if (baseToneInfo != null) {
            if (!baseToneInfo.isTuneLutEnable()) {
                cj0.m("BasicToneLmtLutRenderer", "renderEffects isTuneLutEnable=false, wont render lmtLut.", null);
                return;
            }
            byte[] lmtLutTable = basicToneSourceImpl.getLmtLutTable();
            if (lmtLutTable == null) {
                cj0.m("BasicToneLmtLutRenderer", "renderEffects lmtLutTable is null, wont render lmtLut.", null);
                return;
            }
            if (lmtLutTable.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                cj0.m("BasicToneLmtLutRenderer", "renderEffects lmtLutTable is empty, wont render lmtLut.", null);
                return;
            }
            if (this.l == -1) {
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                int i4 = iArr[0];
                GLES20.glBindTexture(32879, i4);
                GLES20.glTexParameterf(32879, 10241, 9729.0f);
                GLES20.glTexParameterf(32879, BmLocated.HALF_RIGHT_BOTTOM, 9729.0f);
                GLES20.glTexParameterf(32879, 10242, 33071.0f);
                GLES20.glTexParameterf(32879, 10243, 33071.0f);
                GLES20.glTexParameterf(32879, 32882, 33071.0f);
                ByteBuffer wrap = ByteBuffer.wrap(lmtLutTable);
                wrap.position(0);
                GLES30.glTexStorage3D(32879, 1, 34843, 16, 16, 16);
                GLES30.glTexSubImage3D(32879, 0, 0, 0, 0, 16, 16, 16, 6407, 5131, wrap);
                GLES20.glBindTexture(32879, 0);
                this.l = i4;
            }
            dz1 dz1 = new Runnable(i, i2, i3) { // from class: com.oplus.aiunit.vision.dz1
                public final /* synthetic */ int b;
                public final /* synthetic */ int c;
                public final /* synthetic */ int d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i5;
                    ez1 ez1 = ez1.this;
                    Intrinsics.checkNotNullParameter(ez1, "this$0");
                    GLES20.glClear(16384);
                    int i6 = ez1.l;
                    GLES20.glViewport(0, 0, this.c, this.d);
                    GLES20.glUseProgram(ez1.f5558a);
                    if (!(ez1.j == -1 || i6 == -1)) {
                        GLES20.glActiveTexture(33985);
                        GLES20.glBindTexture(32879, i6);
                        GLES20.glUniform1i(ez1.j, 1);
                    }
                    if (!(ez1.i == -1 || (i5 = this.b) == -1)) {
                        GLES20.glActiveTexture(33986);
                        GLES20.glBindTexture(3553, i5);
                        GLES20.glUniform1i(ez1.i, 2);
                    }
                    GLES20.glUniform1f(ez1.k, 16.0f);
                    ez1.b();
                    OpenGlUtil.b();
                }
            };
            if (this.m == -1) {
                this.m = OpenGlUtil.h();
            }
            GLES20.glBindFramebuffer(36160, this.m);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
            dz1.run();
            GLES20.glBindFramebuffer(36160, 0);
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.in1
    public final int c() {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        Context context = this.h;
        InputStream open = context.getAssets().open("glsl/basic_tone_texture_vertex_shader.glsl");
        Intrinsics.checkNotNullExpressionValue(open, "context.assets.open(VERTEX_SHADER_ASSETS_PATH)");
        Charset charset = Charsets.UTF_8;
        InputStreamReader inputStreamReader = new InputStreamReader(open, charset);
        if (inputStreamReader instanceof BufferedReader) {
            bufferedReader = (BufferedReader) inputStreamReader;
        } else {
            bufferedReader = new BufferedReader(inputStreamReader, 8192);
        }
        try {
            String readText = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            InputStream open2 = context.getAssets().open("glsl/basic_tone_3dlut_texture_fragment_shader2.glsl");
            Intrinsics.checkNotNullExpressionValue(open2, "context.assets.open(FRAGMENT_SHADER_ASSETS_PATH)");
            InputStreamReader inputStreamReader2 = new InputStreamReader(open2, charset);
            if (inputStreamReader2 instanceof BufferedReader) {
                bufferedReader2 = (BufferedReader) inputStreamReader2;
            } else {
                bufferedReader2 = new BufferedReader(inputStreamReader2, 8192);
            }
            try {
                String readText2 = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                return OpenGlUtil.j(readText, readText2);
            } finally {
                try {
                    throw th;
                } catch (Throwable th) {
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
                CloseableKt.closeFinally(bufferedReader, th);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.in1
    public final void d() {
        this.i = GLES20.glGetUniformLocation(this.f5558a, "uTextureSampler2D");
        this.j = GLES20.glGetUniformLocation(this.f5558a, "uLut3dTexture");
        this.k = GLES20.glGetUniformLocation(this.f5558a, "uLutSize");
    }

    @Override // com.oplus.aiunit.vision.l4a
    public final void release() {
        int i = this.f5558a;
        if (i > 0) {
            GLES20.glDeleteProgram(i);
        }
        FloatBuffer floatBuffer = this.d;
        if (floatBuffer != null) {
            floatBuffer.clear();
        }
        this.d = null;
        FloatBuffer floatBuffer2 = this.e;
        if (floatBuffer2 != null) {
            floatBuffer2.clear();
        }
        this.e = null;
        OpenGlUtil.g(this.l);
        int i2 = this.m;
        if (i2 != -1) {
            OpenGlUtil.f(i2);
            this.m = -1;
        }
    }
}
