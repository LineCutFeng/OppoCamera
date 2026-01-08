package com.oplus.aiunit.vision;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import androidx.graphics.opengl.egl.EGLConfigAttributes;
import androidx.graphics.opengl.egl.EGLVersion;
import com.oplus.gallery.foundation.opengl2.spec.EditingEglSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedEglContextCreator.kt */
@SourceDebugExtension({"SMAP\nSharedEglContextCreator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedEglContextCreator.kt\ncom/oplus/gallery/foundation/opengl2/context/SharedEglContextCreator\n+ 2 EGLConfigAttributes.kt\nandroidx/graphics/opengl/egl/EGLConfigAttributesKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n47#2:72\n1#3:73\n*S KotlinDebug\n*F\n+ 1 SharedEglContextCreator.kt\ncom/oplus/gallery/foundation/opengl2/context/SharedEglContextCreator\n*L\n43#1:72\n43#1:73\n*E\n"})
/* loaded from: classes9.dex */
public final class cik implements dma {

    /* renamed from: a  reason: collision with root package name */
    public final EditingEglSpec f2809a = new EditingEglSpec(0);
    public volatile EGLContext b;

    public cik() {
        EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(eGLContext, "EGL_NO_CONTEXT");
        this.b = eGLContext;
    }

    @Override // com.oplus.aiunit.vision.dma
    public final EGLContext a() {
        synchronized (this) {
            if (Intrinsics.areEqual(this.b, EGL14.EGL_NO_CONTEXT)) {
                if (Intrinsics.areEqual(this.f2809a.eglInitialize(), EGLVersion.Unknown)) {
                    kg8.G(3, "SharedEglContextCreator", "createContext: eglVersion is Unknow !");
                }
                EGLConfigAttributes.Builder builder = new EGLConfigAttributes.Builder();
                builder.to(12352, 4);
                builder.to(12324, 8);
                builder.to(12323, 8);
                builder.to(12322, 8);
                EGLConfig loadConfig = this.f2809a.loadConfig(builder.build());
                Intrinsics.checkNotNull(loadConfig);
                this.b = this.f2809a.eglCreateContext(loadConfig);
            }
        }
        return this.b;
    }
}
