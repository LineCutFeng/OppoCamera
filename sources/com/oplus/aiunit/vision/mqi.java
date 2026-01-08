package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.net.Uri;
import android.util.Size;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.eqa;
import com.oplus.aiunit.vision.sua;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: RemoveWatermarkImagePack.kt */
/* loaded from: classes10.dex */
public final class mqi extends isn {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mqi(Bitmap bitmap) {
        super(bitmap);
        Intrinsics.checkNotNullParameter(bitmap, "previewBitmap");
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.oplus.aiunit.vision.jsn] */
    /* JADX WARN: Type inference failed for: r10v11, types: [T, com.oplus.aiunit.vision.jsn] */
    @JvmStatic
    public static final mqi m(Uri uri, Bitmap bitmap, int i, qlc qlc) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        jsn jsn;
        Bitmap bitmap2;
        int i2;
        nwn nwn;
        Bitmap.Config config;
        nwn nwn2;
        nwn nwn3;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(bitmap, "preview");
        Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
        long currentTimeMillis = System.currentTimeMillis();
        Context context = zt4.f13129a;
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
            autoCloseable = galleryApplication.a(aqa.class);
        } else {
            autoCloseable = null;
        }
        aqa aqa = (aqa) autoCloseable;
        if (aqa != null) {
            try {
                eqa eqa = aqa.x(uri, OpenFileMode.MODE_READ);
                if (eqa != null) {
                    ulc ulc = new ulc(qlc.q(), qlc.G(), qlc.Q());
                    boolean areEqual = Intrinsics.areEqual(bitmap.getColorSpace(), ColorSpace.get(ColorSpace.Named.DISPLAY_P3));
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = lsn.a(eqa, ulc, aqa, qlc, areEqual);
                    Bitmap a2 = eqa.a.a(eqa, bitmap.getColorSpace(), 0.0f, 6);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    if (((jsn) objectRef.element).j()) {
                        if (!((jsn) objectRef.element).k(tol.g, tol.f10448a, tol.b, tol.c, tol.f, bq4.e("feature_is_support_lumo_watermark", false, 6))) {
                            objectRef.element = jsn.a((jsn) objectRef.element, null, null, null, null, null, null, null, null, null, null, null, false, 6653);
                            kg8.G(3, "RemoveWatermarkImagePack", "[createByUri] set params as null because not find style or brand style conflict. aiWatermarkMasterParams:" + ((jsn) objectRef.element).k);
                        }
                        T t = objectRef.element;
                        Size size = ((jsn) t).d;
                        if (size != null) {
                            jsn = jsn.a((jsn) objectRef.element, null, null, null, null, null, null, null, null, null, null, lsn.b(((jsn) t).j, ((jsn) t).k, i, size, new Size(width, height)), false, 7167);
                        } else {
                            jsn = null;
                        }
                    } else {
                        T t2 = objectRef.element;
                        nwn nwn4 = ((jsn) t2).b;
                        if (nwn4 != null) {
                            Size size2 = ((jsn) t2).d;
                            if (size2 != null) {
                                nwn3 = lsn.e(nwn4, i, size2, bitmap);
                            } else {
                                nwn3 = null;
                            }
                            nwn2 = nwn3;
                        } else {
                            nwn2 = null;
                        }
                        jsn = jsn.a((jsn) objectRef.element, null, nwn2, null, null, null, null, null, null, null, null, null, false, 8189);
                    }
                    jsn jsn2 = (jsn) objectRef.element;
                    if (a2 == null || (config = a2.getConfig()) == null) {
                        bitmap2 = null;
                    } else {
                        bitmap2 = a2.copy(config, true);
                    }
                    Bitmap c = lsn.c(i, bitmap, bitmap2, jsn2);
                    if (jsn == null || (nwn = jsn.b) == null) {
                        i2 = 0;
                    } else {
                        i2 = nwn.h;
                    }
                    Bitmap b = sua.a.b(uri, bitmap, i2, jsn, c);
                    if (bitmap != b) {
                        w52.r(bitmap);
                    }
                    mqi mqi = new mqi(b);
                    mqi.e = jsn;
                    mqi.d = c;
                    lsn.d((jsn) objectRef.element, new kqi(mqi, objectRef));
                    jsn jsn3 = mqi.e;
                    if (jsn3 != null) {
                        jsn3.n();
                    }
                    kg8.c("RemoveWatermarkImagePack", 3, new lqi(currentTimeMillis));
                    th = null;
                    CloseableKt.closeFinally(eqa, th);
                    return mqi;
                }
                th = null;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(aqa, th);
                }
            }
        }
        return new mqi(bitmap);
    }
}
