package com.coui.appcompat.seekbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.aiunit.vision.jn1;
import com.oplus.aiunit.vision.vp1;
import com.support.seekbar.R$attr;
import com.support.seekbar.R$color;
import com.support.seekbar.R$dimen;
import com.support.seekbar.R$style;
import com.support.seekbar.R$styleable;

@RequiresApi(api = 22)
/* loaded from: classes5.dex */
public class COUIIntentSeekBar extends COUISeekBarDeprecate {
    private boolean mIsFollowThumb;
    private int mSecondaryProgress;
    private int mSecondaryProgressColor;
    private float mThumbOutShadeRadius;

    public COUIIntentSeekBar(Context context) {
        this(context, null);
    }

    private void drawThumbs(Canvas canvas) {
        float f;
        float seekBarWidth = (float) getSeekBarWidth();
        int seekBarCenterY = getSeekBarCenterY();
        if (isLayoutRtl()) {
            f = ((((float) getStart()) + this.mCurPaddingHorizontal) + seekBarWidth) - (this.mScale * seekBarWidth);
        } else {
            f = ((float) getStart()) + this.mCurPaddingHorizontal + (this.mScale * seekBarWidth);
        }
        float f2 = this.mThumbOutRadius;
        float f3 = f - f2;
        float f4 = f + f2;
        this.mPaint.setColor(this.mThumbColor);
        if (!this.mIsDragging || this.mIsFollowThumb) {
            float f5 = (float) seekBarCenterY;
            float f6 = this.mThumbOutRadius;
            canvas.drawRoundRect(f3, f5 - f6, f4, f5 + f6, f6, f6, this.mPaint);
        } else {
            float f7 = this.mThumbOutShadeRadius;
            float f8 = (float) seekBarCenterY;
            float f9 = this.mThumbOutRadius;
            canvas.drawRoundRect(f3 - f7, (f8 - f9) - f7, f4 + f7, f8 + f9 + f7, f9 + f7, f9 + f7, this.mPaint);
        }
        this.mLabelX = vp1.a(f4, f3, 2.0f, f3);
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBarDeprecate
    public void drawActiveTrack(Canvas canvas, float f) {
        float f2;
        float f3;
        float f4;
        float f5;
        if (this.mShowProgress) {
            int seekBarCenterY = getSeekBarCenterY();
            getWidth();
            getEnd();
            int i = this.mMax - this.mMin;
            if (isLayoutRtl()) {
                f4 = ((float) getStart()) + this.mCurPaddingHorizontal + f;
                int i2 = this.mOldProgress;
                int i3 = this.mMin;
                float f6 = (float) i;
                f5 = f4 - ((((float) (this.mSecondaryProgress - i3)) * f) / f6);
                f2 = f4 - ((((float) (i2 - i3)) * f) / f6);
                f3 = f4;
            } else {
                float start = this.mCurPaddingHorizontal + ((float) getStart());
                int i4 = this.mOldProgress;
                int i5 = this.mMin;
                float f7 = (float) i;
                float f8 = ((((float) (this.mSecondaryProgress - i5)) * f) / f7) + start;
                f2 = start;
                f3 = ((((float) (i4 - i5)) * f) / f7) + start;
                f4 = f8;
                f5 = f2;
            }
            this.mPaint.setColor(this.mSecondaryProgressColor);
            float f9 = this.mCurProgressRadius;
            float f10 = (float) seekBarCenterY;
            this.mProgressRect.set(f5 - f9, f10 - f9, f4 + f9, f9 + f10);
            RectF rectF = this.mProgressRect;
            float f11 = this.mCurProgressRadius;
            canvas.drawRoundRect(rectF, f11, f11, this.mPaint);
            if (this.mIsFollowThumb) {
                super.drawActiveTrack(canvas, f);
                return;
            }
            this.mPaint.setColor(this.mProgressColor);
            RectF rectF2 = this.mProgressRect;
            float f12 = this.mCurProgressRadius;
            rectF2.set(f2 - f12, f10 - f12, f3 + f12, f10 + f12);
            RectF rectF3 = this.mProgressRect;
            float f13 = this.mCurProgressRadius;
            canvas.drawRoundRect(rectF3, f13, f13, this.mPaint);
            drawThumbs(canvas);
        }
    }

    @Override // android.widget.ProgressBar
    public int getSecondaryProgress() {
        return this.mSecondaryProgress;
    }

    public boolean isFollowThumb() {
        return this.mIsFollowThumb;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBarDeprecate
    public void onStopTrackingTouch() {
        super.onStopTrackingTouch();
        this.mOldProgress = this.mProgress;
    }

    public void setFollowThumb(boolean z) {
        this.mIsFollowThumb = z;
    }

    @Override // android.widget.ProgressBar
    public void setSecondaryProgress(int i) {
        if (i >= 0) {
            this.mSecondaryProgress = Math.max(this.mMin, Math.min(i, this.mMax));
            invalidate();
        }
    }

    public void setSecondaryProgressColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mSecondaryProgressColor = getColor(this, colorStateList, ContextCompat.getColor(getContext(), R$color.coui_seekbar_secondary_progress_color));
            invalidate();
        }
    }

    public COUIIntentSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiIntentSeekBarStyle);
    }

    public COUIIntentSeekBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, COUIContextUtil.isCOUIDarkTheme(context) ? R$style.COUIIntentSeekBar_Dark : R$style.COUIIntentSeekBar);
    }

    public COUIIntentSeekBar(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mSecondaryProgress = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIIntentSeekBar, i, i2);
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(R$styleable.COUIIntentSeekBar_couiSeekBarSecondaryProgressColor);
        this.mIsFollowThumb = obtainStyledAttributes.getBoolean(R$styleable.COUIIntentSeekBar_couiSeekBarIsFollowThumb, false);
        obtainStyledAttributes.recycle();
        this.mSecondaryProgressColor = getColor(this, colorStateList, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_progress_color_normal));
        this.mThumbOutShadeRadius = (float) getResources().getDimensionPixelSize(R$dimen.coui_seekbar_intent_thumb_out_shade_radius);
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBarDeprecate, com.oplus.aiunit.vision.yx0
    public /* bridge */ /* synthetic */ void onAnimationStart(jn1 jn1) {
    }
}
