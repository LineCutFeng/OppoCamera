package com.oplus.gallery.videoeditorpage.video.business.track.view;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.gallery.videoeditorpage.R$animator;

/* loaded from: classes11.dex */
public class ZoomInOutFrameLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public int f15826a;

    public ZoomInOutFrameLayout(@NonNull Context context) {
        super(context);
    }

    private void setTransition(Context context) {
        AnimatorInflater.loadAnimator(context, R$animator.videoeditor_tracklayout_animator_add_view);
        throw null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.f15826a;
        if (i3 != 0) {
            i = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
    }

    public void setMaxWidth(int i) {
        this.f15826a = i;
    }

    public ZoomInOutFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ZoomInOutFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
