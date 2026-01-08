package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.framework.abilities.caching.StorageQuality;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveDrawableLoader.kt */
@SourceDebugExtension({"SMAP\nOliveDrawableLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveDrawableLoader.kt\ncom/oplus/gallery/business/contentloading/loader/OliveDrawableLoader$loadOLiveVideoBackground$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,666:1\n50#2:667\n29#2:668\n81#3:669\n*S KotlinDebug\n*F\n+ 1 OliveDrawableLoader.kt\ncom/oplus/gallery/business/contentloading/loader/OliveDrawableLoader$loadOLiveVideoBackground$2\n*L\n537#1:667\n537#1:668\n537#1:669\n*E\n"})
/* loaded from: classes8.dex */
public final class xyd extends Lambda implements Function0<Bitmap> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ int $thumbnailType;
    final /* synthetic */ zxd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xyd(qlc qlc, int i, zxd zxd) {
        super(0);
        this.$mediaItem = qlc;
        this.$thumbnailType = i;
        this.this$0 = zxd;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, android.graphics.Bitmap] */
    @Override // kotlin.jvm.functions.Function0
    public final Bitmap invoke() {
        pxa a2;
        sxi b = txi.b(this.$mediaItem);
        th = 0;
        if (b == null) {
            return th;
        }
        Intrinsics.checkNotNullParameter(yu2.j.b, "other");
        rxi rxi = new rxi(this.$thumbnailType, 0, 0, 0.0f, StorageQuality.NOT_CARE, tjd.f10378a, new yu2.a(11), null, false, false, 3886);
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        zxd zxd = this.this$0;
        Context applicationContext = context.getApplicationContext();
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
        AutoCloseable a3 = galleryApplication != null ? galleryApplication.a(dka.class) : th;
        try {
            dka dka = (dka) a3;
            return (dka == null || (a2 = dka.a.a(dka, b, rxi, zxd.u, 8)) == null) ? th : (Bitmap) a2.f8733a;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }
}
