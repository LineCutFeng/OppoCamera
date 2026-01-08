package com.oplus.gallery.basebiz.widget.scroller;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import com.oplus.aiunit.vision.a21;
import com.oplus.aiunit.vision.bnn;
import com.oplus.aiunit.vision.cnn;
import com.oplus.aiunit.vision.kf8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ski;
import com.oplus.aiunit.vision.sye;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.widget.BlurButtonWrapperView;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FastScrollerButtonView.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010E\u001a\u00020D\u0012\n\b\u0002\u0010G\u001a\u0004\u0018\u00010F\u0012\b\b\u0002\u0010H\u001a\u00020\u0002¢\u0006\u0004\bI\u0010JJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\n\u001a\u00020\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002R\u001b\u0010\u0011\u001a\u00020\f8VX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00128BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR6\u0010'\u001a\u0016\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R0\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0004\u0018\u00010(8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0002¢\u0006\f\n\u0004\b1\u0010\u000e\u001a\u0004\b2\u00103R\u001b\u00107\u001a\u0002008BX\u0002¢\u0006\f\n\u0004\b5\u0010\u000e\u001a\u0004\b6\u00103R\u001b\u0010;\u001a\u00020 8BX\u0002¢\u0006\f\n\u0004\b8\u0010\u000e\u001a\u0004\b9\u0010:R*\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010<8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B¨\u0006K"}, d2 = {"Lcom/oplus/gallery/basebiz/widget/scroller/FastScrollerButtonView;", "Lcom/oplus/gallery/basebiz/widget/scroller/BaseFastScrollerView;", "", "visibility", "", "setVisibilityWithoutAnimation", "", NotificationCompat.CATEGORY_MESSAGE, "setMessage", "setMessageVisibility", "getScrollerImgAreaWidth", "setThumbViewMessageViewVisibility", "Lcom/oplus/gallery/basebiz/widget/BlurButtonWrapperView;", "d", "Lkotlin/Lazy;", "getScrollerImgView", "()Lcom/oplus/gallery/basebiz/widget/BlurButtonWrapperView;", "scrollerImgView", "Landroid/widget/TextView;", "e", "getScrollerMsgView", "()Landroid/widget/TextView;", "scrollerMsgView", "", "f", "Z", "getScrollerWithMessageEnable", "()Z", "setScrollerWithMessageEnable", "(Z)V", "scrollerWithMessageEnable", "Lkotlin/Function2;", "", "g", "Lkotlin/jvm/functions/Function2;", "getScrollerMessageObtain", "()Lkotlin/jvm/functions/Function2;", "setScrollerMessageObtain", "(Lkotlin/jvm/functions/Function2;)V", "scrollerMessageObtain", "Lkotlin/Function1;", "h", "Lkotlin/jvm/functions/Function1;", "getOnPressedListener", "()Lkotlin/jvm/functions/Function1;", "setOnPressedListener", "(Lkotlin/jvm/functions/Function1;)V", "onPressedListener", "Landroid/animation/AnimatorSet;", "i", "getScrollerAnimatorSet", "()Landroid/animation/AnimatorSet;", "scrollerAnimatorSet", "j", "getReverseScrollerAnimatorSet", "reverseScrollerAnimatorSet", "l", "getScrollMsgTvBgCornerRadius", "()F", "scrollMsgTvBgCornerRadius", "Lkotlin/Function0;", "m", "Lkotlin/jvm/functions/Function0;", "getOnHide", "()Lkotlin/jvm/functions/Function0;", "setOnHide", "(Lkotlin/jvm/functions/Function0;)V", "onHide", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nFastScrollerButtonView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FastScrollerButtonView.kt\ncom/oplus/gallery/basebiz/widget/scroller/FastScrollerButtonView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,253:1\n260#2:254\n260#2:255\n260#2:256\n379#2,2:257\n392#2,2:259\n*S KotlinDebug\n*F\n+ 1 FastScrollerButtonView.kt\ncom/oplus/gallery/basebiz/widget/scroller/FastScrollerButtonView\n*L\n122#1:254\n129#1:255\n174#1:256\n203#1:257,2\n203#1:259,2\n*E\n"})
/* loaded from: classes8.dex */
public final class FastScrollerButtonView extends BaseFastScrollerView {
    public static final PathInterpolator n = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    public cnn c;
    public final Lazy d;
    public final Lazy e;
    public boolean f;
    public Function2<? super Float, ? super Float, String> g;
    public Function1<? super Boolean, Unit> h;
    public final Lazy i;
    public final Lazy j;
    public final float k;
    public final Lazy l;
    public Function0<Unit> m;

    /* compiled from: FastScrollerButtonView.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<AnimatorSet> {
        final /* synthetic */ FastScrollerButtonView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(FastScrollerButtonView fastScrollerButtonView) {
            super(0);
            this.this$0 = fastScrollerButtonView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AnimatorSet invoke() {
            FastScrollerButtonView.d(this.this$0);
            ArrayList arrayList = new ArrayList();
            FastScrollerButtonView fastScrollerButtonView = this.this$0;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScrollerButtonView.getScrollerImgView(), FrameLayout.SCALE_X, 1.36f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(ofFloat, "ofFloat(...)");
            FastScrollerButtonView.c(fastScrollerButtonView, ofFloat);
            arrayList.add(ofFloat);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScrollerButtonView.getScrollerImgView(), FrameLayout.SCALE_Y, 1.27f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(ofFloat2, "ofFloat(...)");
            FastScrollerButtonView.c(fastScrollerButtonView, ofFloat2);
            arrayList.add(ofFloat2);
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(fastScrollerButtonView.getScrollerImgView(), FrameLayout.TRANSLATION_X, fastScrollerButtonView.k, 0.0f);
            Intrinsics.checkNotNullExpressionValue(ofFloat3, "ofFloat(...)");
            FastScrollerButtonView.c(fastScrollerButtonView, ofFloat3);
            arrayList.add(ofFloat3);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            return animatorSet;
        }
    }

    /* compiled from: FastScrollerButtonView.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Float> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf((float) this.$context.getResources().getDimensionPixelSize(R$dimen.common_fast_scroll_msg_tv_bg_radius));
        }
    }

    /* compiled from: FastScrollerButtonView.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<AnimatorSet> {
        final /* synthetic */ FastScrollerButtonView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(FastScrollerButtonView fastScrollerButtonView) {
            super(0);
            this.this$0 = fastScrollerButtonView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AnimatorSet invoke() {
            FastScrollerButtonView.d(this.this$0);
            ArrayList arrayList = new ArrayList();
            FastScrollerButtonView fastScrollerButtonView = this.this$0;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScrollerButtonView.getScrollerImgView(), FrameLayout.SCALE_X, 1.0f, 1.36f);
            Intrinsics.checkNotNullExpressionValue(ofFloat, "ofFloat(...)");
            FastScrollerButtonView.c(fastScrollerButtonView, ofFloat);
            arrayList.add(ofFloat);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScrollerButtonView.getScrollerImgView(), FrameLayout.SCALE_Y, 1.0f, 1.27f);
            Intrinsics.checkNotNullExpressionValue(ofFloat2, "ofFloat(...)");
            FastScrollerButtonView.c(fastScrollerButtonView, ofFloat2);
            arrayList.add(ofFloat2);
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(fastScrollerButtonView.getScrollerImgView(), FrameLayout.TRANSLATION_X, 0.0f, fastScrollerButtonView.k);
            Intrinsics.checkNotNullExpressionValue(ofFloat3, "ofFloat(...)");
            FastScrollerButtonView.c(fastScrollerButtonView, ofFloat3);
            arrayList.add(ofFloat3);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            return animatorSet;
        }
    }

    /* compiled from: FastScrollerButtonView.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<BlurButtonWrapperView> {
        final /* synthetic */ FastScrollerButtonView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(FastScrollerButtonView fastScrollerButtonView) {
            super(0);
            this.this$0 = fastScrollerButtonView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final BlurButtonWrapperView invoke() {
            return (BlurButtonWrapperView) this.this$0.findViewById(R$id.full_screen_fast_scroller_blur_view);
        }
    }

    /* compiled from: FastScrollerButtonView.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<TextView> {
        final /* synthetic */ FastScrollerButtonView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(FastScrollerButtonView fastScrollerButtonView) {
            super(0);
            this.this$0 = fastScrollerButtonView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R$id.full_screen_fast_scroller_msg);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FastScrollerButtonView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void c(FastScrollerButtonView fastScrollerButtonView, ObjectAnimator objectAnimator) {
        objectAnimator.setInterpolator(n);
        objectAnimator.setDuration(500L);
    }

    public static final void d(FastScrollerButtonView fastScrollerButtonView) {
        fastScrollerButtonView.getScrollerImgView().setPivotX((float) (fastScrollerButtonView.getScrollerImgView().getWidth() / 2));
        fastScrollerButtonView.getScrollerImgView().setPivotY((float) (fastScrollerButtonView.getScrollerImgView().getHeight() / 2));
    }

    private final AnimatorSet getReverseScrollerAnimatorSet() {
        return (AnimatorSet) this.j.getValue();
    }

    private final float getScrollMsgTvBgCornerRadius() {
        return ((Number) this.l.getValue()).floatValue();
    }

    private final AnimatorSet getScrollerAnimatorSet() {
        return (AnimatorSet) this.i.getValue();
    }

    private final TextView getScrollerMsgView() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final void setThumbViewMessageViewVisibility(int i) {
        if (i == 0) {
            if (!e()) {
                setMessageVisibility(0);
            }
        } else if (e()) {
            setMessageVisibility(i);
        }
    }

    @Override // com.oplus.gallery.basebiz.widget.scroller.BaseFastScrollerView
    public final void a(int i) {
        ViewPropertyAnimator animate;
        Function0<Unit> function0;
        super.a(i);
        if (!(i == 0 || (function0 = this.m) == null)) {
            function0.invoke();
        }
        cnn cnn = this.c;
        if (cnn != null && (animate = cnn.f2916a.animate()) != null) {
            animate.cancel();
        }
    }

    @Override // com.oplus.gallery.basebiz.widget.scroller.BaseFastScrollerView
    public final void b(boolean z) {
        Function1<? super Boolean, Unit> function1 = this.h;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(!z));
        }
        if (z) {
            getScrollerAnimatorSet().cancel();
            getReverseScrollerAnimatorSet().start();
            return;
        }
        getReverseScrollerAnimatorSet().cancel();
        getScrollerAnimatorSet().start();
    }

    public final boolean e() {
        if (getScrollerMsgView().getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void f() {
        boolean z;
        View view;
        float f;
        float f2;
        Object obj;
        Unit unit;
        String invoke;
        if (this.f) {
            boolean z2 = true;
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && e()) {
                ViewParent parent = getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                } else {
                    view = null;
                }
                if (view != null) {
                    if (ResourceUtils.e(getContext())) {
                        f2 = (float) view.getLeft();
                        f = view.getTranslationX();
                    } else {
                        f2 = (float) (view.getRight() - getScrollerImgAreaWidth());
                        f = getTranslationX();
                    }
                    float f3 = f + f2;
                    float translationY = getTranslationY() + ((float) (getHeight() + view.getTop()));
                    try {
                        Result.Companion companion = Result.Companion;
                        Function2<? super Float, ? super Float, String> function2 = this.g;
                        if (function2 == null || (invoke = function2.invoke(Float.valueOf(f3), Float.valueOf(translationY))) == null) {
                            unit = null;
                        } else {
                            if (invoke.length() <= 0) {
                                z2 = false;
                            }
                            if (z2) {
                                setMessage(invoke);
                            }
                            unit = Unit.INSTANCE;
                        }
                        obj = Result.m99constructorimpl(unit);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                    if (r0 != null) {
                        kg8.s("FastScrollerButtonView", 3, r0, null, 8);
                    }
                    Result.m98boximpl(obj);
                }
            }
        }
    }

    public final Function0<Unit> getOnHide() {
        return this.m;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>, kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> */
    public final Function1<Boolean, Unit> getOnPressedListener() {
        return this.h;
    }

    public final int getScrollerImgAreaWidth() {
        int i;
        ViewGroup.LayoutParams layoutParams = getScrollerImgView().getLayoutParams();
        int i2 = 0;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            i = MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams);
        } else {
            i = 0;
        }
        int width = getScrollerImgView().getWidth() + i;
        ViewGroup.LayoutParams layoutParams2 = getScrollerImgView().getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            i2 = MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams) layoutParams2);
        }
        return width + i2;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function2<? super java.lang.Float, ? super java.lang.Float, java.lang.String>, kotlin.jvm.functions.Function2<java.lang.Float, java.lang.Float, java.lang.String> */
    public final Function2<Float, Float, String> getScrollerMessageObtain() {
        return this.g;
    }

    public final boolean getScrollerWithMessageEnable() {
        return this.f;
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getScrollerAnimatorSet().cancel();
        getReverseScrollerAnimatorSet().cancel();
        this.m = null;
        this.g = null;
    }

    @Override // com.oplus.gallery.basebiz.widget.scroller.BaseFastScrollerView, com.oplus.aiunit.vision.dq5
    public final void onTouch(MotionEvent motionEvent) {
        if (motionEvent != null) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action != 3) {
                            return;
                        }
                    } else if (this.f) {
                        if (!e()) {
                            setThumbViewMessageViewVisibility(0);
                        }
                        f();
                        return;
                    } else {
                        return;
                    }
                }
                setThumbViewMessageViewVisibility(8);
            } else if (this.f) {
                setThumbViewMessageViewVisibility(0);
                f();
            }
        }
    }

    public final void setMessage(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        if (getScrollerMsgView().getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && !getScrollerMsgView().getText().equals(str)) {
            getScrollerMsgView().setText(str);
        }
    }

    public final void setMessageVisibility(int i) {
        int i2;
        boolean z;
        long j;
        boolean z2;
        long j2;
        if (this.c == null) {
            cnn cnn = new cnn(getScrollerMsgView(), BaseFastScrollerView.b, 350L);
            cnn.g = true;
            cnn.h = Float.valueOf(getScrollMsgTvBgCornerRadius());
            cnn.i = Integer.valueOf(R$color.base_white);
            this.c = cnn;
        }
        cnn cnn2 = this.c;
        if (cnn2 != null) {
            if (i == 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            if (CollectionsKt.listOf((Object[]) new Integer[]{0, 4, 8}).contains(Integer.valueOf(i2))) {
                TimeInterpolator timeInterpolator = cnn2.b;
                Long l = cnn2.c;
                View view = cnn2.f2916a;
                if (i2 == 0) {
                    if (view.getVisibility() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2 || cnn2.d != 0) {
                        if (cnn2.d != 0 && cnn2.f) {
                            ViewPropertyAnimator animate = view.animate();
                            if (animate != null) {
                                animate.cancel();
                            }
                            view.setVisibility(0);
                            cnn2.f = false;
                        }
                        cnn2.d = 0;
                        view.setVisibility(0);
                        if (cnn2.g) {
                            cnn2.a(0.0f);
                        } else {
                            view.setAlpha(0.0f);
                        }
                        ViewPropertyAnimator animate2 = view.animate();
                        if (animate2 != null) {
                            if (cnn2.g) {
                                cnn2.a(1.0f);
                            } else {
                                view.setAlpha(1.0f);
                            }
                            if (l != null) {
                                j2 = l.longValue();
                            } else {
                                j2 = 400;
                            }
                            animate2.setDuration(j2);
                            if (timeInterpolator == null) {
                                timeInterpolator = cnn.j;
                            }
                            animate2.setInterpolator(timeInterpolator);
                            animate2.withStartAction(new kf8(cnn2, 1));
                            animate2.withEndAction(new sye(cnn2, 1));
                            animate2.setUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.ann
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    cnn cnn3 = cnn.this;
                                    Intrinsics.checkNotNullParameter(cnn3, "this$0");
                                    Intrinsics.checkNotNullParameter(valueAnimator, "anim");
                                    if (cnn3.g) {
                                        Object animatedValue = valueAnimator.getAnimatedValue();
                                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                        cnn3.a(((Float) animatedValue).floatValue());
                                    }
                                }
                            });
                            animate2.start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (view.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || cnn2.d == 0) {
                    if (cnn2.d == 0 && cnn2.e) {
                        ViewPropertyAnimator animate3 = view.animate();
                        if (animate3 != null) {
                            animate3.cancel();
                        }
                        view.setVisibility(i2);
                        cnn2.e = false;
                    }
                    cnn2.d = i2;
                    ViewPropertyAnimator animate4 = view.animate();
                    if (animate4 != null) {
                        if (cnn2.g) {
                            cnn2.a(0.0f);
                        } else {
                            animate4.alpha(0.0f);
                        }
                        if (l != null) {
                            j = l.longValue();
                        } else {
                            j = 200;
                        }
                        animate4.setDuration(j);
                        if (timeInterpolator == null) {
                            timeInterpolator = cnn.k;
                        }
                        animate4.setInterpolator(timeInterpolator);
                        animate4.withStartAction(new ski(cnn2, 1));
                        animate4.withEndAction(new a21(cnn2, 3));
                        animate4.setUpdateListener(new bnn(cnn2, 0));
                        animate4.start();
                    }
                }
            }
        }
    }

    public final void setOnHide(Function0<Unit> function0) {
        this.m = function0;
    }

    public final void setOnPressedListener(Function1<? super Boolean, Unit> function1) {
        this.h = function1;
    }

    public final void setScrollerMessageObtain(Function2<? super Float, ? super Float, String> function2) {
        this.g = function2;
    }

    public final void setScrollerWithMessageEnable(boolean z) {
        this.f = z;
    }

    @Override // com.oplus.gallery.basebiz.widget.scroller.BaseFastScrollerView
    public void setVisibilityWithoutAnimation(int i) {
        ViewPropertyAnimator animate;
        Function0<Unit> function0;
        super.setVisibility(i);
        if (!(i == 0 || (function0 = this.m) == null)) {
            function0.invoke();
        }
        cnn cnn = this.c;
        if (cnn != null && (animate = cnn.f2916a.animate()) != null) {
            animate.cancel();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FastScrollerButtonView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.gallery.basebiz.widget.scroller.BaseFastScrollerView
    public BlurButtonWrapperView getScrollerImgView() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BlurButtonWrapperView) value;
    }

    public /* synthetic */ FastScrollerButtonView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FastScrollerButtonView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LazyKt.lazy(new d(this));
        this.e = LazyKt.lazy(new e(this));
        this.i = LazyKt.lazy(new c(this));
        this.j = LazyKt.lazy(new a(this));
        this.k = -((float) context.getResources().getDimensionPixelSize(R$dimen.common_full_screen_scroller_translation_x));
        this.l = LazyKt.lazy(new b(context));
        LayoutInflater.from(context).inflate(R$layout.common_full_screen_scroller_layout, (ViewGroup) this, true);
    }
}
