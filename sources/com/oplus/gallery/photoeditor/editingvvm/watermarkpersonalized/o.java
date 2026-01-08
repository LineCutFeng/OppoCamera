package com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.oplus.aiunit.vision.cxn;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.preview.d;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.adapter.WatermarkPersonalizedEditPictureAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkPersonalizedEditSection.kt */
/* loaded from: classes10.dex */
public final class o extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f15124a;
    public final /* synthetic */ WatermarkPersonalizedEditSection b;
    public final /* synthetic */ View c;
    public final /* synthetic */ View d;
    public final /* synthetic */ ViewGroup e;
    public final /* synthetic */ cxn f;
    public final /* synthetic */ SelectedType g;

    /* compiled from: WatermarkPersonalizedEditSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15125a;

        static {
            int[] iArr = new int[SelectedType.values().length];
            try {
                iArr[SelectedType.BACKGROUND_COLOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SelectedType.PICTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SelectedType.COMPOSITION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f15125a = iArr;
        }
    }

    public o(ValueAnimator valueAnimator, WatermarkPersonalizedEditSection watermarkPersonalizedEditSection, ViewGroup viewGroup, ViewGroup viewGroup2, ViewGroup viewGroup3, cxn cxn, SelectedType selectedType) {
        this.f15124a = valueAnimator;
        this.b = watermarkPersonalizedEditSection;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.e = viewGroup3;
        this.f = cxn;
        this.g = selectedType;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        WatermarkPersonalizedEditSection$initCompositionEditLayout$3 watermarkPersonalizedEditSection$initCompositionEditLayout$3;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(animator, "animation");
        View view = this.c;
        if (view != null) {
            view.setAlpha(1.0f);
        }
        View view2 = this.d;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        ConstraintLayout constraintLayout = null;
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            viewGroup.setClipBounds(null);
        }
        if (!(viewGroup == null || (viewTreeObserver = viewGroup.getViewTreeObserver()) == null)) {
            viewTreeObserver.removeOnPreDrawListener(this.f);
        }
        ValueAnimator valueAnimator = this.f15124a;
        WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = this.b;
        if (valueAnimator != null) {
            watermarkPersonalizedEditSection.c1 = d.a.f14998a;
            View view3 = watermarkPersonalizedEditSection.d;
            if (view3 instanceof ConstraintLayout) {
                constraintLayout = (ConstraintLayout) view3;
            }
            if (constraintLayout != null) {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                int i = R$id.rl_preview_container_layout;
                constraintSet.constrainHeight(i, 0);
                constraintSet.connect(i, 4, R$id.cl_tool_container, 3);
                constraintSet.applyTo(constraintLayout);
            } else {
                kg8.G(3, "WatermarkPersonalizedEditSection", "[resetPreviewConstraintState] sectionContentView is null, cannot do");
            }
        }
        int i2 = a.f15125a[this.g.ordinal()];
        if (i2 == 1) {
            int i3 = WatermarkPersonalizedEditSection.i1;
            FrameLayout frameLayout = watermarkPersonalizedEditSection.m0;
            if (frameLayout != null) {
                frameLayout.setOnClickListener(watermarkPersonalizedEditSection);
            }
            FrameLayout frameLayout2 = watermarkPersonalizedEditSection.o0;
            if (frameLayout2 != null) {
                frameLayout2.setOnClickListener(watermarkPersonalizedEditSection);
            }
            FrameLayout frameLayout3 = watermarkPersonalizedEditSection.q0;
            if (frameLayout3 != null) {
                frameLayout3.setOnClickListener(watermarkPersonalizedEditSection);
            }
        } else if (i2 == 2) {
            WatermarkPersonalizedEditPictureAdapter watermarkPersonalizedEditPictureAdapter = watermarkPersonalizedEditSection.e0;
            if (watermarkPersonalizedEditPictureAdapter != null) {
                watermarkPersonalizedEditPictureAdapter.f = new WatermarkPersonalizedEditSection.b();
            }
        } else if (i2 == 3 && (watermarkPersonalizedEditSection$initCompositionEditLayout$3 = watermarkPersonalizedEditSection.j0) != null) {
            watermarkPersonalizedEditSection$initCompositionEditLayout$3.f = new WatermarkPersonalizedEditSection.a();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        if (this.f15124a != null) {
            this.b.c1 = d.b.f14999a;
        }
        super.onAnimationStart(animator);
    }
}
