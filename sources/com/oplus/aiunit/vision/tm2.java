package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.seekbar.COUIVerticalSeekBar;
import com.oplus.gallery.concisephotopage.ui.section.playback.PhotoConcisePlaybackSection;
import com.oplus.gallery.foundation.ui.widget.ProgressCapsuleStateView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class tm2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10413a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tm2(Object obj, int i) {
        this.f10413a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f10413a;
        Object obj = this.b;
        switch (i) {
            case 0:
                COUIVerticalSeekBar.a((COUIVerticalSeekBar) obj, valueAnimator);
                return;
            case 1:
                PhotoConcisePlaybackSection photoConcisePlaybackSection = (PhotoConcisePlaybackSection) obj;
                COUIEaseInterpolator cOUIEaseInterpolator = PhotoConcisePlaybackSection.n;
                Intrinsics.checkNotNullParameter(photoConcisePlaybackSection, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float floatValue = ((Float) animatedValue).floatValue();
                photoConcisePlaybackSection.a0().setAlpha(floatValue);
                photoConcisePlaybackSection.d0().setAlpha(floatValue);
                return;
            case 2:
                ProgressCapsuleStateView progressCapsuleStateView = (ProgressCapsuleStateView) obj;
                int i2 = ProgressCapsuleStateView.r;
                Intrinsics.checkNotNullParameter(progressCapsuleStateView, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                progressCapsuleStateView.o = ((Integer) animatedValue2).intValue();
                progressCapsuleStateView.l();
                return;
            default:
                e4 e4Var = (e4) obj;
                Intrinsics.checkNotNullParameter(e4Var, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "anim");
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                e4Var.e(((Float) animatedValue3).floatValue());
                return;
        }
    }
}
