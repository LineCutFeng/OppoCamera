package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.g5a;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LnSCacheManager.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSCacheManager$asyncCacheLnSBitmap$1", f = "LnSCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nLnSCacheManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LnSCacheManager.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/LnSCacheManager$asyncCacheLnSBitmap$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,283:1\n29#2:284\n81#3:285\n*S KotlinDebug\n*F\n+ 1 LnSCacheManager.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/LnSCacheManager$asyncCacheLnSBitmap$1\n*L\n115#1:284\n115#1:285\n*E\n"})
/* loaded from: classes8.dex */
public final class cpb extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ lu2 $cacheKey;
    final /* synthetic */ zu2 $cacheOptions;
    final /* synthetic */ Bitmap $copiedBitmap;
    int label;
    final /* synthetic */ mpb this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cpb(mpb mpb, Bitmap bitmap, lu2 lu2, zu2 zu2, Continuation<? super cpb> continuation) {
        super(2, continuation);
        this.this$0 = mpb;
        this.$copiedBitmap = bitmap;
        this.$cacheKey = lu2;
        this.$cacheOptions = zu2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new cpb(this.this$0, this.$copiedBitmap, this.$cacheKey, this.$cacheOptions, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v7, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r7v12 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("LnSCacheManager.asyncCacheLnSBitmap");
            Context applicationContext = this.this$0.f7271a.getContext().getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj2 = galleryApplication.a(g5a.class);
            } else {
                obj2 = th;
            }
            g5a g5a = (g5a) obj2;
            if (g5a != null) {
                Bitmap bitmap = this.$copiedBitmap;
                lu2 lu2 = this.$cacheKey;
                zu2 zu2 = this.$cacheOptions;
                try {
                    g5a.e n8 = g5a.n8();
                    if (n8 != null) {
                        if (!a42.k(bitmap)) {
                            n8.b(lu2, bitmap, zu2);
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            w42.g(this.$copiedBitmap);
            qi8.g();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((cpb) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
