package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Matrix;
import android.util.Size;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.scrollview.COUIScrollView;
import com.oplus.aiunit.vision.ud5;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.details.PanelStructure;
import com.oplus.gallery.photo_page.ui.section.details.collaborator.contract.PanelContractEffectState;
import com.oplus.gallery.photo_page.ui.section.details.transition.controller.DetailsTransitionController;
import com.oplus.gallery.photo_page.ui.section.details.transition.controller.a;
import com.oplus.gallery.photo_page.ui.section.details.widget.OverlayConstraintLayout;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.PhotoIntelliFuncComponent;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.a0;
import com.oplus.gallery.photo_page.ui.section.photopagersection.z;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: PhotoDetailsOverlay.kt */
@SourceDebugExtension({"SMAP\nPhotoDetailsOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDetailsOverlay.kt\ncom/oplus/gallery/photo_page/ui/section/details/overlay/PhotoDetailsOverlay\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,731:1\n127#2:732\n36#3:733\n*S KotlinDebug\n*F\n+ 1 PhotoDetailsOverlay.kt\ncom/oplus/gallery/photo_page/ui/section/details/overlay/PhotoDetailsOverlay\n*L\n112#1:732\n652#1:733\n*E\n"})
/* loaded from: classes9.dex */
public final class lpf implements kxg {

    /* renamed from: a  reason: collision with root package name */
    public final cla<PhotoFragment, PhotoViewModel> f6865a;
    public final pe5 b;
    public final ioe c;
    public String d;
    public com.oplus.gallery.photopager.d e;
    public Boolean g;
    public xmf i;
    public ViewGroup q;
    public final Lazy f = LazyKt.lazy(new o(this));
    public boolean h = q();
    public final m j = new m(this);
    public final l k = new l(this);
    public final Lazy l = LazyKt.lazy(new f(this));
    public final Lazy m = LazyKt.lazy(new i(this));
    public final Lazy n = LazyKt.lazy(new g(this));
    public final Lazy o = LazyKt.lazy(new n(this));
    public final Lazy p = LazyKt.lazy(new j(this));
    public final Lazy r = LazyKt.lazy(new k(this));
    public final Lazy s = LazyKt.lazy(new h(this));
    public final AtomicInteger t = new AtomicInteger(-1);

    /* compiled from: PhotoDetailsOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ lpf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(lpf lpf) {
            super(0);
            this.this$0 = lpf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[attach]  " + this.this$0;
        }
    }

    /* compiled from: PhotoDetailsOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ lpf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(lpf lpf) {
            super(0);
            this.this$0 = lpf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[bindContentIfNeed] canLoadDetailsPanel is false. slot = " + this.this$0.o();
        }
    }

    /* compiled from: PhotoDetailsOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ lpf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(lpf lpf) {
            super(0);
            this.this$0 = lpf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[bindContentIfNeed] is pager scrolling, can't rebind. slot = " + this.this$0.o() + ", this: " + this.this$0;
        }
    }

    /* compiled from: PhotoDetailsOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ lpf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(lpf lpf) {
            super(0);
            this.this$0 = lpf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[detach] " + this.this$0;
        }
    }

    /* compiled from: PhotoDetailsOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[detach] parent err !!!";
        }
    }

    /* compiled from: PhotoDetailsOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<ud5> {
        final /* synthetic */ lpf this$0;

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class a extends GestureDetector.SimpleOnGestureListener {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ lpf f6866a;

            public a(lpf lpf) {
                this.f6866a = lpf;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                boolean z;
                boolean z2;
                boolean z3;
                boolean z4;
                boolean z5;
                boolean z6;
                boolean z7;
                Intrinsics.checkNotNullParameter(motionEvent2, "e2");
                DetailsTransitionController i = this.f6866a.i();
                i.f(2);
                com.oplus.gallery.photo_page.ui.section.details.transition.controller.a e = i.e();
                float min = Math.min(e.b, e.c);
                float max = Math.max(e.b, e.c);
                if (e.a() < min || e.a() > max) {
                    z = true;
                } else {
                    z = false;
                }
                a.AbstractC0839a aVar = e.f14362a;
                if (z) {
                    if (e.b < e.c) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    float a2 = e.a();
                    float f3 = e.b;
                    if (a2 < f3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z2 == z3) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (f3 < e.c) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (e.a() > e.c) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z5 == z6) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z4) {
                        e.c(0.0f);
                        if (aVar != null) {
                            aVar.a(true);
                        }
                    }
                    if (z7) {
                        e.d(0.0f);
                        if (aVar != null) {
                            aVar.a(false);
                        }
                    }
                } else if (f2 < 0.0f) {
                    e.d(f2);
                    if (aVar != null) {
                        aVar.a(false);
                    }
                } else {
                    e.c(f2);
                    if (aVar != null) {
                        aVar.a(true);
                    }
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                Intrinsics.checkNotNullParameter(motionEvent2, "e2");
                DetailsTransitionController i = this.f6866a.i();
                i.f(1);
                com.oplus.gallery.photo_page.ui.section.details.transition.controller.a e = i.e();
                ((a.b) e.e.getValue()).a();
                e.b(e.a() + (-f2), true);
                return true;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(lpf lpf) {
            super(0);
            this.this$0 = lpf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ud5 invoke() {
            return new ud5(new a(this.this$0));
        }
    }

    /* compiled from: PhotoDetailsOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<a> {
        final /* synthetic */ lpf this$0;

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class a implements DetailsTransitionController.b {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ lpf f6867a;

            /* compiled from: PhotoDetailsOverlay.kt */
            /* renamed from: com.oplus.aiunit.vision.lpf$g$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0313a extends Lambda implements Function0<String> {
                final /* synthetic */ int $newState;
                final /* synthetic */ int $oldState;
                final /* synthetic */ lpf this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0313a(lpf lpf, int i, int i2) {
                    super(0);
                    this.this$0 = lpf;
                    this.$oldState = i;
                    this.$newState = i2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[onTransitionStateChanged] slot = " + this.this$0.o() + ", hasFocus = " + this.this$0.j() + ", oldState = " + this.$oldState + ", newState = " + this.$newState;
                }
            }

            public a(lpf lpf) {
                this.f6867a = lpf;
            }

            @Override // com.oplus.gallery.photo_page.ui.section.details.transition.controller.DetailsTransitionController.c
            public final void a(boolean z) {
                lpf lpf = this.f6867a;
                if (z) {
                    if (lpf.q()) {
                        lpf.p().I().h(false, true);
                    }
                    PhotoPagerSection m = lpf.m();
                    if (m != null) {
                        m.f0(null, "PhotoDetailsOverlay onFlingExit");
                        return;
                    }
                    return;
                }
                if (!lpf.q()) {
                    h2h a0 = lpf.f6865a.B0().a0();
                    a0.j(a0, "flingUpDetail");
                    lpf.p().I().h(true, true);
                }
                PhotoPagerSection m2 = lpf.m();
                if (m2 != null) {
                    m2.f0(Boolean.TRUE, "PhotoDetailsOverlay onFlingExitEnter");
                }
            }

            @Override // com.oplus.gallery.photo_page.ui.section.details.transition.controller.DetailsTransitionController.a
            public final void b(DetailsTransitionController.DisplayState displayState) {
                Intrinsics.checkNotNullParameter(displayState, "state");
                this.f6867a.k().b(displayState);
            }

            @Override // com.oplus.gallery.photo_page.ui.section.details.transition.controller.DetailsTransitionController.c
            public final void c(float f, float f2) {
                this.f6867a.k().c(f, f2);
            }

            @Override // com.oplus.gallery.photo_page.ui.section.details.transition.controller.DetailsTransitionController.c
            public final void e(int i, int i2) {
                lpf lpf = this.f6867a;
                kg8.c("PhotoDetailsOverlay", 3, new C0313a(lpf, i, i2));
                lpf.k().e(i, i2);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(lpf lpf) {
            super(0);
            this.this$0 = lpf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: PhotoDetailsOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<dof> {
        final /* synthetic */ lpf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(lpf lpf) {
            super(0);
            this.this$0 = lpf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final dof invoke() {
            lpf lpf = this.this$0;
            return new dof(lpf.f6865a, lpf.b);
        }
    }

    /* compiled from: PhotoDetailsOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<DetailsTransitionController> {
        final /* synthetic */ lpf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(lpf lpf) {
            super(0);
            this.this$0 = lpf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final DetailsTransitionController invoke() {
            DetailsTransitionController detailsTransitionController = new DetailsTransitionController();
            detailsTransitionController.b = (DetailsTransitionController.b) this.this$0.n.getValue();
            return detailsTransitionController;
        }
    }

    /* compiled from: PhotoDetailsOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<vne> {
        final /* synthetic */ lpf this$0;

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(lpf lpf) {
                super(0);
                this.this$0 = lpf;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(Intrinsics.areEqual(this.this$0.p().I().l.getValue(), Boolean.TRUE));
            }
        }

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<Boolean> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(lpf lpf) {
                super(0);
                this.this$0 = lpf;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(this.this$0.j());
            }
        }

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<cla<PhotoFragment, PhotoViewModel>> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(lpf lpf) {
                super(0);
                this.this$0 = lpf;
            }

            @Override // kotlin.jvm.functions.Function0
            public final cla<PhotoFragment, PhotoViewModel> invoke() {
                return this.this$0.f6865a;
            }
        }

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function1<PanelContractEffectState, Unit> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(lpf lpf) {
                super(1);
                this.this$0 = lpf;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PanelContractEffectState panelContractEffectState) {
                invoke(panelContractEffectState);
                return Unit.INSTANCE;
            }

            public final void invoke(PanelContractEffectState panelContractEffectState) {
                Intrinsics.checkNotNullParameter(panelContractEffectState, "it");
                brf I = this.this$0.p().I();
                I.getClass();
                Intrinsics.checkNotNullParameter(panelContractEffectState, "panelEffectState");
                bd2.g(I.t, panelContractEffectState);
            }
        }

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class e extends Lambda implements Function0<Boolean> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(lpf lpf) {
                super(0);
                this.this$0 = lpf;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(this.this$0.j());
            }
        }

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class f extends Lambda implements Function0<Boolean> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public f(lpf lpf) {
                super(0);
                this.this$0 = lpf;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(brf.j(this.this$0.p().I()));
            }
        }

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class g extends Lambda implements Function0<Integer> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public g(lpf lpf) {
                super(0);
                this.this$0 = lpf;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf(this.this$0.o());
            }
        }

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class h extends Lambda implements Function0<PhotoIntelliFuncComponent> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public h(lpf lpf) {
                super(0);
                this.this$0 = lpf;
            }

            @Override // kotlin.jvm.functions.Function0
            public final PhotoIntelliFuncComponent invoke() {
                return this.this$0.n();
            }
        }

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class i extends Lambda implements Function0<COUIScrollView> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public i(lpf lpf) {
                super(0);
                this.this$0 = lpf;
            }

            @Override // kotlin.jvm.functions.Function0
            public final COUIScrollView invoke() {
                return this.this$0.l().h;
            }
        }

        /* compiled from: PhotoDetailsOverlay.kt */
        /* renamed from: com.oplus.aiunit.vision.lpf$j$j  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0314j extends Lambda implements Function0<Boolean> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0314j(lpf lpf) {
                super(0);
                this.this$0 = lpf;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(this.this$0.j());
            }
        }

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class k extends Lambda implements Function0<cla<PhotoFragment, PhotoViewModel>> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public k(lpf lpf) {
                super(0);
                this.this$0 = lpf;
            }

            @Override // kotlin.jvm.functions.Function0
            public final cla<PhotoFragment, PhotoViewModel> invoke() {
                return this.this$0.f6865a;
            }
        }

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class l extends Lambda implements Function0<COUIScrollView> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public l(lpf lpf) {
                super(0);
                this.this$0 = lpf;
            }

            @Override // kotlin.jvm.functions.Function0
            public final COUIScrollView invoke() {
                return this.this$0.l().h;
            }
        }

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class m extends Lambda implements Function0<dof> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public m(lpf lpf) {
                super(0);
                this.this$0 = lpf;
            }

            @Override // kotlin.jvm.functions.Function0
            public final dof invoke() {
                return this.this$0.h();
            }
        }

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class n extends Lambda implements Function0<Integer> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public n(lpf lpf) {
                super(0);
                this.this$0 = lpf;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf(this.this$0.o());
            }
        }

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class o extends Lambda implements Function0<cla<PhotoFragment, PhotoViewModel>> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public o(lpf lpf) {
                super(0);
                this.this$0 = lpf;
            }

            @Override // kotlin.jvm.functions.Function0
            public final cla<PhotoFragment, PhotoViewModel> invoke() {
                return this.this$0.f6865a;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(lpf lpf) {
            super(0);
            this.this$0 = lpf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final vne invoke() {
            return new vne(new g(this.this$0), (yug) this.this$0.o.getValue(), new y4b(new h(this.this$0)), new cf5(new i(this.this$0), new C0314j(this.this$0), new k(this.this$0)), new bf5(new l(this.this$0), new m(this.this$0), new n(this.this$0), new o(this.this$0)), new vf5(new a(this.this$0), new b(this.this$0), new c(this.this$0)), new h95(new e(this.this$0), new f(this.this$0), new d(this.this$0)));
        }
    }

    /* compiled from: PhotoDetailsOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<wne> {
        final /* synthetic */ lpf this$0;

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<wne, Unit> {
            final /* synthetic */ lpf this$0;

            /* compiled from: PhotoDetailsOverlay.kt */
            /* renamed from: com.oplus.aiunit.vision.lpf$k$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0315a extends Lambda implements Function0<String> {
                final /* synthetic */ wne $overlay;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0315a(wne wne) {
                    super(0);
                    this.$overlay = wne;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    StringBuilder sb = new StringBuilder("[LayoutManager.onLayoutChanged] overlayRootView = ");
                    OverlayConstraintLayout overlayConstraintLayout = this.$overlay.d;
                    sb.append(overlayConstraintLayout != null ? Integer.valueOf(overlayConstraintLayout.hashCode()) : null);
                    return sb.toString();
                }
            }

            /* compiled from: PhotoDetailsOverlay.kt */
            /* loaded from: classes9.dex */
            public static final class b extends Lambda implements Function0<Boolean> {
                final /* synthetic */ lpf this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(lpf lpf) {
                    super(0);
                    this.this$0 = lpf;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return Boolean.valueOf(this.this$0.q());
                }
            }

            /* compiled from: PhotoDetailsOverlay.kt */
            /* loaded from: classes9.dex */
            public static final class c extends Lambda implements Function2<Float, Float, Boolean> {
                final /* synthetic */ wne $overlay;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public c(wne wne) {
                    super(2);
                    this.$overlay = wne;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Boolean invoke(Float f, Float f2) {
                    return invoke(f.floatValue(), f2.floatValue());
                }

                public final Boolean invoke(float f, float f2) {
                    COUIScrollView cOUIScrollView = this.$overlay.h;
                    return Boolean.valueOf(cOUIScrollView != null ? zln.b(cOUIScrollView, f, f2) : false);
                }
            }

            /* compiled from: PhotoDetailsOverlay.kt */
            /* loaded from: classes9.dex */
            public static final class d extends Lambda implements Function0<Boolean> {
                final /* synthetic */ wne $overlay;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public d(wne wne) {
                    super(0);
                    this.$overlay = wne;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    COUIScrollView cOUIScrollView = this.$overlay.h;
                    boolean z = false;
                    if ((cOUIScrollView != null ? cOUIScrollView.getScrollY() : 0) <= 0) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(lpf lpf) {
                super(1);
                this.this$0 = lpf;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(wne wne) {
                invoke(wne);
                return Unit.INSTANCE;
            }

            public final void invoke(wne wne) {
                Intrinsics.checkNotNullParameter(wne, "overlay");
                kg8.c("PhotoDetailsOverlay", 3, new C0315a(wne));
                this.this$0.k().k();
                COUIScrollView cOUIScrollView = wne.h;
                ViewGroup viewGroup = null;
                if (cOUIScrollView != null) {
                    lpf lpf = this.this$0;
                    lpf.h = lpf.q();
                    if (lpf.q()) {
                        lpf.i().h(false);
                    } else {
                        lpf.i().g(false);
                    }
                    lpf.i().f14359a = wne.f != PanelStructure.HORIZONTAL_SLIDE_SINGLE ? 1 : 0;
                    DetailsTransitionController i = lpf.i();
                    i.c = cOUIScrollView;
                    i.e = false;
                    if (!ViewCompat.isLaidOut(cOUIScrollView) || cOUIScrollView.isLayoutRequested()) {
                        cOUIScrollView.addOnLayoutChangeListener(new bg5(i));
                    } else {
                        DetailsTransitionController.d(i, new Size(cOUIScrollView.getWidth(), cOUIScrollView.getHeight()));
                        i.e = true;
                        Runnable runnable = i.f;
                        if (runnable != null) {
                            runnable.run();
                        }
                        i.f = null;
                    }
                }
                OverlayConstraintLayout overlayConstraintLayout = wne.d;
                if (overlayConstraintLayout != null) {
                    lpf lpf2 = this.this$0;
                    overlayConstraintLayout.setShouldJudgeOverlayTouchableGetter(new b(lpf2));
                    overlayConstraintLayout.setPanelSlideDownListener(((gqf) lpf2.f.getValue()).i);
                    overlayConstraintLayout.setDownOnPanelGetter(new c(wne));
                    overlayConstraintLayout.setPanelContentOnTopWhenDownGetter(new d(wne));
                    Object tag = overlayConstraintLayout.getTag();
                    OverlayConstraintLayout overlayConstraintLayout2 = tag instanceof OverlayConstraintLayout ? (OverlayConstraintLayout) tag : null;
                    if (overlayConstraintLayout2 != null) {
                        ViewParent parent = overlayConstraintLayout2.getParent();
                        if (parent instanceof ViewGroup) {
                            viewGroup = (ViewGroup) parent;
                        }
                        if (viewGroup != null) {
                            viewGroup.removeView(overlayConstraintLayout2);
                        }
                    }
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(lpf lpf) {
            super(0);
            this.this$0 = lpf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wne invoke() {
            lpf lpf = this.this$0;
            return new wne(lpf.f6865a, lpf.c, new a(lpf));
        }
    }

    /* compiled from: PhotoDetailsOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function1<z, Boolean> {
        final /* synthetic */ lpf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(lpf lpf) {
            super(1);
            this.this$0 = lpf;
        }

        public final Boolean invoke(z zVar) {
            Intrinsics.checkNotNullParameter(zVar, "slideDownEvent");
            boolean z = false;
            if (this.this$0.q()) {
                if (zVar instanceof z.a) {
                    lpf lpf = this.this$0;
                    lpf.h = false;
                    ((ud5.a) ((ud5) lpf.l.getValue()).g.getValue()).b = true;
                    PhotoPagerSection m = this.this$0.m();
                    if (m != null) {
                        m.f0(Boolean.FALSE, "PhotoDetailsOverlay onPhotoSlotSlideDownBegin");
                    }
                } else if (zVar instanceof z.c) {
                    z.c cVar = (z.c) zVar;
                    lpf.a(this.this$0).a(cVar.f14452a, cVar.b);
                } else if (zVar instanceof z.b) {
                    ud5.a aVar = (ud5.a) lpf.a(this.this$0).g.getValue();
                    MotionEvent motionEvent = aVar.c;
                    if (motionEvent != null) {
                        motionEvent.setAction(1);
                        aVar.f10763a.invoke(motionEvent);
                        motionEvent.recycle();
                    }
                    aVar.c = null;
                }
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: PhotoDetailsOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function1<a0, Boolean> {
        final /* synthetic */ lpf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(lpf lpf) {
            super(1);
            this.this$0 = lpf;
        }

        public final Boolean invoke(a0 a0Var) {
            Intrinsics.checkNotNullParameter(a0Var, "slideUpEvent");
            if (a0Var instanceof a0.a) {
                lpf lpf = this.this$0;
                lpf.h = true;
                ((ud5.a) ((ud5) lpf.l.getValue()).g.getValue()).b = true;
                PhotoPagerSection m = this.this$0.m();
                if (m != null) {
                    m.f0(Boolean.FALSE, "PhotoDetailsOverlay onPhotoSlotSlideDownBegin");
                }
            } else if (a0Var instanceof a0.c) {
                a0.c cVar = (a0.c) a0Var;
                lpf.a(this.this$0).a(cVar.f14447a, cVar.b);
            } else if (a0Var instanceof a0.b) {
                ud5.a aVar = (ud5.a) lpf.a(this.this$0).g.getValue();
                MotionEvent motionEvent = aVar.c;
                if (motionEvent != null) {
                    motionEvent.setAction(1);
                    aVar.f10763a.invoke(motionEvent);
                    motionEvent.recycle();
                }
                aVar.c = null;
            }
            return Boolean.TRUE;
        }
    }

    /* compiled from: PhotoDetailsOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<yug> {
        final /* synthetic */ lpf this$0;

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(lpf lpf) {
                super(0);
                this.this$0 = lpf;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(this.this$0.j());
            }
        }

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<com.oplus.gallery.photopager.d> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(lpf lpf) {
                super(0);
                this.this$0 = lpf;
            }

            @Override // kotlin.jvm.functions.Function0
            public final com.oplus.gallery.photopager.d invoke() {
                return this.this$0.e;
            }
        }

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<PhotoItemViewData> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(lpf lpf) {
                super(0);
                this.this$0 = lpf;
            }

            @Override // kotlin.jvm.functions.Function0
            public final PhotoItemViewData invoke() {
                v2h i = e7j.i(this.this$0.p().H());
                if (i != null) {
                    return i.a(this.this$0.o());
                }
                return null;
            }
        }

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function0<cla<PhotoFragment, PhotoViewModel>> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(lpf lpf) {
                super(0);
                this.this$0 = lpf;
            }

            @Override // kotlin.jvm.functions.Function0
            public final cla<PhotoFragment, PhotoViewModel> invoke() {
                return this.this$0.f6865a;
            }
        }

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class e extends Lambda implements Function0<Boolean> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(lpf lpf) {
                super(0);
                this.this$0 = lpf;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(this.this$0.h);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(lpf lpf) {
            super(0);
            this.this$0 = lpf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final yug invoke() {
            return new yug(new a(this.this$0), new b(this.this$0), new c(this.this$0), new d(this.this$0), new e(this.this$0));
        }
    }

    /* compiled from: PhotoDetailsOverlay.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<gqf> {
        final /* synthetic */ lpf this$0;

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(lpf lpf) {
                super(0);
                this.this$0 = lpf;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(this.this$0.q());
            }
        }

        /* compiled from: PhotoDetailsOverlay.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function1<Boolean, Unit> {
            final /* synthetic */ lpf this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(lpf lpf) {
                super(1);
                this.this$0 = lpf;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                Boolean bool;
                lpf lpf = this.this$0;
                lpf.h = z;
                PhotoPagerSection m = lpf.m();
                if (m != null) {
                    if (z) {
                        bool = null;
                    } else {
                        bool = Boolean.FALSE;
                    }
                    m.f0(bool, "PhotoDetailsOverlay onTransitionDirectionChanged");
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(lpf lpf) {
            super(0);
            this.this$0 = lpf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final gqf invoke() {
            Context P = this.this$0.f6865a.P();
            PhotoPagerSection m = this.this$0.m();
            a aVar = new a(this.this$0);
            lpf lpf = this.this$0;
            return new gqf(P, m, aVar, lpf.j, lpf.k, new b(lpf));
        }
    }

    public lpf(cla<PhotoFragment, PhotoViewModel> cla, pe5 pe5, ioe ioe) {
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        Intrinsics.checkNotNullParameter(pe5, "mapPool");
        Intrinsics.checkNotNullParameter(ioe, "viewPreLoadManager");
        this.f6865a = cla;
        this.b = pe5;
        this.c = ioe;
    }

    public static final ud5 a(lpf lpf) {
        return (ud5) lpf.l.getValue();
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void c(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        kg8.c("PhotoDetailsOverlay", 3, new a(this));
        this.q = viewGroup;
        f();
        k().f();
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void d(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        kg8.c("PhotoDetailsOverlay", 3, new d(this));
        if (!Intrinsics.areEqual(viewGroup, this.q)) {
            kg8.s("PhotoDetailsOverlay", 3, null, e.INSTANCE, 4);
            return;
        }
        k().g();
        ViewGroup viewGroup3 = this.q;
        if (viewGroup3 == null) {
            kg8.c("PhotoDetailsOverlay", 3, upf.INSTANCE);
        } else {
            OverlayConstraintLayout overlayConstraintLayout = l().d;
            if (overlayConstraintLayout == null) {
                kg8.c("PhotoDetailsOverlay", 3, tpf.INSTANCE);
            } else {
                ViewParent parent = overlayConstraintLayout.getParent();
                if (parent instanceof ViewGroup) {
                    viewGroup2 = (ViewGroup) parent;
                } else {
                    viewGroup2 = null;
                }
                if (viewGroup2 != null) {
                    viewGroup2.removeView(overlayConstraintLayout);
                }
                viewGroup3.removeView(overlayConstraintLayout);
            }
        }
        wne l2 = l();
        l2.f = null;
        l2.g = new Size(0, 0);
        l2.d();
        k().getClass();
        xmf xmf = this.i;
        if (xmf != null) {
            xmf.g = null;
        }
        this.i = null;
        this.t.set(-1);
        this.h = false;
        this.q = null;
        this.g = null;
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void e(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "slotTransform");
    }

    /* JADX WARNING: Removed duplicated region for block: B:105:0x022f  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x0286  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x028e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f() {
        /*
        // Method dump skipped, instructions count: 662
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lpf.f():void");
    }

    public final void g(boolean z) {
        boolean z2;
        k().l();
        if (z) {
            z2 = false;
        } else {
            z2 = j();
        }
        this.h = q();
        if (q()) {
            i().h(z2);
        } else {
            i().g(z2);
        }
    }

    public final dof h() {
        return (dof) this.s.getValue();
    }

    public final DetailsTransitionController i() {
        return (DetailsTransitionController) this.m.getValue();
    }

    public final boolean j() {
        boolean z;
        String str = this.d;
        boolean z2 = true;
        if (str == null || StringsKt.isBlank(str)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        String str2 = this.d;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            z2 = false;
        }
        if (z2) {
            return false;
        }
        return Intrinsics.areEqual(this.d, e7j.e(p().H()));
    }

    public final vne k() {
        return (vne) this.p.getValue();
    }

    public final wne l() {
        return (wne) this.r.getValue();
    }

    public final PhotoPagerSection m() {
        return (PhotoPagerSection) this.f6865a.w1().getSections().a(PhotoPagerSection.class);
    }

    public final PhotoIntelliFuncComponent n() {
        return l().e;
    }

    public final int o() {
        com.oplus.gallery.photopager.d dVar = this.e;
        if (dVar != null) {
            return dVar.b;
        }
        return -1;
    }

    public final PhotoViewModel p() {
        return this.f6865a.B0();
    }

    public final boolean q() {
        return Intrinsics.areEqual(p().I().l.getValue(), Boolean.TRUE);
    }

    public final void r(int i2, String str) {
        Intrinsics.checkNotNullParameter(str, "entrance");
        kg8.b("PhotoDetailsOverlay", 3, "processOutMapWindow this " + this + " entrance " + str + " inputSlot " + i2 + ", overlaySlot " + o());
        h().j(str);
    }

    public final String toString() {
        return "[PhotoDetailsOverlay#" + hashCode() + '#' + o() + ']';
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void b() {
    }
}
