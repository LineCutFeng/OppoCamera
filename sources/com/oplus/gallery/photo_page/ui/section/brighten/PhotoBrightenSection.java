package com.oplus.gallery.photo_page.ui.section.brighten;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.graphics.drawable.Drawable;
import android.os.OplusKeyEventManager;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.a42;
import com.oplus.aiunit.vision.agj;
import com.oplus.aiunit.vision.amn;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.c7a;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.h01;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kkl;
import com.oplus.aiunit.vision.o6m;
import com.oplus.aiunit.vision.pba;
import com.oplus.aiunit.vision.qda;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.skh;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.tha;
import com.oplus.aiunit.vision.tjf;
import com.oplus.aiunit.vision.uo4;
import com.oplus.aiunit.vision.v2h;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.xv5;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zv5;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business.renderer.olive.OLiveState;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoBrightenSection.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/brighten/PhotoBrightenSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity$b;", "SafeKeyEventObserver", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoBrightenSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoBrightenSection.kt\ncom/oplus/gallery/photo_page/ui/section/brighten/PhotoBrightenSection\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n+ 3 Section.kt\ncom/oplus/gallery/foundation/arch/sectionpage/AbsSection\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,687:1\n127#2:688\n206#3:689\n206#3:690\n29#4:691\n29#4:693\n81#5:692\n81#5:694\n1#6:695\n96#7,13:696\n*S KotlinDebug\n*F\n+ 1 PhotoBrightenSection.kt\ncom/oplus/gallery/photo_page/ui/section/brighten/PhotoBrightenSection\n*L\n93#1:688\n125#1:689\n136#1:690\n250#1:691\n251#1:693\n250#1:692\n251#1:694\n522#1:696,13\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoBrightenSection extends AbstractPhotoSection implements BaseActivity.b {
    public static final long q;
    public static final /* synthetic */ int r = 0;
    public pba d;
    public BrightenCompareComponent e;
    public Function0<Unit> i;
    public PhotoPager j;
    public ViewGroup k;
    public c7a l;
    public final n n;
    public boolean o;
    public OplusKeyEventManager.OnKeyEventObserver p;
    public final Lazy f = LazyKt.lazy(f.INSTANCE);
    public final Lazy g = LazyKt.lazy(i.INSTANCE);
    public final Lazy h = LazyKt.lazy(new e(this));
    public final j m = new j(this);

    /* compiled from: PhotoBrightenSection.kt */
    @Keep
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0017R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/brighten/PhotoBrightenSection$SafeKeyEventObserver;", "Landroid/os/OplusKeyEventManager$OnKeyEventObserver;", "section", "Ljava/lang/ref/WeakReference;", "Lcom/oplus/gallery/photo_page/ui/section/brighten/PhotoBrightenSection;", "(Ljava/lang/ref/WeakReference;)V", "onKeyEvent", "", NotificationCompat.CATEGORY_EVENT, "Landroid/view/KeyEvent;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class SafeKeyEventObserver implements OplusKeyEventManager.OnKeyEventObserver {
        private final WeakReference<PhotoBrightenSection> section;

        /* compiled from: PhotoBrightenSection.kt */
        @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSection$SafeKeyEventObserver$onKeyEvent$1", f = "PhotoBrightenSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SafeKeyEventObserver this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(SafeKeyEventObserver safeKeyEventObserver, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = safeKeyEventObserver;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    PhotoBrightenSection photoBrightenSection = (PhotoBrightenSection) this.this$0.section.get();
                    if (photoBrightenSection == null) {
                        return Unit.INSTANCE;
                    }
                    if (photoBrightenSection.b.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                        int i = PhotoBrightenSection.r;
                        photoBrightenSection.j0(false);
                        photoBrightenSection.o = true;
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public SafeKeyEventObserver(WeakReference<PhotoBrightenSection> weakReference) {
            Intrinsics.checkNotNullParameter(weakReference, "section");
            this.section = weakReference;
        }

        @Keep
        public void onKeyEvent(KeyEvent keyEvent) {
            PhotoBrightenSection photoBrightenSection = this.section.get();
            if (photoBrightenSection != null) {
                int i = PhotoBrightenSection.r;
                if (photoBrightenSection.f0() && photoBrightenSection.b.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(photoBrightenSection), tfj.a(Dispatchers.INSTANCE), null, new a(this, null), 2, null);
                }
            }
        }
    }

    /* compiled from: PhotoBrightenSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $focusBitmap;
        final /* synthetic */ float $fullHdrRatio;
        final /* synthetic */ float $initialHdrRatio;
        final /* synthetic */ Window $window;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap, float f, float f2, Window window) {
            super(0);
            this.$focusBitmap = bitmap;
            this.$initialHdrRatio = f;
            this.$fullHdrRatio = f2;
            this.$window = window;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Gainmap h;
            StringBuilder sb = new StringBuilder("[adjustDesiredHdr] Original ratio from bitmap: ");
            Bitmap bitmap = this.$focusBitmap;
            sb.append((bitmap == null || (h = a42.h(bitmap)) == null) ? null : Float.valueOf(h.getDisplayRatioForFullHdr()));
            sb.append(", Initial ratio: ");
            sb.append(this.$initialHdrRatio);
            sb.append(", Calculated ratio: ");
            sb.append(this.$fullHdrRatio);
            sb.append(", Current window ratio: ");
            sb.append(this.$window.getDesiredHdrHeadroom());
            return sb.toString();
        }
    }

    /* compiled from: PhotoBrightenSection.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "disableHdrAnimationFromCameraTemporarily. view is null. skip.";
        }
    }

    /* compiled from: PhotoBrightenSection.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ PhotoBrightenSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(PhotoBrightenSection photoBrightenSection) {
            super(0);
            this.this$0 = photoBrightenSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            PhotoBrightenSection photoBrightenSection = this.this$0;
            int i = PhotoBrightenSection.r;
            PhotoPager d0 = photoBrightenSection.d0();
            if (d0 != null) {
                zln.l(d0, true);
            }
        }
    }

    /* compiled from: PhotoBrightenSection.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        final /* synthetic */ PhotoBrightenSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PhotoBrightenSection photoBrightenSection) {
            super(0);
            this.this$0 = photoBrightenSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            com.oplus.gallery.framework.abilities.hardware.f v5;
            Integer j;
            pba pba = this.this$0.d;
            return Integer.valueOf(((pba == null || (v5 = pba.v5()) == null || (j = v5.j(IScreen.EdrScene.IMAGE_EDR_ENTER)) == null) ? 0 : j.intValue()) / 10);
        }
    }

    /* compiled from: PhotoBrightenSection.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Boolean> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_camera_proxdr", false, 6));
        }
    }

    /* compiled from: PhotoBrightenSection.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoItemViewData $focusViewData;
        final /* synthetic */ PhotoInputArgumentsViewModel.f $previewShot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(PhotoItemViewData photoItemViewData, PhotoInputArgumentsViewModel.f fVar) {
            super(0);
            this.$focusViewData = photoItemViewData;
            this.$previewShot = fVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("isFocusHdrPhoto. focusViewData is not HDR, replace with previewShot. mediaId=");
            PhotoItemViewData photoItemViewData = this.$focusViewData;
            sb.append(photoItemViewData != null ? Integer.valueOf(photoItemViewData.d) : null);
            sb.append(", isHdrPhoto=");
            sb.append(this.$previewShot.f);
            return sb.toString();
        }
    }

    /* compiled from: PhotoBrightenSection.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isFocusHdrPhoto. No previewShot.";
        }
    }

    /* compiled from: PhotoBrightenSection.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<Boolean> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_support_image_edr_rate", false, 4));
        }
    }

    /* compiled from: PhotoBrightenSection.kt */
    /* loaded from: classes9.dex */
    public static final class j extends ViewPager.g {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoBrightenSection f14325a;

        /* compiled from: PhotoBrightenSection.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<zv5<View, Drawable>, Unit> {
            final /* synthetic */ int $state;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i) {
                super(1);
                this.$state = i;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(zv5<View, Drawable> zv5) {
                invoke(zv5);
                return Unit.INSTANCE;
            }

            public final void invoke(zv5<View, Drawable> zv5) {
                Intrinsics.checkNotNullParameter(zv5, "renderer");
                tha tha = zv5 instanceof tha ? (tha) zv5 : null;
                if (tha != null) {
                    tha.onPageScrollStateChanged(this.$state);
                }
            }
        }

        /* compiled from: PhotoBrightenSection.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ int $position;
            final /* synthetic */ PhotoBrightenSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i, PhotoBrightenSection photoBrightenSection) {
                super(0);
                this.$position = i;
                this.this$0 = photoBrightenSection;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("onPageSelected. position=");
                sb.append(this.$position);
                sb.append(", focus=");
                PhotoBrightenSection photoBrightenSection = this.this$0;
                int i = PhotoBrightenSection.r;
                sb.append(e7j.g(photoBrightenSection.D().H()));
                return sb.toString();
            }
        }

        public j(PhotoBrightenSection photoBrightenSection) {
            this.f14325a = photoBrightenSection;
        }

        @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
        public final void a(int i) {
            int i2 = PhotoBrightenSection.r;
            PhotoPagerSection c0 = this.f14325a.c0();
            if (c0 != null) {
                c0.g0(new a(i));
            }
        }

        @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
        public final void b(int i, float f, int i2) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            int i3 = PhotoBrightenSection.r;
            PhotoBrightenSection photoBrightenSection = this.f14325a;
            if (photoBrightenSection.i0()) {
                boolean z5 = true;
                if (((PhotoFragment) photoBrightenSection.f13946a.w1()).getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (f > 0.0f) {
                        if (!photoBrightenSection.h0(i) && !photoBrightenSection.h0(i + 1)) {
                            z5 = false;
                        }
                        photoBrightenSection.j0(z5);
                        return;
                    }
                    PhotoItemViewData f2 = e7j.f(photoBrightenSection.D().H());
                    if (f2 != null) {
                        qlc qlc = f2.f14564a;
                        Intrinsics.checkNotNullParameter(qlc, "<this>");
                        if (!vlc.r(qlc) || vlc.n(qlc)) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (z4) {
                            z2 = true;
                            if (z2 || photoBrightenSection.D().M().h.getValue() != OLiveState.VIDEO) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            if (!z3 || !photoBrightenSection.h0(i)) {
                                z5 = false;
                            }
                            photoBrightenSection.j0(z5);
                        }
                    }
                    z2 = false;
                    if (z2) {
                    }
                    z3 = false;
                    if (!z3) {
                    }
                    z5 = false;
                    photoBrightenSection.j0(z5);
                }
            }
        }

        @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
        public final void c(int i) {
            kg8.c("PhotoBrightenSection", 3, new b(i, this.f14325a));
        }
    }

    /* compiled from: PhotoBrightenSection.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function1<zv5<View, Drawable>, Unit> {
        final /* synthetic */ String $reason;
        final /* synthetic */ PhotoBrightenSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(PhotoBrightenSection photoBrightenSection, String str) {
            super(1);
            this.this$0 = photoBrightenSection;
            this.$reason = str;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(zv5<View, Drawable> zv5) {
            invoke(zv5);
            return Unit.INSTANCE;
        }

        public final void invoke(zv5<View, Drawable> zv5) {
            Intrinsics.checkNotNullParameter(zv5, "renderer");
            if (!((PhotoFragment) this.this$0.f13946a.w1()).i2()) {
                qda qda = zv5 instanceof qda ? (qda) zv5 : null;
                if (qda != null) {
                    qda.s(this.$reason);
                }
            }
        }
    }

    /* compiled from: PhotoBrightenSection.kt */
    /* loaded from: classes9.dex */
    public static final class m implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14326a;

        public m(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14326a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14326a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14326a;
        }

        public final int hashCode() {
            return this.f14326a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14326a.invoke(obj);
        }
    }

    /* compiled from: PhotoBrightenSection.kt */
    /* loaded from: classes9.dex */
    public static final class n extends agj {
        public final /* synthetic */ cla<PhotoFragment, PhotoViewModel> f;
        public final /* synthetic */ PhotoBrightenSection g;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(cla<PhotoFragment, PhotoViewModel> cla, PhotoBrightenSection photoBrightenSection, long j) {
            super(j);
            this.f = cla;
            this.g = photoBrightenSection;
        }

        @Override // com.oplus.aiunit.vision.agj
        public final void b() {
            kg8.b("PhotoBrightenSection", 3, "onBurnInWarn.");
            Window h2 = this.f.w1().h2();
            if (h2 != null) {
                PhotoBrightenSection photoBrightenSection = this.g;
                c7a c7a = photoBrightenSection.l;
                if (c7a != null) {
                    c7a.Q6(h2, false);
                }
                photoBrightenSection.e0();
            }
        }

        @Override // com.oplus.aiunit.vision.agj
        public final boolean c() {
            kg8.b("PhotoBrightenSection", 3, "onHighlightScreen.");
            Window h2 = this.f.w1().h2();
            if (h2 != null) {
                int i = PhotoBrightenSection.r;
                PhotoBrightenSection photoBrightenSection = this.g;
                if (photoBrightenSection.f0()) {
                    c7a c7a = photoBrightenSection.l;
                    if (c7a != null) {
                        c7a.Q6(h2, true);
                    }
                    photoBrightenSection.a0();
                    photoBrightenSection.e0();
                }
            }
            return true;
        }
    }

    static {
        int i2;
        if (bi8.j()) {
            i2 = 2;
        } else {
            i2 = 60;
        }
        q = ((long) i2) * 5000;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoBrightenSection(cla<PhotoFragment, PhotoViewModel> cla) {
        super(cla);
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        this.n = new n(cla, this, q);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void E(AppUiResponder.b bVar) {
        View view;
        Intrinsics.checkNotNullParameter(bVar, "config");
        Intrinsics.checkNotNullParameter(bVar, "config");
        BrightenCompareComponent brightenCompareComponent = this.e;
        if (brightenCompareComponent != null) {
            Intrinsics.checkNotNullParameter(bVar, "config");
            if (bVar.f14055a.b() && (view = brightenCompareComponent.c) != null) {
                view.post(new kkl(brightenCompareComponent, 4));
            }
        }
        if (i0()) {
            j0(f0());
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void I() {
        View view;
        PhotoPagerSection c0 = c0();
        if (c0 != null) {
            c0.D0(this.m);
        }
        pba pba = this.d;
        if (pba != null) {
            pba.close();
        }
        BaseActivity baseActivity = null;
        this.d = null;
        c7a c7a = this.l;
        if (c7a != null) {
            c7a.close();
        }
        this.l = null;
        BrightenCompareComponent brightenCompareComponent = this.e;
        if (!(brightenCompareComponent == null || (view = brightenCompareComponent.c) == null)) {
            view.removeCallbacks(brightenCompareComponent.k);
        }
        this.n.d();
        Context P = this.f13946a.P();
        if (P instanceof BaseActivity) {
            baseActivity = (BaseActivity) P;
        }
        if (baseActivity != null) {
            baseActivity.c0(this);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void M() {
        kg8.b("PhotoBrightenSection", 3, "[onPause] isInteractive=" + skh.c());
        if (!skh.c()) {
            j0(false);
        } else {
            this.n.d();
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void N(String str) {
        Intrinsics.checkNotNullParameter(str, "reason");
        Intrinsics.checkNotNullParameter(str, "reason");
        if (D().C().r()) {
            kg8.b("PhotoBrightenSection", 5, "onRecentAndHomeKeyEvent. Receive key event reason#".concat(str));
            PhotoPagerSection c0 = c0();
            if (c0 != null) {
                c0.g0(new k(this, str));
            }
            if (f0()) {
                j0(false);
                this.o = true;
            }
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void P() {
        PhotoPager d0;
        if (i0() && D().C().r()) {
            boolean f0 = f0();
            j0(f0);
            if (f0 && g0() && (d0 = d0()) != null) {
                d0.postDelayed(new uo4(this, 4), 500);
            }
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void Q() {
        Context B;
        if (D().C().n() && (B = B()) != null) {
            this.p = new SafeKeyEventObserver(new WeakReference(this));
            OplusKeyEventManager.getInstance().registerKeyEventObserver(B, this.p, 4096);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void R() {
        Context B;
        OplusKeyEventManager.OnKeyEventObserver onKeyEventObserver = this.p;
        if (!(onKeyEventObserver == null || (B = B()) == null)) {
            OplusKeyEventManager.getInstance().unregisterKeyEventObserver(B, onKeyEventObserver);
        }
        this.p = null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00af, code lost:
        if (r0.intValue() == 1) goto L_0x00b3;
     */
    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void S(android.view.View r6) {
        /*
        // Method dump skipped, instructions count: 354
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSection.S(android.view.View):void");
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void U(boolean z) {
        if (z && this.o && f0()) {
            j0(true);
            this.o = false;
        }
    }

    @TargetApi(35)
    public final void a0() {
        Bitmap bitmap;
        float f2;
        Gainmap h2;
        Drawable a2;
        if (h01.b()) {
            tjf.c cVar = (tjf.c) D().E().j().getValue();
            if (cVar == null || (a2 = cVar.a()) == null) {
                bitmap = null;
            } else {
                bitmap = xv5.a(a2);
            }
            float f3 = 4.9261084f;
            if (bitmap == null || (h2 = a42.h(bitmap)) == null) {
                f2 = 4.9261084f;
            } else {
                f2 = h2.getDisplayRatioForFullHdr();
            }
            if (f2 <= 4.0f) {
                f3 = 4.0f;
            } else if (f2 <= 4.9261084f) {
                f3 = f2;
            }
            Window h22 = C().w1().h2();
            if (h22 != null && !tgc.j(h22.getDesiredHdrHeadroom(), f3, 0.001f)) {
                kg8.c("PhotoBrightenSection", 3, new a(bitmap, f2, f3, h22));
                h22.setDesiredHdrHeadroom(f3);
            }
        }
    }

    public final void b0(View view) {
        boolean z;
        if (view == null) {
            kg8.H("PhotoBrightenSection", 3, c.INSTANCE);
            return;
        }
        PhotoInputArgumentsViewModel.f value = D().J().g.getValue();
        if (value != null) {
            z = value.f;
        } else {
            z = false;
        }
        if (((Boolean) this.f.getValue()).booleanValue() && z && g0()) {
            if (ViewCompat.isAttachedToWindow(view)) {
                zln.l(view, false);
                this.i = new d(this);
                return;
            }
            view.addOnAttachStateChangeListener(new b(view, view, this));
        }
    }

    public final PhotoPagerSection c0() {
        return (PhotoPagerSection) ((PhotoFragment) this.f13946a.w1()).getSections().a(PhotoPagerSection.class);
    }

    public final PhotoPager d0() {
        if (this.j == null && this.b.getCurrentState().compareTo(Lifecycle.State.RESUMED) >= 0) {
            this.j = (PhotoPager) this.f13946a.U0(R$id.photo_view);
        }
        return this.j;
    }

    public final void e0() {
        PhotoPager d0 = d0();
        if (d0 != null) {
            amn.c(d0);
        }
        if (this.k == null && this.b.getCurrentState().compareTo(Lifecycle.State.RESUMED) >= 0) {
            this.k = (ViewGroup) this.f13946a.U0(R$id.rv_thumb_line);
        }
        ViewGroup viewGroup = this.k;
        if (viewGroup != null) {
            amn.c(viewGroup);
        }
    }

    public final boolean f0() {
        boolean z;
        PhotoItemViewData photoItemViewData;
        PhotoItemViewData f2 = e7j.f(D().H());
        if (f2 != null) {
            if (f2.i() || h0(f2.b)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                photoItemViewData = f2;
            } else {
                photoItemViewData = null;
            }
            if (photoItemViewData != null) {
                return true;
            }
        }
        PhotoInputArgumentsViewModel.f value = D().J().g.getValue();
        if (value == null) {
            kg8.H("PhotoBrightenSection", 3, h.INSTANCE);
            return false;
        } else if (f2 != null && f2.d != value.f14609a) {
            return false;
        } else {
            kg8.c("PhotoBrightenSection", 3, new g(f2, value));
            return value.f;
        }
    }

    public final boolean g0() {
        String str;
        PhotoInputArgumentsViewModel.c value = D().J().n.getValue();
        if (value != null) {
            str = value.C;
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, "camera");
    }

    public final boolean h0(int i2) {
        boolean z;
        Drawable drawable;
        Bitmap a2;
        boolean z2;
        boolean z3;
        Drawable drawable2;
        Bitmap a3;
        Drawable drawable3;
        Bitmap a4;
        com.oplus.gallery.photopager.d e0;
        PhotoItemViewData a5;
        v2h i3 = e7j.i(D().H());
        if (i3 == null || (a5 = i3.a(i2)) == null || !a5.i()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        PhotoPagerSection c0 = c0();
        if (c0 == null || (e0 = c0.e0(i2)) == null) {
            drawable = null;
        } else {
            drawable = e0.i;
        }
        if (drawable instanceof o6m) {
            o6m o6m = (o6m) drawable;
            o6m.b bVar = o6m.i;
            if (bVar == null || (drawable3 = bVar.f7910a) == null || (a4 = xv5.a(drawable3)) == null || !a42.j(a4)) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                o6m.b bVar2 = o6m.j;
                if (bVar2 == null || (drawable2 = bVar2.f7910a) == null || (a3 = xv5.a(drawable2)) == null || !a42.j(a3)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!z3) {
                    return false;
                }
            }
        } else if (drawable == null || (a2 = xv5.a(drawable)) == null || !a42.j(a2)) {
            return false;
        }
        return true;
    }

    public final boolean i0() {
        if (D().S().C.getValue() == PhotoPageManagementViewModel.PageTransitionState.PRESENTED) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0033, code lost:
        if (r4 == false) goto L_0x0037;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean j0(boolean r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r0
            com.oplus.aiunit.vision.i9f r0 = r0.C()
            boolean r0 = r0.r()
            r1 = 0
            if (r0 != 0) goto L_0x0012
            return r1
        L_0x0012:
            com.oplus.aiunit.vision.cla<PageArch, PageViewModel> r0 = r3.f13946a
            if (r4 == 0) goto L_0x0036
            java.lang.Object r4 = r0.w1()
            com.oplus.gallery.photo_page.ui.PhotoFragment r4 = (com.oplus.gallery.photo_page.ui.PhotoFragment) r4
            boolean r4 = r4.o1()
            r2 = 1
            if (r4 != 0) goto L_0x0032
            java.lang.Object r4 = r0.w1()
            com.oplus.gallery.photo_page.ui.PhotoFragment r4 = (com.oplus.gallery.photo_page.ui.PhotoFragment) r4
            boolean r4 = r4.i2()
            if (r4 == 0) goto L_0x0030
            goto L_0x0032
        L_0x0030:
            r4 = r1
            goto L_0x0033
        L_0x0032:
            r4 = r2
        L_0x0033:
            if (r4 != 0) goto L_0x0036
            goto L_0x0037
        L_0x0036:
            r2 = r1
        L_0x0037:
            java.lang.Object r4 = r0.w1()
            com.oplus.gallery.photo_page.ui.PhotoFragment r4 = (com.oplus.gallery.photo_page.ui.PhotoFragment) r4
            android.view.Window r4 = r4.h2()
            if (r4 == 0) goto L_0x0064
            com.oplus.aiunit.vision.c7a r0 = r3.l
            if (r0 == 0) goto L_0x004c
            boolean r4 = r0.Q6(r4, r2)
            r1 = r4
        L_0x004c:
            com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSection$n r4 = r3.n
            if (r2 == 0) goto L_0x0057
            r3.a0()
            r4.e()
            goto L_0x0064
        L_0x0057:
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r3.i
            if (r0 == 0) goto L_0x005e
            r0.invoke()
        L_0x005e:
            r0 = 0
            r3.i = r0
            r4.d()
        L_0x0064:
            if (r1 == 0) goto L_0x0069
            r3.e0()
        L_0x0069:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSection.j0(boolean):boolean");
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity.b
    public final void q(BaseActivity.InteractionType interactionType) {
        Intrinsics.checkNotNullParameter(interactionType, "type");
        if (interactionType == BaseActivity.InteractionType.TOUCH) {
            this.n.a();
        }
    }

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnAttach$1\n+ 2 PhotoBrightenSection.kt\ncom/oplus/gallery/photo_page/ui/section/brighten/PhotoBrightenSection\n*L\n1#1,432:1\n523#2,3:433\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b implements View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f14324a;
        public final /* synthetic */ View b;
        public final /* synthetic */ PhotoBrightenSection c;

        public b(View view, View view2, PhotoBrightenSection photoBrightenSection) {
            this.f14324a = view;
            this.b = view2;
            this.c = photoBrightenSection;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            this.f14324a.removeOnAttachStateChangeListener(this);
            zln.l(this.b, false);
            PhotoBrightenSection photoBrightenSection = this.c;
            photoBrightenSection.i = new d(photoBrightenSection);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }
}
