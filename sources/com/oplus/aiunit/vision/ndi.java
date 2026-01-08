package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: QuickLoadingHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.helper.QuickLoadingHelper$notifyCameraState$1", f = "QuickLoadingHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nQuickLoadingHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickLoadingHelper.kt\ncom/oplus/gallery/business_lib/helper/QuickLoadingHelper$notifyCameraState$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,275:1\n29#2:276\n81#3:277\n*S KotlinDebug\n*F\n+ 1 QuickLoadingHelper.kt\ncom/oplus/gallery/business_lib/helper/QuickLoadingHelper$notifyCameraState$1\n*L\n83#1:276\n83#1:277\n*E\n"})
/* loaded from: classes8.dex */
public final class ndi extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ ArrayList<Integer> $quickMediaIdList;
    final /* synthetic */ int $state;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ndi(Context context, int i, ArrayList<Integer> arrayList, Continuation<? super ndi> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$state = i;
        this.$quickMediaIdList = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ndi(this.$context, this.$state, this.$quickMediaIdList, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = this.$context;
            if (context != null) {
                int i = this.$state;
                ArrayList<Integer> arrayList = this.$quickMediaIdList;
                Context applicationContext = context.getApplicationContext();
                Throwable th = null;
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != 0) {
                    obj2 = galleryApplication.a(aca.class);
                } else {
                    obj2 = th;
                }
                aca aca = (aca) obj2;
                if (aca != null) {
                    try {
                        aca.J0().Z2(context, i, arrayList);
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
        return ((ndi) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
