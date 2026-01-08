package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.transition.Slide;
import android.transition.TransitionValues;
import android.transition.Visibility;
import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.panel.COUIPanelMultiWindowUtils;
import com.oplus.gallery.sharepage.R$id;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareContentTransition.kt */
/* loaded from: classes10.dex */
public final class n6k extends Visibility {
    public static final /* synthetic */ int c = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f7461a;
    public final Slide b = new Slide();

    /* compiled from: ShareContentTransition.kt */
    /* loaded from: classes10.dex */
    public static final class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final View f7462a;
        public boolean b;

        public a(View view) {
            Intrinsics.checkNotNullParameter(view, "mView");
            this.f7462a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            View view = this.f7462a;
            view.setTransitionAlpha(1.0f);
            if (this.b) {
                view.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            View view = this.f7462a;
            if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
                this.b = true;
                view.setLayerType(2, null);
            }
        }
    }

    /* compiled from: ShareContentTransition.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onAppear] slide animator null";
        }
    }

    /* compiled from: ShareContentTransition.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onDisappear] slide animator null";
        }
    }

    public n6k(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7461a = context;
        excludeTarget(R$id.sharepage_panel_background, true);
        excludeTarget(16908336, true);
    }

    @Override // android.transition.Visibility, android.transition.Transition
    public final void captureEndValues(TransitionValues transitionValues) {
        Intrinsics.checkNotNullParameter(transitionValues, "transitionValues");
        super.captureEndValues(transitionValues);
        Map map = transitionValues.values;
        Intrinsics.checkNotNullExpressionValue(map, "values");
        Float valueOf = Float.valueOf(1.0f);
        map.put("gallery:scaletransition:scaleX", valueOf);
        Map map2 = transitionValues.values;
        Intrinsics.checkNotNullExpressionValue(map2, "values");
        map2.put("gallery:scaletransition:scaleY", valueOf);
        this.b.captureEndValues(transitionValues);
    }

    @Override // android.transition.Visibility, android.transition.Transition
    public final void captureStartValues(TransitionValues transitionValues) {
        Intrinsics.checkNotNullParameter(transitionValues, "transitionValues");
        super.captureStartValues(transitionValues);
        Map map = transitionValues.values;
        Intrinsics.checkNotNullExpressionValue(map, "values");
        Float valueOf = Float.valueOf(0.8f);
        map.put("gallery:scaletransition:scaleX", valueOf);
        Map map2 = transitionValues.values;
        Intrinsics.checkNotNullExpressionValue(map2, "values");
        map2.put("gallery:scaletransition:scaleY", valueOf);
        Map map3 = transitionValues.values;
        Intrinsics.checkNotNullExpressionValue(map3, "values");
        map3.put("gallery:fade:transitionAlpha", Float.valueOf(transitionValues.view.getTransitionAlpha()));
        this.b.captureStartValues(transitionValues);
    }

    @Override // android.transition.Visibility
    public final Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (COUIPanelMultiWindowUtils.isSmallScreen(this.f7461a, null)) {
            Animator onAppear = this.b.onAppear(viewGroup, view, transitionValues, transitionValues2);
            if (onAppear != null) {
                onAppear.setDuration(400);
                onAppear.setInterpolator(new COUIInEaseInterpolator());
                return onAppear;
            }
            kg8.H("ShareContentTransition", 3, b.INSTANCE);
            return null;
        } else if (transitionValues == null || transitionValues2 == null) {
            return null;
        } else {
            View view2 = transitionValues2.view;
            Intrinsics.checkNotNullExpressionValue(view2, "view");
            Object obj = transitionValues.values.get("gallery:scaletransition:scaleX");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
            float floatValue = ((Float) obj).floatValue();
            Object obj2 = transitionValues2.values.get("gallery:scaletransition:scaleX");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Float");
            ValueAnimator ofFloat = ValueAnimator.ofFloat(floatValue, ((Float) obj2).floatValue());
            ofFloat.setInterpolator(new COUIEaseInterpolator());
            ofFloat.setDuration(167L);
            ofFloat.addUpdateListener(new twn(view2, 1));
            addListener(new p6k(view2));
            return ofFloat;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    @Override // android.transition.Visibility
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.animation.Animator onDisappear(android.view.ViewGroup r4, android.view.View r5, android.transition.TransitionValues r6, android.transition.TransitionValues r7) {
        /*
            r3 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            android.content.Context r0 = r3.f7461a
            r1 = 0
            boolean r0 = com.coui.appcompat.panel.COUIPanelMultiWindowUtils.isSmallScreen(r0, r1)
            if (r0 == 0) goto L_0x002f
            android.transition.Slide r3 = r3.b
            android.animation.Animator r3 = r3.onDisappear(r4, r5, r6, r7)
            if (r3 == 0) goto L_0x0026
            r4 = 400(0x190, double:1.976E-321)
            r3.setDuration(r4)
            com.coui.appcompat.animation.COUIInEaseInterpolator r4 = new com.coui.appcompat.animation.COUIInEaseInterpolator
            r4.<init>()
            r3.setInterpolator(r4)
            r1 = r3
            goto L_0x0082
        L_0x0026:
            r3 = 3
            com.oplus.aiunit.vision.n6k$c r4 = com.oplus.aiunit.vision.n6k.c.INSTANCE
            java.lang.String r5 = "ShareContentTransition"
            com.oplus.aiunit.vision.kg8.H(r5, r3, r4)
            goto L_0x0082
        L_0x002f:
            if (r6 == 0) goto L_0x0048
            java.util.Map r4 = r6.values
            java.lang.String r6 = "gallery:fade:transitionAlpha"
            java.lang.Object r4 = r4.get(r6)
            boolean r6 = r4 instanceof java.lang.Float
            if (r6 == 0) goto L_0x0040
            java.lang.Float r4 = (java.lang.Float) r4
            goto L_0x0041
        L_0x0040:
            r4 = r1
        L_0x0041:
            if (r4 == 0) goto L_0x0048
            float r4 = r4.floatValue()
            goto L_0x004a
        L_0x0048:
            r4 = 1065353216(0x3f800000, float:1.0)
        L_0x004a:
            r6 = 0
            int r7 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            r0 = 1
            r2 = 0
            if (r7 != 0) goto L_0x0053
            r7 = r0
            goto L_0x0054
        L_0x0053:
            r7 = r2
        L_0x0054:
            if (r7 == 0) goto L_0x0057
            goto L_0x0082
        L_0x0057:
            r5.setTransitionAlpha(r4)
            float[] r4 = new float[r0]
            r4[r2] = r6
            java.lang.String r6 = "transitionAlpha"
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofFloat(r5, r6, r4)
            com.oplus.aiunit.vision.n6k$a r4 = new com.oplus.aiunit.vision.n6k$a
            r4.<init>(r5)
            r1.addListener(r4)
            com.coui.appcompat.animation.COUIEaseInterpolator r4 = new com.coui.appcompat.animation.COUIEaseInterpolator
            r4.<init>()
            r1.setInterpolator(r4)
            r6 = 167(0xa7, double:8.25E-322)
            r1.setDuration(r6)
            com.oplus.aiunit.vision.o6k r4 = new com.oplus.aiunit.vision.o6k
            r4.<init>(r5)
            r3.addListener(r4)
        L_0x0082:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.n6k.onDisappear(android.view.ViewGroup, android.view.View, android.transition.TransitionValues, android.transition.TransitionValues):android.animation.Animator");
    }
}
