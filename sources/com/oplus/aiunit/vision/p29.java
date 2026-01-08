package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.framework.abilities.caching.StorageQuality;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GifPlayerLoader.kt */
@SourceDebugExtension({"SMAP\nGifPlayerLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifPlayerLoader.kt\ncom/oplus/gallery/business/contentloading/loader/GifPlayerLoader$getThumbnailBitmap$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,148:1\n50#2:149\n29#2:150\n81#3:151\n*S KotlinDebug\n*F\n+ 1 GifPlayerLoader.kt\ncom/oplus/gallery/business/contentloading/loader/GifPlayerLoader$getThumbnailBitmap$2\n*L\n129#1:149\n129#1:150\n129#1:151\n*E\n"})
/* loaded from: classes8.dex */
public final class p29 extends Lambda implements Function0<Bitmap> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ q29 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p29(qlc qlc, q29 q29) {
        super(0);
        this.$mediaItem = qlc;
        this.this$0 = q29;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: com.oplus.aiunit.vision.dka */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, androidx.lifecycle.Lifecycle, android.graphics.Bitmap] */
    @Override // kotlin.jvm.functions.Function0
    public final Bitmap invoke() {
        Bitmap bitmap;
        pxa<Bitmap> I;
        sxi b = txi.b(this.$mediaItem);
        th = 0;
        if (b == null) {
            return th;
        }
        Intrinsics.checkNotNullParameter(yu2.j.b, "other");
        rxi rxi = new rxi(5, 0, 0, 0.0f, StorageQuality.LOSSLESS, tjd.f10378a, new yu2.a(11), null, false, false, 3886);
        q29 q29 = this.this$0;
        Context applicationContext = q29.g.getApplicationContext();
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
        AutoCloseable a2 = galleryApplication != null ? galleryApplication.a(dka.class) : th;
        try {
            dka dka = (dka) a2;
            if (dka == 0 || (I = dka.I(b, rxi, q29.h, th)) == null) {
                bitmap = th;
            } else {
                bitmap = I.f8733a;
            }
            return bitmap;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }
}
