package com.oplus.tbl.exoplayer2.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.GLU;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.text.TextUtils;
import androidx.annotation.DoNotInline;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.p15;
import com.oplus.aiunit.vision.zm7;
import com.oplus.tbl.exoplayer2.ColorInfo;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes5.dex */
public final class GlUtil {
    private static final int EGL_GL_COLORSPACE_DISPLAY_P3_LINEAR_EXT = 13154;
    private static final String EXTENSION_COLORSPACE_BT2020_HLG = "EGL_EXT_gl_colorspace_bt2020_hlg";
    private static final String EXTENSION_COLORSPACE_BT2020_PQ = "EGL_EXT_gl_colorspace_bt2020_pq";
    private static final String EXTENSION_COLOR_SPACE_DISPLAY_P3 = "EGL_EXT_gl_colorspace_display_p3";
    private static final String EXTENSION_COLOR_SPACE_DISPLAY_P3_LINEAR = "EGL_EXT_gl_colorspace_display_p3_linear";
    private static final String EXTENSION_COLOR_SPACE_DISPLAY_P3_PASSTHROUGH = "EXT_gl_colorspace_display_p3_passthrough";
    private static final String EXTENSION_PROTECTED_CONTENT = "EGL_EXT_protected_content";
    private static final String EXTENSION_SURFACELESS_CONTEXT = "EGL_KHR_surfaceless_context";
    private static final String EXTENSION_YUV_TARGET = "GL_EXT_YUV_target";
    private static final long GL_FENCE_SYNC_FAILED = 0;
    public static final int HOMOGENEOUS_COORDINATE_VECTOR_SIZE = 4;
    public static final float LENGTH_NDC = 2.0f;
    private static final String TAG = "GlUtil";
    public static final int[] EGL_CONFIG_ATTRIBUTES_RGBA_8888 = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};
    public static final int[] EGL_CONFIG_ATTRIBUTES_RGBA_1010102 = {12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12325, 0, 12326, 0, 12344};
    private static final int EGL_GL_COLORSPACE_KHR = 12445;
    private static final int EGL_GL_COLORSPACE_BT2020_PQ_EXT = 13120;
    private static final int[] EGL_WINDOW_SURFACE_ATTRIBUTES_BT2020_PQ = {EGL_GL_COLORSPACE_KHR, EGL_GL_COLORSPACE_BT2020_PQ_EXT, 12344, 12344};
    private static final int EGL_GL_COLORSPACE_BT2020_HLG_EXT = 13632;
    private static final int[] EGL_WINDOW_SURFACE_ATTRIBUTES_BT2020_HLG = {EGL_GL_COLORSPACE_KHR, EGL_GL_COLORSPACE_BT2020_HLG_EXT, 12344, 12344};
    private static final int[] EGL_WINDOW_SURFACE_ATTRIBUTES_NONE = {12344};
    private static final int EGL_GL_COLORSPACE_DISPLAY_P3_EXT = 13155;
    private static final int[] EGL_WINDOW_SURFACE_ATTRIBUTES_DISPLAY_P3 = {EGL_GL_COLORSPACE_KHR, EGL_GL_COLORSPACE_DISPLAY_P3_EXT, 12344, 12344};
    private static final int EGL_GL_COLORSPACE_DISPLAY_P3_PASSTHROUGH_EXT = 13456;
    private static final int[] EGL_WINDOW_SURFACE_ATTRIBUTES_DISPLAY_P3_PASSTHROUGH = {EGL_GL_COLORSPACE_KHR, EGL_GL_COLORSPACE_DISPLAY_P3_PASSTHROUGH_EXT, 12344, 12344};

    @RequiresApi(17)
    /* loaded from: classes5.dex */
    public static final class Api17 {
        private Api17() {
        }

        @DoNotInline
        public static void checkEglException(String str) {
            int eglGetError = EGL14.eglGetError();
            if (eglGetError != 12288) {
                throw new GlException(p15.a(eglGetError, zm7.b(str, ", error code: 0x")));
            }
        }

        @DoNotInline
        public static EGLContext createEglContext(EGLContext eGLContext, EGLDisplay eGLDisplay, int i, int[] iArr) {
            EGLContext eglCreateContext = EGL14.eglCreateContext(eGLDisplay, getEglConfig(eGLDisplay, iArr), eGLContext, new int[]{12440, i, 12344}, 0);
            if (eglCreateContext != null) {
                GlUtil.checkGlError();
                return eglCreateContext;
            }
            EGL14.eglTerminate(eGLDisplay);
            throw new GlException(bic.a("eglCreateContext() failed to create a valid context. The device may not support EGL version ", i));
        }

        @DoNotInline
        public static EGLSurface createEglPbufferSurface(EGLDisplay eGLDisplay, int[] iArr, int[] iArr2) {
            EGLSurface eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, getEglConfig(eGLDisplay, iArr), iArr2, 0);
            checkEglException("Error creating a new EGL Pbuffer surface");
            return eglCreatePbufferSurface;
        }

        @DoNotInline
        public static EGLSurface createEglSurface(EGLDisplay eGLDisplay, Object obj, int[] iArr, int[] iArr2) {
            EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, getEglConfig(eGLDisplay, iArr), obj, iArr2, 0);
            checkEglException("Error creating a new EGL surface");
            return eglCreateWindowSurface;
        }

        @DoNotInline
        public static void destroyEglContext(@Nullable EGLDisplay eGLDisplay, @Nullable EGLContext eGLContext) {
            if (eGLDisplay != null) {
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
                checkEglException("Error releasing context");
                if (eGLContext != null) {
                    EGL14.eglDestroyContext(eGLDisplay, eGLContext);
                    checkEglException("Error destroying context");
                }
                EGL14.eglReleaseThread();
                checkEglException("Error releasing thread");
                EGL14.eglTerminate(eGLDisplay);
                checkEglException("Error terminating display");
            }
        }

        @DoNotInline
        public static void destroyEglSurface(@Nullable EGLDisplay eGLDisplay, @Nullable EGLSurface eGLSurface) {
            if (eGLDisplay != null && eGLSurface != null && EGL14.eglGetCurrentSurface(12377) != EGL14.EGL_NO_SURFACE) {
                if (!Util.isQualcommHardware() && getCurrentContext() != null) {
                    EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
                    EGL14.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface2, getCurrentContext());
                }
                EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
                checkEglException("Error destroying surface");
            }
        }

        @DoNotInline
        public static void focusRenderTarget(EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, int i, int i2, int i3) {
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
            checkEglException("Error making context current");
            GlUtil.focusFramebufferUsingCurrentContext(i, i2, i3);
        }

        @DoNotInline
        public static int getContextMajorVersion() {
            int[] iArr = new int[1];
            EGL14.eglQueryContext(EGL14.eglGetDisplay(0), EGL14.eglGetCurrentContext(), 12440, iArr, 0);
            GlUtil.checkGlError();
            return iArr[0];
        }

        @DoNotInline
        public static EGLContext getCurrentContext() {
            return EGL14.eglGetCurrentContext();
        }

        @DoNotInline
        public static EGLDisplay getDefaultEglDisplay() {
            EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
            GlUtil.checkGlException(!eglGetDisplay.equals(EGL14.EGL_NO_DISPLAY), "No EGL display.");
            GlUtil.checkGlException(EGL14.eglInitialize(eglGetDisplay, new int[1], 0, new int[1], 0), "Error in eglInitialize.");
            GlUtil.checkGlError();
            return eglGetDisplay;
        }

        @DoNotInline
        private static EGLConfig getEglConfig(EGLDisplay eGLDisplay, int[] iArr) {
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (EGL14.eglChooseConfig(eGLDisplay, iArr, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                return eGLConfigArr[0];
            }
            throw new GlException("eglChooseConfig failed.");
        }

        @DoNotInline
        public static boolean isExtensionSupported(String str) {
            String eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
            if (eglQueryString == null || !eglQueryString.contains(str)) {
                return false;
            }
            return true;
        }
    }

    @RequiresApi(18)
    /* loaded from: classes5.dex */
    public static final class Api18 {
        private Api18() {
        }

        @DoNotInline
        public static long createSyncFence() {
            long glFenceSync = GLES30.glFenceSync(37143, 0);
            GlUtil.checkGlError();
            GLES20.glFlush();
            GlUtil.checkGlError();
            return glFenceSync;
        }

        @DoNotInline
        public static void deleteSyncObject(long j) {
            GLES30.glDeleteSync(j);
            GlUtil.checkGlError();
        }

        @DoNotInline
        public static void waitSync(long j) {
            GLES30.glWaitSync(j, 0, -1);
            GlUtil.checkGlError();
        }
    }

    /* loaded from: classes5.dex */
    public static final class Attribute {
        @Nullable
        private Buffer buffer;
        private final int index;
        private final int location;
        public final String name;
        private int size;

        public Attribute(int i, int i2) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i, 35722, iArr, 0);
            int i3 = iArr[0];
            byte[] bArr = new byte[i3];
            int[] iArr2 = new int[1];
            GLES20.glGetActiveAttrib(i, i2, i3, iArr2, 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, GlUtil.strlen(bArr));
            this.name = str;
            this.location = GLES20.glGetAttribLocation(i, str);
            this.index = i2;
        }

        public void bind() {
            GLES20.glBindBuffer(34962, 0);
            GLES20.glVertexAttribPointer(this.location, this.size, 5126, false, 0, (Buffer) Assertions.checkNotNull(this.buffer, "call setBuffer before bind"));
            GLES20.glEnableVertexAttribArray(this.index);
            GlUtil.checkGlError();
        }

        public void setBuffer(float[] fArr, int i) {
            this.buffer = GlUtil.createBuffer(fArr);
            this.size = i;
        }
    }

    /* loaded from: classes5.dex */
    public static final class GlException extends Exception {
        public GlException(String str) {
            super(str);
        }
    }

    /* loaded from: classes5.dex */
    public static final class Uniform {
        private final int location;
        public final String name;
        private int texId;
        private final int type;
        private int unit;
        private final float[] value = new float[1];

        public Uniform(int i, int i2) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i, 35719, iArr, 0);
            int[] iArr2 = new int[1];
            int i3 = iArr[0];
            byte[] bArr = new byte[i3];
            GLES20.glGetActiveUniform(i, i2, i3, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, GlUtil.strlen(bArr));
            this.name = str;
            this.location = GLES20.glGetUniformLocation(i, str);
            this.type = iArr2[0];
        }

        public void bind() {
            if (this.type == 5126) {
                GLES20.glUniform1fv(this.location, 1, this.value, 0);
                GlUtil.checkGlError();
            } else if (this.texId != 0) {
                GLES20.glActiveTexture(this.unit + 33984);
                int i = this.type;
                if (i == 36198) {
                    GLES20.glBindTexture(36197, this.texId);
                } else if (i == 35678) {
                    GLES20.glBindTexture(3553, this.texId);
                } else {
                    throw new IllegalStateException("unexpected uniform type: " + this.type);
                }
                GLES20.glUniform1i(this.location, this.unit);
                GLES20.glTexParameteri(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729);
                GLES20.glTexParameteri(3553, 10241, 9729);
                GLES20.glTexParameteri(3553, 10242, 33071);
                GLES20.glTexParameteri(3553, 10243, 33071);
                GlUtil.checkGlError();
            } else {
                throw new IllegalStateException("call setSamplerTexId before bind");
            }
        }

        public void setFloat(float f) {
            this.value[0] = f;
        }

        public void setSamplerTexId(int i, int i2) {
            this.texId = i;
            this.unit = i2;
        }
    }

    private GlUtil() {
    }

    private static void addShader(int i, String str, int i2) {
        int glCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 1) {
            throwGlError(GLES20.glGetShaderInfoLog(glCreateShader) + ", source: " + str);
        }
        GLES20.glAttachShader(i2, glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        checkGlError();
    }

    private static void assertValidTextureSize(int i, int i2) {
        boolean z = true;
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(3379, iArr, 0);
        int i3 = iArr[0];
        if (i3 <= 0) {
            z = false;
        }
        Assertions.checkState(z, "Create a OpenGL context first or run the GL methods on an OpenGL thread.");
        if (i < 0 || i2 < 0) {
            throw new GlException("width or height is less than 0");
        } else if (i > i3 || i2 > i3) {
            throw new GlException(bic.a("width or height is greater than GL_MAX_TEXTURE_SIZE ", i3));
        }
    }

    public static void awaitSyncObject(long j) {
        if (j == 0) {
            GLES20.glFinish();
        } else {
            Api18.waitSync(j);
        }
    }

    public static void bindTexture(int i, int i2) {
        GLES20.glBindTexture(i, i2);
        checkGlError();
        GLES20.glTexParameteri(i, BmLocated.HALF_RIGHT_BOTTOM, 9729);
        checkGlError();
        GLES20.glTexParameteri(i, 10241, 9729);
        checkGlError();
        GLES20.glTexParameteri(i, 10242, 33071);
        checkGlError();
        GLES20.glTexParameteri(i, 10243, 33071);
        checkGlError();
    }

    public static void checkGlError() {
        while (true) {
            int glGetError = GLES20.glGetError();
            if (glGetError != 0) {
                Log.e(TAG, "glError " + GLU.gluErrorString(glGetError));
            } else {
                return;
            }
        }
    }

    public static void checkGlException(boolean z, String str) {
        if (!z) {
            throw new GlException(str);
        }
    }

    public static void clearFocusedBuffers() {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClearDepthf(1.0f);
        GLES20.glClear(16640);
        checkGlError();
    }

    public static int compileProgram(String[] strArr, String[] strArr2) {
        return compileProgram(TextUtils.join("\n", strArr), TextUtils.join("\n", strArr2));
    }

    public static float[] create4x4IdentityMatrix() {
        float[] fArr = new float[16];
        setToIdentity(fArr);
        return fArr;
    }

    public static FloatBuffer createBuffer(float[] fArr) {
        return (FloatBuffer) createBuffer(fArr.length).put(fArr).flip();
    }

    @RequiresApi(17)
    public static EGLContext createEglContext(EGLDisplay eGLDisplay) {
        return createEglContext(EGL14.EGL_NO_CONTEXT, eGLDisplay, 2, EGL_CONFIG_ATTRIBUTES_RGBA_8888);
    }

    @RequiresApi(17)
    public static EGLSurface createEglSurface(EGLDisplay eGLDisplay, Object obj, ColorInfo colorInfo, boolean z) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int i = colorInfo.colorTransfer;
        int i2 = colorInfo.colorSpace;
        if (i == 3 || i == 10) {
            int[] iArr4 = EGL_CONFIG_ATTRIBUTES_RGBA_8888;
            if (i2 != 10) {
                iArr3 = EGL_WINDOW_SURFACE_ATTRIBUTES_NONE;
            } else if (isDisplayP3PassthroughExtensionSupported()) {
                iArr3 = EGL_WINDOW_SURFACE_ATTRIBUTES_DISPLAY_P3_PASSTHROUGH;
            } else if (isDisplayP3ExtensionSupported()) {
                iArr3 = EGL_WINDOW_SURFACE_ATTRIBUTES_DISPLAY_P3;
            } else {
                throw new GlException("Display P3 OpenGL output isn't supported.");
            }
            iArr = iArr3;
            iArr2 = iArr4;
        } else if (i == 7 || i == 6) {
            iArr2 = EGL_CONFIG_ATTRIBUTES_RGBA_1010102;
            if (z) {
                iArr = EGL_WINDOW_SURFACE_ATTRIBUTES_NONE;
            } else if (i == 6) {
                if (isBt2020PqExtensionSupported()) {
                    iArr = EGL_WINDOW_SURFACE_ATTRIBUTES_BT2020_PQ;
                } else {
                    throw new GlException("BT.2020 PQ OpenGL output isn't supported.");
                }
            } else if (isBt2020HlgExtensionSupported()) {
                iArr = EGL_WINDOW_SURFACE_ATTRIBUTES_BT2020_HLG;
            } else {
                throw new GlException("BT.2020 HLG OpenGL output isn't supported.");
            }
        } else {
            throw new IllegalArgumentException(bic.a("Unsupported color transfer: ", i));
        }
        return Api17.createEglSurface(eGLDisplay, obj, iArr2, iArr);
    }

    public static int createExternalTexture() {
        int generateTexture = generateTexture();
        bindTexture(36197, generateTexture);
        return generateTexture;
    }

    public static int createFboForTexture(int i) {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        checkGlError();
        GLES20.glBindFramebuffer(36160, iArr[0]);
        checkGlError();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
        checkGlError();
        return iArr[0];
    }

    @RequiresApi(17)
    public static EGLSurface createFocusedPlaceholderEglSurface(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        EGLSurface eGLSurface;
        int[] iArr = EGL_CONFIG_ATTRIBUTES_RGBA_8888;
        if (isSurfacelessContextExtensionSupported()) {
            eGLSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurface = createPbufferSurface(eGLDisplay, 1, 1, iArr);
        }
        focusEglSurface(eGLDisplay, eGLContext, eGLSurface, 1, 1);
        return eGLSurface;
    }

    @RequiresApi(17)
    public static long createGlSyncFence() {
        if (Api17.getContextMajorVersion() >= 3) {
            return Api18.createSyncFence();
        }
        return 0;
    }

    @RequiresApi(17)
    private static EGLSurface createPbufferSurface(EGLDisplay eGLDisplay, int i, int i2, int[] iArr) {
        return Api17.createEglPbufferSurface(eGLDisplay, iArr, new int[]{12375, i, 12374, i2, 12344});
    }

    public static int createTexture(Bitmap bitmap) {
        int generateTexture = generateTexture();
        setTexture(generateTexture, bitmap);
        return generateTexture;
    }

    private static int createTextureUninitialized(int i, int i2, int i3, int i4) {
        assertValidTextureSize(i, i2);
        int generateTexture = generateTexture();
        bindTexture(3553, generateTexture);
        GLES20.glTexImage2D(3553, 0, i3, i, i2, 0, 6408, i4, null);
        checkGlError();
        return generateTexture;
    }

    public static float[] createVertexBuffer(List<float[]> list) {
        float[] fArr = new float[list.size() * 4];
        for (int i = 0; i < list.size(); i++) {
            System.arraycopy(list.get(i), 0, fArr, i * 4, 4);
        }
        return fArr;
    }

    public static void deleteFbo(int i) {
        GLES20.glDeleteFramebuffers(1, new int[]{i}, 0);
        checkGlError();
    }

    public static void deleteRbo(int i) {
        GLES20.glDeleteRenderbuffers(1, new int[]{i}, 0);
        checkGlError();
    }

    public static void deleteSyncObject(long j) {
        if (Util.SDK_INT >= 18) {
            Api18.deleteSyncObject(j);
        }
    }

    public static void deleteSyncObjectQuietly(long j) {
        if (Util.SDK_INT >= 18) {
            try {
                Api18.deleteSyncObject(j);
            } catch (GlException unused) {
            }
        }
    }

    public static void deleteTexture(int i) {
        GLES20.glDeleteTextures(1, new int[]{i}, 0);
        checkGlError();
    }

    @RequiresApi(17)
    public static void destroyEglContext(@Nullable EGLDisplay eGLDisplay, @Nullable EGLContext eGLContext) {
        Api17.destroyEglContext(eGLDisplay, eGLContext);
    }

    @RequiresApi(17)
    public static void destroyEglSurface(@Nullable EGLDisplay eGLDisplay, @Nullable EGLSurface eGLSurface) {
        Api17.destroyEglSurface(eGLDisplay, eGLSurface);
    }

    @RequiresApi(17)
    public static void focusEglSurface(EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, int i, int i2) {
        Api17.focusRenderTarget(eGLDisplay, eGLContext, eGLSurface, 0, i, i2);
    }

    @RequiresApi(17)
    public static void focusFramebuffer(EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, int i, int i2, int i3) {
        Api17.focusRenderTarget(eGLDisplay, eGLContext, eGLSurface, i, i2, i3);
    }

    public static void focusFramebufferUsingCurrentContext(int i, int i2, int i3) {
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(36006, iArr, 0);
        if (iArr[0] != i) {
            GLES20.glBindFramebuffer(36160, i);
        }
        checkGlError();
        GLES20.glViewport(0, 0, i2, i3);
        checkGlError();
    }

    public static int generateTexture() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        checkGlError();
        return iArr[0];
    }

    public static Attribute[] getAttributes(int i) {
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(i, 35721, iArr, 0);
        int i2 = iArr[0];
        if (i2 == 2) {
            Attribute[] attributeArr = new Attribute[i2];
            for (int i3 = 0; i3 < iArr[0]; i3++) {
                attributeArr[i3] = new Attribute(i, i3);
            }
            return attributeArr;
        }
        throw new IllegalStateException("expected two attributes");
    }

    @RequiresApi(17)
    public static long getContextMajorVersion() {
        return (long) Api17.getContextMajorVersion();
    }

    @RequiresApi(17)
    public static EGLContext getCurrentContext() {
        return Api17.getCurrentContext();
    }

    @RequiresApi(17)
    public static EGLDisplay getDefaultEglDisplay() {
        return Api17.getDefaultEglDisplay();
    }

    @Nullable
    public static String getEGLExtensionSupported() {
        if (Util.SDK_INT < 17) {
            return null;
        }
        if (!Util.areEqual(Api17.getCurrentContext(), EGL14.EGL_NO_CONTEXT)) {
            return EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
        }
        try {
            EGLDisplay defaultEglDisplay = getDefaultEglDisplay();
            EGLContext createEglContext = createEglContext(defaultEglDisplay);
            String eglQueryString = EGL14.eglQueryString(defaultEglDisplay, 12373);
            destroyEglContext(defaultEglDisplay, createEglContext);
            return eglQueryString;
        } catch (GlException unused) {
            return null;
        }
    }

    public static float[] getNormalizedCoordinateBounds() {
        return new float[]{-1.0f, -1.0f, 0.0f, 1.0f, 1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f};
    }

    public static float[] getTextureCoordinateBounds() {
        return new float[]{0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f};
    }

    public static Uniform[] getUniforms(int i) {
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(i, 35718, iArr, 0);
        Uniform[] uniformArr = new Uniform[iArr[0]];
        for (int i2 = 0; i2 < iArr[0]; i2++) {
            uniformArr[i2] = new Uniform(i, i2);
        }
        return uniformArr;
    }

    public static boolean isBt2020HlgExtensionSupported() {
        if (Util.SDK_INT < 17 || !Api17.isExtensionSupported(EXTENSION_COLORSPACE_BT2020_HLG)) {
            return false;
        }
        return true;
    }

    public static boolean isBt2020PqExtensionSupported() {
        if (Util.SDK_INT < 33 || !Api17.isExtensionSupported("EGL_EXT_gl_colorspace_bt2020_pq")) {
            return false;
        }
        return true;
    }

    public static boolean isDisplayP3ExtensionSupported() {
        if (Util.SDK_INT < 17 || !Api17.isExtensionSupported(EXTENSION_COLOR_SPACE_DISPLAY_P3)) {
            return false;
        }
        return true;
    }

    public static boolean isDisplayP3PassthroughExtensionSupported() {
        if (Util.SDK_INT < 28 || !Api17.isExtensionSupported(EXTENSION_COLOR_SPACE_DISPLAY_P3_PASSTHROUGH)) {
            return false;
        }
        return true;
    }

    public static boolean isProtectedContentExtensionSupported(Context context) {
        int i = Util.SDK_INT;
        if (i < 24) {
            return false;
        }
        if (i < 26 && ("samsung".equals(Util.MANUFACTURER) || "XT1650".equals(Util.MODEL))) {
            return false;
        }
        if (i >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) {
            return Api17.isExtensionSupported(EXTENSION_PROTECTED_CONTENT);
        }
        return false;
    }

    public static boolean isSurfacelessContextExtensionSupported() {
        if (Util.SDK_INT < 17 || !Api17.isExtensionSupported("EGL_KHR_surfaceless_context")) {
            return false;
        }
        return true;
    }

    public static boolean isYuvTargetExtensionSupported() {
        String glGetString;
        if (Util.SDK_INT < 17) {
            return false;
        }
        if (Util.areEqual(Api17.getCurrentContext(), EGL14.EGL_NO_CONTEXT)) {
            try {
                EGLDisplay defaultEglDisplay = getDefaultEglDisplay();
                EGLContext createEglContext = createEglContext(defaultEglDisplay);
                createFocusedPlaceholderEglSurface(createEglContext, defaultEglDisplay);
                glGetString = GLES20.glGetString(7939);
                destroyEglContext(defaultEglDisplay, createEglContext);
            } catch (GlException unused) {
                return false;
            }
        } else {
            glGetString = GLES20.glGetString(7939);
        }
        if (glGetString == null || !glGetString.contains(EXTENSION_YUV_TARGET)) {
            return false;
        }
        return true;
    }

    public static void setTexture(int i, Bitmap bitmap) {
        assertValidTextureSize(bitmap.getWidth(), bitmap.getHeight());
        bindTexture(3553, i);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        checkGlError();
    }

    public static void setToIdentity(float[] fArr) {
        Matrix.setIdentityM(fArr, 0);
    }

    /* access modifiers changed from: private */
    public static int strlen(byte[] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            if (bArr[i] == 0) {
                return i;
            }
        }
        return bArr.length;
    }

    private static void throwGlError(String str) {
        Log.e(TAG, str);
    }

    public static int compileProgram(String str, String str2) {
        int glCreateProgram = GLES20.glCreateProgram();
        checkGlError();
        addShader(35633, str, glCreateProgram);
        addShader(35632, str2, glCreateProgram);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 1) {
            throwGlError("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(glCreateProgram));
        }
        checkGlError();
        return glCreateProgram;
    }

    private static FloatBuffer createBuffer(int i) {
        return ByteBuffer.allocateDirect(i * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    @RequiresApi(17)
    public static EGLContext createEglContext(EGLContext eGLContext, EGLDisplay eGLDisplay, @IntRange(from = 2, to = 3) int i, int[] iArr) {
        boolean z = false;
        Assertions.checkArgument(Arrays.equals(iArr, EGL_CONFIG_ATTRIBUTES_RGBA_8888) || Arrays.equals(iArr, EGL_CONFIG_ATTRIBUTES_RGBA_1010102));
        if (i == 2 || i == 3) {
            z = true;
        }
        Assertions.checkArgument(z);
        return Api17.createEglContext(eGLContext, eGLDisplay, i, iArr);
    }

    public static int createTexture(int i, int i2, boolean z) {
        if (!z) {
            return createTextureUninitialized(i, i2, 6408, 5121);
        }
        Assertions.checkState(Util.SDK_INT >= 18, "GLES30 extensions are not supported below API 18.");
        return createTextureUninitialized(i, i2, 34842, 5131);
    }
}
