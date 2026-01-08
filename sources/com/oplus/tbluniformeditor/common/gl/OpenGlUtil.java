package com.oplus.tbluniformeditor.common.gl;

import android.content.res.Resources;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.GLU;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.zm7;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: classes12.dex */
public final class OpenGlUtil {

    /* renamed from: a  reason: collision with root package name */
    public static final String f16200a = e93.b("OpenGLUtil");

    /* loaded from: classes12.dex */
    public enum ColorFormat {
        NONE,
        ALPHA_8,
        ARGB_8888,
        ARGB_F16
    }

    /* loaded from: classes12.dex */
    public static final class GlException extends Exception {
        public GlException(String str) {
            super(str);
        }
    }

    public static void a(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        GLES20.glBindFramebuffer(36009, i2);
        GLES20.glBindFramebuffer(36008, i);
        GLES30.glBlitFramebuffer(0, 0, i3, i4, 0, i5, i6, i7, 16384, 9729);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public static void b() {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            cj0.f(f16200a, "GL error: " + GLU.gluErrorString(glGetError), null);
        }
    }

    public static void c(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            StringBuilder b = zm7.b(str, " GL error: ");
            b.append(GLU.gluErrorString(glGetError));
            cj0.f(f16200a, b.toString(), null);
        }
    }

    public static void d(int i, int i2, int i3, int i4) {
        if (-1 != i && -1 != i2 && i3 != 0 && i4 != 0) {
            int h = h();
            GLES20.glBindFramebuffer(36160, h);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
            int h2 = h();
            GLES20.glBindFramebuffer(36160, h2);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, i2, 0);
            a(h, h2, i3, i4, 0, i3, i4);
            f(h);
            f(h2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00bb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Bitmap e(int r17, int r18, int r19, android.graphics.Bitmap.Config r20) {
        /*
        // Method dump skipped, instructions count: 219
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.common.gl.OpenGlUtil.e(int, int, int, android.graphics.Bitmap$Config):android.graphics.Bitmap");
    }

    public static void f(int i) {
        if (i != 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{i}, 0);
            b();
        }
    }

    public static void g(int i) {
        if (i <= 0) {
            cj0.f(f16200a, "[destroyGlTexture] fail: invalid texture id", null);
        } else {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
        }
    }

    public static int h() {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        b();
        return iArr[0];
    }

    public static void i(int i, int i2, int i3, int i4) {
        GLES20.glBindTexture(3553, i);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glTexImage2D(3553, 0, 6408, i3, i4, 0, 6408, 5121, null);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, i2);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public static int j(String str, String str2) {
        int[] iArr = new int[1];
        int k = k(str, 35633);
        String str3 = f16200a;
        if (k == 0) {
            cj0.f(str3, "[loadProgram] load vertex shader failed", null);
            return 0;
        }
        int k2 = k(str2, 35632);
        if (k2 == 0) {
            cj0.f(str3, "[loadProgram] load fragment shader failed", null);
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        c("glCreateProgram");
        GLES20.glAttachShader(glCreateProgram, k);
        c("glAttachShader vertex");
        GLES20.glAttachShader(glCreateProgram, k2);
        c("glAttachShader fragment");
        GLES20.glLinkProgram(glCreateProgram);
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] <= 0) {
            cj0.f(str3, "[loadProgram] linking program failed", null);
            return 0;
        }
        GLES20.glDeleteShader(k);
        GLES20.glDeleteShader(k2);
        return glCreateProgram;
    }

    public static int k(String str, int i) {
        int[] iArr = new int[1];
        int glCreateShader = GLES20.glCreateShader(i);
        c("glCreateShader type=" + i);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        cj0.f(f16200a, "[loadShader] fail: " + GLES20.glGetShaderInfoLog(glCreateShader), null);
        return 0;
    }

    public static String l(int i, Resources resources) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(resources.openRawResource(i)));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                sb.append(readLine);
                sb.append("\n");
            } catch (IOException e) {
                cj0.f(f16200a, "Read file fail: " + e.getMessage(), null);
            }
        }
        bufferedReader.close();
        return sb.toString();
    }
}
