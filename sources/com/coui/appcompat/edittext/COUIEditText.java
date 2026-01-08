package com.coui.appcompat.edittext;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.animation.COUILinearInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.edittext.COUICutoutDrawable;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$string;
import com.support.appcompat.R$style;
import com.support.appcompat.R$styleable;
import java.util.List;

/* loaded from: classes5.dex */
public class COUIEditText extends AppCompatEditText {
    private static final int ALPHA_VALUE = 255;
    private static final int BACKGROUND_ANIMATION_DURATION = 250;
    private static final int LABEL_SCALE_ANIMATION_DURATION = 200;
    private static final boolean LOG_DBG = false;
    public static final int MODE_BACKGROUND_LINE = 1;
    public static final int MODE_BACKGROUND_NONE = 0;
    public static final int MODE_BACKGROUND_NO_LINE = 3;
    public static final int MODE_BACKGROUND_RECT = 2;
    private static final double POINT_FIVE = 0.5d;
    private static final String TAG = "COUIEditText";
    private static final double TWO = 2.0d;
    private ValueAnimator mAnimator;
    private ValueAnimator mAnimator1;
    private ValueAnimator mAnimator2;
    private GradientDrawable mBoxBackground;
    private int mBoxBackgroundMode;
    private float mBoxCornerRadiusBottomEnd;
    private float mBoxCornerRadiusBottomStart;
    private float mBoxCornerRadiusTopEnd;
    private float mBoxCornerRadiusTopStart;
    private int mBoxStrokeColor;
    private final COUICutoutDrawable.COUICollapseTextHelper mCOUICollapseTextHelper;
    private COUITextWatcher mCOUITextWatcher;
    private Runnable mCancelDeleteIcon;
    private int mClickSelectionPosition;
    private Context mContext;
    private View.OnTouchListener mCustomEditTextTouchListener;
    private ColorStateList mDefaultHintTextColor;
    private int mDefaultStrokeColor;
    private boolean mDeletable;
    private String mDeleteButton;
    private int mDeleteIconHeight;
    private int mDeleteIconWidth;
    private Drawable mDeleteNormal;
    private Drawable mDeletePressed;
    private int mDisabledColor;
    private Paint mDisabledPaint;
    private float mDrawXProgress;
    private int mDrawableSizeRight;
    private View.OnFocusChangeListener mEditFocusChangeListener;
    private Paint mEmptyTextPaint;
    private int mErrorColor;
    private boolean mErrorState;
    private COUIErrorEditTextHelper mErrorStateHelper;
    private int mFocusedAlpha;
    private Paint mFocusedPaint;
    private int mFocusedStrokeColor;
    private ColorStateList mFocusedTextColor;
    private boolean mForceFinishDetach;
    private CharSequence mHint;
    private boolean mHintAnimationEnabled;
    private boolean mHintEnabled;
    private boolean mHintExpanded;
    private boolean mInDrawableStateChanged;
    private InputConnectionListener mInputConnectionListener;
    private String mInputText;
    private boolean mIsEllipsis;
    private boolean mIsEllipsisEnabled;
    private boolean mIsProvidingHint;
    private boolean mJustShowFocusLine;
    private int mLabelCutoutPadding;
    private boolean mLineExpanded;
    private int mLineModePaddingMiddle;
    private int mLineModePaddingTop;
    private int mLinePadding;
    private Paint mNormalPaint;
    private CharSequence mOriginalHint;
    private OnPasswordDeletedListener mPasswordDeleteListener;
    private Interpolator mPathInterpolator1;
    private Interpolator mPathInterpolator2;
    private boolean mQuickDelete;
    private int mRectModePaddingTop;
    private int mRefreshStyle;
    private Runnable mSetDeleteIcon;
    private boolean mShouldHandleDelete;
    private boolean mShowDeleteIcon;
    private int mStrokeWidth;
    private int mStrokeWidthFocused;
    private OnTextDeletedListener mTextDeleteListener;
    private TextPaint mTextPaint;
    private RectF mTmpRectF;
    private AccessibilityTouchHelper mTouchHelper;

    /* loaded from: classes5.dex */
    public static class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new Parcelable.Creator<COUISavedState>() { // from class: com.coui.appcompat.edittext.COUIEditText.COUISavedState.1
            @Override // android.os.Parcelable.Creator
            public COUISavedState createFromParcel(Parcel parcel) {
                return new COUISavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public COUISavedState[] newArray(int i) {
                return new COUISavedState[i];
            }
        };
        String mText;

        @Override // android.os.Parcelable, android.view.AbsSavedState
        public int describeContents() {
            return 0;
        }

        public void readFromParcel(Parcel parcel) {
            this.mText = parcel.readString();
        }

        @Override // android.view.View.BaseSavedState, android.os.Parcelable, android.view.AbsSavedState
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.mText);
        }

        public COUISavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private COUISavedState(Parcel parcel) {
            super(parcel);
            this.mText = parcel.readString();
        }
    }

    /* loaded from: classes5.dex */
    public interface InputConnectionListener {
        void onCreateInputConnection();
    }

    /* loaded from: classes5.dex */
    public interface OnErrorStateChangedListener {
        void onErrorStateChangeAnimationEnd(boolean z);

        void onErrorStateChanged(boolean z);
    }

    /* loaded from: classes5.dex */
    public interface OnPasswordDeletedListener {
        boolean onPasswordDeleted();
    }

    /* loaded from: classes5.dex */
    public interface OnTextDeletedListener {
        boolean onTextDeleted();
    }

    public COUIEditText(Context context) {
        this(context, null);
    }

    private void animateToExpansionFraction(float f) {
        if (this.mCOUICollapseTextHelper.getExpansionFraction() != f) {
            if (this.mAnimator == null) {
                ValueAnimator valueAnimator = new ValueAnimator();
                this.mAnimator = valueAnimator;
                valueAnimator.setInterpolator(this.mPathInterpolator1);
                this.mAnimator.setDuration(200L);
                this.mAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.edittext.COUIEditText.5
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        COUIEditText.this.mCOUICollapseTextHelper.setExpansionFraction(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                    }
                });
            }
            this.mAnimator.setFloatValues(this.mCOUICollapseTextHelper.getExpansionFraction(), f);
            this.mAnimator.start();
        }
    }

    private void animateToHideBackground() {
        if (this.mAnimator2 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.mAnimator2 = valueAnimator;
            valueAnimator.setInterpolator(this.mPathInterpolator2);
            this.mAnimator2.setDuration(250L);
            this.mAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.edittext.COUIEditText.4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    COUIEditText.this.mFocusedAlpha = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                    COUIEditText.this.invalidate();
                }
            });
        }
        this.mAnimator2.setIntValues(255, 0);
        this.mAnimator2.start();
        this.mLineExpanded = false;
    }

    private void animateToShowBackground() {
        if (this.mAnimator1 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.mAnimator1 = valueAnimator;
            valueAnimator.setInterpolator(this.mPathInterpolator2);
            this.mAnimator1.setDuration(250L);
            this.mAnimator1.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.edittext.COUIEditText.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    COUIEditText.this.mDrawXProgress = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    COUIEditText.this.invalidate();
                }
            });
        }
        this.mFocusedAlpha = 255;
        this.mAnimator1.setFloatValues(0.0f, 1.0f);
        ValueAnimator valueAnimator2 = this.mAnimator2;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.mAnimator2.cancel();
        }
        this.mAnimator1.start();
        this.mLineExpanded = true;
    }

    private void applyBoxAttributes() {
        int i;
        if (this.mBoxBackground != null) {
            setBoxAttributes();
            int i2 = this.mStrokeWidth;
            if (i2 > -1 && (i = this.mBoxStrokeColor) != 0) {
                this.mBoxBackground.setStroke(i2, i);
            }
            this.mBoxBackground.setCornerRadii(getCornerRadiiAsArray());
            invalidate();
        }
    }

    private void applyCutoutPadding(RectF rectF) {
        float f = rectF.left;
        int i = this.mLabelCutoutPadding;
        rectF.left = f - ((float) i);
        rectF.top -= (float) i;
        rectF.right += (float) i;
        rectF.bottom += (float) i;
    }

    private void assignBoxBackgroundByMode() {
        int i = this.mBoxBackgroundMode;
        if (i == 0) {
            this.mBoxBackground = null;
        } else if (i == 2 && this.mHintEnabled && !(this.mBoxBackground instanceof COUICutoutDrawable)) {
            this.mBoxBackground = new COUICutoutDrawable();
        } else if (this.mBoxBackground == null) {
            this.mBoxBackground = new GradientDrawable();
        }
    }

    private int calculateCollapsedTextTopBounds() {
        int i = this.mBoxBackgroundMode;
        if (i != 1) {
            if (i != 2 && i != 3) {
                return getPaddingTop();
            }
            if (getBoxBackground() != null) {
                return getBoxBackground().getBounds().top - getLabelMarginTop();
            }
            return 0;
        } else if (getBoxBackground() != null) {
            return getBoxBackground().getBounds().top;
        } else {
            return 0;
        }
    }

    private void closeCutout() {
        if (cutoutEnabled()) {
            ((COUICutoutDrawable) this.mBoxBackground).removeCutout();
        }
    }

    private void collapseHint(boolean z) {
        ValueAnimator valueAnimator = this.mAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mAnimator.cancel();
        }
        if (!z || !this.mHintAnimationEnabled) {
            this.mCOUICollapseTextHelper.setExpansionFraction(1.0f);
        } else {
            animateToExpansionFraction(1.0f);
        }
        this.mHintExpanded = false;
        if (cutoutEnabled()) {
            openCutout();
        }
    }

    private boolean cutoutEnabled() {
        if (!this.mHintEnabled || TextUtils.isEmpty(this.mHint) || !(this.mBoxBackground instanceof COUICutoutDrawable)) {
            return false;
        }
        return true;
    }

    private void expandHint(boolean z) {
        if (this.mBoxBackground != null) {
            Log.d(TAG, "mBoxBackground: " + this.mBoxBackground.getBounds());
        }
        ValueAnimator valueAnimator = this.mAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mAnimator.cancel();
        }
        if (!z || !this.mHintAnimationEnabled) {
            this.mCOUICollapseTextHelper.setExpansionFraction(0.0f);
        } else {
            animateToExpansionFraction(0.0f);
        }
        if (cutoutEnabled() && ((COUICutoutDrawable) this.mBoxBackground).hasCutout()) {
            closeCutout();
        }
        this.mHintExpanded = true;
    }

    private int getBoundsTop() {
        int i = this.mBoxBackgroundMode;
        if (i == 1) {
            return this.mLineModePaddingTop;
        }
        if (i == 2 || i == 3) {
            return (int) (this.mCOUICollapseTextHelper.getCollapsedTextHeight() / 2.0f);
        }
        return 0;
    }

    private Drawable getBoxBackground() {
        int i = this.mBoxBackgroundMode;
        if (i == 1 || i == 2) {
            return this.mBoxBackground;
        }
        return null;
    }

    private boolean getContentRect(Rect rect) {
        int i;
        if (isRtlMode()) {
            i = (getCompoundPaddingLeft() - this.mDeleteIconWidth) - getCompoundDrawablePadding();
        } else {
            i = (getWidth() - getCompoundPaddingRight()) + getCompoundDrawablePadding();
        }
        int compoundPaddingTop = getCompoundPaddingTop() + ((((getHeight() - getCompoundPaddingTop()) - getCompoundPaddingBottom()) - this.mDeleteIconWidth) / 2);
        rect.set(i, compoundPaddingTop, this.mDeleteIconWidth + i, this.mDeleteIconWidth + compoundPaddingTop);
        return true;
    }

    private float[] getCornerRadiiAsArray() {
        float f = this.mBoxCornerRadiusTopEnd;
        float f2 = this.mBoxCornerRadiusTopStart;
        float f3 = this.mBoxCornerRadiusBottomStart;
        float f4 = this.mBoxCornerRadiusBottomEnd;
        return new float[]{f, f, f2, f2, f3, f3, f4, f4};
    }

    private int getModePaddingTop() {
        int hintHeight;
        int i;
        int i2 = this.mBoxBackgroundMode;
        if (i2 == 1) {
            hintHeight = this.mLineModePaddingTop + ((int) this.mCOUICollapseTextHelper.getHintHeight());
            i = this.mLineModePaddingMiddle;
        } else if (i2 != 2 && i2 != 3) {
            return 0;
        } else {
            hintHeight = this.mRectModePaddingTop;
            i = (int) (this.mCOUICollapseTextHelper.getCollapsedTextHeight() / 2.0f);
        }
        return hintHeight + i;
    }

    private void initHintMode(Context context, AttributeSet attributeSet, int i) {
        this.mCOUICollapseTextHelper.setTextSizeInterpolator(new COUILinearInterpolator());
        this.mCOUICollapseTextHelper.setPositionInterpolator(new COUILinearInterpolator());
        this.mCOUICollapseTextHelper.setCollapsedTextGravity(8388659);
        this.mPathInterpolator1 = new COUIMoveEaseInterpolator();
        this.mPathInterpolator2 = new COUIInEaseInterpolator();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIEditText, i, R$style.Widget_COUI_EditText_HintAnim_Line);
        this.mHintEnabled = obtainStyledAttributes.getBoolean(R$styleable.COUIEditText_couiHintEnabled, false);
        setTopHint(obtainStyledAttributes.getText(R$styleable.COUIEditText_android_hint));
        if (this.mHintEnabled) {
            this.mHintAnimationEnabled = obtainStyledAttributes.getBoolean(R$styleable.COUIEditText_couiHintAnimationEnabled, true);
        }
        this.mRectModePaddingTop = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIEditText_rectModePaddingTop, 0);
        float dimension = obtainStyledAttributes.getDimension(R$styleable.COUIEditText_cornerRadius, 0.0f);
        this.mBoxCornerRadiusTopStart = dimension;
        this.mBoxCornerRadiusTopEnd = dimension;
        this.mBoxCornerRadiusBottomEnd = dimension;
        this.mBoxCornerRadiusBottomStart = dimension;
        this.mFocusedStrokeColor = obtainStyledAttributes.getColor(R$styleable.COUIEditText_couiStrokeColor, COUIContextUtil.getAttrColor(context, R$attr.couiColorPrimary, 0));
        this.mStrokeWidth = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIEditText_couiStrokeWidth, 0);
        this.mStrokeWidthFocused = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIEditText_couiFocusStrokeWidth, this.mStrokeWidthFocused);
        this.mLinePadding = context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_line_padding);
        if (this.mHintEnabled) {
            this.mLabelCutoutPadding = context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_label_cutout_padding);
            this.mLineModePaddingTop = context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_line_padding_top);
            this.mLineModePaddingMiddle = context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_line_padding_middle);
        }
        int i2 = obtainStyledAttributes.getInt(R$styleable.COUIEditText_couiBackgroundMode, 0);
        setBoxBackgroundMode(i2);
        if (this.mBoxBackgroundMode != 0) {
            setBackgroundDrawable(null);
        }
        int i3 = R$styleable.COUIEditText_android_textColorHint;
        if (obtainStyledAttributes.hasValue(i3)) {
            ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(i3);
            this.mDefaultHintTextColor = colorStateList;
            this.mFocusedTextColor = colorStateList;
        }
        this.mDefaultStrokeColor = obtainStyledAttributes.getColor(R$styleable.COUIEditText_couiDefaultStrokeColor, 0);
        this.mDisabledColor = obtainStyledAttributes.getColor(R$styleable.COUIEditText_couiDisabledStrokeColor, 0);
        String string = obtainStyledAttributes.getString(R$styleable.COUIEditText_couiEditTextNoEllipsisText);
        this.mInputText = string;
        setText(string);
        setCollapsedTextAppearance(obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIEditText_collapsedTextSize, 0), obtainStyledAttributes.getColorStateList(R$styleable.COUIEditText_collapsedTextColor));
        if (i2 == 2) {
            this.mCOUICollapseTextHelper.setTypefaces(Typeface.create(COUIChangeTextUtil.MEDIUM_FONT, 0));
        }
        obtainStyledAttributes.recycle();
        this.mEmptyTextPaint = new Paint();
        TextPaint textPaint = new TextPaint();
        this.mTextPaint = textPaint;
        textPaint.setTextSize(getTextSize());
        Paint paint = new Paint();
        this.mNormalPaint = paint;
        paint.setColor(this.mDefaultStrokeColor);
        Paint paint2 = new Paint();
        this.mDisabledPaint = paint2;
        paint2.setColor(this.mDisabledColor);
        Paint paint3 = new Paint();
        this.mFocusedPaint = paint3;
        paint3.setColor(this.mFocusedStrokeColor);
        setEditText();
    }

    private boolean isEmpty(String str) {
        if (str == null) {
            return false;
        }
        return TextUtils.isEmpty(str);
    }

    private boolean isGravityCenterHorizontal() {
        if ((getGravity() & 7) == 1) {
            return true;
        }
        return false;
    }

    private boolean isRtlMode() {
        if (getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    private void onApplyBoxBackgroundMode() {
        assignBoxBackgroundByMode();
        updateTextInputBoxBounds();
    }

    private void openCutout() {
        if (cutoutEnabled()) {
            RectF rectF = this.mTmpRectF;
            this.mCOUICollapseTextHelper.getCollapsedTextActualBounds(rectF);
            applyCutoutPadding(rectF);
            ((COUICutoutDrawable) this.mBoxBackground).setCutout(rectF);
        }
    }

    private void setBoxAttributes() {
        if (this.mBoxBackgroundMode == 2 && this.mFocusedStrokeColor == 0) {
            this.mFocusedStrokeColor = this.mFocusedTextColor.getColorForState(getDrawableState(), this.mFocusedTextColor.getDefaultColor());
        }
    }

    private void setEditText() {
        CharSequence charSequence;
        onApplyBoxBackgroundMode();
        this.mCOUICollapseTextHelper.setExpandedTextSize(getTextSize());
        int gravity = getGravity();
        this.mCOUICollapseTextHelper.setCollapsedTextGravity((gravity & -113) | 48);
        this.mCOUICollapseTextHelper.setExpandedTextGravity(gravity);
        if (this.mDefaultHintTextColor == null) {
            this.mDefaultHintTextColor = getHintTextColors();
        }
        CharSequence charSequence2 = null;
        if (this.mHintEnabled) {
            charSequence = null;
        } else {
            charSequence = "";
        }
        setHint(charSequence);
        if (TextUtils.isEmpty(this.mHint)) {
            CharSequence hint = getHint();
            this.mOriginalHint = hint;
            setTopHint(hint);
            if (!this.mHintEnabled) {
                charSequence2 = "";
            }
            setHint(charSequence2);
        }
        this.mIsProvidingHint = true;
        updateLabelState(false, true);
        if (this.mHintEnabled) {
            updateModePadding();
        }
    }

    private void setEllipsize() {
        int i;
        if (isFocused()) {
            if (this.mIsEllipsis) {
                setText(this.mInputText);
                if (this.mClickSelectionPosition >= getSelectionEnd()) {
                    i = getSelectionEnd();
                } else {
                    i = this.mClickSelectionPosition;
                }
                setSelection(i);
            }
            this.mIsEllipsis = false;
        } else if (this.mTextPaint.measureText(String.valueOf(getText())) > ((float) getWidth()) && !this.mIsEllipsis) {
            this.mInputText = String.valueOf(getText());
            this.mIsEllipsis = true;
            setText(TextUtils.ellipsize(getText(), this.mTextPaint, (float) getWidth(), TextUtils.TruncateAt.END));
            if (this.mErrorState) {
                setErrorState(true);
            }
        }
    }

    private void setHintInternal(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.mHint)) {
            this.mHint = charSequence;
            this.mCOUICollapseTextHelper.setText(charSequence);
            if (!this.mHintExpanded) {
                openCutout();
            }
            COUIErrorEditTextHelper cOUIErrorEditTextHelper = this.mErrorStateHelper;
            if (cOUIErrorEditTextHelper != null) {
                cOUIErrorEditTextHelper.setHintInternal(this.mCOUICollapseTextHelper);
            }
            setContentDescription(charSequence);
        }
    }

    /* access modifiers changed from: private */
    public void updateDeletableStatus(boolean z) {
        if (TextUtils.isEmpty(getText().toString())) {
            if (isGravityCenterHorizontal()) {
                setPaddingRelative(0, getPaddingTop(), getPaddingEnd(), getPaddingBottom());
            }
            if (this.mDeletable) {
                setCompoundDrawables(null, null, null, null);
            } else {
                post(this.mCancelDeleteIcon);
            }
            this.mDeletable = false;
        } else if (z) {
            if (this.mDeleteNormal != null && !this.mDeletable) {
                if (isGravityCenterHorizontal()) {
                    setPaddingRelative(getCompoundDrawablePadding() + this.mDeleteIconWidth, getPaddingTop(), getPaddingEnd(), getPaddingBottom());
                }
                if (isFastDeletable() && this.mShowDeleteIcon) {
                    post(this.mSetDeleteIcon);
                }
                this.mDeletable = true;
            }
        } else if (this.mDeletable) {
            if (isGravityCenterHorizontal()) {
                setPaddingRelative(0, getPaddingTop(), getPaddingEnd(), getPaddingBottom());
            }
            post(this.mCancelDeleteIcon);
            this.mDeletable = false;
        }
    }

    private void updateLineModeBackground() {
        if (this.mBoxBackgroundMode == 1) {
            if (!isEnabled()) {
                this.mDrawXProgress = 0.0f;
            } else if (hasFocus()) {
                if (!this.mLineExpanded) {
                    animateToShowBackground();
                }
            } else if (this.mLineExpanded) {
                animateToHideBackground();
            }
        }
    }

    private void updateModePadding() {
        int i;
        int i2;
        int modePaddingTop = getModePaddingTop();
        if (isRtlMode()) {
            i = getPaddingRight();
        } else {
            i = getPaddingLeft();
        }
        if (isRtlMode()) {
            i2 = getPaddingLeft();
        } else {
            i2 = getPaddingRight();
        }
        ViewCompat.setPaddingRelative(this, i, modePaddingTop, i2, getPaddingBottom());
    }

    private void updateTextInputBoxBounds() {
        if (this.mBoxBackgroundMode != 0 && this.mBoxBackground != null && getRight() != 0) {
            this.mBoxBackground.setBounds(0, getBoundsTop(), getWidth(), getHeight());
            applyBoxAttributes();
        }
    }

    private void updateTextInputBoxState() {
        int i;
        if (this.mBoxBackground != null && (i = this.mBoxBackgroundMode) != 0 && i == 2) {
            if (!isEnabled()) {
                this.mBoxStrokeColor = this.mDisabledColor;
            } else if (hasFocus()) {
                this.mBoxStrokeColor = this.mFocusedStrokeColor;
            } else {
                this.mBoxStrokeColor = this.mDefaultStrokeColor;
            }
            applyBoxAttributes();
        }
    }

    public void addOnErrorStateChangedListener(OnErrorStateChangedListener onErrorStateChangedListener) {
        this.mErrorStateHelper.addOnErrorStateChangedListener(onErrorStateChangedListener);
    }

    public boolean cutoutIsOpen() {
        if (!cutoutEnabled() || !((COUICutoutDrawable) this.mBoxBackground).hasCutout()) {
            return false;
        }
        return true;
    }

    public void destroyAnimators() {
        ValueAnimator valueAnimator = this.mAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.mAnimator.removeAllListeners();
            this.mAnimator.removeAllUpdateListeners();
            this.mAnimator = null;
        }
        ValueAnimator valueAnimator2 = this.mAnimator1;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.mAnimator1.removeAllListeners();
            this.mAnimator1.removeAllUpdateListeners();
            this.mAnimator1 = null;
        }
        ValueAnimator valueAnimator3 = this.mAnimator2;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
            this.mAnimator2.removeAllListeners();
            this.mAnimator2.removeAllUpdateListeners();
            this.mAnimator2 = null;
        }
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        AccessibilityTouchHelper accessibilityTouchHelper;
        if (!isDeleteButtonExist() || (accessibilityTouchHelper = this.mTouchHelper) == null || !accessibilityTouchHelper.dispatchHoverEvent(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public void dispatchStartTemporaryDetach() {
        super.dispatchStartTemporaryDetach();
        if (this.mForceFinishDetach) {
            onStartTemporaryDetach();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (getMaxLines() < 2 && this.mIsEllipsisEnabled) {
            setEllipsize();
        }
        if (getHintTextColors() != this.mDefaultHintTextColor) {
            updateLabelState(false);
        }
        int save = canvas.save();
        canvas.translate((float) getScrollX(), (float) getScrollY());
        if (this.mHintEnabled || getText().length() == 0) {
            this.mCOUICollapseTextHelper.draw(canvas);
        } else {
            canvas.drawText(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, 0.0f, 0.0f, this.mEmptyTextPaint);
        }
        if (this.mBoxBackground != null && this.mBoxBackgroundMode == 2) {
            if (getScrollX() != 0) {
                updateTextInputBoxBounds();
            }
            if (!this.mErrorStateHelper.isErrorState()) {
                this.mBoxBackground.draw(canvas);
            } else {
                this.mErrorStateHelper.drawModeBackgroundRect(canvas, this.mBoxBackground, this.mBoxStrokeColor);
            }
        }
        if (this.mBoxBackgroundMode == 1) {
            int height = getHeight();
            this.mFocusedPaint.setAlpha(this.mFocusedAlpha);
            if (!isEnabled()) {
                if (!this.mJustShowFocusLine) {
                    canvas.drawRect(0.0f, (float) (height - this.mStrokeWidth), (float) getWidth(), (float) height, this.mDisabledPaint);
                }
            } else if (!this.mErrorStateHelper.isErrorState()) {
                if (!this.mJustShowFocusLine) {
                    canvas.drawRect(0.0f, (float) (height - this.mStrokeWidth), (float) getWidth(), (float) height, this.mNormalPaint);
                }
                if (hasFocus()) {
                    canvas.drawRect(0.0f, (float) (height - this.mStrokeWidthFocused), this.mDrawXProgress * ((float) getWidth()), (float) height, this.mFocusedPaint);
                }
            } else {
                this.mErrorStateHelper.drawModeBackgroundLine(canvas, height, getWidth(), (int) (this.mDrawXProgress * ((float) getWidth())), this.mNormalPaint, this.mFocusedPaint);
            }
        }
        canvas.restoreToCount(save);
        super.draw(canvas);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0048  */
    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void drawableStateChanged() {
        /*
            r4 = this;
            boolean r0 = r4.mInDrawableStateChanged
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            r0 = 1
            r4.mInDrawableStateChanged = r0
            super.drawableStateChanged()
            int[] r1 = r4.getDrawableState()
            boolean r2 = r4.mHintEnabled
            r3 = 0
            if (r2 == 0) goto L_0x0026
            boolean r2 = androidx.core.view.ViewCompat.isLaidOut(r4)
            if (r2 == 0) goto L_0x0021
            boolean r2 = r4.isEnabled()
            if (r2 == 0) goto L_0x0021
            goto L_0x0022
        L_0x0021:
            r0 = r3
        L_0x0022:
            r4.updateLabelState(r0)
            goto L_0x0029
        L_0x0026:
            r4.updateLabelState(r3)
        L_0x0029:
            r4.updateLineModeBackground()
            boolean r0 = r4.mHintEnabled
            if (r0 == 0) goto L_0x0045
            r4.updateTextInputBoxBounds()
            r4.updateTextInputBoxState()
            com.coui.appcompat.edittext.COUICutoutDrawable$COUICollapseTextHelper r0 = r4.mCOUICollapseTextHelper
            if (r0 == 0) goto L_0x0045
            boolean r0 = r0.setState(r1)
            r0 = r0 | r3
            com.coui.appcompat.edittext.COUIErrorEditTextHelper r2 = r4.mErrorStateHelper
            r2.drawableStateChanged(r1)
            goto L_0x0046
        L_0x0045:
            r0 = r3
        L_0x0046:
            if (r0 == 0) goto L_0x004b
            r4.invalidate()
        L_0x004b:
            r4.mInDrawableStateChanged = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.edittext.COUIEditText.drawableStateChanged():void");
    }

    public void forceFinishDetach() {
        this.mForceFinishDetach = true;
    }

    public Rect getBackgroundRect() {
        int i = this.mBoxBackgroundMode;
        if ((i == 1 || i == 2 || i == 3) && getBoxBackground() != null) {
            getBoxBackground().getBounds();
        }
        return null;
    }

    public int getBoxStrokeColor() {
        return this.mFocusedStrokeColor;
    }

    public String getCouiEditTexttNoEllipsisText() {
        if (this.mIsEllipsis) {
            return this.mInputText;
        }
        return String.valueOf(getText());
    }

    public int getDeleteButtonLeft() {
        int i;
        Drawable drawable = this.mDeleteNormal;
        if (drawable != null) {
            i = drawable.getIntrinsicWidth();
        } else {
            i = 0;
        }
        return ((getRight() - getLeft()) - getPaddingRight()) - i;
    }

    public int getDeleteIconWidth() {
        return this.mDeleteIconWidth;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        if (this.mHintEnabled) {
            return this.mHint;
        }
        return null;
    }

    public int getLabelMarginTop() {
        if (this.mHintEnabled) {
            return (int) (this.mCOUICollapseTextHelper.getCollapsedTextHeight() / 2.0f);
        }
        return 0;
    }

    public OnTextDeletedListener getTextDeleteListener() {
        return this.mTextDeleteListener;
    }

    public boolean isDeleteButtonExist() {
        if (!this.mQuickDelete || isEmpty(getText().toString()) || !hasFocus()) {
            return false;
        }
        return true;
    }

    public boolean isEllipsisEnabled() {
        return this.mIsEllipsisEnabled;
    }

    public boolean isErrorState() {
        return this.mErrorStateHelper.isErrorState();
    }

    public boolean isFastDeletable() {
        return this.mQuickDelete;
    }

    public boolean isHintEnabled() {
        return this.mHintEnabled;
    }

    public boolean isProvidingHint() {
        return this.mIsProvidingHint;
    }

    public boolean isShowDeleteIcon() {
        return this.mShowDeleteIcon;
    }

    public boolean ismHintAnimationEnabled() {
        return this.mHintAnimationEnabled;
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    @Nullable
    public InputConnection onCreateInputConnection(@NonNull EditorInfo editorInfo) {
        InputConnectionListener inputConnectionListener = this.mInputConnectionListener;
        if (inputConnectionListener != null) {
            inputConnectionListener.onCreateInputConnection();
        }
        return super.onCreateInputConnection(editorInfo);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mInputConnectionListener != null) {
            this.mInputConnectionListener = null;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mErrorStateHelper.onDraw(canvas);
    }

    public void onFastDelete() {
        Editable text = getText();
        text.delete(0, text.length());
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (this.mQuickDelete) {
            updateDeletableStatus(z);
        }
        View.OnFocusChangeListener onFocusChangeListener = this.mEditFocusChangeListener;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(this, z);
        }
    }

    @Override // android.widget.TextView, android.view.KeyEvent.Callback, android.view.View
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!this.mQuickDelete || i != 67) {
            return super.onKeyDown(i, keyEvent);
        }
        super.onKeyDown(i, keyEvent);
        OnPasswordDeletedListener onPasswordDeletedListener = this.mPasswordDeleteListener;
        if (onPasswordDeletedListener == null) {
            return true;
        }
        onPasswordDeletedListener.onPasswordDeleted();
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.mBoxBackground != null) {
            updateTextInputBoxBounds();
        }
        if (this.mHintEnabled) {
            updateModePadding();
        }
        int compoundPaddingLeft = getCompoundPaddingLeft();
        int width = getWidth() - getCompoundPaddingRight();
        int calculateCollapsedTextTopBounds = calculateCollapsedTextTopBounds();
        this.mCOUICollapseTextHelper.setExpandedBounds(compoundPaddingLeft, getCompoundPaddingTop(), width, getHeight() - getCompoundPaddingBottom());
        this.mCOUICollapseTextHelper.setCollapsedBounds(compoundPaddingLeft, calculateCollapsedTextTopBounds, width, getHeight() - getCompoundPaddingBottom());
        this.mCOUICollapseTextHelper.recalculate();
        if (cutoutEnabled() && !this.mHintExpanded) {
            openCutout();
        }
        this.mErrorStateHelper.onLayout(this.mCOUICollapseTextHelper);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        String str;
        if (getMaxLines() < 2 && this.mIsEllipsisEnabled && (parcelable instanceof COUISavedState) && (str = ((COUISavedState) parcelable).mText) != null) {
            setText(str);
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        if (getMaxLines() >= 2 || !this.mIsEllipsisEnabled || isFocused()) {
            return onSaveInstanceState;
        }
        COUISavedState cOUISavedState = new COUISavedState(onSaveInstanceState);
        cOUISavedState.mText = getCouiEditTexttNoEllipsisText();
        return cOUISavedState;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.mShowDeleteIcon && this.mQuickDelete && !TextUtils.isEmpty(getText()) && hasFocus()) {
            Rect rect = new Rect();
            if (!getContentRect(rect) || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                z = false;
            } else {
                z = true;
            }
            if (this.mDeletable && z) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.mShouldHandleDelete = true;
                    return true;
                } else if (action != 1) {
                    if (action == 2 && this.mShouldHandleDelete) {
                        return true;
                    }
                } else if (this.mShouldHandleDelete) {
                    OnTextDeletedListener onTextDeletedListener = this.mTextDeleteListener;
                    if (onTextDeletedListener != null && onTextDeletedListener.onTextDeleted()) {
                        return true;
                    }
                    onFastDelete();
                    this.mShouldHandleDelete = false;
                    return true;
                }
            }
        }
        View.OnTouchListener onTouchListener = this.mCustomEditTextTouchListener;
        if (onTouchListener != null) {
            onTouchListener.onTouch(this, motionEvent);
        }
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        this.mClickSelectionPosition = getSelectionEnd();
        return onTouchEvent;
    }

    public void refresh() {
        TypedArray typedArray;
        Drawable drawable;
        String resourceTypeName = getResources().getResourceTypeName(this.mRefreshStyle);
        if ("attr".equals(resourceTypeName)) {
            typedArray = getContext().getTheme().obtainStyledAttributes(null, R$styleable.COUIEditText, this.mRefreshStyle, 0);
        } else if (TtmlNode.TAG_STYLE.equals(resourceTypeName)) {
            typedArray = getContext().getTheme().obtainStyledAttributes(null, R$styleable.COUIEditText, 0, this.mRefreshStyle);
        } else {
            return;
        }
        int i = R$styleable.COUIEditText_android_textColorHint;
        if (typedArray.hasValue(i)) {
            ColorStateList colorStateList = typedArray.getColorStateList(i);
            this.mDefaultHintTextColor = colorStateList;
            this.mFocusedTextColor = colorStateList;
            if (colorStateList == null) {
                this.mDefaultHintTextColor = getHintTextColors();
            }
        }
        this.mErrorColor = typedArray.getColor(R$styleable.COUIEditText_couiEditTextErrorColor, COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorErrorTextBg));
        this.mFocusedStrokeColor = typedArray.getColor(R$styleable.COUIEditText_couiStrokeColor, COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorPrimary, 0));
        this.mDefaultStrokeColor = typedArray.getColor(R$styleable.COUIEditText_couiDefaultStrokeColor, 0);
        this.mDisabledColor = typedArray.getColor(R$styleable.COUIEditText_couiDisabledStrokeColor, 0);
        this.mErrorStateHelper.setErrorColor(this.mErrorColor);
        this.mNormalPaint.setColor(this.mDefaultStrokeColor);
        this.mDisabledPaint.setColor(this.mDisabledColor);
        this.mFocusedPaint.setColor(this.mFocusedStrokeColor);
        this.mDeleteNormal = typedArray.getDrawable(R$styleable.COUIEditText_couiEditTextDeleteIconNormal);
        this.mDeletePressed = typedArray.getDrawable(R$styleable.COUIEditText_couiEditTextDeleteIconPressed);
        Drawable drawable2 = this.mDeleteNormal;
        if (drawable2 != null) {
            this.mDeleteIconWidth = drawable2.getIntrinsicWidth();
            int intrinsicHeight = this.mDeleteNormal.getIntrinsicHeight();
            this.mDeleteIconHeight = intrinsicHeight;
            this.mDeleteNormal.setBounds(0, 0, this.mDeleteIconWidth, intrinsicHeight);
        }
        Drawable drawable3 = this.mDeletePressed;
        if (drawable3 != null) {
            drawable3.setBounds(0, 0, this.mDeleteIconWidth, this.mDeleteIconHeight);
        }
        if (this.mQuickDelete && this.mShowDeleteIcon && !TextUtils.isEmpty(getText()) && hasFocus() && this.mDeletable && (drawable = this.mDeleteNormal) != null) {
            setCompoundDrawables(null, null, drawable, null);
        }
        updateTextInputBoxState();
        typedArray.recycle();
        invalidate();
    }

    public void removeOnErrorStateChangedListener(OnErrorStateChangedListener onErrorStateChangedListener) {
        this.mErrorStateHelper.removeOnErrorStateChangedListener(onErrorStateChangedListener);
    }

    public void setBoxBackgroundMode(int i) {
        if (i != this.mBoxBackgroundMode) {
            this.mBoxBackgroundMode = i;
            onApplyBoxBackgroundMode();
        }
    }

    public void setBoxStrokeColor(int i) {
        if (this.mFocusedStrokeColor != i) {
            this.mFocusedStrokeColor = i;
            this.mFocusedPaint.setColor(i);
            updateTextInputBoxState();
        }
    }

    public void setCollapsedTextAppearance(int i, ColorStateList colorStateList) {
        this.mCOUICollapseTextHelper.setCollapsedTextAppearance(i, colorStateList);
        this.mFocusedTextColor = this.mCOUICollapseTextHelper.getCollapsedTextColor();
        updateLabelState(false);
        this.mErrorStateHelper.setCollapsedTextAppearance(i, colorStateList);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        if (drawable3 != null) {
            this.mDrawableSizeRight = drawable3.getBounds().width();
        } else {
            this.mDrawableSizeRight = 0;
        }
    }

    public void setCouiEditTexttNoEllipsisText(String str) {
        this.mInputText = str;
        setText(str);
    }

    public void setCustomEditTextOnTouchListener(View.OnTouchListener onTouchListener) {
        this.mCustomEditTextTouchListener = onTouchListener;
    }

    public void setDefaultStrokeColor(int i) {
        if (this.mDefaultStrokeColor != i) {
            this.mDefaultStrokeColor = i;
            this.mNormalPaint.setColor(i);
            updateTextInputBoxState();
        }
    }

    public void setDisabledStrokeColor(int i) {
        if (this.mDisabledColor != i) {
            this.mDisabledColor = i;
            this.mDisabledPaint.setColor(i);
            updateTextInputBoxState();
        }
    }

    public void setEditFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.mEditFocusChangeListener = onFocusChangeListener;
    }

    public void setEditTextColor(int i) {
        setTextColor(i);
        this.mErrorStateHelper.setOriginalTextColors(getTextColors());
    }

    public void setEditTextDeleteIconNormal(Drawable drawable) {
        if (drawable != null) {
            this.mDeleteNormal = drawable;
            this.mDeleteIconWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = this.mDeleteNormal.getIntrinsicHeight();
            this.mDeleteIconHeight = intrinsicHeight;
            this.mDeleteNormal.setBounds(0, 0, this.mDeleteIconWidth, intrinsicHeight);
            invalidate();
        }
    }

    public void setEditTextDeleteIconPressed(Drawable drawable) {
        if (drawable != null) {
            this.mDeletePressed = drawable;
            drawable.setBounds(0, 0, this.mDeleteIconWidth, this.mDeleteIconHeight);
            invalidate();
        }
    }

    public void setEditTextErrorColor(int i) {
        if (i != this.mErrorColor) {
            this.mErrorColor = i;
            this.mErrorStateHelper.setErrorColor(i);
            invalidate();
        }
    }

    public void setErrorState(boolean z) {
        this.mErrorState = z;
        this.mErrorStateHelper.setErrorState(z);
    }

    public void setFastDeletable(boolean z) {
        if (this.mQuickDelete != z) {
            this.mQuickDelete = z;
            if (z && this.mCOUITextWatcher == null) {
                COUITextWatcher cOUITextWatcher = new COUITextWatcher();
                this.mCOUITextWatcher = cOUITextWatcher;
                addTextChangedListener(cOUITextWatcher);
            }
        }
    }

    public void setHintEnabled(boolean z) {
        if (z != this.mHintEnabled) {
            this.mHintEnabled = z;
            if (!z) {
                this.mIsProvidingHint = false;
                if (!TextUtils.isEmpty(this.mHint) && TextUtils.isEmpty(getHint())) {
                    setHint(this.mHint);
                }
                setHintInternal(null);
                return;
            }
            CharSequence hint = getHint();
            if (!TextUtils.isEmpty(hint)) {
                if (TextUtils.isEmpty(this.mHint)) {
                    setTopHint(hint);
                }
                setHint((CharSequence) null);
            }
            this.mIsProvidingHint = true;
        }
    }

    public void setInputConnectionListener(InputConnectionListener inputConnectionListener) {
        this.mInputConnectionListener = inputConnectionListener;
    }

    public void setIsEllipsisEnabled(boolean z) {
        this.mIsEllipsisEnabled = z;
    }

    public void setJustShowFocusLine(boolean z) {
        this.mJustShowFocusLine = z;
    }

    public void setOnTextDeletedListener(OnTextDeletedListener onTextDeletedListener) {
        this.mTextDeleteListener = onTextDeletedListener;
    }

    public void setShowDeleteIcon(boolean z) {
        this.mShowDeleteIcon = z;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        Selection.setSelection(getText(), length());
    }

    public void setTextDeletedListener(OnPasswordDeletedListener onPasswordDeletedListener) {
        this.mPasswordDeleteListener = onPasswordDeletedListener;
    }

    public void setTopHint(CharSequence charSequence) {
        setHintInternal(charSequence);
    }

    public void setmHintAnimationEnabled(boolean z) {
        this.mHintAnimationEnabled = z;
    }

    public void updateLabelState(boolean z) {
        updateLabelState(z, false);
    }

    public COUIEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842862);
    }

    private void updateLabelState(boolean z, boolean z2) {
        COUICutoutDrawable.COUICollapseTextHelper cOUICollapseTextHelper;
        ColorStateList colorStateList;
        boolean isEnabled = isEnabled();
        boolean z3 = !TextUtils.isEmpty(getText());
        if (this.mDefaultHintTextColor != null) {
            this.mDefaultHintTextColor = getHintTextColors();
            COUICutoutDrawable.COUICollapseTextHelper cOUICollapseTextHelper2 = this.mCOUICollapseTextHelper;
            if (cOUICollapseTextHelper2 != null) {
                cOUICollapseTextHelper2.setCollapsedTextColor(this.mFocusedTextColor);
                this.mCOUICollapseTextHelper.setExpandedTextColor(this.mDefaultHintTextColor);
            }
        }
        COUICutoutDrawable.COUICollapseTextHelper cOUICollapseTextHelper3 = this.mCOUICollapseTextHelper;
        if (cOUICollapseTextHelper3 != null) {
            if (!isEnabled) {
                cOUICollapseTextHelper3.setCollapsedTextColor(ColorStateList.valueOf(this.mDisabledColor));
                this.mCOUICollapseTextHelper.setExpandedTextColor(ColorStateList.valueOf(this.mDisabledColor));
            } else if (hasFocus() && (colorStateList = this.mFocusedTextColor) != null) {
                this.mCOUICollapseTextHelper.setCollapsedTextColor(colorStateList);
            }
        }
        if (z3 || (isEnabled() && hasFocus())) {
            if (z2 || this.mHintExpanded) {
                collapseHint(z);
            }
        } else if ((z2 || !this.mHintExpanded) && isHintEnabled()) {
            expandHint(z);
        }
        COUIErrorEditTextHelper cOUIErrorEditTextHelper = this.mErrorStateHelper;
        if (cOUIErrorEditTextHelper != null && (cOUICollapseTextHelper = this.mCOUICollapseTextHelper) != null) {
            cOUIErrorEditTextHelper.updateLabelState(cOUICollapseTextHelper);
        }
    }

    @SuppressLint({"WrongConstant"})
    public COUIEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        COUICutoutDrawable.COUICollapseTextHelper cOUICollapseTextHelper = new COUICutoutDrawable.COUICollapseTextHelper(this);
        this.mCOUICollapseTextHelper = cOUICollapseTextHelper;
        this.mShouldHandleDelete = false;
        this.mQuickDelete = false;
        this.mDeletable = false;
        this.mTextDeleteListener = null;
        this.mPasswordDeleteListener = null;
        this.mForceFinishDetach = false;
        this.mDeleteButton = null;
        this.mCOUITextWatcher = null;
        this.mStrokeWidth = 1;
        this.mStrokeWidthFocused = 3;
        this.mTmpRectF = new RectF();
        this.mIsEllipsis = false;
        this.mIsEllipsisEnabled = false;
        this.mInputText = "";
        this.mClickSelectionPosition = 0;
        this.mShowDeleteIcon = true;
        this.mJustShowFocusLine = false;
        this.mCancelDeleteIcon = new Runnable() { // from class: com.coui.appcompat.edittext.COUIEditText.1
            @Override // java.lang.Runnable
            public void run() {
                COUIEditText.this.setCompoundDrawables(null, null, null, null);
            }
        };
        this.mSetDeleteIcon = new Runnable() { // from class: com.coui.appcompat.edittext.COUIEditText.2
            @Override // java.lang.Runnable
            public void run() {
                COUIEditText cOUIEditText = COUIEditText.this;
                cOUIEditText.setCompoundDrawables(null, null, cOUIEditText.mDeleteNormal, null);
            }
        };
        if (attributeSet != null) {
            this.mRefreshStyle = attributeSet.getStyleAttribute();
        }
        if (this.mRefreshStyle == 0) {
            this.mRefreshStyle = i;
        }
        this.mContext = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIEditText, i, 0);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.COUIEditText_quickDelete, false);
        this.mErrorColor = obtainStyledAttributes.getColor(R$styleable.COUIEditText_couiEditTextErrorColor, COUIContextUtil.getAttrColor(context, R$attr.couiColorErrorTextBg));
        this.mDeleteNormal = obtainStyledAttributes.getDrawable(R$styleable.COUIEditText_couiEditTextDeleteIconNormal);
        this.mDeletePressed = obtainStyledAttributes.getDrawable(R$styleable.COUIEditText_couiEditTextDeleteIconPressed);
        this.mIsEllipsisEnabled = obtainStyledAttributes.getBoolean(R$styleable.COUIEditText_couiEditTextIsEllipsis, true);
        int i2 = obtainStyledAttributes.getInt(R$styleable.COUIEditText_couiEditTextHintLines, 1);
        cOUICollapseTextHelper.setHintLines(i2);
        obtainStyledAttributes.recycle();
        setFastDeletable(z);
        Drawable drawable = this.mDeleteNormal;
        if (drawable != null) {
            this.mDeleteIconWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = this.mDeleteNormal.getIntrinsicHeight();
            this.mDeleteIconHeight = intrinsicHeight;
            this.mDeleteNormal.setBounds(0, 0, this.mDeleteIconWidth, intrinsicHeight);
        }
        Drawable drawable2 = this.mDeletePressed;
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, this.mDeleteIconWidth, this.mDeleteIconHeight);
        }
        cOUICollapseTextHelper.setHintPaddingStart((float) context.getResources().getDimensionPixelSize(R$dimen.coui_edit_text_hint_start_padding));
        AccessibilityTouchHelper accessibilityTouchHelper = new AccessibilityTouchHelper(this);
        this.mTouchHelper = accessibilityTouchHelper;
        ViewCompat.setAccessibilityDelegate(this, accessibilityTouchHelper);
        ViewCompat.setImportantForAccessibility(this, 1);
        this.mDeleteButton = this.mContext.getString(R$string.coui_slide_delete);
        this.mTouchHelper.invalidateRoot();
        this.mErrorStateHelper = new COUIErrorEditTextHelper(this, i2);
        initHintMode(context, attributeSet, i);
        this.mErrorStateHelper.init(this.mErrorColor, this.mStrokeWidthFocused, this.mBoxBackgroundMode, getCornerRadiiAsArray(), cOUICollapseTextHelper);
    }

    /* loaded from: classes5.dex */
    public class AccessibilityTouchHelper extends ExploreByTouchHelper implements View.OnClickListener {
        private View mHostView;
        private Rect mUninstallRect = null;
        private Rect mViewRect = null;

        public AccessibilityTouchHelper(View view) {
            super(view);
            this.mHostView = view;
        }

        private Rect getItemBounds(int i) {
            if (i != 0) {
                return new Rect();
            }
            if (this.mUninstallRect == null) {
                initUninstallRect();
            }
            return this.mUninstallRect;
        }

        private void initUninstallRect() {
            Rect rect = new Rect();
            this.mUninstallRect = rect;
            rect.left = COUIEditText.this.getDeleteButtonLeft();
            this.mUninstallRect.right = COUIEditText.this.getWidth();
            Rect rect2 = this.mUninstallRect;
            rect2.top = 0;
            rect2.bottom = COUIEditText.this.getHeight();
        }

        private void initViewRect() {
            Rect rect = new Rect();
            this.mViewRect = rect;
            rect.left = 0;
            rect.right = COUIEditText.this.getWidth();
            Rect rect2 = this.mViewRect;
            rect2.top = 0;
            rect2.bottom = COUIEditText.this.getHeight();
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public int getVirtualViewAt(float f, float f2) {
            if (this.mUninstallRect == null) {
                initUninstallRect();
            }
            Rect rect = this.mUninstallRect;
            if (f < ((float) rect.left) || f > ((float) rect.right) || f2 < ((float) rect.top) || f2 > ((float) rect.bottom) || !COUIEditText.this.isDeleteButtonExist()) {
                return Integer.MIN_VALUE;
            }
            return 0;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void getVisibleVirtualViews(List<Integer> list) {
            if (COUIEditText.this.isDeleteButtonExist()) {
                list.add(0);
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            if (i2 != 16) {
                return false;
            }
            if (i != 0 || !COUIEditText.this.isDeleteButtonExist()) {
                return true;
            }
            COUIEditText.this.onFastDelete();
            return true;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setContentDescription(COUIEditText.this.mDeleteButton);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (i == 0) {
                accessibilityNodeInfoCompat.setContentDescription(COUIEditText.this.mDeleteButton);
                accessibilityNodeInfoCompat.setClassName(Button.class.getName());
                accessibilityNodeInfoCompat.addAction(16);
            }
            accessibilityNodeInfoCompat.setBoundsInParent(getItemBounds(i));
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* loaded from: classes5.dex */
    public class COUITextWatcher implements TextWatcher {
        private COUITextWatcher() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            COUIEditText cOUIEditText = COUIEditText.this;
            cOUIEditText.updateDeletableStatus(cOUIEditText.hasFocus());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
