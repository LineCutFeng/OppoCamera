package com.oplus.aiunit.vision;

import android.content.Context;
import android.opengl.GLES20;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* compiled from: ShaderProgram.kt */
@SourceDebugExtension({"SMAP\nShaderProgram.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShaderProgram.kt\ncom/oplus/gallery/framework/editingability/pipeline/gl/program/ShaderProgram\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n1#2:173\n*E\n"})
/* loaded from: classes9.dex */
public final class w4k {

    /* renamed from: a  reason: collision with root package name */
    public final int f11555a;

    /* compiled from: ShaderProgram.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int[] $compileStatus;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int[] iArr) {
            super(0);
            this.$compileStatus = iArr;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[compileShader], " + this.$compileStatus[0];
        }
    }

    /* compiled from: ShaderProgram.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $shaderId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$shaderId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[compileShader], compilation failed: " + GLES20.glGetShaderInfoLog(this.$shaderId);
        }
    }

    /* JADX INFO: finally extract failed */
    public w4k(Context context, String str, String str2) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "vertexShaderGlsl");
        Intrinsics.checkNotNullParameter(str2, "fragmentShaderGlsl");
        InputStream open = context.getAssets().open(str);
        Intrinsics.checkNotNullExpressionValue(open, "open(...)");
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
            InputStream open2 = context.getAssets().open(str2);
            Intrinsics.checkNotNullExpressionValue(open2, "open(...)");
            InputStreamReader inputStreamReader2 = new InputStreamReader(open2, charset);
            if (inputStreamReader2 instanceof BufferedReader) {
                bufferedReader2 = (BufferedReader) inputStreamReader2;
            } else {
                bufferedReader2 = new BufferedReader(inputStreamReader2, 8192);
            }
            try {
                String readText2 = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                int a2 = a(35633, readText);
                int a3 = a(35632, readText2);
                int glCreateProgram = GLES20.glCreateProgram();
                GLES20.glAttachShader(glCreateProgram, a2);
                GLES20.glAttachShader(glCreateProgram, a3);
                GLES20.glLinkProgram(glCreateProgram);
                int[] iArr = new int[1];
                GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
                if (iArr[0] != 0) {
                    GLES20.glDeleteShader(a2);
                    GLES20.glDeleteShader(a3);
                    this.f11555a = glCreateProgram;
                    return;
                }
                GLES20.glDeleteProgram(glCreateProgram);
                throw new UnsupportedOperationException("Program linking failed: " + GLES20.glGetProgramInfoLog(glCreateProgram));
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

    public static int a(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = {1};
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        kg8.c("ShaderProgram", 3, new a(iArr));
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        kg8.s("ShaderProgram", 3, null, new b(glCreateShader), 4);
        GLES20.glDeleteShader(glCreateShader);
        throw new UnsupportedOperationException("Shader compilation failed: " + GLES20.glGetShaderInfoLog(glCreateShader));
    }

    public static void c(int i, float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "vec3");
        d(i, new float[]{(float) Math.log((double) fArr[0]), (float) Math.log((double) fArr[1]), (float) Math.log((double) fArr[2])});
    }

    public static void d(int i, float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "vec3");
        GLES20.glUniform3f(i, fArr[0], fArr[1], fArr[2]);
    }

    public final int b(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        return GLES20.glGetUniformLocation(this.f11555a, str);
    }
}
