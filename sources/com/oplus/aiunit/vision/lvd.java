package com.oplus.aiunit.vision;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OfflineEGLCore.kt */
/* loaded from: classes9.dex */
public final class lvd {

    /* renamed from: a  reason: collision with root package name */
    public EGLDisplay f6935a;
    public EGLContext b;
    public EGLSurface c;

    public lvd() {
        this.f6935a = EGL14.EGL_NO_DISPLAY;
        this.b = EGL14.EGL_NO_CONTEXT;
        this.c = EGL14.EGL_NO_SURFACE;
        int[] iArr = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12344};
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        this.f6935a = eglGetDisplay;
        if (Intrinsics.areEqual(eglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            kg8.o("OfflineEGLCore", "[initEglContext] error from eglGetDisplay, errorCode:" + EGL14.eglGetError(), null);
            return;
        }
        int[] iArr2 = new int[2];
        if (!EGL14.eglInitialize(this.f6935a, iArr2, 0, iArr2, 1)) {
            kg8.o("OfflineEGLCore", "[initEglContext] error because eglInitialize, errorCode:" + EGL14.eglGetError(), null);
            return;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.f6935a, iArr, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            kg8.o("OfflineEGLCore", "[initEglContext] error from eglChooseConfig, errorCode:" + EGL14.eglGetError(), null);
            return;
        }
        EGLSurface eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(this.f6935a, eGLConfigArr[0], new int[]{12375, 1, 12374, 1, 12344}, 0);
        this.c = eglCreatePbufferSurface;
        if (Intrinsics.areEqual(eglCreatePbufferSurface, EGL14.EGL_NO_SURFACE)) {
            kg8.o("OfflineEGLCore", "[initEglContext] error from eglCreatePbufferSurface, errorCode:" + EGL14.eglGetError(), null);
            return;
        }
        this.b = EGL14.eglCreateContext(this.f6935a, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 3, 12344}, 0);
        int eglGetError = EGL14.eglGetError();
        if (eglGetError != 12288) {
            bm9.a("[initEglContext] error from eglCreateContext, errorCode:", eglGetError, "OfflineEGLCore", null);
        }
    }

    public final void a() {
        if (!Intrinsics.areEqual(this.f6935a, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.f6935a;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroyContext(this.f6935a, this.b);
            EGL14.eglDestroySurface(this.f6935a, this.c);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f6935a);
            this.f6935a = EGL14.EGL_NO_DISPLAY;
            this.b = EGL14.EGL_NO_CONTEXT;
            this.c = EGL14.EGL_NO_SURFACE;
        }
    }
}
