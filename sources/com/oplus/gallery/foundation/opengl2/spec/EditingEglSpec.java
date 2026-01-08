package com.oplus.gallery.foundation.opengl2.spec;

import android.hardware.HardwareBuffer;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLSurface;
import android.view.Surface;
import androidx.annotation.RequiresApi;
import androidx.graphics.opengl.egl.EGLConfigAttributes;
import androidx.graphics.opengl.egl.EGLSpec;
import androidx.graphics.opengl.egl.EGLVersion;
import androidx.opengl.EGLExt;
import androidx.opengl.EGLImageKHR;
import androidx.opengl.EGLSyncKHR;
import com.heytap.cloudkit.libsync.push.CloudPushMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditingEglSpec.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/foundation/opengl2/spec/EditingEglSpec;", "Landroidx/graphics/opengl/egl/EGLSpec;", com.baidu.mapauto.auth.net.a.b, "b", "libopengl_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class EditingEglSpec implements EGLSpec {

    /* renamed from: a  reason: collision with root package name */
    public final b f13984a;
    public final /* synthetic */ EGLSpec b;
    public final int[] c;

    /* compiled from: EditingEglSpec.kt */
    /* loaded from: classes9.dex */
    public static final class a implements b {

        /* renamed from: a  reason: collision with root package name */
        public static final a f13985a = new a();

        @Override // com.oplus.gallery.foundation.opengl2.spec.EditingEglSpec.b
        public final EGLContext a() {
            EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
            Intrinsics.checkNotNullExpressionValue(eGLContext, "EGL_NO_CONTEXT");
            return eGLContext;
        }
    }

    /* compiled from: EditingEglSpec.kt */
    /* loaded from: classes9.dex */
    public interface b {
        EGLContext a();
    }

    public EditingEglSpec() {
        this(0);
    }

    @Override // androidx.graphics.opengl.egl.EGLSpec
    public final int eglClientWaitSyncKHR(EGLSyncKHR eGLSyncKHR, int i, long j) {
        Intrinsics.checkNotNullParameter(eGLSyncKHR, CloudPushMessage.OP_SYNC);
        return this.b.eglClientWaitSyncKHR(eGLSyncKHR, i, j);
    }

    @Override // androidx.graphics.opengl.egl.EGLSpec
    public final EGLContext eglCreateContext(EGLConfig eGLConfig) {
        Intrinsics.checkNotNullParameter(eGLConfig, "config");
        EGLContext eglCreateContext = EGL14.eglCreateContext(EGL14.eglGetDisplay(0), eGLConfig, this.f13984a.a(), this.c, 0);
        Intrinsics.checkNotNullExpressionValue(eglCreateContext, "eglCreateContext(...)");
        return eglCreateContext;
    }

    @Override // androidx.graphics.opengl.egl.EGLSpec
    @RequiresApi(26)
    public final EGLImageKHR eglCreateImageFromHardwareBuffer(HardwareBuffer hardwareBuffer) {
        Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
        return this.b.eglCreateImageFromHardwareBuffer(hardwareBuffer);
    }

    @Override // androidx.graphics.opengl.egl.EGLSpec
    public final EGLSurface eglCreatePBufferSurface(EGLConfig eGLConfig, EGLConfigAttributes eGLConfigAttributes) {
        Intrinsics.checkNotNullParameter(eGLConfig, "config");
        return this.b.eglCreatePBufferSurface(eGLConfig, eGLConfigAttributes);
    }

    @Override // androidx.graphics.opengl.egl.EGLSpec
    public final EGLSyncKHR eglCreateSyncKHR(int i, EGLConfigAttributes eGLConfigAttributes) {
        return this.b.eglCreateSyncKHR(i, eGLConfigAttributes);
    }

    @Override // androidx.graphics.opengl.egl.EGLSpec
    public final EGLSurface eglCreateWindowSurface(EGLConfig eGLConfig, Surface surface, EGLConfigAttributes eGLConfigAttributes) {
        Intrinsics.checkNotNullParameter(eGLConfig, "config");
        Intrinsics.checkNotNullParameter(surface, "surface");
        return this.b.eglCreateWindowSurface(eGLConfig, surface, eGLConfigAttributes);
    }

    @Override // androidx.graphics.opengl.egl.EGLSpec
    public final void eglDestroyContext(EGLContext eGLContext) {
        Intrinsics.checkNotNullParameter(eGLContext, "eglContext");
        this.b.eglDestroyContext(eGLContext);
    }

    @Override // androidx.graphics.opengl.egl.EGLSpec
    public final boolean eglDestroyImageKHR(EGLImageKHR eGLImageKHR) {
        Intrinsics.checkNotNullParameter(eGLImageKHR, "image");
        return this.b.eglDestroyImageKHR(eGLImageKHR);
    }

    @Override // androidx.graphics.opengl.egl.EGLSpec
    public final boolean eglDestroySurface(EGLSurface eGLSurface) {
        Intrinsics.checkNotNullParameter(eGLSurface, "surface");
        return this.b.eglDestroySurface(eGLSurface);
    }

    @Override // androidx.graphics.opengl.egl.EGLSpec
    public final boolean eglDestroySyncKHR(EGLSyncKHR eGLSyncKHR) {
        Intrinsics.checkNotNullParameter(eGLSyncKHR, CloudPushMessage.OP_SYNC);
        return this.b.eglDestroySyncKHR(eGLSyncKHR);
    }

    @Override // androidx.graphics.opengl.egl.EGLSpec
    public final EGLSurface eglGetCurrentDrawSurface() {
        return this.b.eglGetCurrentDrawSurface();
    }

    @Override // androidx.graphics.opengl.egl.EGLSpec
    public final EGLSurface eglGetCurrentReadSurface() {
        return this.b.eglGetCurrentReadSurface();
    }

    @Override // androidx.graphics.opengl.egl.EGLSpec
    public final int eglGetError() {
        return this.b.eglGetError();
    }

    @Override // androidx.graphics.opengl.egl.EGLSpec
    public final boolean eglGetSyncAttribKHR(EGLSyncKHR eGLSyncKHR, @EGLExt.Companion.EGLSyncAttribute int i, int[] iArr, int i2) {
        Intrinsics.checkNotNullParameter(eGLSyncKHR, CloudPushMessage.OP_SYNC);
        Intrinsics.checkNotNullParameter(iArr, "value");
        return this.b.eglGetSyncAttribKHR(eGLSyncKHR, i, iArr, i2);
    }

    @Override // androidx.graphics.opengl.egl.EGLSpec
    public final EGLVersion eglInitialize() {
        return this.b.eglInitialize();
    }

    @Override // androidx.graphics.opengl.egl.EGLSpec
    public final boolean eglMakeCurrent(EGLContext eGLContext, EGLSurface eGLSurface, EGLSurface eGLSurface2) {
        Intrinsics.checkNotNullParameter(eGLContext, "context");
        Intrinsics.checkNotNullParameter(eGLSurface, "drawSurface");
        Intrinsics.checkNotNullParameter(eGLSurface2, "readSurface");
        return this.b.eglMakeCurrent(eGLContext, eGLSurface, eGLSurface2);
    }

    @Override // androidx.graphics.opengl.egl.EGLSpec
    public final String eglQueryString(int i) {
        return this.b.eglQueryString(i);
    }

    @Override // androidx.graphics.opengl.egl.EGLSpec
    public final boolean eglQuerySurface(EGLSurface eGLSurface, int i, int[] iArr, int i2) {
        Intrinsics.checkNotNullParameter(eGLSurface, "surface");
        Intrinsics.checkNotNullParameter(iArr, "result");
        return this.b.eglQuerySurface(eGLSurface, i, iArr, i2);
    }

    @Override // androidx.graphics.opengl.egl.EGLSpec
    public final boolean eglSwapBuffers(EGLSurface eGLSurface) {
        Intrinsics.checkNotNullParameter(eGLSurface, "surface");
        return this.b.eglSwapBuffers(eGLSurface);
    }

    @Override // androidx.graphics.opengl.egl.EGLSpec
    public final String getErrorMessage() {
        return this.b.getErrorMessage();
    }

    @Override // androidx.graphics.opengl.egl.EGLSpec
    public final EGLConfig loadConfig(EGLConfigAttributes eGLConfigAttributes) {
        Intrinsics.checkNotNullParameter(eGLConfigAttributes, "configAttributes");
        return this.b.loadConfig(eGLConfigAttributes);
    }

    public /* synthetic */ EditingEglSpec(int i) {
        this(a.f13985a);
    }

    public EditingEglSpec(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "sharedContextGetter");
        this.f13984a = bVar;
        this.b = EGLSpec.V14;
        this.c = new int[]{12440, 3, 12344};
    }
}
