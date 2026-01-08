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

/* compiled from: TileDrawableLoader.kt */
@SourceDebugExtension({"SMAP\nTileDrawableLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TileDrawableLoader.kt\ncom/oplus/gallery/business/contentloading/loader/TileDrawableLoader$loadThumbnail$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,347:1\n50#2:348\n29#2:349\n81#3:350\n*S KotlinDebug\n*F\n+ 1 TileDrawableLoader.kt\ncom/oplus/gallery/business/contentloading/loader/TileDrawableLoader$loadThumbnail$2\n*L\n327#1:348\n327#1:349\n327#1:350\n*E\n"})
/* loaded from: classes8.dex */
public final class f8m extends Lambda implements Function0<Bitmap> {
    final /* synthetic */ boolean $isNeedLoadLargeThumbnail;
    final /* synthetic */ boolean $isSupportLossLessCache;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ z7m this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f8m(qlc qlc, boolean z, z7m z7m, boolean z2) {
        super(0);
        this.$mediaItem = qlc;
        this.$isNeedLoadLargeThumbnail = z;
        this.this$0 = z7m;
        this.$isSupportLossLessCache = z2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, android.graphics.Bitmap] */
    @Override // kotlin.jvm.functions.Function0
    public final Bitmap invoke() {
        int i;
        Bitmap bitmap;
        pxa<Bitmap> I;
        sxi b = txi.b(this.$mediaItem);
        th = 0;
        if (b == null) {
            return th;
        }
        if (this.$isNeedLoadLargeThumbnail) {
            i = 5;
        } else {
            i = this.this$0.g.b;
        }
        Intrinsics.checkNotNullParameter(yu2.j.b, "other");
        rxi rxi = new rxi(i, 0, 0, 0.0f, this.$isSupportLossLessCache ? StorageQuality.LOSSLESS : StorageQuality.NOT_CARE, tjd.f10378a, new yu2.a(11), null, false, false, 3886);
        z7m z7m = this.this$0;
        Context applicationContext = z7m.g.f12876a.getApplicationContext();
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
        AutoCloseable a2 = galleryApplication != null ? galleryApplication.a(dka.class) : th;
        try {
            dka dka = (dka) a2;
            if (dka == null || (I = dka.I(b, rxi, z7m.j, z7m.h)) == null) {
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
