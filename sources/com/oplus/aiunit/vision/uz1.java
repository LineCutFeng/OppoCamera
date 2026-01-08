package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BeautyModelConfig.kt */
@SourceDebugExtension({"SMAP\nBeautyModelConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BeautyModelConfig.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/beauty/BeautyModelConfig\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,55:1\n29#2:56\n81#3:57\n1#4:58\n12271#5,2:59\n*S KotlinDebug\n*F\n+ 1 BeautyModelConfig.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/beauty/BeautyModelConfig\n*L\n36#1:56\n36#1:57\n45#1:59,2\n*E\n"})
/* loaded from: classes10.dex */
public final class uz1 extends y1d {
    public static final String[] k = {"libarcsoft_beauty_ex.so", "liboplus_image_process.so"};
    public final boolean j = true;

    public uz1() {
        super("BeautySource");
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final int e() {
        return bq4.f("beauty_component_version", -1);
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final boolean k() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final boolean m() {
        String[] strArr = k;
        for (int i = 0; i < 2; i++) {
            if (!a(strArr[i])) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
    @Override // com.oplus.aiunit.vision.y1d
    public final void q(int i) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(yla.class);
        } else {
            autoCloseable = th;
        }
        yla yla = (yla) autoCloseable;
        if (yla != null) {
            try {
                yla.f1(i);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(yla, th);
                }
            }
        }
    }
}
