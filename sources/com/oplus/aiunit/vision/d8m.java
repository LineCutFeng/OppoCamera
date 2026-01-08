package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.dka;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TileDrawableLoader.kt */
@SourceDebugExtension({"SMAP\nTileDrawableLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TileDrawableLoader.kt\ncom/oplus/gallery/business/contentloading/loader/TileDrawableLoader$loadRegionDecoder$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,347:1\n50#2:348\n29#2:349\n81#3:350\n*S KotlinDebug\n*F\n+ 1 TileDrawableLoader.kt\ncom/oplus/gallery/business/contentloading/loader/TileDrawableLoader$loadRegionDecoder$2\n*L\n309#1:348\n309#1:349\n309#1:350\n*E\n"})
/* loaded from: classes8.dex */
public final class d8m extends Lambda implements Function0<qja> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ z7m this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d8m(qlc qlc, z7m z7m) {
        super(0);
        this.$mediaItem = qlc;
        this.this$0 = z7m;
    }

    @Override // kotlin.jvm.functions.Function0
    public final qja invoke() {
        sxi b = txi.b(this.$mediaItem);
        if (b == null) {
            return null;
        }
        z7m z7m = this.this$0;
        Context applicationContext = z7m.g.f12876a.getApplicationContext();
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
        AutoCloseable a2 = galleryApplication != null ? galleryApplication.a(dka.class) : null;
        try {
            dka dka = (dka) a2;
            qja c = dka != null ? dka.a.c(dka, b, z7m.j, 10) : null;
            AutoCloseableKt.closeFinally(a2, null);
            return c;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.closeFinally(a2, th);
                throw th2;
            }
        }
    }
}
