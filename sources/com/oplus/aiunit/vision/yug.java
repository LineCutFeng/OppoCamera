package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.aiunit.vision.lpf;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.business.renderer.olive.OLiveRenderer;
import com.oplus.gallery.business.renderer.olive.OLiveState;
import com.oplus.gallery.business.renderer.olive.OLiveStateRequest;
import com.oplus.gallery.business.renderer.olive.OLiveTransitionType;
import com.oplus.gallery.business.renderer.olive.b;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import com.oplus.gallery.photo_page.ui.section.details.PanelStructure;
import com.oplus.gallery.photo_page.ui.section.details.transition.controller.DetailsTransitionController;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.apache.commons.io.FilenameUtils;

/* compiled from: PhotoSlotContract.kt */
@SourceDebugExtension({"SMAP\nPhotoSlotContract.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSlotContract.kt\ncom/oplus/gallery/photo_page/ui/section/details/collaborator/contract/photoslot/PhotoSlotContract\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,766:1\n127#2:767\n127#2:768\n32#3:769\n95#3,14:770\n1#4:784\n*S KotlinDebug\n*F\n+ 1 PhotoSlotContract.kt\ncom/oplus/gallery/photo_page/ui/section/details/collaborator/contract/photoslot/PhotoSlotContract\n*L\n199#1:767\n78#1:768\n380#1:769\n380#1:770,14\n*E\n"})
/* loaded from: classes9.dex */
public final class yug implements tga {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<Boolean> f12723a;
    public final Function0<com.oplus.gallery.photopager.d> b;
    public final Function0<PhotoItemViewData> c;
    public final Function0<cla<PhotoFragment, PhotoViewModel>> d;
    public final Function0<Boolean> e;
    public wug g;
    public Boolean h;
    public float i;
    public ValueAnimator j;
    public Runnable m;
    public Pair<Boolean, Boolean> n;
    public Rect p;
    public int q;
    public int r;
    public final PhotoBrightenSectionCompatLHDR s;
    public PanelStructure t;
    public final Lazy f = LazyKt.lazy(new jvg(this));
    public final zug k = new zug(this);
    public boolean l = true;
    public final Lazy o = LazyKt.lazy(bvg.INSTANCE);

    /* compiled from: PhotoSlotContract.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12724a;

        static {
            int[] iArr = new int[PanelStructure.values().length];
            try {
                iArr[PanelStructure.HORIZONTAL_SLIDE_SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f12724a = iArr;
        }
    }

    /* compiled from: PhotoSlotContract.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[calculateAniPose] photoSlot is null";
        }
    }

    /* compiled from: PhotoSlotContract.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onTransitionDirectionChanged] isTransitionExpand not changed";
        }
    }

    /* compiled from: PhotoSlotContract.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $hasFocus;
        final /* synthetic */ boolean $isInDetailsMode;
        final /* synthetic */ yug this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z, boolean z2, yug yug) {
            super(0);
            this.$isInDetailsMode = z;
            this.$hasFocus = z2;
            this.this$0 = yug;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<resetContainerVisibility> isInDetailsMode=" + this.$isInDetailsMode + " hasFocus=" + this.$hasFocus + " photoSlot=" + this.this$0.p();
        }
    }

    /* compiled from: PhotoSlotContract.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ float $containerScale;
        final /* synthetic */ float $minZoomScale;
        final /* synthetic */ float $targetX;
        final /* synthetic */ float $targetY;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(float f, float f2, float f3, float f4) {
            super(0);
            this.$minZoomScale = f;
            this.$containerScale = f2;
            this.$targetX = f3;
            this.$targetY = f4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("transform minZoomScale = ");
            sb.append(this.$minZoomScale);
            sb.append(", containerScale = ");
            sb.append(this.$containerScale);
            sb.append(", tx = ");
            sb.append(this.$targetX);
            sb.append(", ty = ");
            return tue.b(sb, this.$targetY, FilenameUtils.EXTENSION_SEPARATOR);
        }
    }

    public yug(lpf.n.a aVar, lpf.n.b bVar, lpf.n.c cVar, lpf.n.d dVar, lpf.n.e eVar) {
        Intrinsics.checkNotNullParameter(aVar, "hasFocusGetter");
        Intrinsics.checkNotNullParameter(bVar, "photoSlotGetter");
        Intrinsics.checkNotNullParameter(cVar, "itemViewDataGetter");
        Intrinsics.checkNotNullParameter(dVar, "sectionPageGetter");
        Intrinsics.checkNotNullParameter(eVar, "transitionIntentGetter");
        this.f12723a = aVar;
        this.b = bVar;
        this.c = cVar;
        this.d = dVar;
        this.e = eVar;
        Boolean bool = Boolean.FALSE;
        this.n = new Pair<>(bool, bool);
        this.q = dVar.invoke().w1().k().f14055a.f14056a.intValue();
        this.r = dVar.invoke().w1().k().b.f14056a.intValue();
        this.s = (PhotoBrightenSectionCompatLHDR) dVar.invoke().w1().getSections().a(PhotoBrightenSectionCompatLHDR.class);
        this.t = zf5.b(dVar.invoke().w1().k());
    }

    public static void A(com.oplus.gallery.photopager.d dVar, PhotoItemViewData photoItemViewData, boolean z) {
        OLiveRenderer oLiveRenderer;
        boolean z2;
        if (photoItemViewData.l()) {
            zv5<View, Drawable> zv5 = dVar.k;
            if (zv5 instanceof OLiveRenderer) {
                oLiveRenderer = (OLiveRenderer) zv5;
            } else {
                oLiveRenderer = null;
            }
            if (oLiveRenderer != null) {
                boolean z3 = false;
                if (oLiveRenderer.o != z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                oLiveRenderer.o = z;
                if (z2) {
                    com.oplus.gallery.business.renderer.olive.b P = oLiveRenderer.P();
                    if (z) {
                        P.f(true);
                        P.a().f13543a.pause();
                        return;
                    }
                    AVController.PlaybackState playbackState = P.e;
                    if (!(playbackState == AVController.PlaybackState.PREPARING || playbackState == AVController.PlaybackState.INITIALIZED || playbackState == AVController.PlaybackState.IDLE)) {
                        z3 = true;
                    }
                    if (P.b().f13545a.O() != OLiveState.VIDEO && P.c() == b.f.RENDERER && P.d() && z3 && !P.b().d()) {
                        P.i(OLiveStateRequest.COVER_TO_VIDEO, OLiveTransitionType.NORMAL, true);
                    }
                }
            }
        }
    }

    public static void v(boolean z, com.oplus.gallery.photopager.d dVar, String str) {
        if (bi8.Q()) {
            kg8.c("PhotoSlotContract", 3, new kvg(z, dVar, str));
        }
        ky8 ky8 = dVar.e().m;
        ky8.T = z;
        ky8.U = z;
    }

    public static void w(com.oplus.gallery.photopager.d dVar, float f, float f2, float f3) {
        if (dVar.l() <= 0 || dVar.g() <= 0) {
            kg8.o("PhotoSlotContract", "transform photoSlot dimen is invalid, w,h=" + dVar.l() + FileHighlighter.PARAMS_DIVIDER + dVar.g(), null);
            return;
        }
        ky8 ky8 = dVar.e().m;
        float floatValue = ky8.G.invoke().floatValue();
        float f4 = f * floatValue;
        if (f4 <= 0.0f) {
            kg8.o("PhotoSlotContract", "transform containerScale <= 0f return, scaleFactor=" + f + " minZoomScale = " + floatValue, null);
            return;
        }
        if (bi8.Q()) {
            kg8.c("PhotoSlotContract", 5, new e(floatValue, f4, f2, f3));
        }
        hkh hkh = ky8.j;
        ky8.a(0.0f - hkh.c, 0.0f - hkh.d);
        ky8.f(f4, f4, 0.0f, 0.0f);
        ky8.a(f2 - hkh.c, f3 - hkh.d);
        ky8.p();
    }

    @Override // com.oplus.aiunit.vision.yga
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        Intrinsics.checkNotNullParameter(bVar, "config");
        Intrinsics.checkNotNullParameter(bVar, "config");
        this.q = bVar.f14055a.f14056a.intValue();
        this.r = bVar.b.f14056a.intValue();
    }

    @Override // com.oplus.aiunit.vision.uga
    public final void b(DetailsTransitionController.DisplayState displayState) {
        Intrinsics.checkNotNullParameter(displayState, "state");
        Intrinsics.checkNotNullParameter(displayState, "state");
    }

    @Override // com.oplus.aiunit.vision.zga
    public final void c(float f, float f2) {
        float f3 = this.i;
        boolean z = false;
        if (f3 < 1.0f || f >= 1.0f) {
            if (f3 == 0.0f) {
                z = true;
            }
            if (z && f > f3) {
                if (bi8.Q()) {
                    kg8.c("PhotoSlotContract", 5, mvg.INSTANCE);
                }
                t(true);
            }
        } else {
            if (bi8.Q()) {
                kg8.c("PhotoSlotContract", 5, lvg.INSTANCE);
            }
            t(false);
        }
        this.i = f;
        if (bi8.Q()) {
            kg8.c("PhotoSlotContract", 5, new gvg(this, f));
        }
        Boolean value = q().S().U.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool)) {
            float coerceIn = RangesKt.coerceIn(f, 0.0f, 1.0f);
            wug wug = this.g;
            if (wug != null) {
                if (!Intrinsics.areEqual(this.h, bool)) {
                    coerceIn = 1.0f - coerceIn;
                }
                float t = tgc.t(wug.f11868a, wug.b, coerceIn);
                float t2 = tgc.t(wug.c, wug.e, coerceIn);
                float t3 = tgc.t(wug.d, wug.f, coerceIn);
                com.oplus.gallery.photopager.d p = p();
                if (p != null) {
                    w(p, t, t2, t3);
                }
            }
        }
        y(Integer.valueOf((int) Math.ceil((double) f2)));
    }

    @Override // com.oplus.aiunit.vision.zga
    public final void e(int i, int i2) {
        boolean z;
        boolean z2;
        Function1<? super Boolean, Unit> function1;
        boolean z3;
        boolean z4;
        ky8 n;
        if (i != i2) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            if (i2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.l = z2;
            ky8 n2 = n();
            if (n2 != null) {
                function1 = n2.b;
            } else {
                function1 = null;
            }
            if (function1 == null && (n = n()) != null) {
                n.b = new avg(this);
            }
            if (z) {
                com.oplus.gallery.photopager.d p = p();
                if (p == null) {
                    this.g = null;
                    kg8.c("PhotoSlotContract", 3, fvg.INSTANCE);
                    return;
                }
                kg8.c("PhotoSlotContract", 3, new evg(this));
                v(false, p, "onCurrentSlotPanelAnimateStart");
                m(s());
                if (i2 != 2 || !r()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (i2 != 1 || r()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z3 || z4) {
                    u(true, o(), true, false);
                }
            } else if (z2) {
                kg8.c("PhotoSlotContract", 3, new cvg(this));
                com.oplus.gallery.photopager.d p2 = p();
                if (p2 != null) {
                    v(true, p2, "onCurrentSlotPanelAnimateEnd");
                }
                Runnable runnable = this.m;
                if (runnable != null) {
                    kg8.H("PhotoSlotContract", 3, dvg.INSTANCE);
                    runnable.run();
                }
                this.m = null;
                if (!r()) {
                    u(false, o(), true, false);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.xga
    public final void f() {
        ky8 n;
        PhotoPagerSection photoPagerSection = (PhotoPagerSection) this.d.invoke().w1().getSections().a(PhotoPagerSection.class);
        Function1<? super Boolean, Unit> function1 = null;
        if (photoPagerSection != null) {
            zug zug = this.k;
            Intrinsics.checkNotNullParameter(zug, "listener");
            if (photoPagerSection.k0()) {
                PhotoPager photoPager = photoPagerSection.d;
                if (photoPager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                    photoPager = null;
                }
                photoPager.e(zug);
            }
        }
        ky8 n2 = n();
        if (n2 != null) {
            function1 = n2.b;
        }
        if (function1 == null && (n = n()) != null) {
            n.b = new avg(this);
        }
        com.oplus.gallery.photopager.d p = p();
        if (p != null) {
            p.j = !r();
        }
    }

    @Override // com.oplus.aiunit.vision.xga
    public final void g() {
        com.oplus.gallery.photopager.d p = p();
        if (p != null) {
            if (p.c != null) {
                p.f().setShouldThumbnailGoneWhenContentValid(true);
            }
            p.r(0);
            ViewGroup viewGroup = p.d;
            if (viewGroup != null) {
                viewGroup.setTranslationZ(0.0f);
            }
            x(false);
            z(false);
            PhotoItemViewData invoke = this.c.invoke();
            if (invoke != null) {
                A(p, invoke, false);
            }
        }
        ky8 n = n();
        PhotoPager photoPager = null;
        if (n != null) {
            n.b = null;
        }
        this.m = null;
        com.oplus.gallery.photopager.d p2 = p();
        if (p2 != null) {
            p2.j = true;
        }
        PhotoPagerSection photoPagerSection = (PhotoPagerSection) this.d.invoke().w1().getSections().a(PhotoPagerSection.class);
        if (photoPagerSection != null) {
            zug zug = this.k;
            Intrinsics.checkNotNullParameter(zug, "listener");
            if (photoPagerSection.k0()) {
                PhotoPager photoPager2 = photoPagerSection.d;
                if (photoPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                } else {
                    photoPager = photoPager2;
                }
                photoPager.getClass();
                Intrinsics.checkNotNullParameter(zug, "listener");
                photoPager.j.remove(zug);
            }
        }
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void h() {
        u(r(), o(), false, false);
        com.oplus.gallery.photopager.d p = p();
        if (p != null) {
            p.j = !r();
        }
    }

    @Override // com.oplus.aiunit.vision.wga
    public final void k() {
        this.t = zf5.b(this.d.invoke().w1().k());
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void l() {
        com.oplus.gallery.photopager.d p = p();
        if (p != null) {
            p.j = !r();
        }
    }

    public final void m(boolean z) {
        wug wug;
        com.oplus.gallery.photopager.d p = p();
        if (p == null) {
            this.g = null;
            kg8.c("PhotoSlotContract", 3, b.INSTANCE);
            return;
        }
        Lazy lazy = this.f;
        if (z) {
            wug = ((xug) lazy.getValue()).a(p);
        } else {
            ((xug) lazy.getValue()).getClass();
            wug = xug.b(p);
        }
        this.g = wug;
        this.h = Boolean.valueOf(z);
    }

    public final ky8 n() {
        ky8 ky8;
        ly8 e2;
        com.oplus.gallery.photopager.d p = p();
        if (p == null || (e2 = p.e()) == null) {
            ky8 = null;
        } else {
            ky8 = e2.m;
        }
        if (ky8 instanceof ky8) {
            return ky8;
        }
        return null;
    }

    public final boolean o() {
        return this.f12723a.invoke().booleanValue();
    }

    public final com.oplus.gallery.photopager.d p() {
        return this.b.invoke();
    }

    public final PhotoViewModel q() {
        return this.d.invoke().B0();
    }

    public final boolean r() {
        Boolean value = q().I().l.getValue();
        if (value == null) {
            return false;
        }
        return value.booleanValue();
    }

    public final boolean s() {
        return this.e.invoke().booleanValue();
    }

    public final void t(boolean z) {
        if (!Intrinsics.areEqual(this.h, Boolean.valueOf(z))) {
            m(z);
        } else if (bi8.Q()) {
            kg8.c("PhotoSlotContract", 5, c.INSTANCE);
        }
    }

    public final String toString() {
        return "PhotoSlotContract@" + hashCode();
    }

    public final void u(boolean z, boolean z2, boolean z3, boolean z4) {
        PhotoItemViewData invoke;
        Drawable drawable;
        AVPlayer aVPlayer;
        kg8.c("PhotoSlotContract", 3, new d(z, z2, this));
        com.oplus.gallery.photopager.d p = p();
        if (p != null && (invoke = this.c.invoke()) != null) {
            Pair<Boolean, Boolean> pair = this.n;
            Pair<Boolean, Boolean> pair2 = new Pair<>(Boolean.valueOf(z), Boolean.valueOf(z2));
            this.n = pair2;
            boolean z5 = !Intrinsics.areEqual(pair, pair2);
            if (z4 || z5) {
                boolean n = invoke.n();
                boolean l = invoke.l();
                float f = 0.0f;
                OLiveRenderer oLiveRenderer = null;
                oj ojVar = null;
                OLiveRenderer oLiveRenderer2 = null;
                int i = 0;
                if (z) {
                    if (n) {
                        ValueAnimator valueAnimator = this.j;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        if (p.c != null) {
                            p.f().setShouldThumbnailGoneWhenContentValid(false);
                        }
                        if (z2) {
                            p.r(0);
                        } else {
                            p.w(1.0f);
                            if (p.c != null) {
                                p.f().setThumbnailVisibility(0);
                            }
                            if (!Intrinsics.areEqual(q().U().k.getValue(), Boolean.TRUE)) {
                                zv5<View, Drawable> zv5 = p.k;
                                if (zv5 != null) {
                                    drawable = zv5.k();
                                } else {
                                    drawable = null;
                                }
                                if (drawable instanceof oj) {
                                    ojVar = (oj) drawable;
                                }
                                if (!(ojVar == null || (aVPlayer = ojVar.b) == null)) {
                                    aVPlayer.u();
                                    aVPlayer.x(aVPlayer.e);
                                }
                            }
                            p.r(8);
                        }
                    } else if (l) {
                        A(p, invoke, true);
                        if (!z2) {
                            i = 4;
                        }
                        zv5<View, Drawable> zv52 = p.k;
                        if (zv52 instanceof OLiveRenderer) {
                            oLiveRenderer2 = (OLiveRenderer) zv52;
                        }
                        if (oLiveRenderer2 != null) {
                            oLiveRenderer2.i(i);
                        }
                    }
                    if (!z2) {
                        f = 100.0f;
                    }
                    ViewGroup viewGroup = p.d;
                    if (viewGroup != null) {
                        viewGroup.setTranslationZ(f);
                    }
                } else if (z3) {
                    if (n) {
                        if (p.c != null) {
                            p.f().setShouldThumbnailGoneWhenContentValid(true);
                        }
                        p.r(0);
                    }
                    ViewGroup viewGroup2 = p.d;
                    if (viewGroup2 != null) {
                        viewGroup2.setTranslationZ(0.0f);
                    }
                    A(p, invoke, false);
                    zv5<View, Drawable> zv53 = p.k;
                    if (zv53 instanceof OLiveRenderer) {
                        oLiveRenderer = (OLiveRenderer) zv53;
                    }
                    if (oLiveRenderer != null) {
                        oLiveRenderer.i(0);
                    }
                }
            }
        }
    }

    public final void x(boolean z) {
        wug wug;
        boolean z2;
        boolean z3;
        boolean z4;
        com.oplus.gallery.photopager.d p = p();
        if (p != null) {
            Lazy lazy = this.f;
            if (z) {
                wug = ((xug) lazy.getValue()).a(p);
            } else {
                ((xug) lazy.getValue()).getClass();
                wug = xug.b(p);
            }
            float f = wug.f11868a;
            float f2 = wug.b;
            if (f == f2) {
                z2 = true;
            } else {
                z2 = false;
            }
            float f3 = wug.f;
            float f4 = wug.e;
            if (z2) {
                if (wug.c == f4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    if (wug.d == f3) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        return;
                    }
                }
            }
            v(false, p, "transformPhotoSlotDirectly");
            w(p, f2, f4, f3);
            v(true, p, "transformPhotoSlotDirectly");
        }
    }

    public final void y(Integer num) {
        zv5<View, Drawable> zv5;
        oha oha;
        PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR;
        Rect rect;
        Context P = this.d.invoke().P();
        if (P != null && ((Boolean) this.o.getValue()).booleanValue()) {
            if (num != null) {
                int intValue = num.intValue();
                if (num.intValue() == 0) {
                    rect = null;
                } else if (this.t != PanelStructure.HORIZONTAL_SLIDE_SINGLE) {
                    rect = new Rect(0, 0, this.q, this.r - intValue);
                } else if (ResourceUtils.e(P)) {
                    rect = new Rect(intValue, 0, this.q, this.r);
                } else {
                    rect = new Rect(0, 0, this.q - intValue, this.r);
                }
                this.p = rect;
            }
            com.oplus.gallery.photopager.d p = p();
            if (p != null) {
                zv5 = p.k;
            } else {
                zv5 = null;
            }
            if (zv5 instanceof oha) {
                oha = (oha) zv5;
            } else {
                oha = null;
            }
            if (oha != null) {
                oha.h(this.p);
            }
            if (o() && (photoBrightenSectionCompatLHDR = this.s) != null) {
                Rect rect2 = this.p;
                if (!Intrinsics.areEqual(photoBrightenSectionCompatLHDR.B, rect2)) {
                    if (rect2 == null) {
                        photoBrightenSectionCompatLHDR.B = null;
                    } else {
                        photoBrightenSectionCompatLHDR.B = new Rect(rect2);
                    }
                    photoBrightenSectionCompatLHDR.u0();
                }
            }
        }
    }

    public final void z(boolean z) {
        int i;
        if (((Boolean) this.o.getValue()).booleanValue()) {
            if (z) {
                Pair<Integer, Integer> a2 = zf5.a(this.d.invoke().w1().k(), this.t);
                i = a2.component1().intValue();
                int intValue = a2.component2().intValue();
                if (a.f12724a[this.t.ordinal()] != 1) {
                    i = intValue;
                }
            } else {
                i = 0;
            }
            y(Integer.valueOf(i));
        }
    }

    @Override // com.oplus.aiunit.vision.yga
    public final void d() {
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void i() {
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void j() {
    }
}
