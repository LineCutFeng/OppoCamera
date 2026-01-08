package com.oplus.gallery.photoeditor.widget.layout;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.aiunit.vision.bok;
import com.oplus.aiunit.vision.eok;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nd6;
import com.oplus.aiunit.vision.ozl;
import com.oplus.aiunit.vision.p01;
import com.oplus.aiunit.vision.qim;
import com.oplus.aiunit.vision.rim;
import com.oplus.aiunit.vision.t3o;
import com.oplus.aiunit.vision.vx0;
import com.oplus.aiunit.vision.vzl;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.foundation.ui.R$raw;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.widget.layout.TransformCapsuleStateView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransformCapsuleStateView.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0001?B\u001d\b\u0007\u0012\u0006\u0010:\u001a\u000209\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;¢\u0006\u0004\b=\u0010>J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u001b\u0010\u000b\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\f8DX\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0018\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\b\u001a\u0004\b\u0017\u0010\u0014R\u001b\u0010\u001d\u001a\u00020\u00198DX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\b\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010 \u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\b\u001a\u0004\b\u001f\u0010\nR\u001b\u0010#\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b!\u0010\b\u001a\u0004\b\"\u0010\u000fR\u001b\u0010&\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b$\u0010\b\u001a\u0004\b%\u0010\u0014R\u001b\u0010)\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b'\u0010\b\u001a\u0004\b(\u0010\u001cR\u001b\u0010.\u001a\u00020*8BX\u0002¢\u0006\f\n\u0004\b+\u0010\b\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0002¢\u0006\f\n\u0004\b0\u0010\b\u001a\u0004\b1\u00102R\u0017\u00108\u001a\b\u0012\u0004\u0012\u000205048F¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006@"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/layout/TransformCapsuleStateView;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnClickListener;", "listener", "", "setActionNextClickListener", "Landroid/view/View;", com.baidu.mapauto.auth.net.a.b, "Lkotlin/Lazy;", "getViewBeforeTransform", "()Landroid/view/View;", "viewBeforeTransform", "Lcom/oplus/anim/EffectiveAnimationView;", "b", "getLoadingView", "()Lcom/oplus/anim/EffectiveAnimationView;", "loadingView", "Lcom/oplus/gallery/photoeditor/widget/layout/CapsuleTitleView;", "c", "getTvCurrentTitle", "()Lcom/oplus/gallery/photoeditor/widget/layout/CapsuleTitleView;", "tvCurrentTitle", "d", "getTvNextTitle", "tvNextTitle", "Landroid/widget/TextView;", "e", "getTvActionCancel", "()Landroid/widget/TextView;", "tvActionCancel", "f", "getViewAfterTransform", "viewAfterTransform", "g", "getTransformLoadingView", "transformLoadingView", "h", "getTvTransformTitle", "tvTransformTitle", "i", "getTvTransformSubTitle", "tvTransformSubTitle", "Landroidx/constraintlayout/widget/ConstraintLayout;", "j", "getCapsuleContentCard", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "capsuleContentCard", "Landroidx/constraintlayout/motion/widget/MotionLayout;", "k", "getMotionLayout", "()Landroidx/constraintlayout/motion/widget/MotionLayout;", "motionLayout", "Landroidx/lifecycle/LiveData;", "Lcom/oplus/gallery/photoeditor/widget/layout/TransformCapsuleStateView$CapsuleTransformState;", "getCapsuleStateLiveData", "()Landroidx/lifecycle/LiveData;", "capsuleStateLiveData", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "CapsuleTransformState", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTransformCapsuleStateView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformCapsuleStateView.kt\ncom/oplus/gallery/photoeditor/widget/layout/TransformCapsuleStateView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,521:1\n260#2:522\n260#2:523\n*S KotlinDebug\n*F\n+ 1 TransformCapsuleStateView.kt\ncom/oplus/gallery/photoeditor/widget/layout/TransformCapsuleStateView\n*L\n236#1:522\n276#1:523\n*E\n"})
/* loaded from: classes10.dex */
public class TransformCapsuleStateView extends FrameLayout {
    public static final /* synthetic */ int x = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f15173a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public TransformCapsuleStateView$createAndStartTransform$2 l;
    public ObjectAnimator m;
    public COUISpringAnimation n;
    public COUISpringAnimation o;
    public COUISpringAnimation p;
    public COUISpringAnimation q;
    public p01 r;
    public qim s;
    public rim t;
    public String u;
    public String v;
    public final MutableLiveData<CapsuleTransformState> w;

    /* compiled from: TransformCapsuleStateView.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/layout/TransformCapsuleStateView$CapsuleTransformState;", "", "(Ljava/lang/String;I)V", "VISIBLE", "INVISIBLE", "START", "END", "IDLE", "DETECTED", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class CapsuleTransformState extends Enum<CapsuleTransformState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CapsuleTransformState[] $VALUES;
        public static final CapsuleTransformState VISIBLE = new CapsuleTransformState("VISIBLE", 0);
        public static final CapsuleTransformState INVISIBLE = new CapsuleTransformState("INVISIBLE", 1);
        public static final CapsuleTransformState START = new CapsuleTransformState("START", 2);
        public static final CapsuleTransformState END = new CapsuleTransformState("END", 3);
        public static final CapsuleTransformState IDLE = new CapsuleTransformState("IDLE", 4);
        public static final CapsuleTransformState DETECTED = new CapsuleTransformState("DETECTED", 5);

        private static final /* synthetic */ CapsuleTransformState[] $values() {
            return new CapsuleTransformState[]{VISIBLE, INVISIBLE, START, END, IDLE, DETECTED};
        }

        static {
            CapsuleTransformState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private CapsuleTransformState(String str, int i) {
        }

        public static EnumEntries<CapsuleTransformState> getEntries() {
            return $ENTRIES;
        }

        public static CapsuleTransformState valueOf(String str) {
            return (CapsuleTransformState) Enum.valueOf(CapsuleTransformState.class, str);
        }

        public static CapsuleTransformState[] values() {
            return (CapsuleTransformState[]) $VALUES.clone();
        }
    }

    /* compiled from: TransformCapsuleStateView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<ConstraintLayout> {
        final /* synthetic */ TransformCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(TransformCapsuleStateView transformCapsuleStateView) {
            super(0);
            this.this$0 = transformCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConstraintLayout invoke() {
            return (ConstraintLayout) this.this$0.findViewById(R$id.layout_capsule_content);
        }
    }

    /* compiled from: TransformCapsuleStateView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<EffectiveAnimationView> {
        final /* synthetic */ TransformCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(TransformCapsuleStateView transformCapsuleStateView) {
            super(0);
            this.this$0 = transformCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final EffectiveAnimationView invoke() {
            return (EffectiveAnimationView) this.this$0.findViewById(R$id.progress_capsule_state_loading_view);
        }
    }

    /* compiled from: TransformCapsuleStateView.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<MotionLayout> {
        final /* synthetic */ TransformCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(TransformCapsuleStateView transformCapsuleStateView) {
            super(0);
            this.this$0 = transformCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final MotionLayout invoke() {
            return (MotionLayout) this.this$0.findViewById(R$id.motion_layout);
        }
    }

    /* compiled from: TransformCapsuleStateView.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<EffectiveAnimationView> {
        final /* synthetic */ TransformCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(TransformCapsuleStateView transformCapsuleStateView) {
            super(0);
            this.this$0 = transformCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final EffectiveAnimationView invoke() {
            return (EffectiveAnimationView) this.this$0.findViewById(R$id.progress_transform_capsule_state_loading_view);
        }
    }

    /* compiled from: TransformCapsuleStateView.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<TextView> {
        final /* synthetic */ TransformCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(TransformCapsuleStateView transformCapsuleStateView) {
            super(0);
            this.this$0 = transformCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R$id.progress_capsule_tv_cancel);
        }
    }

    /* compiled from: TransformCapsuleStateView.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<CapsuleTitleView> {
        final /* synthetic */ TransformCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(TransformCapsuleStateView transformCapsuleStateView) {
            super(0);
            this.this$0 = transformCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final CapsuleTitleView invoke() {
            return (CapsuleTitleView) this.this$0.findViewById(R$id.progress_capsule_current_title);
        }
    }

    /* compiled from: TransformCapsuleStateView.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<CapsuleTitleView> {
        final /* synthetic */ TransformCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(TransformCapsuleStateView transformCapsuleStateView) {
            super(0);
            this.this$0 = transformCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final CapsuleTitleView invoke() {
            return (CapsuleTitleView) this.this$0.findViewById(R$id.progress_capsule_next_title);
        }
    }

    /* compiled from: TransformCapsuleStateView.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<TextView> {
        final /* synthetic */ TransformCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(TransformCapsuleStateView transformCapsuleStateView) {
            super(0);
            this.this$0 = transformCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R$id.progress_transform_capsule_tv_subtitle);
        }
    }

    /* compiled from: TransformCapsuleStateView.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<CapsuleTitleView> {
        final /* synthetic */ TransformCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(TransformCapsuleStateView transformCapsuleStateView) {
            super(0);
            this.this$0 = transformCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final CapsuleTitleView invoke() {
            return (CapsuleTitleView) this.this$0.findViewById(R$id.progress_transform_capsule_tv_title);
        }
    }

    /* compiled from: TransformCapsuleStateView.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<View> {
        final /* synthetic */ TransformCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(TransformCapsuleStateView transformCapsuleStateView) {
            super(0);
            this.this$0 = transformCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.findViewById(R$id.view_after_transform);
        }
    }

    /* compiled from: TransformCapsuleStateView.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<View> {
        final /* synthetic */ TransformCapsuleStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(TransformCapsuleStateView transformCapsuleStateView) {
            super(0);
            this.this$0 = transformCapsuleStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.findViewById(R$id.view_before_transform);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TransformCapsuleStateView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void a(TransformCapsuleStateView transformCapsuleStateView) {
        Intrinsics.checkNotNullParameter(transformCapsuleStateView, "this$0");
        transformCapsuleStateView.getTvNextTitle().setAlpha(0.0f);
        COUISpringAnimation cOUISpringAnimation = transformCapsuleStateView.o;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.start();
        }
        transformCapsuleStateView.getTvNextTitle().setVisibility(0);
    }

    public static void b(TransformCapsuleStateView transformCapsuleStateView, COUISpringAnimation cOUISpringAnimation) {
        Intrinsics.checkNotNullParameter(transformCapsuleStateView, "this$0");
        if (transformCapsuleStateView.getViewAfterTransform().isAttachedToWindow() && cOUISpringAnimation != null) {
            cOUISpringAnimation.start();
        }
        if (!transformCapsuleStateView.getTransformLoadingView().isAnimating()) {
            transformCapsuleStateView.getTransformLoadingView().playAnimation();
        }
        transformCapsuleStateView.getTvTransformTitle().c(transformCapsuleStateView.getViewAfterTransform().getWidth(), transformCapsuleStateView.u);
        transformCapsuleStateView.getTvTransformSubTitle().setText(transformCapsuleStateView.v);
    }

    public static void c(TransformCapsuleStateView transformCapsuleStateView) {
        Intrinsics.checkNotNullParameter(transformCapsuleStateView, "this$0");
        transformCapsuleStateView.getTvNextTitle().setAlpha(1.0f);
        COUISpringAnimation cOUISpringAnimation = transformCapsuleStateView.n;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.start();
        }
        transformCapsuleStateView.getTvCurrentTitle().setVisibility(0);
    }

    public static void d(TransformCapsuleStateView transformCapsuleStateView) {
        Intrinsics.checkNotNullParameter(transformCapsuleStateView, "this$0");
        transformCapsuleStateView.getMotionLayout().transitionToEnd();
    }

    public static void e(TransformCapsuleStateView transformCapsuleStateView) {
        Intrinsics.checkNotNullParameter(transformCapsuleStateView, "this$0");
        transformCapsuleStateView.getViewBeforeTransform().setVisibility(4);
        transformCapsuleStateView.getLoadingView().cancelAnimation();
    }

    /* access modifiers changed from: private */
    public final ConstraintLayout getCapsuleContentCard() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    private final MotionLayout getMotionLayout() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (MotionLayout) value;
    }

    private final EffectiveAnimationView getTransformLoadingView() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (EffectiveAnimationView) value;
    }

    private final CapsuleTitleView getTvCurrentTitle() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CapsuleTitleView) value;
    }

    private final CapsuleTitleView getTvNextTitle() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CapsuleTitleView) value;
    }

    private final TextView getTvTransformSubTitle() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final CapsuleTitleView getTvTransformTitle() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CapsuleTitleView) value;
    }

    private final View getViewAfterTransform() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final View getViewBeforeTransform() {
        Object value = this.f15173a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final void g() {
        View viewBeforeTransform = getViewBeforeTransform();
        COUIDynamicAnimation.ViewProperty viewProperty = COUIDynamicAnimation.ALPHA;
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(viewBeforeTransform, viewProperty, 0.0f);
        cOUISpringAnimation.getSpring().setStiffness(631.65f);
        cOUISpringAnimation.getSpring().setDampingRatio(1.0f);
        this.p = cOUISpringAnimation.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.oplus.aiunit.vision.ppm
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f2, float f3) {
                TransformCapsuleStateView.e(TransformCapsuleStateView.this);
            }
        });
        COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(getViewAfterTransform(), viewProperty, 1.0f);
        cOUISpringAnimation2.getSpring().setStiffness(438.65f);
        cOUISpringAnimation2.getSpring().setDampingRatio(1.0f);
        this.q = cOUISpringAnimation2;
        View viewAfterTransform = getViewAfterTransform();
        viewAfterTransform.setAlpha(0.0f);
        viewAfterTransform.setVisibility(0);
        this.l = new MotionLayout.TransitionListener(this) { // from class: com.oplus.gallery.photoeditor.widget.layout.TransformCapsuleStateView$createAndStartTransform$2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ TransformCapsuleStateView f15174a;

            {
                this.f15174a = r1;
            }

            @Override // androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
            public final void onTransitionCompleted(MotionLayout motionLayout, int i2) {
                TransformCapsuleStateView transformCapsuleStateView = this.f15174a;
                transformCapsuleStateView.w.postValue(TransformCapsuleStateView.CapsuleTransformState.END);
                transformCapsuleStateView.getCapsuleContentCard().post(new ozl(transformCapsuleStateView, 3));
            }

            @Override // androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
            public final void onTransitionStarted(MotionLayout motionLayout, int i2, int i3) {
                this.f15174a.w.postValue(TransformCapsuleStateView.CapsuleTransformState.START);
            }

            @Override // androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
            public final void onTransitionChange(MotionLayout motionLayout, int i2, int i3, float f2) {
            }

            @Override // androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
            public final void onTransitionTrigger(MotionLayout motionLayout, int i2, boolean z, float f2) {
            }
        };
        COUISpringAnimation cOUISpringAnimation3 = this.p;
        COUISpringAnimation cOUISpringAnimation4 = this.q;
        if (cOUISpringAnimation3 != null) {
            cOUISpringAnimation3.start();
        }
        p01 p01 = new p01(1, this, cOUISpringAnimation4);
        this.r = p01;
        postDelayed(p01, 150);
        getMotionLayout().setTransition(R$id.transform_capsule_transition);
        getMotionLayout().setTransitionListener(this.l);
        getMotionLayout().post(new t3o(this, 6));
    }

    public final LiveData<CapsuleTransformState> getCapsuleStateLiveData() {
        return this.w;
    }

    public final EffectiveAnimationView getLoadingView() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (EffectiveAnimationView) value;
    }

    public final TextView getTvActionCancel() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final void h() {
        boolean z;
        ObjectAnimator objectAnimator = this.m;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.m;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        boolean z2 = true;
        if (getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (getAlpha() != 0.0f) {
                z2 = false;
            }
            if (!z2) {
                getLoadingView().cancelAnimation();
                getTransformLoadingView().cancelAnimation();
                this.m = nd6.d(this, false, 0, 250, vx0.f11449a, new bok(this));
                return;
            }
        }
        kg8.b("TransformCapsuleStateView", 3, "[hide] view is already hidden");
    }

    public final void i() {
        getLoadingView().cancelAnimation();
        getTransformLoadingView().cancelAnimation();
        ObjectAnimator objectAnimator = this.m;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.m;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        getTvCurrentTitle().resetButtonState();
        getTvNextTitle().resetButtonState();
        getTvTransformTitle().resetButtonState();
        setVisibility(4);
        this.w.postValue(CapsuleTransformState.IDLE);
        j();
    }

    public final void j() {
        getMotionLayout().jumpToState(R$id.transform_capsule_scene_start);
        getTvNextTitle().setVisibility(4);
        getTvNextTitle().setAlpha(0.0f);
        getTvCurrentTitle().setVisibility(0);
        getTvCurrentTitle().setAlpha(1.0f);
        getViewBeforeTransform().setVisibility(0);
        getViewBeforeTransform().setAlpha(1.0f);
        getViewAfterTransform().setVisibility(8);
        getViewAfterTransform().setAlpha(0.0f);
    }

    public final void k() {
        boolean z;
        ObjectAnimator objectAnimator = this.m;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.m;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        boolean z2 = true;
        if (getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (getAlpha() != 1.0f) {
                z2 = false;
            }
            if (z2) {
                kg8.b("TransformCapsuleStateView", 3, "[show] view isShowing");
                return;
            }
        }
        setVisibility(0);
        this.m = nd6.d(this, true, 0, 300, vx0.f11449a, new eok(this, 2));
    }

    public final void l(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "analyzingCurrentText");
        Intrinsics.checkNotNullParameter(str2, "analyzingNextText");
        j();
        getLoadingView().playAnimation();
        getTvCurrentTitle().c(getViewBeforeTransform().getWidth(), str);
        getTvNextTitle().c(getViewBeforeTransform().getWidth(), str2);
        CapsuleTitleView tvCurrentTitle = getTvCurrentTitle();
        COUIDynamicAnimation.ViewProperty viewProperty = COUIDynamicAnimation.ALPHA;
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(tvCurrentTitle, viewProperty, 0.0f);
        cOUISpringAnimation.getSpring().setStiffness(631.65f);
        cOUISpringAnimation.getSpring().setDampingRatio(1.0f);
        this.n = cOUISpringAnimation;
        COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(getTvNextTitle(), viewProperty, 1.0f);
        cOUISpringAnimation2.getSpring().setStiffness(438.65f);
        cOUISpringAnimation2.getSpring().setDampingRatio(1.0f);
        this.o = cOUISpringAnimation2;
        qim qim = new qim(this, 7);
        this.s = qim;
        this.t = new rim(this, 4);
        postDelayed(qim, 2000);
        postDelayed(this.t, 2150);
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.w.postValue(CapsuleTransformState.DETECTED);
        ObjectAnimator objectAnimator = this.m;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        COUISpringAnimation cOUISpringAnimation = this.q;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        COUISpringAnimation cOUISpringAnimation2 = this.p;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.cancel();
        }
        COUISpringAnimation cOUISpringAnimation3 = this.o;
        if (cOUISpringAnimation3 != null) {
            cOUISpringAnimation3.cancel();
        }
        COUISpringAnimation cOUISpringAnimation4 = this.n;
        if (cOUISpringAnimation4 != null) {
            cOUISpringAnimation4.cancel();
        }
        getLoadingView().cancelAnimation();
        getTransformLoadingView().cancelAnimation();
        p01 p01 = this.r;
        if (p01 != null) {
            getHandler().removeCallbacks(p01);
        }
        rim rim = this.t;
        if (rim != null) {
            getHandler().removeCallbacks(rim);
        }
        qim qim = this.s;
        if (qim != null) {
            getHandler().removeCallbacks(qim);
        }
        getMotionLayout().setTransitionListener(null);
    }

    public final void setActionNextClickListener(View.OnClickListener onClickListener) {
        getTvActionCancel().setOnClickListener(onClickListener);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TransformCapsuleStateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f15173a = LazyKt.lazy(new k(this));
        this.b = LazyKt.lazy(new b(this));
        this.c = LazyKt.lazy(new f(this));
        this.d = LazyKt.lazy(new g(this));
        this.e = LazyKt.lazy(new e(this));
        this.f = LazyKt.lazy(new j(this));
        this.g = LazyKt.lazy(new d(this));
        this.h = LazyKt.lazy(new i(this));
        this.i = LazyKt.lazy(new h(this));
        this.j = LazyKt.lazy(new a(this));
        this.k = LazyKt.lazy(new c(this));
        this.u = "";
        this.v = "";
        this.w = new MutableLiveData<>();
        LayoutInflater.from(context).inflate(R$layout.picture3d_editor_transform_capsule_state_layout, (ViewGroup) this, true);
        getLoadingView().setAnimation(R$raw.progress_capsule_loading_icon);
        getTransformLoadingView().setAnimation(com.oplus.gallery.photoeditor.R$raw.progress_capsule_match);
        TextView tvActionCancel = getTvActionCancel();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        tvActionCancel.setTextColor(vzl.b(context2));
    }
}
