package com.oplus.gallery.photo_page.ui.section.googlelens;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Handler;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.core.graphics.ColorUtils;
import androidx.lifecycle.Observer;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.textview.COUITextView;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.oplus.aiunit.vision.amn;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.avf;
import com.oplus.aiunit.vision.brf;
import com.oplus.aiunit.vision.bvf;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.cvf;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.ff;
import com.oplus.aiunit.vision.im2;
import com.oplus.aiunit.vision.j7l;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.rc8;
import com.oplus.aiunit.vision.u38;
import com.oplus.aiunit.vision.uuf;
import com.oplus.aiunit.vision.v3o;
import com.oplus.aiunit.vision.vuf;
import com.oplus.aiunit.vision.wuf;
import com.oplus.aiunit.vision.xuf;
import com.oplus.aiunit.vision.yuf;
import com.oplus.aiunit.vision.zda;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zrf;
import com.oplus.aiunit.vision.zuf;
import com.oplus.gallery.basebiz.widget.WindowFocusAwareLinearLayout;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photo_page.R$color;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.ui.DynamicVisibility;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.googlelens.PhotoGoogleLensSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.Status;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.q;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoGoogleLensSection.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/googlelens/PhotoGoogleLensSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoGoogleLensSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoGoogleLensSection.kt\ncom/oplus/gallery/photo_page/ui/section/googlelens/PhotoGoogleLensSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,435:1\n1#2:436\n53#3:437\n55#3:441\n50#4:438\n55#4:440\n107#5:439\n*S KotlinDebug\n*F\n+ 1 PhotoGoogleLensSection.kt\ncom/oplus/gallery/photo_page/ui/section/googlelens/PhotoGoogleLensSection\n*L\n241#1:437\n241#1:441\n241#1:438\n241#1:440\n241#1:439\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoGoogleLensSection extends AbstractPhotoSection {
    public View d;
    public ImageView e;
    public COUITextView f;
    public WindowFocusAwareLinearLayout g;
    public final Lazy h = LazyKt.lazy(new uuf(this));
    public rc8 i;
    public COUISpringAnimation j;
    public zrf k;

    /* compiled from: PhotoGoogleLensSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $extBottomPadding;
        final /* synthetic */ int $marginEnd;
        final /* synthetic */ PhotoGoogleLensSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, PhotoGoogleLensSection photoGoogleLensSection, int i2) {
            super(0);
            this.$marginEnd = i;
            this.this$0 = photoGoogleLensSection;
            this.$extBottomPadding = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[adaptScreen], end:" + this.$marginEnd + ", defaultBottomMargin:" + this.this$0.d0() + ", extBottomPadding:" + this.$extBottomPadding;
        }
    }

    /* compiled from: PhotoGoogleLensSection.kt */
    /* loaded from: classes9.dex */
    public static final class b implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14376a;

        public b(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14376a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14376a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14376a;
        }

        public final int hashCode() {
            return this.f14376a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14376a.invoke(obj);
        }
    }

    /* compiled from: PhotoGoogleLensSection.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ DynamicVisibility $dynamicVisibility;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(DynamicVisibility dynamicVisibility) {
            super(0);
            this.$dynamicVisibility = dynamicVisibility;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateViewVisibility: dynamicVisibility = " + this.$dynamicVisibility.name();
        }
    }

    /* compiled from: PhotoGoogleLensSection.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateViewVisibility: googleLensView isShown = false, unsupported HIDE animation.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoGoogleLensSection(aoj aoj) {
        super(aoj);
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
    }

    public static void e0(PhotoGoogleLensSection photoGoogleLensSection, rc8 rc8, boolean z, int i) {
        DynamicVisibility dynamicVisibility;
        List<FuncItem> list;
        Status status;
        if ((i & 1) != 0) {
            rc8 = photoGoogleLensSection.i;
        }
        boolean z2 = false;
        if ((i & 2) != 0) {
            z = false;
        }
        photoGoogleLensSection.getClass();
        Object obj = null;
        if (!z) {
            if (rc8 != null) {
                status = rc8.f9368a;
            } else {
                status = null;
            }
            if (status != Status.END || Intrinsics.areEqual(rc8, photoGoogleLensSection.i)) {
                kg8.c("PhotoGoogleLensSection", 3, new vuf(rc8));
                return;
            }
            photoGoogleLensSection.i = rc8;
        }
        if (!(rc8 == null || (list = rc8.c) == null)) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((FuncItem) next) instanceof FuncItem.e) {
                    obj = next;
                    break;
                }
            }
            obj = (FuncItem) obj;
        }
        if (obj != null) {
            z2 = true;
        }
        cla<PageArch, PageViewModel> cla = photoGoogleLensSection.f13946a;
        if (!z2 || brf.j(((PhotoViewModel) cla.B0()).I()) || !Intrinsics.areEqual(((PhotoViewModel) cla.B0()).T().p.getValue(), Boolean.TRUE)) {
            if (!z2 || brf.j(((PhotoViewModel) cla.B0()).I())) {
                dynamicVisibility = DynamicVisibility.HIDE_IMMEDIATELY;
            } else {
                dynamicVisibility = DynamicVisibility.HIDE;
            }
            photoGoogleLensSection.f0(dynamicVisibility);
            return;
        }
        photoGoogleLensSection.f0(DynamicVisibility.SHOW);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void E(AppUiResponder.b bVar) {
        View view;
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (bVar.f14055a.b() && (view = this.d) != null) {
            view.post(new ff(this, 4));
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void O(int i, int i2, Intent intent) {
        if (i2 == -1) {
            this.i = null;
            f0(DynamicVisibility.HIDE_IMMEDIATELY);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(view, "view");
        cla<PageArch, PageViewModel> cla = this.f13946a;
        ((PhotoViewModel) cla.B0()).S().b0.observe(this, new b(new wuf(this)));
        ((PhotoViewModel) cla.B0()).T().n.observe(this, new b(new xuf(this)));
        rc8 value = ((PhotoViewModel) cla.B0()).T().n.getValue();
        if (value != null) {
            e0(this, value, false, 2);
        }
        ((PhotoViewModel) cla.B0()).T().p.observe(this, new b(new yuf(this)));
        ((PhotoViewModel) cla.B0()).I().t.observe(this, new b(new zuf(this)));
        u38.a(new Flow<zrf>(((PhotoViewModel) cla.B0()).S().f.b) { // from class: com.oplus.gallery.photo_page.ui.section.googlelens.PhotoGoogleLensSection$subscribeLiveDataFromViewModel$$inlined$map$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Flow f14374a;

            {
                this.f14374a = r1;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation] */
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(final FlowCollector<? super zrf> flowCollector, Continuation continuation) {
                Object collect = this.f14374a.collect(new FlowCollector() { // from class: com.oplus.gallery.photo_page.ui.section.googlelens.PhotoGoogleLensSection$subscribeLiveDataFromViewModel$$inlined$map$1.2
                    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
                    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof com.oplus.gallery.photo_page.ui.section.googlelens.PhotoGoogleLensSection$subscribeLiveDataFromViewModel$$inlined$map$1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L_0x0013
                            r0 = r6
                            com.oplus.gallery.photo_page.ui.section.googlelens.PhotoGoogleLensSection$subscribeLiveDataFromViewModel$$inlined$map$1$2$1 r0 = (com.oplus.gallery.photo_page.ui.section.googlelens.PhotoGoogleLensSection$subscribeLiveDataFromViewModel$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L_0x0013
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L_0x0018
                        L_0x0013:
                            com.oplus.gallery.photo_page.ui.section.googlelens.PhotoGoogleLensSection$subscribeLiveDataFromViewModel$$inlined$map$1$2$1 r0 = new com.oplus.gallery.photo_page.ui.section.googlelens.PhotoGoogleLensSection$subscribeLiveDataFromViewModel$$inlined$map$1$2$1
                            r0.<init>(r4, r6)
                        L_0x0018:
                            java.lang.Object r6 = r0.result
                            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L_0x0031
                            if (r2 != r3) goto L_0x0029
                            kotlin.ResultKt.throwOnFailure(r6)
                            goto L_0x0043
                        L_0x0029:
                            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                            r4.<init>(r5)
                            throw r4
                        L_0x0031:
                            kotlin.ResultKt.throwOnFailure(r6)
                            com.oplus.aiunit.vision.klg r5 = (com.oplus.aiunit.vision.klg) r5
                            com.oplus.aiunit.vision.zrf r5 = r5.e
                            r0.label = r3
                            kotlinx.coroutines.flow.FlowCollector r4 = r2
                            java.lang.Object r4 = r4.emit(r5, r0)
                            if (r4 != r1) goto L_0x0043
                            return r1
                        L_0x0043:
                            kotlin.Unit r4 = kotlin.Unit.INSTANCE
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.googlelens.PhotoGoogleLensSection$subscribeLiveDataFromViewModel$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }, continuation);
                if (collect == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return collect;
                }
                return Unit.INSTANCE;
            }
        }, this, new avf(this));
        u38.a(((PhotoViewModel) cla.B0()).S().c0, this, new bvf(this));
        ((PhotoViewModel) cla.B0()).S().f0.observe(this, new b(new cvf(this)));
        View inflate = ((ViewStub) view.findViewById(R$id.vs_google_lens)).inflate();
        if (inflate != null) {
            this.d = inflate;
            this.e = (ImageView) inflate.findViewById(R$id.iv_lens);
            this.f = (COUITextView) inflate.findViewById(R$id.tv_lens);
            this.g = (WindowFocusAwareLinearLayout) inflate.findViewById(R$id.wl_lens);
            f0(DynamicVisibility.HIDE_IMMEDIATELY);
            inflate.setOnClickListener(new im2(this, 1));
            b0();
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void T() {
        Handler handler;
        COUISpringAnimation cOUISpringAnimation = this.j;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        this.j = null;
        View view = this.d;
        if (!(view == null || (handler = view.getHandler()) == null)) {
            handler.removeCallbacksAndMessages(null);
        }
        this.d = null;
    }

    public final void a0(View view) {
        int i;
        boolean z;
        boolean z2;
        Context context = view.getContext();
        boolean e = ResourceUtils.e(view.getContext());
        boolean z3 = true;
        cla<PageArch, PageViewModel> cla = this.f13946a;
        if (e) {
            i = ((zda) cla.w1()).O0(true);
        } else {
            i = ((zda) cla.w1()).k1(true);
        }
        int dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(R$dimen.photopage_text_ocr_margin_end) + i;
        PhotoItemViewData f = e7j.f(((PhotoViewModel) cla.B0()).H());
        int i2 = 0;
        if (f == null || !f.n()) {
            z = false;
        } else {
            z = true;
        }
        PhotoInputArgumentsViewModel.c value = ((PhotoViewModel) cla.B0()).J().n.getValue();
        if (value == null || !value.v) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 || !((PhotoViewModel) cla.B0()).S().c0.getValue().booleanValue()) {
            if (z) {
                PhotoInputArgumentsViewModel.c value2 = ((PhotoViewModel) cla.B0()).J().n.getValue();
                if (value2 == null || !value2.b) {
                    z3 = false;
                }
                if (z3) {
                    i2 = context.getResources().getDimensionPixelSize(R$dimen.photopage_playback_thumbnail_seekbar_height);
                }
            }
            if (z) {
                i2 = context.getResources().getDimensionPixelSize(R$dimen.photopage_playback_normal_seekbar_height);
            }
        } else {
            i2 = q.c(((PhotoViewModel) cla.B0()).S());
        }
        zln.r(view, 0, 0, dimensionPixelSize, d0() + i2, 3);
        kg8.c("PhotoGoogleLensSection", 3, new a(dimensionPixelSize, this, i2));
    }

    public final void b0() {
        Float f;
        zrf zrf = ((PhotoViewModel) this.f13946a.B0()).S().f.b.getValue().e;
        if (!Intrinsics.areEqual(zrf, this.k)) {
            this.k = zrf;
            View view = this.d;
            if (view != null) {
                ColorStateList valueOf = ColorStateList.valueOf(view.getContext().getColor(R$color.photopage_intelli_func_item_bg_pressed));
                Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
                int alphaComponent = ColorUtils.setAlphaComponent(view.getContext().getColor(zrf.c), 255);
                int color = view.getContext().getColor(zrf.f13111a);
                int color2 = view.getContext().getColor(zrf.d);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(color);
                gradientDrawable.setStroke(1, color2);
                Integer num = (Integer) this.h.getValue();
                if (num != null) {
                    f = Float.valueOf(((float) num.intValue()) / 2.0f);
                } else {
                    f = null;
                }
                if (f != null) {
                    gradientDrawable.setCornerRadius(f.floatValue());
                }
                view.setBackground(gradientDrawable);
                ShadowUtils.clearShadow(view);
                int color3 = view.getContext().getColor(zrf.b);
                amn.b(view);
                amn.a(color3, view);
                ImageView imageView = this.e;
                if (imageView != null) {
                    imageView.setImageTintList(ColorStateList.valueOf(alphaComponent));
                }
                COUITextView cOUITextView = this.f;
                if (cOUITextView != null) {
                    cOUITextView.setTextColor(view.getContext().getColor(zrf.e));
                }
                WindowFocusAwareLinearLayout windowFocusAwareLinearLayout = this.g;
                if (windowFocusAwareLinearLayout != null) {
                    windowFocusAwareLinearLayout.setBackground(new RippleDrawable(valueOf, null, null));
                }
            }
        }
    }

    public final void c0(View view, boolean z) {
        float f;
        float f2;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z) {
            f2 = 0.3f;
        } else {
            f2 = 0.25f;
        }
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(view, COUIDynamicAnimation.ALPHA);
        cOUISpringAnimation.setStartVelocity(0.0f);
        COUISpringForce bounce = new COUISpringForce().setBounce(0.0f);
        bounce.setResponse(f2);
        bounce.setFinalPosition(f);
        cOUISpringAnimation.setSpring(bounce);
        cOUISpringAnimation.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener(z, this) { // from class: com.oplus.aiunit.vision.tuf

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ boolean f10525a;
            public final /* synthetic */ PhotoGoogleLensSection b;

            {
                this.f10525a = r1;
                this.b = r2;
            }

            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f3, float f4) {
                View view2;
                PhotoGoogleLensSection photoGoogleLensSection = this.b;
                Intrinsics.checkNotNullParameter(photoGoogleLensSection, "this$0");
                if (!this.f10525a && (view2 = photoGoogleLensSection.d) != null) {
                    view2.setVisibility(4);
                }
            }
        });
        cOUISpringAnimation.start();
        this.j = cOUISpringAnimation;
    }

    public final int d0() {
        boolean z;
        int b2 = q.b(((PhotoViewModel) this.f13946a.B0()).S());
        View view = this.d;
        int i = 0;
        if (view != null) {
            Integer valueOf = Integer.valueOf(view.getHeight());
            if (valueOf.intValue() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                valueOf = null;
            }
            if (valueOf == null) {
                valueOf = (Integer) this.h.getValue();
            }
            if (valueOf != null) {
                i = valueOf.intValue();
            }
        }
        return b2 - (i / 2);
    }

    public final void f0(DynamicVisibility dynamicVisibility) {
        long j;
        kg8.c("PhotoGoogleLensSection", 3, new c(dynamicVisibility));
        cla<PageArch, PageViewModel> cla = this.f13946a;
        boolean areEqual = Intrinsics.areEqual(((PhotoViewModel) cla.B0()).S().f0.getValue(), Boolean.TRUE);
        COUISpringAnimation cOUISpringAnimation = this.j;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        boolean z = true;
        if (!j7l.a(dynamicVisibility) || ((PhotoFragment) cla.w1()).i2()) {
            View view = this.d;
            if (view == null || view.isShown()) {
                z = false;
            }
            if (z) {
                dynamicVisibility = DynamicVisibility.HIDE_IMMEDIATELY;
                kg8.c("PhotoGoogleLensSection", 3, d.INSTANCE);
            }
            if (dynamicVisibility != DynamicVisibility.HIDE_IMMEDIATELY || areEqual) {
                View view2 = this.d;
                if (view2 != null) {
                    c0(view2, false);
                    return;
                }
                return;
            }
            View view3 = this.d;
            if (view3 != null) {
                view3.setVisibility(4);
            }
            View view4 = this.d;
            if (view4 != null) {
                view4.setAlpha(0.0f);
            }
        } else if (dynamicVisibility != DynamicVisibility.SHOW_IMMEDIATELY || areEqual) {
            if (areEqual) {
                j = 350;
            } else {
                j = 0;
            }
            View view5 = this.d;
            if (view5 != null) {
                view5.postDelayed(new v3o(1, this, view5), j);
            }
        } else {
            View view6 = this.d;
            if (view6 != null) {
                view6.setVisibility(0);
            }
            View view7 = this.d;
            if (view7 != null) {
                view7.setAlpha(1.0f);
            }
        }
    }
}
