package com.oplus.gallery.concisephotopage.ui.section.playback;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.aiunit.vision.aff;
import com.oplus.aiunit.vision.aig;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.bff;
import com.oplus.aiunit.vision.cff;
import com.oplus.aiunit.vision.dff;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qch;
import com.oplus.aiunit.vision.ref;
import com.oplus.aiunit.vision.sef;
import com.oplus.aiunit.vision.tef;
import com.oplus.aiunit.vision.tm2;
import com.oplus.aiunit.vision.u38;
import com.oplus.aiunit.vision.uef;
import com.oplus.aiunit.vision.vch;
import com.oplus.aiunit.vision.xef;
import com.oplus.aiunit.vision.yef;
import com.oplus.aiunit.vision.zef;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$layout;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.playback.overlay.PhotoPlaybackOverlayLoadingView;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;

/* compiled from: PhotoConcisePlaybackSection.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/concisephotopage/ui/section/playback/PhotoConcisePlaybackSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoConcisePlaybackSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoConcisePlaybackSection.kt\ncom/oplus/gallery/concisephotopage/ui/section/playback/PhotoConcisePlaybackSection\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,466:1\n127#2:467\n262#3,2:468\n260#3,4:471\n1#4:470\n43#5:475\n95#5,14:476\n32#5:490\n95#5,14:491\n*S KotlinDebug\n*F\n+ 1 PhotoConcisePlaybackSection.kt\ncom/oplus/gallery/concisephotopage/ui/section/playback/PhotoConcisePlaybackSection\n*L\n97#1:467\n222#1:468,2\n230#1:471,4\n303#1:475\n303#1:476,14\n308#1:490\n308#1:491,14\n*E\n"})
/* loaded from: classes8.dex */
public final class PhotoConcisePlaybackSection extends AbstractPhotoSection {
    public static final COUIEaseInterpolator n = new COUIEaseInterpolator();
    public static final COUIEaseInterpolator o = new COUIEaseInterpolator();
    public static final COUIEaseInterpolator p = new COUIEaseInterpolator();
    public View d;
    public final Lazy e = LazyKt.lazy(new uef(this));
    public final Lazy f = LazyKt.lazy(new yef(this));
    public final Lazy g = LazyKt.lazy(new dff(this));
    public final Lazy h = LazyKt.lazy(new sef(this));
    public PhotoPlaybackOverlayLoadingView i;
    public vch j;
    public qch k;
    public ValueAnimator l;
    public final Lazy m;

    /* compiled from: PhotoConcisePlaybackSection.kt */
    /* loaded from: classes8.dex */
    public static final class a implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13898a;

        public a(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f13898a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13898a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13898a;
        }

        public final int hashCode() {
            return this.f13898a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13898a.invoke(obj);
        }
    }

    /* compiled from: PhotoConcisePlaybackSection.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isVisible;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z) {
            super(0);
            this.$isVisible = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setLoadingViewVisible] isVisible=" + this.$isVisible;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoConcisePlaybackSection(aoj aoj) {
        super(aoj);
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
        this.m = LazyKt.lazy(new xef(aoj));
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void I() {
        Window window;
        FragmentActivity activity = ((PhotoFragment) this.f13946a.w1()).getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            Intrinsics.checkNotNull(window);
            c0().v(window, false);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = view;
        LayoutInflater layoutInflater = ((PhotoFragment) this.f13946a.w1()).getLayoutInflater();
        int i = R$layout.concisephoto_section_playback;
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        layoutInflater.inflate(i, (ViewGroup) value);
        a0().setOnClickListener(new ref(this, 0));
        d0().setOnSeekBarChangeListener(new tef(this));
        c0().h.observe(this, new a(new zef(this)));
        D().S().A.observe(this, new a(new aff(this)));
        j H = D().H();
        Intrinsics.checkNotNullParameter(H, "<this>");
        u38.a((Flow) H.r().c.getValue(), this, new bff(this));
        b0().d.observe(this, new a(new cff(this)));
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void U(boolean z) {
        c0().D.e.p(z, false);
    }

    public final Button a0() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Button) value;
    }

    public final aig b0() {
        return ((PhotoViewModel) this.f13946a.B0()).O();
    }

    public final PhotoPlaybackViewModel c0() {
        return ((PhotoViewModel) this.f13946a.B0()).U();
    }

    public final COUISeekBar d0() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUISeekBar) value;
    }

    public final TextView e0() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final void f0() {
        c0().x(((PhotoFragment) this.f13946a.w1()).getActivity());
    }

    public final void g0(boolean z) {
        View view;
        PhotoPlaybackOverlayLoadingView photoPlaybackOverlayLoadingView;
        View inflate;
        kg8.i("PhotoConcisePlaybackSection", new b(z), 2);
        if (z && this.i == null && (view = this.d) != null) {
            ViewStub viewStub = (ViewStub) view.findViewById(R$id.vs_loading_view);
            if (viewStub == null || (inflate = viewStub.inflate()) == null) {
                photoPlaybackOverlayLoadingView = null;
            } else {
                photoPlaybackOverlayLoadingView = (PhotoPlaybackOverlayLoadingView) inflate.findViewById(R$id.photo_playback_loading_view);
            }
            this.i = photoPlaybackOverlayLoadingView;
        }
        PhotoPlaybackOverlayLoadingView photoPlaybackOverlayLoadingView2 = this.i;
        if (photoPlaybackOverlayLoadingView2 == null) {
            return;
        }
        if (z) {
            photoPlaybackOverlayLoadingView2.c();
        } else {
            PhotoPlaybackOverlayLoadingView.a(photoPlaybackOverlayLoadingView2);
        }
    }

    public final void h0(boolean z) {
        int i;
        COUISeekBar d0 = d0();
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        d0.setVisibility(i);
    }

    public final void i0(boolean z, boolean z2) {
        float f;
        COUIEaseInterpolator cOUIEaseInterpolator;
        long j;
        float alpha = a0().getAlpha();
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.l = null;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z) {
            cOUIEaseInterpolator = o;
        } else {
            cOUIEaseInterpolator = n;
        }
        if (z2) {
            j = 400;
        } else if (z) {
            j = 300;
        } else {
            j = 150;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f);
        Intrinsics.checkNotNull(ofFloat);
        ofFloat.addListener(new d(this));
        ofFloat.addListener(new c(this, z));
        ofFloat.addUpdateListener(new tm2(this, 1));
        if (z) {
            ofFloat.setStartDelay(200);
        }
        ofFloat.setDuration(j);
        ofFloat.setInterpolator(cOUIEaseInterpolator);
        ofFloat.start();
        this.l = ofFloat;
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 PhotoConcisePlaybackSection.kt\ncom/oplus/gallery/concisephotopage/ui/section/playback/PhotoConcisePlaybackSection\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 6 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n309#3:139\n311#3:142\n312#3:145\n262#4,2:140\n262#4,2:143\n98#5:146\n97#6:147\n*S KotlinDebug\n*F\n+ 1 PhotoConcisePlaybackSection.kt\ncom/oplus/gallery/concisephotopage/ui/section/playback/PhotoConcisePlaybackSection\n*L\n309#1:140,2\n311#1:143,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class c implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoConcisePlaybackSection f13899a;
        public final /* synthetic */ boolean b;

        public c(PhotoConcisePlaybackSection photoConcisePlaybackSection, boolean z) {
            this.f13899a = photoConcisePlaybackSection;
            this.b = z;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            int i;
            boolean z;
            COUIEaseInterpolator cOUIEaseInterpolator = PhotoConcisePlaybackSection.n;
            PhotoConcisePlaybackSection photoConcisePlaybackSection = this.f13899a;
            Button a0 = photoConcisePlaybackSection.a0();
            int i2 = 8;
            boolean z2 = this.b;
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            a0.setVisibility(i);
            COUISeekBar d0 = photoConcisePlaybackSection.d0();
            if (!z2 || !photoConcisePlaybackSection.b0().m()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                i2 = 0;
            }
            d0.setVisibility(i2);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 PhotoConcisePlaybackSection.kt\ncom/oplus/gallery/concisephotopage/ui/section/playback/PhotoConcisePlaybackSection\n+ 6 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,137:1\n99#2:138\n96#3:139\n98#4:140\n304#5:141\n306#5:144\n307#5:147\n262#6,2:142\n262#6,2:145\n*S KotlinDebug\n*F\n+ 1 PhotoConcisePlaybackSection.kt\ncom/oplus/gallery/concisephotopage/ui/section/playback/PhotoConcisePlaybackSection\n*L\n304#1:142,2\n306#1:145,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoConcisePlaybackSection f13900a;

        public d(PhotoConcisePlaybackSection photoConcisePlaybackSection) {
            this.f13900a = photoConcisePlaybackSection;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            COUIEaseInterpolator cOUIEaseInterpolator = PhotoConcisePlaybackSection.n;
            PhotoConcisePlaybackSection photoConcisePlaybackSection = this.f13900a;
            int i = 0;
            photoConcisePlaybackSection.a0().setVisibility(0);
            COUISeekBar d0 = photoConcisePlaybackSection.d0();
            if (!photoConcisePlaybackSection.b0().m()) {
                i = 8;
            }
            d0.setVisibility(i);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }
    }
}
