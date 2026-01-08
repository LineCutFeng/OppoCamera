package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.IdRes;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.OLivePlayType;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.LongRange;

/* compiled from: PhotoMenuOlivePlayActionRule.kt */
/* loaded from: classes8.dex */
public final class acg extends j3g {
    public final BaseActivity k;
    public final Lazy l = LazyKt.lazy(new b(this));

    /* compiled from: PhotoMenuOlivePlayActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[playOlive] play olive from click/longClick menu button";
        }
    }

    /* compiled from: PhotoMenuOlivePlayActionRule.kt */
    @SourceDebugExtension({"SMAP\nPhotoMenuOlivePlayActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuOlivePlayActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuOlivePlayActionRule$settingsAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,123:1\n29#2:124\n81#3:125\n*S KotlinDebug\n*F\n+ 1 PhotoMenuOlivePlayActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuOlivePlayActionRule$settingsAbility$2\n*L\n45#1:124\n45#1:125\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<yla> {
        final /* synthetic */ acg this$0;

        /* compiled from: PhotoMenuOlivePlayActionRule.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[settingsAbility]init settingsAbility failed , settingsAbility is null";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(acg acg) {
            super(0);
            this.this$0 = acg;
        }

        @Override // kotlin.jvm.functions.Function0
        public final yla invoke() {
            Context applicationContext = this.this$0.k.getApplicationContext();
            AutoCloseable autoCloseable = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(yla.class);
            }
            yla yla = (yla) autoCloseable;
            if (yla == null) {
                kg8.x("PhotoMenuOlivePlayActionRule", 3, a.INSTANCE);
            }
            return yla;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public acg(@IdRes int i, PhotoViewModel photoViewModel, BaseActivity baseActivity) {
        super("PhotoMenuOlivePlayActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.k = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        r(qlc);
        PhotoOliveViewModel M = this.c.M();
        OLivePlayType oLivePlayType = OLivePlayType.CLICK_PLAY_BUTTON;
        List<String> list = PhotoOliveViewModel.A;
        M.y(oLivePlayType, true);
        function0.invoke();
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void d(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        r(qlc);
        PhotoOliveViewModel M = this.c.M();
        OLivePlayType oLivePlayType = OLivePlayType.LONG_PRESS_PLAY_BUTTON;
        List<String> list = PhotoOliveViewModel.A;
        M.y(oLivePlayType, true);
        function0.invoke();
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final boolean j() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void l() {
        super.l();
        yla yla = (yla) this.l.getValue();
        if (yla != null) {
            yla.close();
        }
    }

    public final void r(qlc qlc) {
        boolean z;
        LongRange longRange;
        boolean t = vlc.t(qlc);
        PhotoViewModel photoViewModel = this.c;
        if (!t) {
            photoViewModel.D().j(this.k, FileProcessScene.DOWNLOAD_ORIGIN_SCENE_OLIVE, ybg.INSTANCE, zbg.INSTANCE);
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            PhotoOliveViewModel M = photoViewModel.M();
            kg8.c("PhotoMenuOlivePlayActionRule", 3, a.INSTANCE);
            if (!M.m()) {
                bd2.f(M.k, Boolean.TRUE);
            } else if (!(!photoViewModel.M().p())) {
                photoViewModel.M().u();
            } else {
                M.v(true);
                com.oplus.gallery.business.renderer.olive.b bVar = M.w;
                if (bVar != null) {
                    longRange = (LongRange) bVar.b.getValue();
                } else {
                    longRange = null;
                }
                PhotoOliveViewModel.w(M, longRange, false, PhotoOliveViewModel.B, AVPlayer.VideoPlayType.MAIN, 14);
            }
        }
    }
}
