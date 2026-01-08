package com.oplus.gallery.photo_page.viewmodel;

import android.app.Application;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.aig;
import com.oplus.aiunit.vision.atg;
import com.oplus.aiunit.vision.azg;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.brf;
import com.oplus.aiunit.vision.d3g;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.fdf;
import com.oplus.aiunit.vision.gla;
import com.oplus.aiunit.vision.h2h;
import com.oplus.aiunit.vision.htl;
import com.oplus.aiunit.vision.i6f;
import com.oplus.aiunit.vision.i9f;
import com.oplus.aiunit.vision.jtl;
import com.oplus.aiunit.vision.jwh;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mcf;
import com.oplus.aiunit.vision.nig;
import com.oplus.aiunit.vision.nug;
import com.oplus.aiunit.vision.s6f;
import com.oplus.aiunit.vision.t6f;
import com.oplus.aiunit.vision.tjf;
import com.oplus.aiunit.vision.uha;
import com.oplus.aiunit.vision.w2h;
import com.oplus.aiunit.vision.z2h;
import com.oplus.aiunit.vision.zhg;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.gallery.foundation.arch.sectionpage.ISectionViewModelSet;
import com.oplus.gallery.foundation.arch.sectionpage.SectionViewModelSetManager;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoContinuationPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;

/* compiled from: PhotoViewModel.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/PhotoViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Lcom/oplus/aiunit/vision/uha;", "Landroid/app/Application;", "viewModelApplication", "<init>", "(Landroid/app/Application;)V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class PhotoViewModel extends BaseViewModel implements uha {

    /* renamed from: a  reason: collision with root package name */
    public final Application f14556a;
    public Lifecycle b;
    public final CoroutineScope e;
    public final jwh<s6f<?>> g;
    public final t6f h;
    public final Lazy c = LazyKt.lazy(new b(this));
    public final Lazy d = LazyKt.lazy(a.INSTANCE);
    public final d3g f = new d3g(this);

    /* compiled from: PhotoViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_realme_brand", false, 6));
        }
    }

    /* compiled from: PhotoViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<SectionViewModelSetManager> {
        final /* synthetic */ PhotoViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoViewModel photoViewModel) {
            super(0);
            this.this$0 = photoViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SectionViewModelSetManager invoke() {
            return new SectionViewModelSetManager(this.this$0);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "viewModelApplication");
        this.f14556a = application;
        CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(this);
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.e = CoroutineScopeKt.plus(viewModelScope, ExecutorsKt.from(newSingleThreadExecutor));
        jwh<s6f<?>> jwh = new jwh<>();
        this.g = jwh;
        this.h = new t6f(jwh, getSession());
        getSession().f7848a = "PhotoViewModel";
        getSession().e(4);
    }

    public final i9f C() {
        return (i9f) X().a(i9f.class);
    }

    public final mcf D() {
        return (mcf) X().a(mcf.class);
    }

    public final tjf E() {
        return (tjf) X().a(tjf.class);
    }

    public final PhotoContinuationPageManagementViewModel F() {
        return (PhotoContinuationPageManagementViewModel) X().a(PhotoContinuationPageManagementViewModel.class);
    }

    public final j H() {
        return (j) X().a(j.class);
    }

    public final brf I() {
        return (brf) X().a(brf.class);
    }

    public final PhotoInputArgumentsViewModel J() {
        return (PhotoInputArgumentsViewModel) X().a(PhotoInputArgumentsViewModel.class);
    }

    public final com.oplus.gallery.photo_page.viewmodel.liftandshift.b K() {
        return (com.oplus.gallery.photo_page.viewmodel.liftandshift.b) X().a(com.oplus.gallery.photo_page.viewmodel.liftandshift.b.class);
    }

    public final PhotoMenuControlViewModel L() {
        return (PhotoMenuControlViewModel) X().a(PhotoMenuControlViewModel.class);
    }

    public final PhotoOliveViewModel M() {
        return (PhotoOliveViewModel) X().a(PhotoOliveViewModel.class);
    }

    public final zhg N() {
        return (zhg) X().a(zhg.class);
    }

    public final aig O() {
        return (aig) X().a(aig.class);
    }

    public final nig P() {
        return (nig) X().a(nig.class);
    }

    public final PhotoPageManagementViewModel S() {
        return (PhotoPageManagementViewModel) X().a(PhotoPageManagementViewModel.class);
    }

    public final c T() {
        return (c) X().a(c.class);
    }

    public final PhotoPlaybackViewModel U() {
        return (PhotoPlaybackViewModel) X().a(PhotoPlaybackViewModel.class);
    }

    public final atg V() {
        return (atg) X().a(atg.class);
    }

    public final PhotoReactiveFoldViewModel W() {
        return (PhotoReactiveFoldViewModel) X().a(PhotoReactiveFoldViewModel.class);
    }

    public final ISectionViewModelSet X() {
        return (ISectionViewModelSet) this.c.getValue();
    }

    public final nug Y() {
        return (nug) X().a(nug.class);
    }

    public final azg Z() {
        return (azg) X().a(azg.class);
    }

    public final h2h a0() {
        return (h2h) X().a(h2h.class);
    }

    @Override // com.oplus.aiunit.vision.uha
    public final Lifecycle d() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.uha
    public final void f(Lifecycle lifecycle) {
        if (!Intrinsics.areEqual(this.b, lifecycle)) {
            Lifecycle lifecycle2 = this.b;
            if (lifecycle2 != null) {
                lifecycle2.removeObserver(X());
            }
            this.b = lifecycle;
            if (lifecycle != null) {
                lifecycle.addObserver(X());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.uha
    public final Map<Class<? extends gla>, gla> g() {
        Map createMapBuilder = MapsKt.createMapBuilder();
        CoroutineScope coroutineScope = this.e;
        createMapBuilder.put(j.class, new j(this, coroutineScope));
        createMapBuilder.put(PhotoReactiveFoldViewModel.class, new PhotoReactiveFoldViewModel(this));
        d3g d3g = this.f;
        createMapBuilder.put(h2h.class, new h2h(this, d3g));
        createMapBuilder.put(PhotoPageManagementViewModel.class, new PhotoPageManagementViewModel(this));
        createMapBuilder.put(tjf.class, new tjf(this, d3g, getSession(), this, this.e));
        createMapBuilder.put(brf.class, new brf(this, d3g));
        createMapBuilder.put(PhotoPlaybackViewModel.class, new PhotoPlaybackViewModel(this, new w2h(this), getSession(), coroutineScope));
        createMapBuilder.put(mcf.class, new mcf(this, e01.c(), d3g, coroutineScope));
        createMapBuilder.put(aig.class, new aig(this));
        createMapBuilder.put(PhotoInputArgumentsViewModel.class, new PhotoInputArgumentsViewModel(this));
        createMapBuilder.put(PhotoMenuControlViewModel.class, new PhotoMenuControlViewModel(this));
        createMapBuilder.put(nig.class, new nig(this, d3g));
        createMapBuilder.put(z2h.class, new z2h(this));
        createMapBuilder.put(azg.class, new azg(this, d3g));
        createMapBuilder.put(com.oplus.gallery.photo_page.viewmodel.liftandshift.b.class, new com.oplus.gallery.photo_page.viewmodel.liftandshift.b(this, d3g));
        createMapBuilder.put(PhotoOliveViewModel.class, new PhotoOliveViewModel(this, d3g));
        createMapBuilder.put(nug.class, new nug(this, d3g, coroutineScope));
        createMapBuilder.put(i9f.class, new i9f(this, d3g, getSession(), this));
        createMapBuilder.put(PhotoContinuationPageManagementViewModel.class, new PhotoContinuationPageManagementViewModel(this));
        createMapBuilder.put(atg.class, new atg(this));
        createMapBuilder.put(fdf.class, new fdf(this, d3g));
        createMapBuilder.put(c.class, new c(this, d3g));
        createMapBuilder.put(zhg.class, new zhg(this));
        if (((Boolean) this.d.getValue()).booleanValue()) {
            createMapBuilder.put(i6f.class, new i6f(this, d3g));
        }
        return MapsKt.build(createMapBuilder);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "PhotoViewModel";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        ISectionViewModelSet X = X();
        Intrinsics.checkNotNull(X, "null cannot be cast to non-null type com.oplus.gallery.foundation.arch.sectionpage.SectionViewModelSetManager");
        ((SectionViewModelSetManager) X).b();
        CoroutineScopeKt.cancel$default(this.e, null, 1, null);
        t6f t6f = this.h;
        kg8.c(t6f.f5633a, 3, jtl.INSTANCE);
        t6f.f = true;
        t6f.c.removeCallbacksAndMessages(null);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onStart() {
        super.onStart();
        t6f t6f = this.h;
        kg8.c(t6f.f5633a, 3, htl.INSTANCE);
        t6f.f = false;
        t6f.c(0);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onStop() {
        super.onStop();
        this.h.d();
    }
}
