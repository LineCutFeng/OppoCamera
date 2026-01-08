package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GLContext.kt */
/* loaded from: classes9.dex */
public final class le8 {
    public static final void a(ke8 ke8, String str) {
        Intrinsics.checkNotNullParameter(ke8, "<this>");
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            if (str == null) {
                str = "GLContext";
            }
            bm9.a("[checkGlError] GL error, it's error code: ", glGetError, str, null);
        }
    }

    public static final int b(ke8 ke8, String str, String str2) {
        Intrinsics.checkNotNullParameter(ke8, "<this>");
        Intrinsics.checkNotNullParameter(str, "vexShader");
        Intrinsics.checkNotNullParameter(str2, "fragShader");
        int[] iArr = {c(35633, str), c(35632, str2)};
        int glCreateProgram = GLES20.glCreateProgram();
        if (glCreateProgram != 0) {
            for (int i = 0; i < 2; i++) {
                GLES20.glAttachShader(glCreateProgram, iArr[i]);
                a(ke8, null);
            }
            GLES20.glLinkProgram(glCreateProgram);
            int[] iArr2 = new int[1];
            GLES20.glGetProgramiv(glCreateProgram, 35714, iArr2, 0);
            if (iArr2[0] == 0) {
                kg8.o("GLContext", "[linkProgram] error, logInfo:" + GLES20.glGetProgramInfoLog(glCreateProgram), null);
                GLES20.glDeleteProgram(glCreateProgram);
                return -1;
            }
        } else {
            glCreateProgram = -1;
        }
        return glCreateProgram;
    }

    public static final int c(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        if (glCreateShader == 0) {
            return -1;
        }
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        String glGetShaderInfoLog = GLES20.glGetShaderInfoLog(glCreateShader);
        kg8.o("GLContext", "[compileShader] error, logInfo:" + glGetShaderInfoLog, null);
        GLES20.glDeleteShader(glCreateShader);
        return glCreateShader;
    }

    public static final int d(ke8 ke8) {
        Intrinsics.checkNotNullParameter(ke8, "<this>");
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729);
        GLES20.glBindTexture(3553, 0);
        return iArr[0];
    }
}
