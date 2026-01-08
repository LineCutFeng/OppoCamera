package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.cardview.COUICardView;
import com.coui.appcompat.emptyview.COUIEmptyStateView;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.photo_page.R$drawable;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListDialog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoCastingDeviceListDialog.kt */
@SourceDebugExtension({"SMAP\nPhotoCastingDeviceListDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoCastingDeviceListDialog.kt\ncom/oplus/gallery/photo_page/ui/section/castingsection/PhotoCastingDeviceListDialog$onHandleSearchOverTimeRunnable$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,681:1\n1#2:682\n*E\n"})
/* loaded from: classes9.dex */
public final class fbf extends AnimatorListenerAdapter {
    public static final /* synthetic */ int b = 0;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoCastingDeviceListDialog f4065a;

    /* compiled from: PhotoCastingDeviceListDialog.kt */
    /* loaded from: classes9.dex */
    public static final class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoCastingDeviceListDialog f4066a;

        public a(PhotoCastingDeviceListDialog photoCastingDeviceListDialog) {
            this.f4066a = photoCastingDeviceListDialog;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationEnd(animator);
            this.f4066a.y.removeListener(this);
            kg8.e("CastListDialog", "onHandleSearchOverTimeRunnable size <= 0 searchAnim->noDevice start onAnimationEnd", null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationStart(animator);
            COUIEmptyStateView cOUIEmptyStateView = this.f4066a.q;
            if (cOUIEmptyStateView != null) {
                cOUIEmptyStateView.setVisibility(0);
                cOUIEmptyStateView.setImageRes(R$drawable.no_devices_available);
            }
            kg8.e("CastListDialog", "onHandleSearchOverTimeRunnable size <= 0 searchAnim->noDevice start onAnimationStart", null);
        }
    }

    public fbf(PhotoCastingDeviceListDialog photoCastingDeviceListDialog) {
        this.f4065a = photoCastingDeviceListDialog;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        super.onAnimationEnd(animator);
        PhotoCastingDeviceListDialog photoCastingDeviceListDialog = this.f4065a;
        EffectiveAnimationView effectiveAnimationView = photoCastingDeviceListDialog.s;
        if (effectiveAnimationView != null) {
            effectiveAnimationView.pauseAnimation();
        }
        LinearLayout linearLayout = photoCastingDeviceListDialog.r;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        COUICardView cOUICardView = photoCastingDeviceListDialog.o;
        if (cOUICardView != null) {
            cOUICardView.setVisibility(8);
        }
        ValueAnimator valueAnimator = photoCastingDeviceListDialog.y;
        valueAnimator.removeListener(this);
        kg8.e("CastListDialog", "onHandleSearchOverTimeRunnable size <= 0 searchAnim->noDevice reverse onAnimationEnd", null);
        valueAnimator.addListener(new a(photoCastingDeviceListDialog));
        COUICardView cOUICardView2 = photoCastingDeviceListDialog.o;
        if (cOUICardView2 != null) {
            ViewCompat.postOnAnimation(cOUICardView2, new dnj(photoCastingDeviceListDialog, 3));
        }
    }
}
