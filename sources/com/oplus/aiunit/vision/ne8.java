package com.oplus.aiunit.vision;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLES30;
import com.oplus.gallery.jni.SharedHardwareBuffer;
import java.nio.FloatBuffer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GLContextRender.kt */
/* loaded from: classes9.dex */
public final class ne8 {

    /* compiled from: GLContextRender.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "runOnGLContext: error.";
        }
    }

    public static final void a(ke8 ke8, SharedHardwareBuffer sharedHardwareBuffer, SharedHardwareBuffer sharedHardwareBuffer2, int i, int i2) {
        int i3;
        int d = le8.d(ke8);
        int d2 = le8.d(ke8);
        sharedHardwareBuffer.bindTexture(3553, d);
        sharedHardwareBuffer2.bindTexture(3553, d2);
        sf8 sf8 = new sf8(d, d2);
        ke8 ke82 = ke8.f6277a;
        int b = le8.b(ke82, "#version 300 es\n                precision mediump float;\n                \n                layout(location = 0) in vec4 vPosition;\n                layout(location = 1) in vec2 vCoordinate;\n                out vec2 vTextureCoord;\n                \n                void main(){\n                    gl_Position = vPosition;\n                    vTextureCoord = vCoordinate;\n                }", "#version 300 es\n                precision mediump float;\n                \n                in mediump vec2 vTextureCoord;\n                uniform mediump sampler2D textureSampler;\n                out mediump vec4 outColor;\n                \n                void main(){\n                    outColor = texture(textureSampler, vTextureCoord);\n                }");
        sf8.c = b;
        sf8.g = GLES20.glGetUniformLocation(b, "textureSampler");
        int[] iArr = sf8.f;
        GLES20.glGenBuffers(2, iArr, 0);
        GLES20.glBindBuffer(34962, iArr[0]);
        FloatBuffer floatBuffer = sf8.i;
        GLES20.glBufferData(34962, floatBuffer.capacity() * 4, floatBuffer, 35044);
        GLES20.glBindBuffer(34962, iArr[1]);
        FloatBuffer floatBuffer2 = sf8.j;
        GLES20.glBufferData(34962, floatBuffer2.capacity() * 4, floatBuffer2, 35044);
        int[] iArr2 = sf8.e;
        GLES30.glGenVertexArrays(1, iArr2, 0);
        GLES30.glBindVertexArray(iArr2[0]);
        GLES20.glBindBuffer(34962, iArr[0]);
        GLES20.glEnableVertexAttribArray(0);
        GLES20.glVertexAttribPointer(0, 2, 5126, false, 0, 0);
        GLES20.glEnableVertexAttribArray(1);
        GLES20.glBindBuffer(34962, iArr[1]);
        GLES20.glVertexAttribPointer(1, 2, 5126, false, 0, 0);
        GLES20.glBindBuffer(34962, 0);
        GLES30.glBindVertexArray(0);
        String str = sf8.k;
        le8.a(ke82, str);
        GLES20.glViewport(0, 0, i, i2);
        if (sf8.b == -1) {
            int i4 = sf8.f11443a;
            Intrinsics.checkNotNullParameter(ke82, "<this>");
            le8.a(ke82, null);
            int[] iArr3 = new int[1];
            GLES20.glGenFramebuffers(1, iArr3, 0);
            GLES20.glBindFramebuffer(36160, iArr3[0]);
            GLES20.glBindTexture(3553, i4);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, i4, 0);
            int glCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
            if (glCheckFramebufferStatus != 36053) {
                bm9.a("[createFBO] error, error code:", glCheckFramebufferStatus, "GLContext", null);
                i3 = -1;
            } else {
                GLES20.glBindFramebuffer(36160, 0);
                i3 = iArr3[0];
            }
            sf8.b = i3;
        }
        GLES20.glBindFramebuffer(36160, sf8.b);
        le8.a(ke82, str);
        GLES20.glUseProgram(sf8.c);
        GLES30.glBindVertexArray(iArr2[0]);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, sf8.d);
        GLES20.glUniform1i(sf8.g, 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES30.glBindVertexArray(0);
        GLES20.glBindFramebuffer(36160, 0);
        le8.a(ke82, str);
        int i5 = sf8.b;
        if (i5 != -1) {
            int[] iArr4 = sf8.h;
            iArr4[0] = i5;
            GLES20.glDeleteBuffers(1, iArr4, 0);
        }
        int i6 = sf8.c;
        if (i6 != -1) {
            GLES20.glDeleteProgram(i6);
            GLES20.glDeleteBuffers(iArr.length, iArr, 0);
            GLES30.glDeleteVertexArrays(iArr2.length, iArr2, 0);
        }
        sharedHardwareBuffer2.waitFence(sharedHardwareBuffer2.createFence());
        int[] iArr5 = {d, d2};
        Intrinsics.checkNotNullParameter(ke8, "<this>");
        Intrinsics.checkNotNullParameter(iArr5, "textures");
        GLES20.glDeleteTextures(2, iArr5, 0);
    }

    public static Object b(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        lvd lvd = new lvd();
        try {
            EGLDisplay eGLDisplay = lvd.f6935a;
            EGLSurface eGLSurface = lvd.c;
            boolean eglMakeCurrent = EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, lvd.b);
            if (!eglMakeCurrent) {
                kg8.o("OfflineEGLCore", "[makeCurrent] error, errorCode:" + EGL14.eglGetError(), null);
            }
            if (eglMakeCurrent) {
                return function1.invoke(ke8.f6277a);
            }
        } finally {
            try {
                return null;
            } finally {
            }
        }
        return null;
    }
}
