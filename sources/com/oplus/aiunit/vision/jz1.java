package com.oplus.aiunit.vision;

import android.content.Context;
import android.opengl.GLES20;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.oplus.aiunit.vision.m4a;
import com.oplus.tbluniformeditor.common.gl.OpenGlUtil;
import com.oplus.tbluniformeditor.plugins.ipufilter.bean.BasicToneSourceImpl;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.charset.Charset;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* compiled from: BasicToneVigRenderer.kt */
@SourceDebugExtension({"SMAP\nBasicToneVigRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicToneVigRenderer.kt\ncom/oplus/tbluniformeditor/basictone/function/BasicToneVigRenderer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,198:1\n1#2:199\n*E\n"})
/* loaded from: classes.dex */
public final class jz1 extends in1 {
    public final Context h;
    public int i = -1;
    public int j = -1;
    public int k = -1;
    public int l = -1;
    public int m = -1;
    public int n = -1;
    public int o = -1;
    public int p = -1;

    public jz1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = context;
    }

    public static int e(float[] fArr, int i, int i2) {
        String str = OpenGlUtil.f16200a;
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i3 = iArr[0];
        GLES20.glBindTexture(3553, i3);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        asFloatBuffer.put(fArr);
        asFloatBuffer.position(0);
        GLES20.glTexImage2D(3553, 0, 33326, i, i2, 0, 6403, 5126, asFloatBuffer);
        GLES20.glBindTexture(3553, 0);
        return i3;
    }

    @Override // com.oplus.aiunit.vision.l4a
    public final void a(int i, int i2, int i3, BasicToneSourceImpl basicToneSourceImpl) {
        boolean z;
        Intrinsics.checkNotNullParameter(basicToneSourceImpl, "basicToneSource");
        m4a.a baseToneInfo = basicToneSourceImpl.getBaseToneInfo();
        if (baseToneInfo != null) {
            if (!baseToneInfo.isVigEnable()) {
                cj0.m("BasicToneVigRenderer", "renderEffects isVigEnable=false, wont render lmtLut.", null);
                return;
            }
            float[] vigTable = basicToneSourceImpl.getVigTable();
            if (vigTable == null) {
                cj0.m("BasicToneVigRenderer", "renderEffects vigTable is null, wont render lmtLut.", null);
                return;
            }
            boolean z2 = true;
            if (vigTable.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                cj0.m("BasicToneVigRenderer", "renderEffects vigTable is empty, wont render lmtLut.", null);
                return;
            }
            if (this.n == -1) {
                this.n = e(vigTable, basicToneSourceImpl.getVigTableWidth(), basicToneSourceImpl.getVigTableHeight());
            }
            m4a.a baseToneInfo2 = basicToneSourceImpl.getBaseToneInfo();
            Intrinsics.checkNotNull(baseToneInfo2);
            float[] ditherTable = baseToneInfo2.getDitherTable();
            if (ditherTable == null) {
                this.n = -1;
                cj0.m("BasicToneVigRenderer", "renderEffects ditherTable is null, wont render lmtLut.", null);
                return;
            }
            if (ditherTable.length != 0) {
                z2 = false;
            }
            if (z2) {
                this.n = -1;
                cj0.m("BasicToneVigRenderer", "renderEffects ditherTable is empty, wont render lmtLut.", null);
                return;
            }
            if (this.o == -1) {
                this.o = e(ditherTable, basicToneSourceImpl.getDitherTableWidth(), basicToneSourceImpl.getDitherTableHeight());
            }
            iz1 iz1 = new Runnable(i, i2, i3, basicToneSourceImpl) { // from class: com.oplus.aiunit.vision.iz1
                public final /* synthetic */ int b;
                public final /* synthetic */ int c;
                public final /* synthetic */ int d;
                public final /* synthetic */ m4a e;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i4;
                    jz1 jz1 = jz1.this;
                    Intrinsics.checkNotNullParameter(jz1, "this$0");
                    m4a m4a = this.e;
                    Intrinsics.checkNotNullParameter(m4a, "$basicToneSource");
                    int i5 = jz1.n;
                    int i6 = jz1.o;
                    m4a.a baseToneInfo3 = m4a.getBaseToneInfo();
                    Intrinsics.checkNotNull(baseToneInfo3);
                    float str = baseToneInfo3.getStr();
                    m4a.a baseToneInfo4 = m4a.getBaseToneInfo();
                    Intrinsics.checkNotNull(baseToneInfo4);
                    float dvig = baseToneInfo4.getDvig();
                    GLES20.glViewport(0, 0, this.c, this.d);
                    GLES20.glUseProgram(jz1.f5558a);
                    if (!(jz1.i == -1 || (i4 = this.b) == -1)) {
                        GLES20.glActiveTexture(33984);
                        GLES20.glBindTexture(3553, i4);
                        GLES20.glUniform1i(jz1.i, 0);
                    }
                    if (!(jz1.j == -1 || i5 == -1)) {
                        GLES20.glActiveTexture(33985);
                        GLES20.glBindTexture(3553, i5);
                        GLES20.glUniform1i(jz1.j, 1);
                    }
                    if (!(jz1.k == -1 || i6 == -1)) {
                        GLES20.glActiveTexture(33986);
                        GLES20.glBindTexture(3553, i6);
                        GLES20.glUniform1i(jz1.k, 2);
                    }
                    GLES20.glUniform1f(jz1.l, str);
                    GLES20.glUniform1f(jz1.m, dvig);
                    jz1.b();
                    GLES20.glBindTexture(3553, 0);
                    OpenGlUtil.b();
                }
            };
            if (this.p == -1) {
                this.p = OpenGlUtil.h();
            }
            GLES20.glBindFramebuffer(36160, this.p);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
            GLES20.glBindTexture(3553, 0);
            iz1.run();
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
            InputStream open2 = context.getAssets().open("glsl/basic_tone_vig_texture_fragment_shader.glsl");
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
        this.i = GLES20.glGetUniformLocation(this.f5558a, "inputTexture");
        this.j = GLES20.glGetUniformLocation(this.f5558a, "vigTableTexture");
        this.k = GLES20.glGetUniformLocation(this.f5558a, "ditherTableTexture");
        this.l = GLES20.glGetUniformLocation(this.f5558a, "fStr");
        this.m = GLES20.glGetUniformLocation(this.f5558a, "dvig");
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
        OpenGlUtil.g(this.n);
        OpenGlUtil.g(this.o);
        int i2 = this.p;
        if (i2 != -1) {
            OpenGlUtil.f(i2);
            this.p = -1;
        }
    }
}
