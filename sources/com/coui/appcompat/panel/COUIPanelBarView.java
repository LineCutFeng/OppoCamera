package com.coui.appcompat.panel;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.support.panel.R$color;
import com.support.panel.R$dimen;

/* loaded from: classes5.dex */
public class COUIPanelBarView extends View {
    private static final long ANIMATOR_DURATION = 167;
    private static final int ANIMATOR_RESPONSE_THRESHOLD = 5;
    private int mBarColor;
    private int mBarHeight;
    private int mBarMarginTop;
    private int mBarWidth;
    private Paint mPaint;
    private Path mPath;
    private ObjectAnimator translationAnimator;
    private boolean mIsFixed = false;
    private boolean mIsBeingDragged = false;
    private float mOffset = 0.0f;
    private float mTopLeftPointX = 0.0f;
    private float mTopLeftPointY = 0.0f;
    private float mTopMiddlePointX = 0.0f;
    private float mTopMiddlePointY = 0.0f;
    private float mTopRightPointX = 0.0f;
    private float mTopRightPointY = 0.0f;
    private float mMaxOffset = 0.0f;
    private int continuousMove = 0;
    private int mCurrentPosition = 0;
    private int mSpecialThreshold = 0;
    private int directTo = -1;

    public COUIPanelBarView(Context context) {
        super(context);
        init(context);
    }

    private void drawBar(Canvas canvas) {
        setPoint();
        this.mPath.reset();
        this.mPath.moveTo(this.mTopLeftPointX, this.mTopLeftPointY);
        this.mPath.lineTo(this.mTopMiddlePointX, this.mTopMiddlePointY);
        this.mPath.lineTo(this.mTopRightPointX, this.mTopRightPointY);
        canvas.drawPath(this.mPath, this.mPaint);
    }

    private void init(Context context) {
        this.mBarWidth = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_panel_bar_width);
        this.mBarHeight = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_panel_bar_height);
        this.mBarMarginTop = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_panel_bar_margin_top);
        this.mMaxOffset = (float) getContext().getResources().getDimensionPixelOffset(R$dimen.coui_panel_drag_bar_max_offset);
        this.mSpecialThreshold = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_panel_normal_padding_top_tiny_screen);
        this.mBarColor = ResourcesCompat.getColor(context.getResources(), R$color.coui_panel_bar_view_color, null);
        this.mPaint = new Paint();
        this.mPath = new Path();
        Paint paint = new Paint(1);
        this.mPaint = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mPaint.setDither(true);
        this.mPaint.setStrokeWidth((float) this.mBarHeight);
        this.mPaint.setColor(this.mBarColor);
    }

    private void playResetAnimator() {
        if (!this.mIsFixed) {
            ObjectAnimator objectAnimator = this.translationAnimator;
            if (objectAnimator != null && objectAnimator.isRunning()) {
                this.translationAnimator.cancel();
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "barOffset", this.mOffset, 0.0f);
            this.translationAnimator = ofFloat;
            ofFloat.setDuration((long) ((Math.abs(this.mOffset) / (this.mMaxOffset * 2.0f)) * 167.0f));
            this.translationAnimator.setInterpolator(new COUIEaseInterpolator());
            this.translationAnimator.start();
            this.directTo = 0;
        }
    }

    private void playTowardsDownAnimator() {
        if (!this.mIsFixed) {
            ObjectAnimator objectAnimator = this.translationAnimator;
            if (objectAnimator != null && objectAnimator.isRunning()) {
                this.translationAnimator.cancel();
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "barOffset", this.mOffset, this.mMaxOffset);
            this.translationAnimator = ofFloat;
            ofFloat.setDuration((long) ((Math.abs(this.mMaxOffset - this.mOffset) / (this.mMaxOffset * 2.0f)) * 167.0f));
            this.translationAnimator.setInterpolator(new COUIEaseInterpolator());
            this.translationAnimator.start();
            this.directTo = 1;
        }
    }

    private void playTowardsUpAnimator() {
        if (!this.mIsFixed) {
            ObjectAnimator objectAnimator = this.translationAnimator;
            if (objectAnimator != null && objectAnimator.isRunning()) {
                this.translationAnimator.cancel();
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "barOffset", this.mOffset, -this.mMaxOffset);
            this.translationAnimator = ofFloat;
            ofFloat.setDuration((long) ((Math.abs(this.mMaxOffset + this.mOffset) / (this.mMaxOffset * 2.0f)) * 167.0f));
            this.translationAnimator.setInterpolator(new LinearInterpolator());
            this.translationAnimator.start();
            this.directTo = -1;
        }
    }

    private void setBarOffset(float f) {
        this.mOffset = f;
        invalidate();
    }

    private void setPoint() {
        float f = this.mOffset / 2.0f;
        int i = this.mBarHeight;
        this.mTopLeftPointX = ((float) i) / 2.0f;
        float f2 = (((float) i) / 2.0f) - f;
        this.mTopLeftPointY = f2;
        int i2 = this.mBarWidth;
        this.mTopMiddlePointX = (((float) i) / 2.0f) + (((float) i2) / 2.0f);
        this.mTopMiddlePointY = (((float) i) / 2.0f) + f;
        this.mTopRightPointX = (((float) i) / 2.0f) + ((float) i2);
        this.mTopRightPointY = f2;
    }

    private void startAnimator() {
        if (this.mIsBeingDragged) {
            int i = this.continuousMove;
            if (i > 0 && this.mOffset <= 0.0f && this.directTo != 1) {
                playTowardsDownAnimator();
            } else if (i < 0 && this.mOffset >= 0.0f && this.directTo != -1 && this.mCurrentPosition >= this.mSpecialThreshold) {
                playTowardsUpAnimator();
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(0.0f, (float) this.mBarMarginTop);
        drawBar(canvas);
    }

    public void releaseDrag() {
        playResetAnimator();
    }

    public void setBarColor(int i) {
        this.mBarColor = i;
        this.mPaint.setColor(i);
        invalidate();
    }

    public void setIsBeingDragged(boolean z) {
        if (this.mIsBeingDragged != z) {
            this.mIsBeingDragged = z;
            if (!z) {
                releaseDrag();
            }
        }
    }

    public void setIsFixed(boolean z) {
        this.mIsFixed = z;
    }

    public void setPanelOffset(int i) {
        if (!this.mIsFixed) {
            int i2 = this.continuousMove;
            if (i2 * i > 0) {
                this.continuousMove = i2 + i;
            } else {
                this.continuousMove = i;
            }
            this.mCurrentPosition += i;
            if (Math.abs(this.continuousMove) > 5 || (this.continuousMove > 0 && this.mCurrentPosition < this.mSpecialThreshold)) {
                startAnimator();
            }
        }
    }

    public COUIPanelBarView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public COUIPanelBarView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    public COUIPanelBarView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init(context);
    }
}
