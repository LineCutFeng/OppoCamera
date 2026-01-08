package com.oplus.gallery.photoeditor.editingvvm.preview;

import android.content.Context;
import android.opengl.GLES20;
import androidx.graphics.opengl.GLRenderer;
import androidx.graphics.opengl.egl.EGLManager;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.mq;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.yla;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreviewSection.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/photoeditor/editingvvm/preview/PreviewSection$onEGLContextCallback$1", "Landroidx/graphics/opengl/GLRenderer$EGLContextCallback;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class PreviewSection$onEGLContextCallback$1 implements GLRenderer.EGLContextCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PreviewSection f14977a;

    public PreviewSection$onEGLContextCallback$1(PreviewSection previewSection) {
        this.f14977a = previewSection;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // androidx.graphics.opengl.GLRenderer.EGLContextCallback
    public final void onEGLContextCreated(EGLManager eGLManager) {
        GalleryApplication galleryApplication;
        Object obj;
        Intrinsics.checkNotNullParameter(eGLManager, "eglManager");
        doj doj = PreviewSection.e0;
        PreviewSection previewSection = this.f14977a;
        previewSection.getClass();
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(3379, iArr, 0);
        int m = tgc.m(iArr[0]);
        mq.b("[initMaxTextureSizeConfig] maxTextureSize:", m, "PreviewSection", 3);
        wp4.d.c = m;
        Context context = previewSection.h;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(yla.class);
            } else {
                obj = th;
            }
            yla yla = (yla) obj;
            if (yla != null) {
                try {
                    yla.M0(m);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(yla, th2);
                    }
                }
            }
        }
    }

    @Override // androidx.graphics.opengl.GLRenderer.EGLContextCallback
    public final void onEGLContextDestroyed(EGLManager eGLManager) {
        Intrinsics.checkNotNullParameter(eGLManager, "eglManager");
    }
}
