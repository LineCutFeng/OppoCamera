package com.oplus.gallery.photo_page.ui.section.playback.overlay;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewGroupKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.aig;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.exk;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.kxg;
import com.oplus.aiunit.vision.l8i;
import com.oplus.aiunit.vision.nig;
import com.oplus.aiunit.vision.ppg;
import com.oplus.aiunit.vision.qch;
import com.oplus.aiunit.vision.qpg;
import com.oplus.aiunit.vision.rpg;
import com.oplus.aiunit.vision.spg;
import com.oplus.aiunit.vision.tpg;
import com.oplus.aiunit.vision.vch;
import com.oplus.aiunit.vision.wpg;
import com.oplus.aiunit.vision.xpg;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.details.widget.OverlayConstraintLayout;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.z;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.cloudsync.PlayerStateOnNetwork;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.MediaSourceState;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoPlaybackOverlay.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/playback/overlay/PhotoPlaybackOverlay;", "Lcom/oplus/aiunit/vision/kxg;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroidx/lifecycle/LifecycleOwner;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoPlaybackOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPlaybackOverlay.kt\ncom/oplus/gallery/photo_page/ui/section/playback/overlay/PhotoPlaybackOverlay\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,455:1\n262#2,2:456\n262#2,2:458\n262#2,2:460\n262#2,2:462\n262#2,2:464\n1#3:466\n*S KotlinDebug\n*F\n+ 1 PhotoPlaybackOverlay.kt\ncom/oplus/gallery/photo_page/ui/section/playback/overlay/PhotoPlaybackOverlay\n*L\n362#1:456,2\n368#1:458,2\n373#1:460,2\n375#1:462,2\n387#1:464,2\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoPlaybackOverlay implements kxg, LifecycleEventObserver, LifecycleOwner {

    /* renamed from: a  reason: collision with root package name */
    public final cla<PhotoFragment, PhotoViewModel> f14467a;
    public final View b;
    public PhotoPlaybackOverlayLoadingView d;
    public vch e;
    public final nig f;
    public final PhotoPageManagementViewModel g;
    public final PhotoPlaybackViewModel h;
    public final aig i;
    public qch k;
    public String r;
    public final Lazy c = LazyKt.lazy(new c(this));
    public final b j = new b(this);
    public final l8i l = new l8i(this, 1);
    public final qpg m = new qpg(this, 0);
    public final rpg n = new rpg(this, 0);
    public final spg o = new spg(this, 0);
    public final tpg p = new tpg(this, 0);
    public int q = -1;

    /* compiled from: PhotoPlaybackOverlay.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14468a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[PhotoPageManagementViewModel.PageTransitionState.values().length];
            try {
                iArr[PhotoPageManagementViewModel.PageTransitionState.ENTERING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPageManagementViewModel.PageTransitionState.EXITING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14468a = iArr;
            int[] iArr2 = new int[PlayerStateOnNetwork.values().length];
            try {
                iArr2[PlayerStateOnNetwork.PAUSED_ON_MOBILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PlayerStateOnNetwork.PAUSED_ON_NO_NETWORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            b = iArr2;
        }
    }

    /* compiled from: PhotoPlaybackOverlay.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<z, Boolean> {
        public b(Object obj) {
            super(1, obj, PhotoPlaybackOverlay.class, "onPagerSlideDownEvent", "onPagerSlideDownEvent(Lcom/oplus/gallery/photo_page/ui/section/photopagersection/SlideDownEvent;)Z", 0);
        }

        public final Boolean invoke(z zVar) {
            Intrinsics.checkNotNullParameter(zVar, "p0");
            PhotoPlaybackOverlay photoPlaybackOverlay = (PhotoPlaybackOverlay) this.receiver;
            photoPlaybackOverlay.getClass();
            if (Intrinsics.areEqual(zVar, z.a.f14450a)) {
                photoPlaybackOverlay.f();
            } else if (Intrinsics.areEqual(zVar, z.b.f14451a)) {
                qch value = photoPlaybackOverlay.h.h.getValue();
                if (value != null) {
                    photoPlaybackOverlay.j(value, true);
                }
            } else {
                kg8.A("PhotoPlaybackOverlay", "[onPagerSlideDownEvent] No need to deal with other gestures");
            }
            return Boolean.FALSE;
        }
    }

    /* compiled from: PhotoPlaybackOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<ImageView> {
        final /* synthetic */ PhotoPlaybackOverlay this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PhotoPlaybackOverlay photoPlaybackOverlay) {
            super(0);
            this.this$0 = photoPlaybackOverlay;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) this.this$0.b.findViewById(R$id.iv_icon_play);
        }
    }

    /* compiled from: PhotoPlaybackOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoPlaybackOverlay this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(PhotoPlaybackOverlay photoPlaybackOverlay) {
            super(0);
            this.this$0 = photoPlaybackOverlay;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[playerStateOnNetworkForOnlineVideo] slot=" + this.this$0.q + " not focusSlot " + this.this$0.hashCode();
        }
    }

    /* compiled from: PhotoPlaybackOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ PlayerStateOnNetwork $playerState;
        final /* synthetic */ PhotoPlaybackOverlay this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PlayerStateOnNetwork playerStateOnNetwork, PhotoPlaybackOverlay photoPlaybackOverlay) {
            super(0);
            this.$playerState = playerStateOnNetwork;
            this.this$0 = photoPlaybackOverlay;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[playerStateOnNetworkForOnlineVideo]state=" + this.$playerState + ",playing=" + this.this$0.h.q() + ",slot=" + this.this$0.q + ' ' + this.this$0.hashCode();
        }
    }

    /* compiled from: PhotoPlaybackOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isVisible;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z) {
            super(0);
            this.$isVisible = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setLoadingViewVisible: isVisible=" + this.$isVisible;
        }
    }

    /* compiled from: PhotoPlaybackOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isVisible;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z) {
            super(0);
            this.$isVisible = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setPlayBtnVisible: isVisible=" + this.$isVisible;
        }
    }

    /* compiled from: PhotoPlaybackOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ qch $playbackInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(qch qch) {
            super(0);
            this.$playbackInfo = qch;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateOverlayView: " + this.$playbackInfo;
        }
    }

    public PhotoPlaybackOverlay(cla<PhotoFragment, PhotoViewModel> cla, View view) {
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        Intrinsics.checkNotNullParameter(view, "containerView");
        this.f14467a = cla;
        this.b = view;
        this.f = cla.B0().P();
        this.g = cla.B0().S();
        this.h = cla.B0().U();
        this.i = cla.B0().O();
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void c(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        int i;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View view = this.b;
        ViewParent parent = view.getParent();
        View view2 = null;
        if (parent instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) parent;
        } else {
            viewGroup2 = null;
        }
        if (viewGroup2 != null) {
            viewGroup2.removeView(view);
        }
        Iterator<View> it = ViewGroupKt.getChildren(viewGroup).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            View next = it.next();
            if (next instanceof OverlayConstraintLayout) {
                view2 = next;
                break;
            }
        }
        View view3 = view2;
        if (view3 != null) {
            i = viewGroup.indexOfChild(view3);
        } else {
            i = -1;
        }
        viewGroup.addView(view, i, new ViewGroup.LayoutParams(-1, -1));
        i(true);
        ((ImageView) this.c.getValue()).setOnClickListener(new ppg(this, 0));
        this.f.h().e.observe(this, this.l);
        this.g.C.observe(this, this.m);
        PhotoPlaybackViewModel photoPlaybackViewModel = this.h;
        photoPlaybackViewModel.k.observe(this, this.n);
        photoPlaybackViewModel.h.observe(this, this.o);
        this.i.d.observe(this, this.p);
        PhotoPagerSection photoPagerSection = (PhotoPagerSection) this.f14467a.w1().getSections().a(PhotoPagerSection.class);
        if (photoPagerSection != null) {
            photoPagerSection.v0(this.j);
        }
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void d(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View view = this.b;
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) parent;
        } else {
            viewGroup2 = null;
        }
        if (viewGroup2 != null) {
            viewGroup2.removeView(view);
        }
        PhotoPagerSection photoPagerSection = (PhotoPagerSection) this.f14467a.w1().getSections().a(PhotoPagerSection.class);
        if (photoPagerSection != null) {
            photoPagerSection.E0(this.j);
        }
        this.f.h().e.removeObserver(this.l);
        this.g.C.removeObserver(this.m);
        PhotoPlaybackViewModel photoPlaybackViewModel = this.h;
        photoPlaybackViewModel.k.removeObserver(this.n);
        photoPlaybackViewModel.h.removeObserver(this.o);
        this.i.d.removeObserver(this.p);
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void e(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "slotTransform");
    }

    public final void f() {
        this.b.setVisibility(8);
    }

    public final void g() {
        boolean z;
        MediaSourceState mediaSourceState;
        this.h.x(this.f14467a.w1().getActivity());
        qch qch = this.k;
        if (qch == null || (mediaSourceState = qch.m) == null || !mediaSourceState.isReady()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            PhotoPageManagementViewModel.n(this.g, true, null, 6);
            f();
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.f14467a.d();
    }

    public final void h(boolean z) {
        PhotoPlaybackOverlayLoadingView photoPlaybackOverlayLoadingView;
        View inflate;
        kg8.i("PhotoPlaybackOverlay", new f(z), 2);
        View view = this.b;
        if (z && this.d == null) {
            ViewStub viewStub = (ViewStub) view.findViewById(R$id.vs_loading_view);
            if (viewStub == null || (inflate = viewStub.inflate()) == null) {
                photoPlaybackOverlayLoadingView = null;
            } else {
                photoPlaybackOverlayLoadingView = (PhotoPlaybackOverlayLoadingView) inflate.findViewById(R$id.photo_playback_loading_view);
            }
            this.d = photoPlaybackOverlayLoadingView;
        }
        PhotoPlaybackOverlayLoadingView photoPlaybackOverlayLoadingView2 = this.d;
        if (photoPlaybackOverlayLoadingView2 != null) {
            if (z) {
                photoPlaybackOverlayLoadingView2.c();
            } else {
                PhotoPlaybackOverlayLoadingView.a(photoPlaybackOverlayLoadingView2);
            }
            if (z) {
                view.setVisibility(0);
            }
        }
    }

    public final void i(boolean z) {
        int i;
        kg8.i("PhotoPlaybackOverlay", new g(z), 2);
        ImageView imageView = (ImageView) this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(imageView, "<get-playbackOverlayBtn>(...)");
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        if (z) {
            this.b.setVisibility(0);
        }
    }

    public final void j(qch qch, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        kg8.i("PhotoPlaybackOverlay", new h(qch), 2);
        aig aig = this.i;
        boolean n = aig.n();
        PhotoPlaybackViewModel photoPlaybackViewModel = this.h;
        boolean z6 = true;
        if (n) {
            kg8.i("PhotoPlaybackOverlay", new wpg(this, qch), 2);
            AVController.LoadingState loadingState = qch.p;
            if (loadingState != AVController.LoadingState.FAILED) {
                boolean z7 = qch.g;
                if (z7) {
                    if (loadingState != AVController.LoadingState.LOADING) {
                        z6 = false;
                    }
                    h(z6);
                    i(false);
                } else if (Intrinsics.areEqual(photoPlaybackViewModel.k.getValue(), Boolean.FALSE)) {
                    if (!aig.j().p() || !aig.n()) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    if (z4) {
                        PhotoPlaybackOverlayLoadingView photoPlaybackOverlayLoadingView = this.d;
                        if (photoPlaybackOverlayLoadingView == null || !photoPlaybackOverlayLoadingView.b()) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        if (z5) {
                            g();
                            i(false);
                            h(false);
                            return;
                        }
                    }
                    if (z7 || qch.h) {
                        z6 = false;
                    }
                    i(z6);
                    h(false);
                } else if (aig.p()) {
                    i(true);
                    h(false);
                } else {
                    Intrinsics.checkNotNullParameter(qch, "playbackInfo");
                    if (!qch.q || AVController.LoadingState.LOADING != qch.p) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        i(false);
                        h(true);
                        return;
                    }
                    f();
                }
            } else if (!z) {
                kg8.u("PhotoPlaybackOverlay", null, xpg.INSTANCE, 2);
                h(false);
                i(true);
                kim.g(R$string.photopage_playback_failed);
            }
        } else {
            String[] strArr = exk.f3887a;
            if (qch.n >= 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                i(false);
            } else if (qch.m.isNotReady()) {
                i(true);
            } else if (Intrinsics.areEqual(photoPlaybackViewModel.k.getValue(), Boolean.FALSE)) {
                if (qch.g || qch.h) {
                    z6 = false;
                }
                i(z6);
                h(false);
            } else {
                f();
            }
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "source");
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
    }

    public final String toString() {
        return kj1.a(new StringBuilder("PhotoPlaybackOverlay(slot="), this.q, ')');
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void b() {
    }
}
