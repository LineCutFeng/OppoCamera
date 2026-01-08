package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.aca;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoPageManagementViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$notifyGalleryConfigIfChanged$1", f = "PhotoPageManagementViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPhotoPageManagementViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPageManagementViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/pagemanagement/PhotoPageManagementViewModel$notifyGalleryConfigIfChanged$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,3013:1\n29#2:3014\n81#3:3015\n*S KotlinDebug\n*F\n+ 1 PhotoPageManagementViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/pagemanagement/PhotoPageManagementViewModel$notifyGalleryConfigIfChanged$1\n*L\n1942#1:3014\n1942#1:3015\n*E\n"})
/* loaded from: classes8.dex */
public final class sjg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $lastVersion;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$lastVersion = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyGalleryConfigIfChanged] lastVersion:" + this.$lastVersion + " curVersion:" + c1m.a();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sjg(PhotoPageManagementViewModel photoPageManagementViewModel, Continuation<? super sjg> continuation) {
        super(2, continuation);
        this.this$0 = photoPageManagementViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new sjg(this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Throwable] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        aca.a J0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            int f = bq4.f("gallery_camera_config_version", 0);
            kg8.c("PhotoPageManagementViewModel", 3, new a(f));
            if (c1m.a() > f) {
                aca t = this.this$0.t();
                if (!(t == null || (J0 = t.J0()) == null)) {
                    Context context = this.this$0.c.getContext();
                    Lazy<Bundle> lazy = com.oplus.gallery.picture_page.predecode.a.c;
                    J0.e7(context, com.oplus.gallery.picture_page.predecode.a.c.getValue());
                }
                Context context2 = zt4.f13129a;
                th = 0;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = th;
                }
                Context applicationContext = context2.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(yla.class);
                } else {
                    autoCloseable = th;
                }
                yla yla = (yla) autoCloseable;
                if (yla != null) {
                    try {
                        yla.C5(c1m.a());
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
        return ((sjg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
