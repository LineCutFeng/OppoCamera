package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ColorSpaceAdapter.kt */
@SourceDebugExtension({"SMAP\nColorSpaceAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorSpaceAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/colorspace/ColorSpaceAdapterKt\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,126:1\n29#2:127\n29#2:129\n29#2:131\n29#2:133\n81#3:128\n81#3:130\n81#3:132\n81#3:134\n*S KotlinDebug\n*F\n+ 1 ColorSpaceAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/colorspace/ColorSpaceAdapterKt\n*L\n33#1:127\n63#1:129\n89#1:131\n111#1:133\n33#1:128\n63#1:130\n89#1:132\n111#1:134\n*E\n"})
/* loaded from: classes10.dex */
public final class xk4 {
    static {
        Intrinsics.checkNotNullExpressionValue(ColorSpace.get(ColorSpace.Named.SRGB), "get(...)");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    public static final void a(Bitmap bitmap) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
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
            autoCloseable = galleryApplication.a(c7a.class);
        } else {
            autoCloseable = th;
        }
        c7a c7a = (c7a) autoCloseable;
        if (c7a != null) {
            try {
                c7a.X5(bitmap);
                if (!c7a.N1()) {
                    if (Intrinsics.areEqual(c7a.n5(), Boolean.FALSE)) {
                        c7a.X5(bitmap);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(c7a, th);
                }
            }
        }
    }
}
