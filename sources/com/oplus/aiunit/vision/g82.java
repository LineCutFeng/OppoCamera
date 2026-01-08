package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.q91;
import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BlurThumbnailLoader.kt */
/* loaded from: classes8.dex */
public final class g82 extends ts4<Drawable> {
    public final Context g;
    public final cy2 h = new cy2();

    /* compiled from: BlurThumbnailLoader.kt */
    @SourceDebugExtension({"SMAP\nBlurThumbnailLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlurThumbnailLoader.kt\ncom/oplus/gallery/business/contentloading/loader/BlurThumbnailLoader$onCreateLoadJob$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,97:1\n50#2:98\n29#2:99\n81#3:100\n*S KotlinDebug\n*F\n+ 1 BlurThumbnailLoader.kt\ncom/oplus/gallery/business/contentloading/loader/BlurThumbnailLoader$onCreateLoadJob$1\n*L\n75#1:98\n75#1:99\n75#1:100\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a implements ecb<Drawable> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ g82 f4456a;

        public a(g82 g82) {
            this.f4456a = g82;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.ecb
        public final Drawable e(fcb fcb) {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            Bitmap bitmap;
            pxa a2;
            Intrinsics.checkNotNullParameter(fcb, "jc");
            g82 g82 = this.f4456a;
            Drawable drawable = null;
            try {
                Result.Companion companion = Result.Companion;
                sxi b = txi.b(vlc.B(g82.f10488a));
                if (b == null) {
                    kg8.P("BlurThumbnailLoader", null, new e82(g82), 2);
                    return null;
                }
                int d = m6m.d(0);
                Intrinsics.checkNotNullParameter(yu2.j.b, "other");
                rxi rxi = new rxi(d, 0, 0, 25.0f, null, tjd.f10378a, new yu2.a(11), null, false, false, 3894);
                Context applicationContext = g82.g.getApplicationContext();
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
                if (dka == null || (a2 = dka.a.a(dka, b, rxi, g82.h, 8)) == null) {
                    bitmap = null;
                } else {
                    bitmap = (Bitmap) a2.f8733a;
                }
                AutoCloseableKt.closeFinally(autoCloseable, null);
                if (bitmap != null) {
                    return new f5m(bitmap, vlc.g(g82.f10488a));
                }
                kg8.P("BlurThumbnailLoader", null, new d82(b), 2);
                return null;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Object r0 = Result.m99constructorimpl(ResultKt.createFailure(th));
                Throwable r4 = Result.m102exceptionOrNullimpl(r0);
                if (r4 != null) {
                    kg8.q("BlurThumbnailLoader", r4, new f82(g82));
                }
                if (!Result.m105isFailureimpl(r0)) {
                    drawable = r0;
                }
                return drawable;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g82(Context context, qlc qlc, iwh iwh, CoroutineScope coroutineScope, q91.d dVar) {
        super(qlc, iwh, coroutineScope, dVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        Intrinsics.checkNotNullParameter(dVar, "futureListener");
        this.g = context;
    }

    @Override // com.oplus.aiunit.vision.ts4
    public final ecb<Drawable> c() {
        return new a(this);
    }

    @Override // com.oplus.aiunit.vision.ts4
    public final void d() {
        this.h.a();
    }
}
