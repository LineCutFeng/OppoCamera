package com.oplus.gallery.photo_page.ui.section.playback.overlay;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.aiunit.vision.aqg;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ypg;
import com.oplus.aiunit.vision.zpg;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$layout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoPlaybackOverlayLoadingView.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/playback/overlay/PhotoPlaybackOverlayLoadingView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class PhotoPlaybackOverlayLoadingView extends FrameLayout {
    public static final COUIEaseInterpolator c = new COUIEaseInterpolator();
    public static final COUIEaseInterpolator d = new COUIEaseInterpolator();
    public static final COUIEaseInterpolator e = new COUIEaseInterpolator();
    public static final COUIEaseInterpolator f = new COUIEaseInterpolator();

    /* renamed from: a  reason: collision with root package name */
    public EffectiveAnimationView f14469a;
    public AnimatorSet b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoPlaybackOverlayLoadingView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void a(PhotoPlaybackOverlayLoadingView photoPlaybackOverlayLoadingView) {
        if (photoPlaybackOverlayLoadingView.b()) {
            zpg zpg = new zpg(photoPlaybackOverlayLoadingView, null);
            AnimatorSet animatorSet = photoPlaybackOverlayLoadingView.b;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(photoPlaybackOverlayLoadingView, FrameLayout.ALPHA, 1.0f, 0.0f);
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(f);
            ofFloat.addListener(new aqg(zpg));
            ofFloat.start();
        }
    }

    public final boolean b() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void c() {
        if (!b()) {
            setVisibility(0);
            EffectiveAnimationView effectiveAnimationView = this.f14469a;
            if (effectiveAnimationView != null) {
                effectiveAnimationView.setAnimation("anim_view_loading_night.json");
                effectiveAnimationView.playAnimation();
            }
            if (this.f14469a != null) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, FrameLayout.ALPHA, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f14469a, FrameLayout.SCALE_X, 0.93f, 1.0f);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f14469a, FrameLayout.SCALE_Y, 0.93f, 1.0f);
                ofFloat.setInterpolator(c);
                ofFloat2.setInterpolator(d);
                ofFloat3.setInterpolator(e);
                AnimatorSet animatorSet = new AnimatorSet();
                this.b = animatorSet;
                animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3);
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        EffectiveAnimationView effectiveAnimationView;
        super.onAttachedToWindow();
        if (this.f14469a != null) {
            kg8.i("PhotoPlaybackOverlayLoadingView", ypg.INSTANCE, 2);
        } else {
            View inflate = LayoutInflater.from(getContext()).inflate(R$layout.photo_overlay_playback_loading, (ViewGroup) this, true);
            if (!(inflate == null || (effectiveAnimationView = (EffectiveAnimationView) inflate.findViewById(R$id.animation_loading_view)) == null)) {
                this.f14469a = effectiveAnimationView;
                effectiveAnimationView.setAnimation("anim_view_loading_night.json");
                effectiveAnimationView.playAnimation();
            }
        }
        EffectiveAnimationView effectiveAnimationView2 = this.f14469a;
        if (effectiveAnimationView2 != null) {
            effectiveAnimationView2.resumeAnimation();
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EffectiveAnimationView effectiveAnimationView = this.f14469a;
        if (effectiveAnimationView != null) {
            effectiveAnimationView.pauseAnimation();
        }
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoPlaybackOverlayLoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoPlaybackOverlayLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
