package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoPageManagementViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$notifyQuitFastCaptureBrowsingIfNeeded$2", f = "PhotoPageManagementViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class wjg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $time;
    int label;
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* compiled from: PhotoPageManagementViewModel.kt */
    @SourceDebugExtension({"SMAP\nPhotoPageManagementViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPageManagementViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/pagemanagement/PhotoPageManagementViewModel$notifyQuitFastCaptureBrowsingIfNeeded$2$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,3013:1\n29#2:3014\n81#3:3015\n*S KotlinDebug\n*F\n+ 1 PhotoPageManagementViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/pagemanagement/PhotoPageManagementViewModel$notifyQuitFastCaptureBrowsingIfNeeded$2$1\n*L\n1982#1:3014\n1982#1:3015\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ long $time;
        final /* synthetic */ PhotoPageManagementViewModel this$0;

        /* compiled from: PhotoPageManagementViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.wjg$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0536a extends Lambda implements Function0<String> {
            public static final C0536a INSTANCE = new C0536a();

            public C0536a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[notifyBrowsingMedia] notify browsing media, focusMediaId: -1, isBrowsingFinal: false, adjacent: arrayListOf, isBrowsing: false";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoPageManagementViewModel photoPageManagementViewModel, long j) {
            super(0);
            this.this$0 = photoPageManagementViewModel;
            this.$time = j;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r0v10 */
        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.x("PhotoPageManagementViewModel", 3, C0536a.INSTANCE);
            Context applicationContext = this.this$0.c.getContext().getApplicationContext();
            Throwable th = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
            aca aca = (aca) (galleryApplication != 0 ? galleryApplication.a(aca.class) : th);
            if (aca != null) {
                try {
                    aca.J0().o7(this.this$0.c.getContext(), -1, false, new ArrayList<>(), false, this.$time);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(aca, th2);
                    }
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wjg(PhotoPageManagementViewModel photoPageManagementViewModel, long j, Continuation<? super wjg> continuation) {
        super(2, continuation);
        this.this$0 = photoPageManagementViewModel;
        this.$time = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new wjg(this.this$0, this.$time, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.b("PhotoPageManagementViewModel.notifyBrowsingMedia", new a(this.this$0, this.$time));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wjg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
