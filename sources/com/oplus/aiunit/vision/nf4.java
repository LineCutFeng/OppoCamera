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

/* compiled from: CollagePopoutViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.popout.CollagePopoutViewModel$updateAIUnitConfig$1", f = "CollagePopoutViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCollagePopoutViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollagePopoutViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/popout/CollagePopoutViewModel$updateAIUnitConfig$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1077:1\n29#2:1078\n81#3:1079\n*S KotlinDebug\n*F\n+ 1 CollagePopoutViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/popout/CollagePopoutViewModel$updateAIUnitConfig$1\n*L\n222#1:1078\n222#1:1079\n*E\n"})
/* loaded from: classes8.dex */
public final class nf4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ae4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nf4(ae4 ae4, Continuation<? super nf4> continuation) {
        super(2, continuation);
        this.this$0 = ae4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new nf4(this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r5v10 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Context applicationContext = this.this$0.k.getApplicationContext();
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
                    yla.U6(this.this$0.k, "is_aiunit_config_available", "is_agree_ai_unit_privacy", "ai_popout_detect_state", "ai_popout_download_state");
                    Unit unit = Unit.INSTANCE;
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
        return ((nf4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
