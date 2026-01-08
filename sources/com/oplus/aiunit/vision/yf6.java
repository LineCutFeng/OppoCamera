package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;

/* compiled from: EditorControlView.java */
/* loaded from: classes11.dex */
public final class yf6 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewGroup.LayoutParams f12536a;
    public final /* synthetic */ EditorControlView b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public yf6(EditorControlView editorControlView, ViewGroup.LayoutParams layoutParams) {
        this.b = editorControlView;
        this.f12536a = layoutParams;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        ViewGroup.LayoutParams layoutParams = this.f12536a;
        layoutParams.height = intValue;
        this.b.setLayoutParams(layoutParams);
    }
}
