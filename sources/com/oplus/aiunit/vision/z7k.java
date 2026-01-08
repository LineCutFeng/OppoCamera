package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ShareInnerViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel$showDeleteViewIfNeed$1", f = "ShareInnerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nShareInnerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareInnerViewModel.kt\ncom/oplus/gallery/sharepage/viewmodel/ShareInnerViewModel$showDeleteViewIfNeed$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1262:1\n29#2:1263\n81#3:1264\n*S KotlinDebug\n*F\n+ 1 ShareInnerViewModel.kt\ncom/oplus/gallery/sharepage/viewmodel/ShareInnerViewModel$showDeleteViewIfNeed$1\n*L\n1030#1:1263\n1030#1:1264\n*E\n"})
/* loaded from: classes10.dex */
public final class z7k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ShareInnerViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z7k(ShareInnerViewModel shareInnerViewModel, Continuation<? super z7k> continuation) {
        super(2, continuation);
        this.this$0 = shareInnerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new z7k(this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v10 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean e = bq4.e("allow_share_delete", false, 4);
            boolean e2 = bq4.e("share_delete_tips_as_first_show", false, 4);
            if (!e2) {
                Context applicationContext = this.this$0.getContext().getApplicationContext();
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
                        yla.b0();
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            }
            this.this$0.U.postValue(new ukk(e, e2));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((z7k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
