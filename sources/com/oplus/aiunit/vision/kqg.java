package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.SurfaceControl;
import android.view.View;
import com.oplus.gallery.framework.abilities.hardware.f;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoPlaybackSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection$maintainFrameRate$1", f = "PhotoPlaybackSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPhotoPlaybackSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPlaybackSection.kt\ncom/oplus/gallery/photo_page/ui/section/playback/PhotoPlaybackSection$maintainFrameRate$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1308:1\n50#2:1309\n29#2:1310\n81#3:1311\n*S KotlinDebug\n*F\n+ 1 PhotoPlaybackSection.kt\ncom/oplus/gallery/photo_page/ui/section/playback/PhotoPlaybackSection$maintainFrameRate$1\n*L\n982#1:1309\n982#1:1310\n982#1:1311\n*E\n"})
/* loaded from: classes9.dex */
public final class kqg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $frameRate;
    int label;
    final /* synthetic */ PhotoPlaybackSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kqg(PhotoPlaybackSection photoPlaybackSection, float f, Continuation<? super kqg> continuation) {
        super(2, continuation);
        this.this$0 = photoPlaybackSection;
        this.$frameRate = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new kqg(this.this$0, this.$frameRate, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        SurfaceControl c;
        f v5;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PhotoPlaybackSection photoPlaybackSection = this.this$0;
            int i = PhotoPlaybackSection.B;
            Context B = photoPlaybackSection.B();
            if (B != null) {
                PhotoPlaybackSection photoPlaybackSection2 = this.this$0;
                float f = this.$frameRate;
                Context applicationContext = B.getApplicationContext();
                Throwable th = null;
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != 0) {
                    autoCloseable = galleryApplication.a(pba.class);
                } else {
                    autoCloseable = th;
                }
                try {
                    pba pba = (pba) autoCloseable;
                    View view = photoPlaybackSection2.i;
                    if (!(view == null || (c = wx6.c(view)) == null)) {
                        if (!(pba == null || (v5 = pba.v5()) == null)) {
                            v5.l(c, f);
                        }
                        photoPlaybackSection2.o = f;
                        Unit unit = Unit.INSTANCE;
                    }
                    return Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((kqg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
