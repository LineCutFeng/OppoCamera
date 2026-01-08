package com.oplus.gallery.photo_page.ui.section.supertext;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import androidx.core.graphics.ColorUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.oplus.aiunit.vision.amn;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.j7l;
import com.oplus.aiunit.vision.jj5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nj3;
import com.oplus.aiunit.vision.rc8;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zrf;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.ui.DynamicVisibility;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.c;
import com.oplus.gallery.photo_page.ui.section.supertext.TextOcrComponent;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.q;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: TextOcrComponent.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/supertext/TextOcrComponent;", "Landroidx/lifecycle/LifecycleOwner;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTextOcrComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextOcrComponent.kt\ncom/oplus/gallery/photo_page/ui/section/supertext/TextOcrComponent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,485:1\n1#2:486\n53#3:487\n55#3:491\n50#4:488\n55#4:490\n107#5:489\n*S KotlinDebug\n*F\n+ 1 TextOcrComponent.kt\ncom/oplus/gallery/photo_page/ui/section/supertext/TextOcrComponent\n*L\n252#1:487\n252#1:491\n252#1:488\n252#1:490\n252#1:489\n*E\n"})
/* loaded from: classes9.dex */
public final class TextOcrComponent implements LifecycleOwner {

    /* renamed from: a  reason: collision with root package name */
    public final cla<PhotoFragment, PhotoViewModel> f14479a;
    public View b;
    public final c.k d;
    public rc8 e;
    public COUISpringAnimation g;
    public zrf h;
    public final Lazy c = LazyKt.lazy(new d(this));
    public final Lazy f = LazyKt.lazy(new b(this));

    /* compiled from: TextOcrComponent.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $extBottomPadding;
        final /* synthetic */ int $marginEnd;
        final /* synthetic */ TextOcrComponent this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, TextOcrComponent textOcrComponent, int i2) {
            super(0);
            this.$marginEnd = i;
            this.this$0 = textOcrComponent;
            this.$extBottomPadding = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[adaptScreen], end:" + this.$marginEnd + ", defaultBottomMargin:" + this.this$0.d() + ", extBottomPadding:" + this.$extBottomPadding;
        }
    }

    /* compiled from: TextOcrComponent.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Flow<? extends jj5>> {
        final /* synthetic */ TextOcrComponent this$0;

        /* compiled from: TextOcrComponent.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function2<jj5, jj5, Boolean> {
            public static final a INSTANCE = new a();

            public a() {
                super(2);
            }

            public final Boolean invoke(jj5 jj5, jj5 jj52) {
                PhotoItemViewData photoItemViewData;
                PhotoItemViewData photoItemViewData2;
                Integer num = null;
                Integer valueOf = (jj52 == null || (photoItemViewData2 = jj52.b) == null) ? null : Integer.valueOf(photoItemViewData2.i);
                if (!(jj52 == null || (photoItemViewData = jj52.f5920a) == null)) {
                    num = Integer.valueOf(photoItemViewData.i);
                }
                return Boolean.valueOf(Intrinsics.areEqual(valueOf, num));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(TextOcrComponent textOcrComponent) {
            super(0);
            this.this$0 = textOcrComponent;
        }

        /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.jj5>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Flow<? extends jj5> invoke() {
            return FlowKt.distinctUntilChanged(e7j.c(this.this$0.f14479a.B0().H()), a.INSTANCE);
        }
    }

    /* compiled from: TextOcrComponent.kt */
    /* loaded from: classes9.dex */
    public static final class c implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14482a;

        public c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14482a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14482a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14482a;
        }

        public final int hashCode() {
            return this.f14482a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14482a.invoke(obj);
        }
    }

    /* compiled from: TextOcrComponent.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        final /* synthetic */ TextOcrComponent this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(TextOcrComponent textOcrComponent) {
            super(0);
            this.this$0 = textOcrComponent;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context;
            Resources resources;
            View view = this.this$0.b;
            if (view == null || (context = view.getContext()) == null || (resources = context.getResources()) == null) {
                return null;
            }
            return Integer.valueOf(resources.getDimensionPixelSize(R$dimen.photopage_text_ocr_height));
        }
    }

    /* compiled from: TextOcrComponent.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ DynamicVisibility $dynamicVisibility;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(DynamicVisibility dynamicVisibility) {
            super(0);
            this.$dynamicVisibility = dynamicVisibility;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateTextOcrViewVisibility: dynamicVisibility = " + this.$dynamicVisibility.name();
        }
    }

    /* compiled from: TextOcrComponent.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateTextOcrViewVisibility: textOcrView isShown = false, unsupported HIDE animation.";
        }
    }

    public TextOcrComponent(cla<PhotoFragment, PhotoViewModel> cla) {
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        this.f14479a = cla;
        this.d = new c.k(cla.B0());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00a5, code lost:
        if (r6 == false) goto L_0x00a7;
     */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x00ca A[EDGE_INSN: B:85:0x00ca->B:62:0x00ca ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void e(com.oplus.gallery.photo_page.ui.section.supertext.TextOcrComponent r4, com.oplus.aiunit.vision.rc8 r5, boolean r6, int r7) {
        /*
        // Method dump skipped, instructions count: 286
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.supertext.TextOcrComponent.e(com.oplus.gallery.photo_page.ui.section.supertext.TextOcrComponent, com.oplus.aiunit.vision.rc8, boolean, int):void");
    }

    public final void a(View view) {
        int i;
        boolean z;
        boolean z2;
        Context context = view.getContext();
        boolean e2 = ResourceUtils.e(view.getContext());
        boolean z3 = true;
        cla<PhotoFragment, PhotoViewModel> cla = this.f14479a;
        if (e2) {
            i = cla.w1().O0(true);
        } else {
            i = cla.w1().k1(true);
        }
        int dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(R$dimen.photopage_text_ocr_margin_end) + i;
        PhotoItemViewData f2 = e7j.f(cla.B0().H());
        int i2 = 0;
        if (f2 == null || !f2.n()) {
            z = false;
        } else {
            z = true;
        }
        PhotoInputArgumentsViewModel.c value = cla.B0().J().n.getValue();
        if (value == null || !value.v) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 || !cla.B0().S().c0.getValue().booleanValue()) {
            if (z) {
                PhotoInputArgumentsViewModel.c value2 = cla.B0().J().n.getValue();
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
            i2 = q.c(cla.B0().S());
        }
        zln.r(view, 0, 0, dimensionPixelSize, d() + i2, 3);
        kg8.c("TextOcrComponent", 3, new a(dimensionPixelSize, this, i2));
    }

    public final void b() {
        Float f2;
        zrf zrf = this.f14479a.B0().S().f.b.getValue().e;
        if (!Intrinsics.areEqual(zrf, this.h)) {
            this.h = zrf;
            View view = this.b;
            if (view != null) {
                int color = view.getContext().getColor(zrf.f13111a);
                int color2 = view.getContext().getColor(zrf.d);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(color);
                gradientDrawable.setStroke(1, color2);
                Integer num = (Integer) this.c.getValue();
                ImageView imageView = null;
                if (num != null) {
                    f2 = Float.valueOf(((float) num.intValue()) / 2.0f);
                } else {
                    f2 = null;
                }
                if (f2 != null) {
                    gradientDrawable.setCornerRadius(f2.floatValue());
                }
                view.setBackground(gradientDrawable);
                ShadowUtils.clearShadow(view);
                int color3 = view.getContext().getColor(zrf.b);
                amn.b(view);
                amn.a(color3, view);
                if (view instanceof ImageView) {
                    imageView = (ImageView) view;
                }
                if (imageView != null) {
                    imageView.setImageTintList(ColorStateList.valueOf(ColorUtils.setAlphaComponent(imageView.getContext().getColor(zrf.c), 255)));
                }
            }
        }
    }

    public final void c(View view, boolean z) {
        float f2;
        float f3;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        if (z) {
            f3 = 0.3f;
        } else {
            f3 = 0.25f;
        }
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(view, COUIDynamicAnimation.ALPHA);
        cOUISpringAnimation.setStartVelocity(0.0f);
        COUISpringForce bounce = new COUISpringForce().setBounce(0.0f);
        bounce.setResponse(f3);
        bounce.setFinalPosition(f2);
        cOUISpringAnimation.setSpring(bounce);
        cOUISpringAnimation.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener(z, this) { // from class: com.oplus.aiunit.vision.nwl

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ boolean f7817a;
            public final /* synthetic */ TextOcrComponent b;

            {
                this.f7817a = r1;
                this.b = r2;
            }

            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f4, float f5) {
                View view2;
                TextOcrComponent textOcrComponent = this.b;
                Intrinsics.checkNotNullParameter(textOcrComponent, "this$0");
                if (!this.f7817a && (view2 = textOcrComponent.b) != null) {
                    view2.setVisibility(4);
                }
            }
        });
        cOUISpringAnimation.start();
        this.g = cOUISpringAnimation;
    }

    public final int d() {
        boolean z;
        int b2 = q.b(this.f14479a.B0().S());
        View view = this.b;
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
                valueOf = (Integer) this.c.getValue();
            }
            if (valueOf != null) {
                i = valueOf.intValue();
            }
        }
        return b2 - (i / 2);
    }

    public final void f(DynamicVisibility dynamicVisibility) {
        long j;
        kg8.c("TextOcrComponent", 3, new e(dynamicVisibility));
        cla<PhotoFragment, PhotoViewModel> cla = this.f14479a;
        boolean areEqual = Intrinsics.areEqual(cla.B0().S().f0.getValue(), Boolean.TRUE);
        COUISpringAnimation cOUISpringAnimation = this.g;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        boolean z = true;
        if (!j7l.a(dynamicVisibility) || cla.w1().i2()) {
            View view = this.b;
            if (view == null || view.isShown()) {
                z = false;
            }
            if (z) {
                dynamicVisibility = DynamicVisibility.HIDE_IMMEDIATELY;
                kg8.c("TextOcrComponent", 3, f.INSTANCE);
            }
            if (dynamicVisibility != DynamicVisibility.HIDE_IMMEDIATELY || areEqual) {
                View view2 = this.b;
                if (view2 != null) {
                    c(view2, false);
                    return;
                }
                return;
            }
            View view3 = this.b;
            if (view3 != null) {
                view3.setVisibility(4);
            }
            View view4 = this.b;
            if (view4 != null) {
                view4.setAlpha(0.0f);
            }
        } else if (dynamicVisibility != DynamicVisibility.SHOW_IMMEDIATELY || areEqual) {
            if (areEqual) {
                j = 350;
            } else {
                j = 0;
            }
            View view5 = this.b;
            if (view5 != null) {
                view5.postDelayed(new nj3(1, this, view5), j);
            }
        } else {
            View view6 = this.b;
            if (view6 != null) {
                view6.setVisibility(0);
            }
            View view7 = this.b;
            if (view7 != null) {
                view7.setAlpha(1.0f);
            }
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.f14479a.d();
    }
}
