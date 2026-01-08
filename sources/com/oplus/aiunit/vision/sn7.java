package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FaceDetectorEngine.kt */
@SourceDebugExtension({"SMAP\nFaceDetectorEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaceDetectorEngine.kt\ncom/oplus/gallery/pictureeditorpage/base/processor/beauty/FaceDetectorEngine\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,49:1\n29#2:50\n81#3:51\n*S KotlinDebug\n*F\n+ 1 FaceDetectorEngine.kt\ncom/oplus/gallery/pictureeditorpage/base/processor/beauty/FaceDetectorEngine\n*L\n34#1:50\n34#1:51\n*E\n"})
/* loaded from: classes10.dex */
public final class sn7 implements caa {

    /* renamed from: a  reason: collision with root package name */
    public boolean f10001a;

    @Override // com.oplus.aiunit.vision.caa
    public final boolean a() {
        return this.f10001a;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:24:0x0046 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: java.lang.Boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Boolean] */
    @Override // com.oplus.aiunit.vision.caa
    public final int b(Bitmap bitmap) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        List<Rect> list;
        Boolean bool;
        boolean z;
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(faa.class);
        } else {
            autoCloseable = null;
        }
        faa faa = (faa) autoCloseable;
        if (faa != null) {
            try {
                faa = faa.D6();
                list = faa.G7(bitmap).f8137a;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } else {
            list = null;
        }
        if (list != null) {
            bool = Boolean.valueOf(!list.isEmpty());
        }
        if (bool != 0) {
            z = bool.booleanValue();
        } else {
            z = false;
        }
        this.f10001a = z;
        return 0;
    }

    @Override // com.oplus.aiunit.vision.caa
    public final boolean c() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.caa
    public final void release() {
    }
}
