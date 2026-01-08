package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.ga1;
import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.framework.abilities.caching.StorageQuality;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GifThumbnailLoader.kt */
/* loaded from: classes10.dex */
public final class n69 extends b19<sxi> {
    public final Context g;
    public final int h = 14;
    public final cy2 i = new cy2();

    /* compiled from: GifThumbnailLoader.kt */
    @SourceDebugExtension({"SMAP\nGifThumbnailLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifThumbnailLoader.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/dataloader/GifThumbnailLoader$onCreateLoadJob$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,90:1\n50#2:91\n29#2:92\n81#3:93\n*S KotlinDebug\n*F\n+ 1 GifThumbnailLoader.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/dataloader/GifThumbnailLoader$onCreateLoadJob$1\n*L\n73#1:91\n73#1:92\n73#1:93\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a implements ecb<sxi> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ n69 f7454a;

        public a(n69 n69) {
            this.f7454a = n69;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.ecb
        public final sxi e(fcb fcb) {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            Bitmap bitmap;
            pxa a2;
            Intrinsics.checkNotNullParameter(fcb, "jc");
            n69 n69 = this.f7454a;
            sxi sxi = null;
            try {
                Result.Companion companion = Result.Companion;
                sxi b = txi.b(vlc.B(n69.f2179a));
                if (b == null) {
                    kg8.u("GifThumbnailLoader", null, new l69(n69), 2);
                    return null;
                }
                rxi rxi = new rxi(n69.h, 0, 0, 0.0f, StorageQuality.NOT_CARE, tjd.f10378a, yu2.g.b, null, false, false, 3886);
                Context applicationContext = n69.g.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = null;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(dka.class);
                } else {
                    autoCloseable = null;
                }
                dka dka = (dka) autoCloseable;
                if (dka == null || (a2 = dka.a.a(dka, b, rxi, n69.i, 8)) == null) {
                    bitmap = null;
                } else {
                    bitmap = (Bitmap) a2.f8733a;
                }
                AutoCloseableKt.closeFinally(autoCloseable, null);
                if (bitmap == null) {
                    kg8.u("GifThumbnailLoader", null, new k69(b), 2);
                    return null;
                }
                bitmap.recycle();
                return b;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Object r0 = Result.m99constructorimpl(ResultKt.createFailure(th));
                Throwable r4 = Result.m102exceptionOrNullimpl(r0);
                if (r4 != null) {
                    kg8.q("GifThumbnailLoader", r4, new m69(n69));
                }
                if (!Result.m105isFailureimpl(r0)) {
                    sxi = r0;
                }
                return sxi;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n69(Context context, qlc qlc, iwh iwh, CoroutineScope coroutineScope, ga1.d dVar) {
        super(qlc, iwh, coroutineScope, dVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        Intrinsics.checkNotNullParameter(dVar, "futureListener");
        this.g = context;
    }

    @Override // com.oplus.aiunit.vision.b19
    public final ecb<sxi> a() {
        return new a(this);
    }

    @Override // com.oplus.aiunit.vision.b19
    public final void b() {
        this.i.a();
    }
}
