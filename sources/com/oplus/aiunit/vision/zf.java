package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.config.SensitiveFuncBanItem;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AIRepairVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairVM$handleResult$4", f = "AIRepairVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class zf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ vf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zf(vf vfVar, Continuation<? super zf> continuation) {
        super(2, continuation);
        this.this$0 = vfVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new zf(this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v11 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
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
                    yla.s7(SensitiveFuncBanItem.AI_REPAIR);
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
        return ((zf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
