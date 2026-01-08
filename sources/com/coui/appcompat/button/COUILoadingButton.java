package com.coui.appcompat.button;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.util.AttributeSet;
import androidx.appcompat.R;
import com.coui.appcompat.animation.COUILinearInterpolator;
import com.support.appcompat.R$styleable;
import com.support.button.R$dimen;
import com.support.button.R$string;

/* loaded from: classes5.dex */
public class COUILoadingButton extends COUIButton {
    public static final int DEFAULT_STATE = 0;
    private static final float DOT_END_ALPHA = 255.0f;
    private static final float DOT_MID_ALPHA = 127.5f;
    private static final float DOT_START_ALPHA = 51.0f;
    public static final int LOADING_STATE = 1;
    private int mButtonState;
    private final String mDots;
    private int mFirstLoadingDotAlpha;
    private AnimatorSet mLoadingAnim;
    private final float mLoadingCircleRadius;
    private final float mLoadingCircleSpacing;
    private final float mLoadingCircleTotalWidth;
    private String mLoadingText;
    private final Rect mLoadingTextBounds;
    private OnLoadingStateChangeListener mOnLoadingStateChangeListener;
    private String mOriginalText;
    private int mSecondLoadingDotAlpha;
    private boolean mShowLoadingText;
    private int mThirdLoadingDotAlpha;

    /* loaded from: classes5.dex */
    public interface OnLoadingStateChangeListener {
        void OnLoadingStateChanged(int i);
    }

    public COUILoadingButton(Context context) {
        this(context, null);
    }

    private void drawClipDot(Canvas canvas, float f, float f2, float f3, float f4, TextPaint textPaint, int i) {
        textPaint.setAlpha(i);
        int save = canvas.save();
        canvas.clipRect(f, 0.0f, f2, (float) getHeight());
        canvas.drawText(this.mDots, f3, f4, textPaint);
        canvas.restoreToCount(save);
    }

    private void drawLoadingCircles(Canvas canvas, TextPaint textPaint) {
        int i;
        int i2;
        int i3 = this.mSecondLoadingDotAlpha;
        if (isRtlMode()) {
            i2 = this.mThirdLoadingDotAlpha;
            i = this.mFirstLoadingDotAlpha;
        } else {
            i2 = this.mFirstLoadingDotAlpha;
            i = this.mThirdLoadingDotAlpha;
        }
        float measuredHeight = ((float) getMeasuredHeight()) / 2.0f;
        float measuredWidth = ((((float) getMeasuredWidth()) - this.mLoadingCircleTotalWidth) / 2.0f) + this.mLoadingCircleRadius;
        textPaint.setAlpha(i2);
        canvas.drawCircle(measuredWidth, measuredHeight, this.mLoadingCircleRadius, textPaint);
        float f = (this.mLoadingCircleRadius * 2.0f) + measuredWidth + this.mLoadingCircleSpacing;
        textPaint.setAlpha(i3);
        canvas.drawCircle(f, measuredHeight, this.mLoadingCircleRadius, textPaint);
        textPaint.setAlpha(i);
        canvas.drawCircle((this.mLoadingCircleRadius * 2.0f) + f + this.mLoadingCircleSpacing, measuredHeight, this.mLoadingCircleRadius, textPaint);
    }

    private ValueAnimator getAlphaAnimator(float f, float f2, long j, long j2, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.setDuration(j);
        ofFloat.setStartDelay(j2);
        ofFloat.addUpdateListener(animatorUpdateListener);
        return ofFloat;
    }

    private void initAnim() {
        AnonymousClass2 r9 = new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.button.COUILoadingButton.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUILoadingButton.this.mFirstLoadingDotAlpha = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                COUILoadingButton.this.invalidate();
            }
        };
        ValueAnimator alphaAnimator = getAlphaAnimator(DOT_START_ALPHA, DOT_MID_ALPHA, 133, 0, r9);
        ValueAnimator alphaAnimator2 = getAlphaAnimator(DOT_MID_ALPHA, 255.0f, 67, 133, r9);
        ValueAnimator alphaAnimator3 = getAlphaAnimator(255.0f, DOT_MID_ALPHA, 67, 467, r9);
        ValueAnimator alphaAnimator4 = getAlphaAnimator(DOT_MID_ALPHA, DOT_START_ALPHA, 133, 533, r9);
        AnonymousClass3 r13 = new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.button.COUILoadingButton.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUILoadingButton.this.mSecondLoadingDotAlpha = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                COUILoadingButton.this.invalidate();
            }
        };
        ValueAnimator alphaAnimator5 = getAlphaAnimator(DOT_START_ALPHA, DOT_MID_ALPHA, 133, 333, r13);
        ValueAnimator alphaAnimator6 = getAlphaAnimator(DOT_MID_ALPHA, 255.0f, 67, 466, r13);
        ValueAnimator alphaAnimator7 = getAlphaAnimator(255.0f, DOT_MID_ALPHA, 67, 800, r13);
        ValueAnimator alphaAnimator8 = getAlphaAnimator(DOT_MID_ALPHA, DOT_START_ALPHA, 133, 866, r13);
        AnonymousClass4 r7 = new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.button.COUILoadingButton.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUILoadingButton.this.mThirdLoadingDotAlpha = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                COUILoadingButton.this.invalidate();
            }
        };
        ValueAnimator alphaAnimator9 = getAlphaAnimator(DOT_START_ALPHA, DOT_MID_ALPHA, 133, 666, r7);
        ValueAnimator alphaAnimator10 = getAlphaAnimator(DOT_MID_ALPHA, 255.0f, 67, 799, r7);
        ValueAnimator alphaAnimator11 = getAlphaAnimator(255.0f, DOT_MID_ALPHA, 67, 1133, r7);
        ValueAnimator alphaAnimator12 = getAlphaAnimator(DOT_MID_ALPHA, DOT_START_ALPHA, 133, 1199, r7);
        AnimatorSet animatorSet = new AnimatorSet();
        this.mLoadingAnim = animatorSet;
        animatorSet.playTogether(alphaAnimator, alphaAnimator2, alphaAnimator3, alphaAnimator4, alphaAnimator5, alphaAnimator6, alphaAnimator7, alphaAnimator8, alphaAnimator9, alphaAnimator10, alphaAnimator11, alphaAnimator12);
        this.mLoadingAnim.setInterpolator(new COUILinearInterpolator());
        this.mLoadingAnim.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.button.COUILoadingButton.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (COUILoadingButton.this.mLoadingAnim != null && COUILoadingButton.this.mButtonState == 1) {
                    COUILoadingButton.this.post(new Runnable() { // from class: com.coui.appcompat.button.COUILoadingButton.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            COUILoadingButton.this.mLoadingAnim.start();
                        }
                    });
                }
            }
        });
    }

    private void initTextChangeListener() {
        addTextChangedListener(new TextWatcher() { // from class: com.coui.appcompat.button.COUILoadingButton.1
            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (COUILoadingButton.this.mButtonState == 1 && !charSequence.toString().equals("")) {
                    COUILoadingButton.this.mOriginalText = charSequence.toString();
                    COUILoadingButton.this.setText("");
                }
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        });
    }

    private boolean isRtlMode() {
        if (getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    public int getButtonState() {
        return this.mButtonState;
    }

    public String getLoadingText() {
        return this.mLoadingText;
    }

    public OnLoadingStateChangeListener getOnLoadingStateChangeListener(OnLoadingStateChangeListener onLoadingStateChangeListener) {
        return this.mOnLoadingStateChangeListener;
    }

    public boolean getShowLoadingText() {
        return this.mShowLoadingText;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        AnimatorSet animatorSet;
        super.onAttachedToWindow();
        if (this.mButtonState == 1 && (animatorSet = this.mLoadingAnim) != null && !animatorSet.isRunning()) {
            this.mLoadingAnim.start();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mButtonState == 1) {
            this.mLoadingAnim.cancel();
        }
    }

    @Override // com.coui.appcompat.button.COUIButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        super.onDraw(canvas);
        if (this.mButtonState == 1 && getPaint() != null) {
            TextPaint paint = getPaint();
            int alpha = paint.getAlpha();
            int save = canvas.save();
            canvas.translate((float) getScrollX(), (float) getScrollY());
            if (this.mShowLoadingText) {
                float measureText = paint.measureText(this.mLoadingText);
                float measureText2 = paint.measureText(this.mDots);
                if (measureText + measureText2 > ((float) ((getMeasuredWidth() - getPaddingStart()) - getPaddingEnd()))) {
                    drawLoadingCircles(canvas, paint);
                    i = save;
                } else {
                    Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                    float measuredHeight = (((((float) getMeasuredHeight()) + (fontMetrics.bottom - fontMetrics.top)) / 2.0f) - fontMetrics.bottom) - ((float) ((getPaddingBottom() - getPaddingTop()) / 2));
                    int i4 = this.mSecondLoadingDotAlpha;
                    if (isRtlMode()) {
                        f2 = (((((float) getMeasuredWidth()) - measureText) - measureText2) / 2.0f) + measureText2;
                        i3 = this.mThirdLoadingDotAlpha;
                        i2 = this.mFirstLoadingDotAlpha;
                        f = ((((float) getMeasuredWidth()) - measureText) - measureText2) / 2.0f;
                    } else {
                        f2 = ((((float) getMeasuredWidth()) - measureText) - measureText2) / 2.0f;
                        f = measureText + f2;
                        i3 = this.mFirstLoadingDotAlpha;
                        i2 = this.mThirdLoadingDotAlpha;
                    }
                    canvas.drawText(this.mLoadingText, f2 - ((float) ((getPaddingEnd() - getPaddingStart()) / 2)), measuredHeight, paint);
                    paint.getTextBounds(this.mDots, 0, 1, this.mLoadingTextBounds);
                    i = save;
                    drawClipDot(canvas, f, ((float) this.mLoadingTextBounds.right) + f, f, measuredHeight, paint, i3);
                    Rect rect = this.mLoadingTextBounds;
                    float f3 = ((float) rect.right) + f;
                    paint.getTextBounds(this.mDots, 0, 2, rect);
                    drawClipDot(canvas, f3, ((float) this.mLoadingTextBounds.right) + f, f, measuredHeight, paint, i4);
                    drawClipDot(canvas, ((float) this.mLoadingTextBounds.right) + f, f + measureText2, f, measuredHeight, paint, i2);
                }
            } else {
                i = save;
                drawLoadingCircles(canvas, paint);
            }
            paint.setAlpha(alpha);
            canvas.restoreToCount(i);
        }
    }

    public void resetButtonState() {
        if (this.mButtonState == 1) {
            this.mButtonState = 0;
            setText(this.mOriginalText);
            this.mLoadingAnim.cancel();
            this.mFirstLoadingDotAlpha = 51;
            this.mSecondLoadingDotAlpha = 51;
            this.mThirdLoadingDotAlpha = 51;
            OnLoadingStateChangeListener onLoadingStateChangeListener = this.mOnLoadingStateChangeListener;
            if (onLoadingStateChangeListener != null) {
                onLoadingStateChangeListener.OnLoadingStateChanged(this.mButtonState);
            }
        }
    }

    public void setLoadingText(String str) {
        if (str != null && this.mShowLoadingText) {
            this.mLoadingText = str;
        }
    }

    public void setOnLoadingStateChangeListener(OnLoadingStateChangeListener onLoadingStateChangeListener) {
        this.mOnLoadingStateChangeListener = onLoadingStateChangeListener;
    }

    public void setOriginalText(String str) {
        this.mOriginalText = str;
    }

    public void setShowLoadingText(boolean z) {
        this.mShowLoadingText = z;
    }

    public void switchToLoadingState() {
        if (this.mLoadingAnim == null) {
            initTextChangeListener();
            initAnim();
        }
        if (this.mButtonState == 0) {
            this.mButtonState = 1;
            setText("");
            this.mLoadingAnim.start();
            OnLoadingStateChangeListener onLoadingStateChangeListener = this.mOnLoadingStateChangeListener;
            if (onLoadingStateChangeListener != null) {
                onLoadingStateChangeListener.OnLoadingStateChanged(this.mButtonState);
            }
        }
    }

    public COUILoadingButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    public COUILoadingButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mButtonState = 0;
        this.mLoadingText = "";
        this.mLoadingTextBounds = new Rect();
        this.mFirstLoadingDotAlpha = 51;
        this.mSecondLoadingDotAlpha = 51;
        this.mThirdLoadingDotAlpha = 51;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIButton, i, 0);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.COUIButton_isShowLoadingText, false);
        this.mShowLoadingText = z;
        if (z) {
            String string = obtainStyledAttributes.getString(R$styleable.COUIButton_loadingText);
            this.mLoadingText = string;
            if (string == null) {
                this.mLoadingText = "";
            }
        }
        obtainStyledAttributes.recycle();
        this.mOriginalText = getText().toString();
        this.mDots = context.getString(R$string.loading_button_dots);
        float dimensionPixelOffset = (float) context.getResources().getDimensionPixelOffset(R$dimen.coui_loading_btn_circle_radius);
        this.mLoadingCircleRadius = dimensionPixelOffset;
        float dimensionPixelOffset2 = (float) context.getResources().getDimensionPixelOffset(R$dimen.coui_loading_btn_circle_spacing);
        this.mLoadingCircleSpacing = dimensionPixelOffset2;
        this.mLoadingCircleTotalWidth = (dimensionPixelOffset2 * 2.0f) + (dimensionPixelOffset * 6.0f);
    }
}
