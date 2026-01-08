package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.util.Size;
import com.oplus.aiunit.vision.fqa;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.List;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: ImagePack.kt */
/* loaded from: classes10.dex */
public class sua {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f10082a;
    public qlc b;
    public ColorSpace c;

    /* compiled from: ImagePack.kt */
    @SourceDebugExtension({"SMAP\nImagePack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImagePack.kt\ncom/oplus/gallery/pictureeditorpage/frame/data/ImagePack$Companion\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,170:1\n29#2:171\n29#2:173\n81#3:172\n81#3:174\n*S KotlinDebug\n*F\n+ 1 ImagePack.kt\ncom/oplus/gallery/pictureeditorpage/frame/data/ImagePack$Companion\n*L\n68#1:171\n142#1:173\n68#1:172\n142#1:174\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a {

        /* compiled from: ImagePack.kt */
        /* renamed from: com.oplus.aiunit.vision.sua$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0461a extends Lambda implements Function0<String> {
            public static final C0461a INSTANCE = new C0461a();

            public C0461a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "removeAiWatermarkMaster isOnlyFrameWatermark";
            }
        }

        /* compiled from: ImagePack.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ Size $photoSize;
            final /* synthetic */ float $scale;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Size size, float f) {
                super(0);
                this.$photoSize = size;
                this.$scale = f;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "removeAiWatermarkMaster isOnlyOverlay. photoSize: " + this.$photoSize + ", scale: " + this.$scale;
            }
        }

        @JvmStatic
        public static Bitmap a(fqa fqa, Bitmap bitmap, int i, jsn jsn, eqa eqa) {
            t90 t90;
            q90 q90;
            RectF rectF;
            if (!(jsn == null || (t90 = jsn.j) == null)) {
                boolean d = t90.d();
                Size size = jsn.d;
                if (d) {
                    kg8.c("ImagePack", 3, C0461a.INSTANCE);
                    return fqa.a.b(fqa, i, t90.f, bitmap, size);
                } else if (t90.e()) {
                    if (size == null) {
                        size = new Size(0, 0);
                    }
                    float coerceAtLeast = ((float) RangesKt.coerceAtLeast(size.getWidth(), size.getHeight())) / ((float) RangesKt.coerceAtLeast(bitmap.getWidth(), bitmap.getHeight()));
                    kg8.c("ImagePack", 3, new b(size, coerceAtLeast));
                    Bitmap r4 = eqa.r4(bitmap.getColorSpace(), coerceAtLeast, jsn);
                    if (r4 == null) {
                        return bitmap;
                    }
                    Rect rect = new Rect();
                    List<q90> list = t90.e;
                    if (!(list == null || (q90 = list.get(0)) == null || (rectF = q90.c) == null)) {
                        rect.set((int) ((float) Math.floor((double) (rectF.left / coerceAtLeast))), (int) ((float) Math.floor((double) (rectF.top / coerceAtLeast))), (int) ((float) Math.ceil((double) (rectF.right / coerceAtLeast))), (int) ((float) Math.ceil((double) (rectF.bottom / coerceAtLeast))));
                    }
                    return fqa.c6(i, rect, bitmap, r4);
                }
            }
            return bitmap;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: com.oplus.aiunit.vision.orn */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, android.util.Size] */
        @JvmStatic
        public static Bitmap b(Uri uri, Bitmap bitmap, int i, jsn jsn, Bitmap bitmap2) {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            Bitmap bitmap3;
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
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
                autoCloseable = galleryApplication.a(fqa.class);
            } else {
                autoCloseable = th;
            }
            fqa fqa = (fqa) autoCloseable;
            if (fqa != null) {
                try {
                    eqa a2 = fqa.a.a(fqa, uri);
                    if (a2 != null) {
                        if (((orn) a2).f8(th).j()) {
                            bitmap3 = a(fqa, bitmap, i, jsn, a2);
                        } else {
                            bitmap3 = c(i, bitmap, bitmap2, jsn);
                        }
                        CloseableKt.closeFinally(a2, th);
                        return bitmap3;
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            return bitmap;
        }

        @JvmStatic
        public static Bitmap c(int i, Bitmap bitmap, Bitmap bitmap2, jsn jsn) {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            nwn nwn;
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
                if (!(jsn == null || (nwn = jsn.b) == null)) {
                    try {
                        RectF rectF = nwn.g;
                        WatermarkPattern watermarkPattern = nwn.f7819a;
                        if (watermarkPattern != null) {
                            if (ssn.b(watermarkPattern)) {
                                Bitmap a8 = aqa.a8(i, rectF, bitmap);
                                AutoCloseableKt.closeFinally(aqa, null);
                                return a8;
                            }
                            if (watermarkPattern == WatermarkPattern.PATTERN_NORMAL) {
                                if (rectF == null) {
                                    kg8.P("ImagePack", null, tua.INSTANCE, 2);
                                    AutoCloseableKt.closeFinally(aqa, null);
                                    return bitmap;
                                } else if (bitmap2 != null) {
                                    Bitmap bitmap3 = aqa.y(bitmap, jsn, bitmap2).e;
                                    if (bitmap3 != null) {
                                        bitmap = bitmap3;
                                    }
                                    AutoCloseableKt.closeFinally(aqa, null);
                                    return bitmap;
                                } else {
                                    kg8.P("ImagePack", null, uua.INSTANCE, 2);
                                }
                            }
                            Unit unit = Unit.INSTANCE;
                            AutoCloseableKt.closeFinally(aqa, null);
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AutoCloseableKt.closeFinally(aqa, th);
                            throw th2;
                        }
                    }
                }
                kg8.P("ImagePack", null, vua.INSTANCE, 2);
                AutoCloseableKt.closeFinally(aqa, null);
                return bitmap;
            }
            return bitmap;
        }
    }

    public sua(Bitmap bitmap) {
        this.f10082a = bitmap;
    }

    public Bitmap a() {
        return this.f10082a;
    }
}
