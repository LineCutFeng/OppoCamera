package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.List;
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
@DebugMetadata(c = "com.oplus.gallery.basebiz.permission.IntegratePermissionManager$specialPrivacyListDialogPositiveClick$1", f = "IntegratePermissionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nIntegratePermissionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntegratePermissionManager.kt\ncom/oplus/gallery/basebiz/permission/IntegratePermissionManager$specialPrivacyListDialogPositiveClick$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1038:1\n29#2:1039\n81#3:1040\n1855#4,2:1041\n*S KotlinDebug\n*F\n+ 1 IntegratePermissionManager.kt\ncom/oplus/gallery/basebiz/permission/IntegratePermissionManager$specialPrivacyListDialogPositiveClick$1\n*L\n830#1:1039\n830#1:1040\n831#1:1041,2\n*E\n"})
/* loaded from: classes8.dex */
public final class w4b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<wnb> $list;
    int label;
    final /* synthetic */ IntegratePermissionManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w4b(IntegratePermissionManager integratePermissionManager, List<wnb> list, Continuation<? super w4b> continuation) {
        super(2, continuation);
        this.this$0 = integratePermissionManager;
        this.$list = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new w4b(this.this$0, this.$list, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r3v6. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r4v10 */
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
                    for (wnb wnb : this.$list) {
                        if (wnb.c) {
                            bja.r8(wnb.d);
                        }
                        bja.C1();
                        bja.v7(true);
                    }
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
        return ((w4b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
