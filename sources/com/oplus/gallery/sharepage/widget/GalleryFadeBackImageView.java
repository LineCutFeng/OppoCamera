package com.oplus.gallery.sharepage.widget;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.oplus.aiunit.vision.jl2;
import com.oplus.aiunit.vision.kl2;
import com.oplus.aiunit.vision.q22;

/* loaded from: classes10.dex */
public class GalleryFadeBackImageView extends AppCompatImageView {
    public static final /* synthetic */ int f = 0;

    /* renamed from: a  reason: collision with root package name */
    public final q22 f15495a;
    public final q22 b;
    public float c;
    public ValueAnimator d;
    public View.OnClickListener e;

    public GalleryFadeBackImageView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ValueAnimator valueAnimator = this.d;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.d.cancel();
            }
            ValueAnimator ofPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("scaleHolder", this.c, 0.9f));
            this.d = ofPropertyValuesHolder;
            ofPropertyValuesHolder.setInterpolator(this.f15495a);
            this.d.setDuration(200L);
            this.d.addUpdateListener(new kl2(this, 2));
            this.d.start();
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.d.cancel();
            }
            ValueAnimator ofPropertyValuesHolder2 = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("scaleHolder", this.c, 1.0f));
            this.d = ofPropertyValuesHolder2;
            ofPropertyValuesHolder2.setInterpolator(this.b);
            this.d.setDuration(300L);
            this.d.addUpdateListener(new jl2(this, 3));
            this.d.start();
            performClick();
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.d.cancel();
            setScaleX(1.0f);
            setScaleY(1.0f);
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        super.performClick();
        View.OnClickListener onClickListener = this.e;
        if (onClickListener == null) {
            return true;
        }
        onClickListener.onClick(this);
        return true;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.e = onClickListener;
    }

    public GalleryFadeBackImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GalleryFadeBackImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f15495a = new q22(0.1d);
        this.b = new q22(0.25d);
        this.c = 1.0f;
        this.e = null;
    }
}
