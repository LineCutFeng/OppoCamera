package com.oplus.aiunit.vision;

import android.content.Context;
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

/* compiled from: EliminateVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateVM$markAiEliminateUsed$1", f = "EliminateVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nEliminateVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/EliminateVM$markAiEliminateUsed$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,2013:1\n29#2:2014\n81#3:2015\n*S KotlinDebug\n*F\n+ 1 EliminateVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/EliminateVM$markAiEliminateUsed$1\n*L\n478#1:2014\n478#1:2015\n*E\n"})
/* loaded from: classes10.dex */
public final class q57 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ f47 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q57(f47 f47, Continuation<? super q57> continuation) {
        super(2, continuation);
        this.this$0 = f47;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new q57(this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v11 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!bq4.e("ai_eliminate_has_used", false, 4)) {
                Context applicationContext = this.this$0.d.getApplicationContext();
                Throwable th = null;
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != 0) {
                    obj2 = galleryApplication.a(yla.class);
                } else {
                    obj2 = th;
                }
                yla yla = (yla) obj2;
                if (yla != null) {
                    try {
                        yla.p2();
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((q57) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
