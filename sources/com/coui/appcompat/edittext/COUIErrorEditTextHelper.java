package com.coui.appcompat.edittext;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.Layout;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
import android.view.animation.Interpolator;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUILinearInterpolator;
import com.coui.appcompat.edittext.COUICutoutDrawable;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.support.appcompat.R$dimen;
import java.util.ArrayList;

/* access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class COUIErrorEditTextHelper {
    private static final int DELAY_MASK_ANIMATOR = 80;
    private static final int DURATION_HINT_ANIMATOR = 217;
    private static final int DURATION_MASK_ANIMATOR = 133;
    private static final int MAX_COLOR_VALUE = 255;
    private static final float SELECTION_MASK_ALPHA_MAX = 0.3f;
    private static final Rect tmpRect = new Rect();
    private boolean mAnimating;
    private COUICutoutDrawable mBoxBackground;
    private final COUICutoutDrawable.COUICollapseTextHelper mCOUICollapseTextHelper;
    private ColorStateList mCollapsedTextColor;
    private final EditText mEditText;
    private int mErrorColor;
    private Paint mErrorPaint;
    private boolean mErrorState;
    private AnimatorSet mErrorTrueAnimatorSet;
    private ColorStateList mExpandedTextColor;
    private float mHintColorChangeProgress;
    private boolean mIsFocusedAtAnimateBeginning;
    private ArrayList<COUIEditText.OnErrorStateChangedListener> mOnErrorStateChangedListeners;
    private int mOriginalHighlightColor;
    private ColorStateList mOriginalTextColors;
    private float mSelectionMaskAlpha;
    private Paint mSelectionMaskPaint;
    private float mSingleCOUIEditTextHeight;
    private int mStrokeWidth;
    private float mTextShakeOffset;
    private float mTextWidth;

    /* loaded from: classes5.dex */
    public static class ShakeInterpolator implements Interpolator {
        private static final int[] DURATIONS;
        private static final float[] OFFSETS = {0.0f, -1.0f, 0.5f, -0.5f, 0.0f};
        static final int TOTAL_DURATION = 450;
        private static final float[] progresses;
        private final Interpolator mBetweenInterpolator;

        static {
            int[] iArr = {83, 133, 117, 117};
            DURATIONS = iArr;
            progresses = new float[iArr.length + 1];
            int i = 0;
            int i2 = 0;
            while (true) {
                int[] iArr2 = DURATIONS;
                if (i < iArr2.length) {
                    i2 += iArr2[i];
                    i++;
                    progresses[i] = ((float) i2) / 450.0f;
                } else {
                    return;
                }
            }
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            int i = 1;
            while (true) {
                float[] fArr = progresses;
                if (i >= fArr.length) {
                    return 0.0f;
                }
                float f2 = fArr[i];
                if (f <= f2) {
                    int i2 = i - 1;
                    float f3 = fArr[i2];
                    float interpolation = this.mBetweenInterpolator.getInterpolation((f - f3) / (f2 - f3));
                    float[] fArr2 = OFFSETS;
                    return (fArr2[i] * interpolation) + ((1.0f - interpolation) * fArr2[i2]);
                }
                i++;
            }
        }

        private ShakeInterpolator() {
            this.mBetweenInterpolator = new COUIEaseInterpolator();
        }
    }

    public COUIErrorEditTextHelper(@NonNull EditText editText) {
        this(editText, 1);
    }

    private void cancelAnimation() {
        if (this.mErrorTrueAnimatorSet.isStarted()) {
            this.mErrorTrueAnimatorSet.cancel();
        }
    }

    private Layout.Alignment getAlignment() {
        switch (this.mEditText.getTextAlignment()) {
            case 1:
                int gravity = this.mEditText.getGravity() & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
                if (gravity == 1) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (gravity != 3) {
                    if (gravity != 5) {
                        if (gravity == 8388611) {
                            return Layout.Alignment.ALIGN_NORMAL;
                        }
                        if (gravity != 8388613) {
                            return Layout.Alignment.ALIGN_NORMAL;
                        }
                        return Layout.Alignment.ALIGN_OPPOSITE;
                    } else if (isRtlMode()) {
                        return Layout.Alignment.ALIGN_NORMAL;
                    } else {
                        return Layout.Alignment.ALIGN_OPPOSITE;
                    }
                } else if (isRtlMode()) {
                    return Layout.Alignment.ALIGN_OPPOSITE;
                } else {
                    return Layout.Alignment.ALIGN_NORMAL;
                }
            case 2:
                return Layout.Alignment.ALIGN_NORMAL;
            case 3:
                return Layout.Alignment.ALIGN_OPPOSITE;
            case 4:
                return Layout.Alignment.ALIGN_CENTER;
            case 5:
                return Layout.Alignment.ALIGN_NORMAL;
            case 6:
                return Layout.Alignment.ALIGN_OPPOSITE;
            default:
                return Layout.Alignment.ALIGN_NORMAL;
        }
    }

    private CharSequence getFullText() {
        if (!isPassword()) {
            return this.mEditText.getText();
        }
        return getMaskChars();
    }

    private int getGradientColor(int i, int i2, float f) {
        if (f <= 0.0f) {
            return i;
        }
        if (f >= 1.0f) {
            return i2;
        }
        float f2 = 1.0f - f;
        int alpha = (int) ((((float) Color.alpha(i2)) * f) + (((float) Color.alpha(i)) * f2));
        int red = (int) ((((float) Color.red(i2)) * f) + (((float) Color.red(i)) * f2));
        int green = (int) ((((float) Color.green(i2)) * f) + (((float) Color.green(i)) * f2));
        int blue = (int) ((((float) Color.blue(i2)) * f) + (((float) Color.blue(i)) * f2));
        if (alpha > 255) {
            alpha = 255;
        }
        if (red > 255) {
            red = 255;
        }
        if (green > 255) {
            green = 255;
        }
        if (blue > 255) {
            blue = 255;
        }
        return Color.argb(alpha, red, green, blue);
    }

    private CharSequence getMaskChars() {
        TransformationMethod transformationMethod = this.mEditText.getTransformationMethod();
        if (transformationMethod != null) {
            return transformationMethod.getTransformation(this.mEditText.getText(), this.mEditText);
        }
        return this.mEditText.getText();
    }

    private int getSelectionMaskColor(float f) {
        return Color.argb((int) (f * 255.0f), Color.red(this.mErrorColor), Color.green(this.mErrorColor), Color.blue(this.mErrorColor));
    }

    private void initAnimator() {
        float dimension = this.mEditText.getResources().getDimension(R$dimen.coui_edit_text_shake_amplitude);
        COUIEaseInterpolator cOUIEaseInterpolator = new COUIEaseInterpolator();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setInterpolator(cOUIEaseInterpolator);
        ofFloat.setDuration(217L);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.edittext.COUIErrorEditTextHelper.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUIErrorEditTextHelper.this.mHintColorChangeProgress = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, dimension);
        ofFloat2.setInterpolator(new ShakeInterpolator());
        ofFloat2.setDuration(450L);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.edittext.COUIErrorEditTextHelper.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (COUIErrorEditTextHelper.this.mIsFocusedAtAnimateBeginning) {
                    COUIErrorEditTextHelper.this.mTextShakeOffset = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                }
                COUIErrorEditTextHelper.this.mEditText.invalidate();
            }
        });
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 0.3f);
        ofFloat3.setInterpolator(cOUIEaseInterpolator);
        ofFloat3.setDuration(133L);
        ofFloat3.setStartDelay(80);
        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.edittext.COUIErrorEditTextHelper.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (COUIErrorEditTextHelper.this.mIsFocusedAtAnimateBeginning) {
                    COUIErrorEditTextHelper.this.mSelectionMaskAlpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.mErrorTrueAnimatorSet = animatorSet;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3);
        this.mErrorTrueAnimatorSet.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.edittext.COUIErrorEditTextHelper.5
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUIErrorEditTextHelper.this.setErrorStateEnd(true, true, true);
                COUIErrorEditTextHelper.this.performOnErrorStateChangeAnimationEnd(true);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUIErrorEditTextHelper.this.mEditText.setSelection(COUIErrorEditTextHelper.this.mEditText.length());
                if (COUIErrorEditTextHelper.this.mSingleCOUIEditTextHeight <= 0.0f) {
                    COUIErrorEditTextHelper.this.mEditText.post(new Runnable() { // from class: com.coui.appcompat.edittext.COUIErrorEditTextHelper.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            COUIErrorEditTextHelper cOUIErrorEditTextHelper = COUIErrorEditTextHelper.this;
                            cOUIErrorEditTextHelper.mSingleCOUIEditTextHeight = (float) cOUIErrorEditTextHelper.mEditText.getHeight();
                        }
                    });
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
    }

    private boolean isPassword() {
        if ((this.mEditText.getInputType() & 128) == 128 || (this.mEditText.getInputType() & 16) == 16) {
            return true;
        }
        return false;
    }

    private boolean isRtlMode() {
        if (this.mEditText.getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public void performOnErrorStateChangeAnimationEnd(boolean z) {
        if (this.mOnErrorStateChangedListeners != null) {
            for (int i = 0; i < this.mOnErrorStateChangedListeners.size(); i++) {
                this.mOnErrorStateChangedListeners.get(i).onErrorStateChangeAnimationEnd(z);
            }
        }
    }

    private void performOnErrorStateChanged(boolean z) {
        if (this.mOnErrorStateChangedListeners != null) {
            for (int i = 0; i < this.mOnErrorStateChangedListeners.size(); i++) {
                this.mOnErrorStateChangedListeners.get(i).onErrorStateChanged(z);
            }
        }
    }

    /* access modifiers changed from: private */
    public void setErrorStateEnd(boolean z, boolean z2, boolean z3) {
        this.mAnimating = false;
        if (z) {
            if (z2) {
                this.mEditText.setTextColor(this.mOriginalTextColors);
            }
            this.mEditText.setHighlightColor(getSelectionMaskColor(0.3f));
            if (z3) {
                EditText editText = this.mEditText;
                editText.setSelection(0, editText.getText().length());
                return;
            }
            return;
        }
        this.mEditText.setTextColor(this.mOriginalTextColors);
        this.mEditText.setHighlightColor(this.mOriginalHighlightColor);
    }

    private void setErrorStateWithAnimation(boolean z, boolean z2) {
        if (z) {
            cancelAnimation();
            this.mEditText.setTextColor(0);
            this.mEditText.setHighlightColor(0);
            this.mHintColorChangeProgress = 0.0f;
            this.mTextShakeOffset = 0.0f;
            this.mSelectionMaskAlpha = 0.0f;
            this.mAnimating = true;
            this.mIsFocusedAtAnimateBeginning = this.mEditText.isFocused();
            this.mErrorTrueAnimatorSet.start();
            return;
        }
        cancelAnimation();
        setErrorStateEnd(false, false, z2);
    }

    private void setErrorStateWithoutAnimation(boolean z, boolean z2) {
        if (z) {
            this.mHintColorChangeProgress = 1.0f;
            this.mTextShakeOffset = 0.0f;
            this.mSelectionMaskAlpha = 0.0f;
            setErrorStateEnd(true, false, z2);
            return;
        }
        setErrorStateEnd(false, false, z2);
    }

    public void addOnErrorStateChangedListener(COUIEditText.OnErrorStateChangedListener onErrorStateChangedListener) {
        if (this.mOnErrorStateChangedListeners == null) {
            this.mOnErrorStateChangedListeners = new ArrayList<>();
        }
        if (!this.mOnErrorStateChangedListeners.contains(onErrorStateChangedListener)) {
            this.mOnErrorStateChangedListeners.add(onErrorStateChangedListener);
        }
    }

    public void drawCollapseText(Canvas canvas, COUICutoutDrawable.COUICollapseTextHelper cOUICollapseTextHelper) {
        this.mCOUICollapseTextHelper.setCollapsedTextColor(ColorStateList.valueOf(getGradientColor(this.mCollapsedTextColor.getDefaultColor(), this.mErrorColor, this.mHintColorChangeProgress)));
        this.mCOUICollapseTextHelper.setExpandedTextColor(ColorStateList.valueOf(getGradientColor(this.mExpandedTextColor.getDefaultColor(), this.mErrorColor, this.mHintColorChangeProgress)));
        this.mCOUICollapseTextHelper.setExpansionFraction(cOUICollapseTextHelper.getExpandedFraction());
        this.mCOUICollapseTextHelper.draw(canvas);
    }

    public void drawModeBackgroundLine(Canvas canvas, int i, int i2, int i3, Paint paint, Paint paint2) {
        this.mErrorPaint.setColor(getGradientColor(paint.getColor(), this.mErrorColor, this.mHintColorChangeProgress));
        float f = (float) i;
        canvas.drawRect(0.0f, (float) (i - this.mStrokeWidth), (float) i2, f, this.mErrorPaint);
        this.mErrorPaint.setColor(getGradientColor(paint2.getColor(), this.mErrorColor, this.mHintColorChangeProgress));
        canvas.drawRect(0.0f, (float) (i - this.mStrokeWidth), (float) i3, f, this.mErrorPaint);
    }

    public void drawModeBackgroundRect(Canvas canvas, GradientDrawable gradientDrawable, int i) {
        this.mBoxBackground.setBounds(gradientDrawable.getBounds());
        if (gradientDrawable instanceof COUICutoutDrawable) {
            this.mBoxBackground.setCutout(((COUICutoutDrawable) gradientDrawable).getCutout());
        }
        this.mBoxBackground.setStroke(this.mStrokeWidth, getGradientColor(i, this.mErrorColor, this.mHintColorChangeProgress));
        this.mBoxBackground.draw(canvas);
    }

    public void drawableStateChanged(int[] iArr) {
        this.mCOUICollapseTextHelper.setState(iArr);
    }

    public void init(int i, int i2, int i3, float[] fArr, COUICutoutDrawable.COUICollapseTextHelper cOUICollapseTextHelper) {
        this.mOriginalTextColors = this.mEditText.getTextColors();
        this.mOriginalHighlightColor = this.mEditText.getHighlightColor();
        this.mErrorColor = i;
        this.mStrokeWidth = i2;
        if (i3 == 2) {
            this.mCOUICollapseTextHelper.setTypefaces(Typeface.create(COUIChangeTextUtil.MEDIUM_FONT, 0));
        }
        this.mCOUICollapseTextHelper.setExpandedTextSize(cOUICollapseTextHelper.getExpandedTextSize());
        this.mCOUICollapseTextHelper.setCollapsedTextGravity(cOUICollapseTextHelper.getCollapsedTextGravity());
        this.mCOUICollapseTextHelper.setExpandedTextGravity(cOUICollapseTextHelper.getExpandedTextGravity());
        COUICutoutDrawable cOUICutoutDrawable = new COUICutoutDrawable();
        this.mBoxBackground = cOUICutoutDrawable;
        cOUICutoutDrawable.setCornerRadii(fArr);
        this.mErrorPaint = new Paint();
        this.mSelectionMaskPaint = new Paint();
        initAnimator();
        this.mEditText.addTextChangedListener(new TextWatcher() { // from class: com.coui.appcompat.edittext.COUIErrorEditTextHelper.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                COUIErrorEditTextHelper.this.setErrorState(false, false, false);
                Editable text = COUIErrorEditTextHelper.this.mEditText.getText();
                int length = text.length();
                COUIErrorEditTextHelper cOUIErrorEditTextHelper = COUIErrorEditTextHelper.this;
                cOUIErrorEditTextHelper.mTextWidth = cOUIErrorEditTextHelper.mEditText.getPaint().measureText(text, 0, length);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
                if (COUIErrorEditTextHelper.this.mSingleCOUIEditTextHeight <= 0.0f) {
                    COUIErrorEditTextHelper cOUIErrorEditTextHelper = COUIErrorEditTextHelper.this;
                    cOUIErrorEditTextHelper.mSingleCOUIEditTextHeight = (float) cOUIErrorEditTextHelper.mEditText.getHeight();
                }
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
            }
        });
        setHintInternal(cOUICollapseTextHelper);
        updateLabelState(cOUICollapseTextHelper);
    }

    public boolean isErrorState() {
        return this.mErrorState;
    }

    public void onDraw(Canvas canvas) {
        float f;
        float f2;
        if (this.mAnimating && this.mErrorState) {
            int save = canvas.save();
            if (!isRtlMode()) {
                canvas.translate(this.mTextShakeOffset, 0.0f);
            } else {
                canvas.translate(-this.mTextShakeOffset, 0.0f);
            }
            int compoundPaddingStart = this.mEditText.getCompoundPaddingStart();
            int compoundPaddingEnd = this.mEditText.getCompoundPaddingEnd();
            int width = this.mEditText.getWidth();
            int i = width - compoundPaddingEnd;
            int i2 = i - compoundPaddingStart;
            float x = this.mEditText.getX() + ((float) i) + ((float) this.mEditText.getScrollX());
            float f3 = (float) i2;
            float scrollX = (this.mTextWidth - ((float) this.mEditText.getScrollX())) - f3;
            EditText editText = this.mEditText;
            Rect rect = tmpRect;
            editText.getLineBounds(0, rect);
            int save2 = canvas.save();
            if (!isRtlMode()) {
                canvas.translate((float) compoundPaddingStart, (float) rect.top);
            } else {
                canvas.translate((float) compoundPaddingEnd, (float) rect.top);
            }
            int save3 = canvas.save();
            if (((float) (this.mEditText.getBottom() - this.mEditText.getTop())) == this.mSingleCOUIEditTextHeight && this.mTextWidth > f3) {
                if (!isRtlMode()) {
                    canvas.translate(-scrollX, 0.0f);
                    canvas.clipRect((float) this.mEditText.getScrollX(), 0.0f, x, this.mSingleCOUIEditTextHeight);
                } else {
                    canvas.clipRect((float) (this.mEditText.getScrollX() + i2), 0.0f, (float) this.mEditText.getScrollX(), this.mSingleCOUIEditTextHeight);
                }
            }
            Layout layout = this.mEditText.getLayout();
            layout.getPaint().setColor(this.mOriginalTextColors.getDefaultColor());
            layout.draw(canvas);
            canvas.restoreToCount(save3);
            canvas.restoreToCount(save2);
            Layout.Alignment alignment = getAlignment();
            this.mSelectionMaskPaint.setColor(getSelectionMaskColor(this.mSelectionMaskAlpha));
            if ((alignment != Layout.Alignment.ALIGN_NORMAL || isRtlMode()) && ((alignment != Layout.Alignment.ALIGN_OPPOSITE || !isRtlMode()) && ((alignment != Layout.Alignment.ALIGN_NORMAL || !isRtlMode()) && (alignment != Layout.Alignment.ALIGN_OPPOSITE || isRtlMode())))) {
                float f4 = this.mTextWidth;
                float f5 = (((float) ((compoundPaddingStart + width) - compoundPaddingEnd)) / 2.0f) - (f4 / 2.0f);
                f2 = f5;
                f = f5 + f4;
            } else {
                f2 = (float) compoundPaddingStart;
                f = f2;
            }
            canvas.drawRect(f2, (float) rect.top, f, (float) rect.bottom, this.mSelectionMaskPaint);
            canvas.restoreToCount(save);
        }
    }

    public void onLayout(COUICutoutDrawable.COUICollapseTextHelper cOUICollapseTextHelper) {
        Rect expandedBounds = cOUICollapseTextHelper.getExpandedBounds();
        Rect collapsedBounds = cOUICollapseTextHelper.getCollapsedBounds();
        this.mCOUICollapseTextHelper.setExpandedBounds(expandedBounds.left, expandedBounds.top, expandedBounds.right, expandedBounds.bottom);
        this.mCOUICollapseTextHelper.setCollapsedBounds(collapsedBounds.left, collapsedBounds.top, collapsedBounds.right, collapsedBounds.bottom);
        this.mCOUICollapseTextHelper.recalculate();
    }

    public void removeOnErrorStateChangedListener(@Nullable COUIEditText.OnErrorStateChangedListener onErrorStateChangedListener) {
        ArrayList<COUIEditText.OnErrorStateChangedListener> arrayList = this.mOnErrorStateChangedListeners;
        if (arrayList != null) {
            arrayList.remove(onErrorStateChangedListener);
        }
    }

    public void setCollapsedTextAppearance(int i, ColorStateList colorStateList) {
        this.mCOUICollapseTextHelper.setCollapsedTextAppearance(i, colorStateList);
    }

    public void setErrorColor(int i) {
        this.mErrorColor = i;
    }

    public void setErrorState(boolean z) {
        setErrorState(z, true);
    }

    public void setHintInternal(COUICutoutDrawable.COUICollapseTextHelper cOUICollapseTextHelper) {
        this.mCOUICollapseTextHelper.setText(cOUICollapseTextHelper.getText());
    }

    public void setOriginalTextColors(ColorStateList colorStateList) {
        this.mOriginalTextColors = colorStateList;
    }

    public void updateLabelState(COUICutoutDrawable.COUICollapseTextHelper cOUICollapseTextHelper) {
        this.mCollapsedTextColor = cOUICollapseTextHelper.getCollapsedTextColor();
        this.mExpandedTextColor = cOUICollapseTextHelper.getExpandedTextColor();
        this.mCOUICollapseTextHelper.setCollapsedTextColor(this.mCollapsedTextColor);
        this.mCOUICollapseTextHelper.setExpandedTextColor(this.mExpandedTextColor);
    }

    public COUIErrorEditTextHelper(@NonNull EditText editText, int i) {
        this.mEditText = editText;
        COUICutoutDrawable.COUICollapseTextHelper cOUICollapseTextHelper = new COUICutoutDrawable.COUICollapseTextHelper(editText);
        this.mCOUICollapseTextHelper = cOUICollapseTextHelper;
        cOUICollapseTextHelper.setHintLines(i);
        cOUICollapseTextHelper.setTextSizeInterpolator(new COUILinearInterpolator());
        cOUICollapseTextHelper.setPositionInterpolator(new COUILinearInterpolator());
        cOUICollapseTextHelper.setCollapsedTextGravity(8388659);
    }

    private void setErrorState(boolean z, boolean z2) {
        setErrorState(z, z2, true);
    }

    /* access modifiers changed from: private */
    public void setErrorState(boolean z, boolean z2, boolean z3) {
        if (this.mErrorState != z) {
            this.mErrorState = z;
            performOnErrorStateChanged(z);
            if (z2) {
                setErrorStateWithAnimation(z, z3);
            } else {
                setErrorStateWithoutAnimation(z, z3);
            }
        }
    }
}
