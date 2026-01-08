package com.oplus.aiunit.vision;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLSurface;
import androidx.graphics.opengl.egl.EGLConfigAttributes;
import androidx.graphics.opengl.egl.EGLVersion;
import com.oplus.gallery.foundation.opengl2.spec.EditingEglSpec;
import javax.microedition.khronos.egl.EGL10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GLContext.kt */
@SourceDebugExtension({"SMAP\nGLContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GLContext.kt\ncom/oplus/gallery/framework/editingability/pipeline/gl/GLContext\n+ 2 EGLConfigAttributes.kt\nandroidx/graphics/opengl/egl/EGLConfigAttributesKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n47#2:121\n47#2:123\n1#3:122\n1#3:124\n*S KotlinDebug\n*F\n+ 1 GLContext.kt\ncom/oplus/gallery/framework/editingability/pipeline/gl/GLContext\n*L\n56#1:121\n67#1:123\n56#1:122\n67#1:124\n*E\n"})
/* loaded from: classes9.dex */
public final class je8 {

    /* renamed from: a  reason: collision with root package name */
    public final EGLContext f5863a;
    public final EditingEglSpec b;
    public EGLContext c;
    public EGLSurface d;
    public boolean e;

    public je8(EGLContext eGLContext) {
        boolean z;
        this.f5863a = eGLContext;
        EditingEglSpec editingEglSpec = new EditingEglSpec(new EditingEglSpec.b() { // from class: com.oplus.aiunit.vision.ge8
            @Override // com.oplus.gallery.foundation.opengl2.spec.EditingEglSpec.b
            public final EGLContext a() {
                je8 je8 = je8.this;
                Intrinsics.checkNotNullParameter(je8, "this$0");
                EGLContext eGLContext2 = je8.f5863a;
                if (eGLContext2 != null) {
                    return eGLContext2;
                }
                EGLContext eGLContext3 = EGL14.EGL_NO_CONTEXT;
                Intrinsics.checkNotNullExpressionValue(eGLContext3, "EGL_NO_CONTEXT");
                return eGLContext3;
            }
        });
        this.b = editingEglSpec;
        EGLContext eGLContext2 = EGL14.EGL_NO_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(eGLContext2, "EGL_NO_CONTEXT");
        this.c = eGLContext2;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        Intrinsics.checkNotNullExpressionValue(eGLSurface, "EGL_NO_SURFACE");
        this.d = eGLSurface;
        if (Intrinsics.areEqual(editingEglSpec.eglInitialize(), EGLVersion.Unknown)) {
            kg8.o("GLContext", "[initGLContext], Failed to initialize EGL", null);
        }
        EGLConfigAttributes.Builder builder = new EGLConfigAttributes.Builder();
        builder.to(12352, 4);
        builder.to(12324, 8);
        builder.to(12323, 8);
        builder.to(12322, 8);
        builder.to(12321, 8);
        EGLConfig loadConfig = editingEglSpec.loadConfig(builder.build());
        Intrinsics.checkNotNull(loadConfig);
        this.c = editingEglSpec.eglCreateContext(loadConfig);
        EGLConfigAttributes.Builder builder2 = new EGLConfigAttributes.Builder();
        builder2.to(12375, 1);
        builder2.to(12374, 1);
        EGLSurface eglCreatePBufferSurface = editingEglSpec.eglCreatePBufferSurface(loadConfig, builder2.build());
        this.d = eglCreatePBufferSurface;
        if (Intrinsics.areEqual(eglCreatePBufferSurface, EGL14.EGL_NO_SURFACE)) {
            kg8.s("GLContext", 3, null, he8.INSTANCE, 4);
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            a();
        } else {
            this.e = true;
        }
    }

    public final void a() {
        if (this.e) {
            boolean areEqual = Intrinsics.areEqual(this.d, EGL10.EGL_NO_SURFACE);
            EditingEglSpec editingEglSpec = this.b;
            if (!areEqual) {
                EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
                Intrinsics.checkNotNullExpressionValue(eGLContext, "EGL_NO_CONTEXT");
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                Intrinsics.checkNotNullExpressionValue(eGLSurface, "EGL_NO_SURFACE");
                EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
                Intrinsics.checkNotNullExpressionValue(eGLSurface2, "EGL_NO_SURFACE");
                editingEglSpec.eglMakeCurrent(eGLContext, eGLSurface, eGLSurface2);
                editingEglSpec.eglDestroySurface(this.d);
                EGLSurface eGLSurface3 = EGL14.EGL_NO_SURFACE;
                Intrinsics.checkNotNullExpressionValue(eGLSurface3, "EGL_NO_SURFACE");
                this.d = eGLSurface3;
            }
            if (!Intrinsics.areEqual(this.c, EGL14.EGL_NO_CONTEXT)) {
                editingEglSpec.eglDestroyContext(this.c);
                EGLContext eGLContext2 = EGL14.EGL_NO_CONTEXT;
                Intrinsics.checkNotNullExpressionValue(eGLContext2, "EGL_NO_CONTEXT");
                this.c = eGLContext2;
            }
            this.e = false;
        }
    }
}
