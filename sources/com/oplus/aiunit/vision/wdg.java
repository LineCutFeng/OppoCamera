package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.SurfaceControl;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.foundation.ui.split.SplitPosition;
import com.oplus.gallery.foundation.ui.split.b;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.ui.PhotoSelfSplitActivity;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoMenuSelfSplitActionRule.kt */
/* loaded from: classes8.dex */
public final class wdg extends j3g {
    public final BaseFragment k;
    public final BaseActivity l;
    public final Lazy m = LazyKt.lazy(new h(this));
    public final Lazy n = LazyKt.lazy(new g(this));

    /* compiled from: PhotoMenuSelfSplitActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[disableHdrImage] skip disable HDR , cause HDR not presented";
        }
    }

    /* compiled from: PhotoMenuSelfSplitActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[disableHdrImage] skip disable HDR , cause brightness toggle state not enabled";
        }
    }

    /* compiled from: PhotoMenuSelfSplitActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[disableHdrImage] skip disable HDR , cause hardwareAbility is null";
        }
    }

    /* compiled from: PhotoMenuSelfSplitActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ SurfaceControl $surfaceControl;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SurfaceControl surfaceControl) {
            super(0);
            this.$surfaceControl = surfaceControl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[disableHdrImage] disable HDR : " + this.$surfaceControl;
        }
    }

    /* compiled from: PhotoMenuSelfSplitActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[disableHdrImage] skip disable HDR , cause screen is null";
        }
    }

    /* compiled from: PhotoMenuSelfSplitActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ wdg this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(wdg wdg) {
            super(0);
            this.this$0 = wdg;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[disableHdrImage] skip disable HDR , cause surface control is empty. view : ");
            sb.append(this.this$0.k.getView());
            sb.append(" , surface control : ");
            View view = this.this$0.k.getView();
            sb.append(view != null ? wx6.c(view) : null);
            return sb.toString();
        }
    }

    /* compiled from: PhotoMenuSelfSplitActionRule.kt */
    @SourceDebugExtension({"SMAP\nPhotoMenuSelfSplitActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuSelfSplitActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuSelfSplitActionRule$hardwareAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,207:1\n29#2:208\n81#3:209\n*S KotlinDebug\n*F\n+ 1 PhotoMenuSelfSplitActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuSelfSplitActionRule$hardwareAbility$2\n*L\n78#1:208\n78#1:209\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<pba> {
        final /* synthetic */ wdg this$0;

        /* compiled from: PhotoMenuSelfSplitActionRule.kt */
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
        public g(wdg wdg) {
            super(0);
            this.this$0 = wdg;
        }

        @Override // kotlin.jvm.functions.Function0
        public final pba invoke() {
            Context applicationContext = this.this$0.l.getApplicationContext();
            AutoCloseable autoCloseable = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(pba.class);
            }
            pba pba = (pba) autoCloseable;
            if (pba == null) {
                kg8.x("PhotoMenuSelfSplitActionRule", 3, a.INSTANCE);
            }
            return pba;
        }
    }

    /* compiled from: PhotoMenuSelfSplitActionRule.kt */
    @SourceDebugExtension({"SMAP\nPhotoMenuSelfSplitActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuSelfSplitActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuSelfSplitActionRule$settingsAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,207:1\n29#2:208\n81#3:209\n*S KotlinDebug\n*F\n+ 1 PhotoMenuSelfSplitActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuSelfSplitActionRule$settingsAbility$2\n*L\n67#1:208\n67#1:209\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<yla> {
        final /* synthetic */ wdg this$0;

        /* compiled from: PhotoMenuSelfSplitActionRule.kt */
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
        public h(wdg wdg) {
            super(0);
            this.this$0 = wdg;
        }

        @Override // kotlin.jvm.functions.Function0
        public final yla invoke() {
            Context applicationContext = this.this$0.l.getApplicationContext();
            AutoCloseable autoCloseable = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(yla.class);
            }
            yla yla = (yla) autoCloseable;
            if (yla == null) {
                kg8.x("PhotoMenuSelfSplitActionRule", 3, a.INSTANCE);
            }
            return yla;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wdg(@IdRes int i, PhotoViewModel photoViewModel, BaseFragment baseFragment, BaseActivity baseActivity) {
        super("PhotoMenuSelfSplitActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.k = baseFragment;
        this.l = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Bundle bundle;
        Object obj;
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        q("selfSplit");
        PhotoViewModel photoViewModel = this.c;
        PhotoInputArgumentsViewModel.DataSource value = photoViewModel.J().f.getValue();
        if (value == null || (bundle = value.j) == null) {
            bundle = new Bundle();
        }
        bundle.putInt("index-hint", photoItemViewData.b);
        bundle.putString("media-item-path", photoItemViewData.c);
        bundle.putBoolean("key_from_self_split", true);
        bundle.putString("position_controller", null);
        bundle.putParcelable("open-animation-rect", null);
        bundle.putBoolean("key_should_in_details_mode", Intrinsics.areEqual(photoViewModel.I().l.getValue(), Boolean.TRUE));
        try {
            Result.Companion companion = Result.Companion;
            r();
            Intent intent = new Intent(photoViewModel.getContext(), PhotoSelfSplitActivity.class);
            intent.addFlags(268435456);
            intent.addFlags(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
            intent.putExtras(bundle);
            b.C0774b bVar = new b.C0774b(intent, SplitPosition.RIGHT_BOTTOM);
            PhotoPageManagementViewModel S = photoViewModel.S();
            S.getClass();
            Intrinsics.checkNotNullParameter(bVar, "splitStyle");
            jlg jlg = (jlg) S.i0.getValue();
            jlg.getClass();
            Intrinsics.checkNotNullParameter(bVar, "splitStyle");
            com.oplus.gallery.foundation.ui.split.a aVar = jlg.b;
            if (aVar != null) {
                aVar.d(bVar);
            } else {
                kg8.i("PhotoPageSelfSplitManager", ilg.INSTANCE, 2);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m106isSuccessimpl(obj)) {
            Unit unit = (Unit) obj;
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.l), Dispatchers.getMain(), null, new xdg(this, null), 2, null);
        }
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            kg8.q("PhotoMenuSelfSplitActionRule", r8, ydg.INSTANCE);
        }
        function0.invoke();
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void l() {
        super.l();
        yla yla = (yla) this.m.getValue();
        if (yla != null) {
            yla.close();
        }
        pba pba = (pba) this.n.getValue();
        if (pba != null) {
            pba.close();
        }
    }

    public final void r() {
        SurfaceControl b2;
        PhotoViewModel photoViewModel = this.c;
        if (!photoViewModel.C().r()) {
            kg8.z("PhotoMenuSelfSplitActionRule", null, a.INSTANCE);
        } else if (!photoViewModel.C().j()) {
            kg8.z("PhotoMenuSelfSplitActionRule", null, b.INSTANCE);
        } else {
            View view = this.k.getView();
            if (view == null || (b2 = wx6.b(view)) == null) {
                kg8.z("PhotoMenuSelfSplitActionRule", null, new f(this));
                return;
            }
            Lazy lazy = this.n;
            if (((pba) lazy.getValue()) == null) {
                kg8.z("PhotoMenuSelfSplitActionRule", null, c.INSTANCE);
                return;
            }
            pba pba = (pba) lazy.getValue();
            if (pba != null) {
                com.oplus.gallery.framework.abilities.hardware.f v5 = pba.v5();
                if (v5 == null) {
                    kg8.z("PhotoMenuSelfSplitActionRule", null, e.INSTANCE);
                    return;
                }
                kg8.z("PhotoMenuSelfSplitActionRule", null, new d(b2));
                v5.m(b2, IBrightenSession.SessionEvent.DISABLE_HDR_IMAGE);
            }
        }
    }
}
