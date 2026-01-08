package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.IdRes;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoMenuGetVideoFrameActionRule.kt */
@SourceDebugExtension({"SMAP\nPhotoMenuGetVideoFrameActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuGetVideoFrameActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuGetVideoFrameActionRule\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,451:1\n17#2,5:452\n22#2:458\n1#3:457\n*S KotlinDebug\n*F\n+ 1 PhotoMenuGetVideoFrameActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuGetVideoFrameActionRule\n*L\n174#1:452,5\n174#1:458\n*E\n"})
/* loaded from: classes8.dex */
public final class q9g extends j3g {
    public final BaseFragment k;
    public final Lazy l;
    public final Lazy m;

    /* compiled from: PhotoMenuGetVideoFrameActionRule.kt */
    @SourceDebugExtension({"SMAP\nPhotoMenuGetVideoFrameActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuGetVideoFrameActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuGetVideoFrameActionRule$codecAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,451:1\n29#2:452\n81#3:453\n*S KotlinDebug\n*F\n+ 1 PhotoMenuGetVideoFrameActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuGetVideoFrameActionRule$codecAbility$2\n*L\n113#1:452\n113#1:453\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<a7a> {
        final /* synthetic */ PhotoViewModel $viewModel;

        /* compiled from: PhotoMenuGetVideoFrameActionRule.kt */
        /* renamed from: com.oplus.aiunit.vision.q9g$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0408a extends Lambda implements Function0<String> {
            public static final C0408a INSTANCE = new C0408a();

            public C0408a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[codecAbility]init codecAbility failed , codecAbility is null";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoViewModel photoViewModel) {
            super(0);
            this.$viewModel = photoViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a7a invoke() {
            Context applicationContext = this.$viewModel.getContext().getApplicationContext();
            AutoCloseable autoCloseable = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(a7a.class);
            }
            a7a a7a = (a7a) autoCloseable;
            if (a7a == null) {
                kg8.x("PhotoMenuGetVideoFrameActionRule", 3, C0408a.INSTANCE);
            }
            return a7a;
        }
    }

    /* compiled from: PhotoMenuGetVideoFrameActionRule.kt */
    @SourceDebugExtension({"SMAP\nPhotoMenuGetVideoFrameActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuGetVideoFrameActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuGetVideoFrameActionRule$resourcingAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,451:1\n29#2:452\n81#3:453\n*S KotlinDebug\n*F\n+ 1 PhotoMenuGetVideoFrameActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuGetVideoFrameActionRule$resourcingAbility$2\n*L\n102#1:452\n102#1:453\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<dka> {
        final /* synthetic */ PhotoViewModel $viewModel;

        /* compiled from: PhotoMenuGetVideoFrameActionRule.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[resourcingAbility]init resourcingAbility failed , resourcingAbility is null";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoViewModel photoViewModel) {
            super(0);
            this.$viewModel = photoViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final dka invoke() {
            Context applicationContext = this.$viewModel.getContext().getApplicationContext();
            AutoCloseable autoCloseable = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(dka.class);
            }
            dka dka = (dka) autoCloseable;
            if (dka == null) {
                kg8.x("PhotoMenuGetVideoFrameActionRule", 3, a.INSTANCE);
            }
            return dka;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q9g(@IdRes int i, PhotoViewModel photoViewModel, BaseFragment baseFragment) {
        super("PhotoMenuGetVideoFrameActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        this.k = baseFragment;
        this.l = LazyKt.lazy(new b(photoViewModel));
        this.m = LazyKt.lazy(new a(photoViewModel));
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "parentMediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        Intrinsics.checkNotNullParameter("screenshot ", "touchEventValue");
        PhotoViewModel photoViewModel = this.c;
        d65.g(photoViewModel.a0(), "screenshot ", null, 6);
        photoViewModel.D().j(this.k.getActivity(), FileProcessScene.DOWNLOAD_ORIGIN_SCENE_GET_VIDEO_FRAME, new s9g(function0), new t9g(this, photoItemViewData, qlc, function0));
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void l() {
        super.l();
        dka dka = (dka) this.l.getValue();
        if (dka != null) {
            dka.close();
        }
        a7a a7a = (a7a) this.m.getValue();
        if (a7a != null) {
            a7a.close();
        }
    }
}
