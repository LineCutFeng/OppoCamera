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
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ShareInnerViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel$setShareDeleteSelectedEnable$1", f = "ShareInnerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nShareInnerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareInnerViewModel.kt\ncom/oplus/gallery/sharepage/viewmodel/ShareInnerViewModel$setShareDeleteSelectedEnable$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1262:1\n29#2:1263\n29#2:1265\n81#3:1264\n81#3:1266\n*S KotlinDebug\n*F\n+ 1 ShareInnerViewModel.kt\ncom/oplus/gallery/sharepage/viewmodel/ShareInnerViewModel$setShareDeleteSelectedEnable$1\n*L\n1046#1:1263\n1051#1:1265\n1046#1:1264\n1051#1:1266\n*E\n"})
/* loaded from: classes10.dex */
public final class x7k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $enable;
    int label;
    final /* synthetic */ ShareInnerViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x7k(boolean z, ShareInnerViewModel shareInnerViewModel, Continuation<? super x7k> continuation) {
        super(2, continuation);
        this.$enable = z;
        this.this$0 = shareInnerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new x7k(this.$enable, this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v6, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v17, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r8v23 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        Object obj2;
        GalleryApplication galleryApplication2;
        Object obj3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Throwable th = null;
            if (this.$enable) {
                Context applicationContext = this.this$0.getContext().getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication2 = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication2 = th;
                }
                if (galleryApplication2 != 0) {
                    obj3 = galleryApplication2.a(yla.class);
                } else {
                    obj3 = th;
                }
                yla yla = (yla) obj3;
                if (yla != null) {
                    try {
                        yla.e5(true);
                        Unit unit = Unit.INSTANCE;
                        AutoCloseableKt.closeFinally(yla, th);
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                ynm.c(kom.b, "2006018002", "2006018", null, false, new b9k("1"), 12);
            } else {
                Context applicationContext2 = this.this$0.getContext().getApplicationContext();
                if (applicationContext2 instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext2;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != 0) {
                    obj2 = galleryApplication.a(yla.class);
                } else {
                    obj2 = th;
                }
                yla yla2 = (yla) obj2;
                if (yla2 != null) {
                    try {
                        yla2.e5(false);
                        Unit unit2 = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                ynm.c(kom.b, "2006018002", "2006018", null, false, new b9k("0"), 12);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((x7k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
