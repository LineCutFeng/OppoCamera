package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.dka;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ThumbnailJob.kt */
@SourceDebugExtension({"SMAP\nThumbnailJob.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbnailJob.kt\ncom/oplus/gallery/basebiz/task/ThumbnailJob\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,54:1\n29#2:55\n81#3:56\n*S KotlinDebug\n*F\n+ 1 ThumbnailJob.kt\ncom/oplus/gallery/basebiz/task/ThumbnailJob\n*L\n39#1:55\n39#1:56\n*E\n"})
/* loaded from: classes8.dex */
public final class m5m implements ecb<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f7053a;
    public final qlc b;
    public final rxi c;

    public m5m(Context context, qlc qlc, rxi rxi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(rxi, "resourceGetOptions");
        this.f7053a = context;
        this.b = qlc;
        this.c = rxi;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, android.graphics.Bitmap, com.oplus.aiunit.vision.k5a] */
    /* renamed from: a */
    public final Bitmap e(fcb fcb) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(fcb, "jc");
        Context applicationContext = this.f7053a.getApplicationContext();
        th = 0;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(dka.class);
        } else {
            autoCloseable = th;
        }
        dka dka = (dka) autoCloseable;
        if (dka != null) {
            try {
                sxi b = txi.b(this.b);
                if (b != null) {
                    pxa a2 = dka.a.a(dka, b, this.c, th, 12);
                    if (a2 != null) {
                        bitmap = (Bitmap) a2.f8733a;
                    } else {
                        bitmap = th;
                    }
                    return bitmap;
                }
                kg8.o("ThumbnailJob", "call, fail to create ResourceKey", th);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } else {
            kg8.o("ThumbnailJob", "call, fail to load resourcing ability", th);
        }
        return th;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public m5m(Context context, qlc qlc, int i) {
        this(context, qlc, new rxi(i, 0, 0, null, null, null, 62));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
    }
}
