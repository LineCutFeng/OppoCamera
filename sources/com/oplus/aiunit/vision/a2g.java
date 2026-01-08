package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.framework.abilities.caching.StorageQuality;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoLnSViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.PhotoLnSViewModel$preDecodeThumbnailForNewPhotoPage$1", f = "PhotoLnSViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPhotoLnSViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoLnSViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/PhotoLnSViewModel$preDecodeThumbnailForNewPhotoPage$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1574:1\n50#2:1575\n29#2:1576\n81#3:1577\n*S KotlinDebug\n*F\n+ 1 PhotoLnSViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/PhotoLnSViewModel$preDecodeThumbnailForNewPhotoPage$1\n*L\n779#1:1575\n779#1:1576\n779#1:1577\n*E\n"})
/* loaded from: classes8.dex */
public final class a2g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Uri $uri;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ com.oplus.gallery.photo_page.viewmodel.liftandshift.b this$0;

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ sxi $resourceKey;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(sxi sxi) {
            super(0);
            this.$resourceKey = sxi;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[preDecodeThumbnailForViewGallery] failed to request bitmap, resourceKey=" + this.$resourceKey;
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[preDecodeThumbnailForViewGallery] mapped mediaItem is null";
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ qlc $mediaItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(qlc qlc) {
            super(0);
            this.$mediaItem = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[preDecodeThumbnailForViewGallery] failed to create resourceKey, mediaItem: " + this.$mediaItem;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a2g(Uri uri, com.oplus.gallery.photo_page.viewmodel.liftandshift.b bVar, Continuation<? super a2g> continuation) {
        super(2, continuation);
        this.$uri = uri;
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        a2g a2g = new a2g(this.$uri, this.this$0, continuation);
        a2g.L$0 = obj;
        return a2g;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Throwable, com.oplus.aiunit.vision.k5a] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        dka dka;
        Bitmap bitmap;
        pxa a2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            qlc g = fwb.g(this.$uri);
            if (g == null) {
                kg8.H("PhotoLnSViewModel", 3, b.INSTANCE);
                return Unit.INSTANCE;
            }
            sxi b2 = txi.b(vlc.B(g));
            if (b2 == null) {
                kg8.H("PhotoLnSViewModel", 3, new c(g));
                return Unit.INSTANCE;
            }
            int b3 = m6m.b();
            Intrinsics.checkNotNullParameter(yu2.j.b, "other");
            rxi rxi = new rxi(b3, 0, 0, 0.0f, StorageQuality.LOSSLESS, tjd.f10378a, new yu2.a(11), null, false, false, 3886);
            Context applicationContext = this.this$0.c.getContext().getApplicationContext();
            th = 0;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != null) {
                dka = galleryApplication.a(dka.class);
            } else {
                dka = th;
            }
            try {
                dka dka2 = dka;
                if (dka2 == null || (a2 = dka.a.a(dka2, b2, rxi, th, 8)) == null || (bitmap = (Bitmap) a2.f8733a) == null) {
                    bitmap = th;
                } else {
                    bitmap.recycle();
                }
                if (bitmap == null) {
                    kg8.H("PhotoLnSViewModel", 3, new a(b2));
                    Unit unit = Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((a2g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
