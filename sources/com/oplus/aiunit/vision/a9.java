package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIBestTakeVM.kt */
@SourceDebugExtension({"SMAP\nAIBestTakeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeVMKt\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2043:1\n29#2:2044\n81#3:2045\n563#4:2046\n563#4:2061\n1#5:2047\n1#5:2058\n1#5:2062\n1#5:2063\n1#5:2065\n1603#6,9:2048\n1855#6:2057\n1856#6:2059\n1612#6:2060\n2634#6:2064\n*S KotlinDebug\n*F\n+ 1 AIBestTakeVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeVMKt\n*L\n1889#1:2044\n1889#1:2045\n1902#1:2046\n1915#1:2061\n1902#1:2047\n1904#1:2058\n1915#1:2062\n1922#1:2065\n1904#1:2048,9\n1904#1:2057\n1904#1:2059\n1904#1:2060\n1922#1:2064\n*E\n"})
/* loaded from: classes10.dex */
public final class a9 {
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: float[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public static final ub a(y15 y15) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        float[] fArr;
        float[] fArr2;
        vm7 vm7 = new vm7(0, 0, 0.0f, 0, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, 0, 0, 0, 0, 0, false, 0.0f, false, 0.0f, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1, 511);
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
                faa = faa.B2();
                vm7 = faa.a(y15);
                byte[] bArr = y15.r;
                if (bArr != null) {
                    fArr = faa.c(bArr);
                    Unit unit = Unit.INSTANCE;
                } else {
                    fArr = null;
                }
                AutoCloseableKt.closeFinally(faa, null);
                fArr2 = fArr;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return l22.a(y15, vm7, fArr2);
    }
}
