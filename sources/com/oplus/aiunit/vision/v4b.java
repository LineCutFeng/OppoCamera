package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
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

/* compiled from: IntegratePermissionManager.kt */
@DebugMetadata(c = "com.oplus.gallery.basebiz.permission.IntegratePermissionManager$specialPrivacyListDialogNegativeClick$1", f = "IntegratePermissionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nIntegratePermissionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntegratePermissionManager.kt\ncom/oplus/gallery/basebiz/permission/IntegratePermissionManager$specialPrivacyListDialogNegativeClick$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1038:1\n29#2:1039\n81#3:1040\n*S KotlinDebug\n*F\n+ 1 IntegratePermissionManager.kt\ncom/oplus/gallery/basebiz/permission/IntegratePermissionManager$specialPrivacyListDialogNegativeClick$1\n*L\n849#1:1039\n849#1:1040\n*E\n"})
/* loaded from: classes8.dex */
public final class v4b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ IntegratePermissionManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v4b(IntegratePermissionManager integratePermissionManager, Continuation<? super v4b> continuation) {
        super(2, continuation);
        this.this$0 = integratePermissionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new v4b(this.this$0, continuation);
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
            Context applicationContext = this.this$0.f13458a.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj2 = galleryApplication.a(bja.class);
            } else {
                obj2 = th;
            }
            bja bja = (bja) obj2;
            if (bja != null) {
                try {
                    bja.C1();
                    bja.v7(true);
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
        return ((v4b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
