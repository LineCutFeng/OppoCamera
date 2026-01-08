package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.g5a;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageCacheViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.cache.CollageCacheViewModel$1", f = "CollageCacheViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class q74 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ s74 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q74(s74 s74, Continuation<? super q74> continuation) {
        super(2, continuation);
        this.this$0 = s74;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new q74(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        GalleryApplication galleryApplication2;
        AutoCloseable autoCloseable2;
        GalleryApplication galleryApplication3;
        AutoCloseable autoCloseable3;
        GalleryApplication galleryApplication4;
        AutoCloseable autoCloseable4;
        g5a.d P5;
        g5a.d P52;
        g5a.d P53;
        g5a.d P54;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            p74 a2 = this.this$0.a();
            synchronized (a2.f) {
                Context applicationContext = a2.f8367a.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = null;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(g5a.class);
                } else {
                    autoCloseable = null;
                }
                g5a g5a = (g5a) autoCloseable;
                if (!(g5a == null || (P54 = g5a.P5()) == null)) {
                    P54.a("collage_export");
                }
                a2.b = null;
                Unit unit = Unit.INSTANCE;
            }
            p74 a3 = this.this$0.a();
            synchronized (a3.g) {
                Context applicationContext2 = a3.f8367a.getApplicationContext();
                if (applicationContext2 instanceof GalleryApplication) {
                    galleryApplication2 = (GalleryApplication) applicationContext2;
                } else {
                    galleryApplication2 = null;
                }
                if (galleryApplication2 != null) {
                    autoCloseable2 = galleryApplication2.a(g5a.class);
                } else {
                    autoCloseable2 = null;
                }
                g5a g5a2 = (g5a) autoCloseable2;
                if (!(g5a2 == null || (P53 = g5a2.P5()) == null)) {
                    P53.a("collage_transform_code");
                }
                a3.c = null;
            }
            p74 a4 = this.this$0.a();
            synchronized (a4.h) {
                Context applicationContext3 = a4.f8367a.getApplicationContext();
                if (applicationContext3 instanceof GalleryApplication) {
                    galleryApplication3 = (GalleryApplication) applicationContext3;
                } else {
                    galleryApplication3 = null;
                }
                if (galleryApplication3 != null) {
                    autoCloseable3 = galleryApplication3.a(g5a.class);
                } else {
                    autoCloseable3 = null;
                }
                g5a g5a3 = (g5a) autoCloseable3;
                if (!(g5a3 == null || (P52 = g5a3.P5()) == null)) {
                    P52.a("collage_popout");
                }
                a4.d = null;
            }
            p74 a5 = this.this$0.a();
            synchronized (a5.i) {
                Context applicationContext4 = a5.f8367a.getApplicationContext();
                if (applicationContext4 instanceof GalleryApplication) {
                    galleryApplication4 = (GalleryApplication) applicationContext4;
                } else {
                    galleryApplication4 = null;
                }
                if (galleryApplication4 != null) {
                    autoCloseable4 = galleryApplication4.a(g5a.class);
                } else {
                    autoCloseable4 = null;
                }
                g5a g5a4 = (g5a) autoCloseable4;
                if (!(g5a4 == null || (P5 = g5a4.P5()) == null)) {
                    P5.a("collage_extract");
                }
                a5.e = null;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((q74) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
