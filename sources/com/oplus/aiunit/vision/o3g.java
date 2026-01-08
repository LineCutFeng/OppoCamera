package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.IdRes;
import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.etk;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoMenuCShotActionRule.kt */
@SourceDebugExtension({"SMAP\nPhotoMenuCShotActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuCShotActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuCShotActionRule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,358:1\n1#2:359\n*E\n"})
/* loaded from: classes8.dex */
public final class o3g extends j3g {
    public final BaseFragment k;
    public final Lazy l;
    public final Lazy m;

    /* compiled from: PhotoMenuCShotActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $resultCode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$resultCode = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[handleResult] resultCode: " + this.$resultCode;
        }
    }

    /* compiled from: PhotoMenuCShotActionRule.kt */
    @SourceDebugExtension({"SMAP\nPhotoMenuCShotActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuCShotActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuCShotActionRule$hardwareAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,358:1\n29#2:359\n81#3:360\n*S KotlinDebug\n*F\n+ 1 PhotoMenuCShotActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuCShotActionRule$hardwareAbility$2\n*L\n114#1:359\n114#1:360\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<pba> {
        final /* synthetic */ PhotoViewModel $viewModel;

        /* compiled from: PhotoMenuCShotActionRule.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[hardwareAbility]init hardwareAbility failed , hardwareAbility is null";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoViewModel photoViewModel) {
            super(0);
            this.$viewModel = photoViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final pba invoke() {
            Context applicationContext = this.$viewModel.getContext().getApplicationContext();
            AutoCloseable autoCloseable = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(pba.class);
            }
            pba pba = (pba) autoCloseable;
            if (pba == null) {
                kg8.x("PhotoMenuCShotActionRule", 3, a.INSTANCE);
            }
            return pba;
        }
    }

    /* compiled from: PhotoMenuCShotActionRule.kt */
    @SourceDebugExtension({"SMAP\nPhotoMenuCShotActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuCShotActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuCShotActionRule$ipcAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,358:1\n29#2:359\n81#3:360\n*S KotlinDebug\n*F\n+ 1 PhotoMenuCShotActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuCShotActionRule$ipcAbility$2\n*L\n103#1:359\n103#1:360\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<aca> {
        final /* synthetic */ PhotoViewModel $viewModel;

        /* compiled from: PhotoMenuCShotActionRule.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[ipcAbility]init ipcAbility failed , ipcAbility is null";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PhotoViewModel photoViewModel) {
            super(0);
            this.$viewModel = photoViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final aca invoke() {
            Context applicationContext = this.$viewModel.getContext().getApplicationContext();
            AutoCloseable autoCloseable = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(aca.class);
            }
            aca aca = (aca) autoCloseable;
            if (aca == null) {
                kg8.x("PhotoMenuCShotActionRule", 3, a.INSTANCE);
            }
            return aca;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o3g(@IdRes int i, PhotoViewModel photoViewModel, BaseFragment baseFragment, int[] iArr) {
        super("PhotoMenuCShotActionRule", i, photoViewModel, iArr, 16);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        Intrinsics.checkNotNullParameter(iArr, "ruleResponseCodes");
        this.k = baseFragment;
        this.l = LazyKt.lazy(new c(photoViewModel));
        this.m = LazyKt.lazy(new b(photoViewModel));
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(8:2|(2:4|(6:6|8|29|(1:(1:11)(2:12|13))(3:14|15|(2:17|30))|18|(2:20|31)(5:21|24|(1:26)|27|28)))|7|8|29|(0)(0)|18|(0)(0)) */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0052, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0053, code lost:
        r6 = kotlin.Result.Companion;
        r5 = kotlin.Result.m99constructorimpl(kotlin.ResultKt.createFailure(r5));
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0047 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:11:0x0029, B:15:0x0038, B:18:0x0043, B:20:0x0047, B:21:0x004d), top: B:29:0x0025 }] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x004d A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #0 {all -> 0x0052, blocks: (B:11:0x0029, B:15:0x0038, B:18:0x0043, B:20:0x0047, B:21:0x004d), top: B:29:0x0025 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object r(com.oplus.aiunit.vision.o3g r5, kotlin.coroutines.Continuation r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof com.oplus.aiunit.vision.m3g
            if (r0 == 0) goto L_0x0016
            r0 = r6
            com.oplus.aiunit.vision.m3g r0 = (com.oplus.aiunit.vision.m3g) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            com.oplus.aiunit.vision.m3g r0 = new com.oplus.aiunit.vision.m3g
            r0.<init>(r5, r6)
        L_0x001b:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: all -> 0x0052
            goto L_0x0043
        L_0x002d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0035:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.Result$Companion r6 = kotlin.Result.Companion     // Catch: all -> 0x0052
            r0.label = r3     // Catch: all -> 0x0052
            java.lang.Object r6 = r5.s(r0)     // Catch: all -> 0x0052
            if (r6 != r1) goto L_0x0043
            goto L_0x006f
        L_0x0043:
            android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6     // Catch: all -> 0x0052
            if (r6 == 0) goto L_0x004d
            com.oplus.gallery.foundation.util.multiprocess.TransBitmapBinder r1 = new com.oplus.gallery.foundation.util.multiprocess.TransBitmapBinder     // Catch: all -> 0x0052
            r1.<init>(r6)     // Catch: all -> 0x0052
            goto L_0x006f
        L_0x004d:
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r4)     // Catch: all -> 0x0052
            goto L_0x005d
        L_0x0052:
            r5 = move-exception
            kotlin.Result$Companion r6 = kotlin.Result.Companion
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)
        L_0x005d:
            java.lang.Throwable r5 = kotlin.Result.m102exceptionOrNullimpl(r5)
            if (r5 == 0) goto L_0x006e
            com.oplus.aiunit.vision.n3g r6 = new com.oplus.aiunit.vision.n3g
            r6.<init>(r5)
            r5 = 2
            java.lang.String r0 = "PhotoMenuCShotActionRule"
            com.oplus.aiunit.vision.kg8.u(r0, r4, r6, r5)
        L_0x006e:
            r1 = r4
        L_0x006f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o3g.r(com.oplus.aiunit.vision.o3g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.c), tfj.i(Dispatchers.INSTANCE), null, new l3g(function0, qlc, this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void i(int i, int i2, Intent intent) {
        if (i2 == -1) {
            kg8.i("PhotoMenuCShotActionRule", new a(i2), 2);
            PhotoViewModel photoViewModel = this.c;
            PhotoInputArgumentsViewModel.r(photoViewModel.J(), 0, e7j.e(photoViewModel.H()), null, null, 13);
        }
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void l() {
        super.l();
        aca aca = (aca) this.l.getValue();
        if (aca != null) {
            aca.close();
        }
        pba pba = (pba) this.m.getValue();
        if (pba != null) {
            pba.close();
        }
    }

    public final Object s(m3g m3g) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(m3g));
        PhotoViewModel photoViewModel = this.c;
        PhotoItemViewData f = e7j.f(photoViewModel.H());
        if (f != null) {
            tjf.t(photoViewModel.E(), f, new etk.b(3), null, new k3g(safeContinuation), 28);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(m3g);
        }
        return orThrow;
    }
}
