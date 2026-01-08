package com.coui.appcompat.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Px;
import androidx.appcompat.R;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.button.listener.OnSizeChangeListener;
import com.coui.appcompat.button.listener.OnTextChangeListener;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.roundRect.COUIRoundRectUtil;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.state.COUIMaskRippleDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.state.COUIStrokeDrawable;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.oj2;
import com.oplus.graphics.OplusOutlineAdapter;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$styleable;

/* loaded from: classes5.dex */
public class COUIButton extends AppCompatButton {
    public static final int BORDERLESS_BUTTON_ANIM = 0;
    public static final int COMMON_ROUND = 1;
    private static final float DEFAULT_BRIGHTNESS_MAX_VALUE = 0.8f;
    public static final float DEFAULT_RADIUS = -1.0f;
    public static final int DIALOG_BORDERLESS_BUTTON_ANIM = 2;
    public static final int FILL_BUTTON_ANIM = 1;
    private static final float HALF_HEIGHT = 2.0f;
    private static final int MAX_COLOR_VALUE = 255;
    public static final int RADIUS_HALF_HEIGHT = -1;
    public static final int SMOOTH_ROUND = 0;
    private static String TAG = "COUIButton";
    private boolean isLimitHeight;
    private boolean mAnimEnable;
    private int mAnimType;
    private final Path mBackgroundPath;
    private int mButtonHeight;
    private int mButtonMaxHeight;
    private int mButtonMaxWidth;
    private int mButtonWidth;
    private float[] mColorHsl;
    private float mCurrentBrightness;
    private float mCurrentScale;
    private String mDescText;
    private int mDisabledColor;
    private int mDrawableColor;
    private final Paint mFillPaint;
    private float mFocusedStrokeRadius;
    private boolean mIsDescType;
    private boolean mIsNeedVibrate;
    private COUIMaskEffectDrawable mMaskDrawable;
    private float mMaxBrightness;
    private int mMaxSingleLargeWidth;
    private boolean mNeedLimitMaxWidth;
    private OnSizeChangeListener mOnSizeChangeListener;
    private OnTextChangeListener mOnTextChangeListener;
    private Rect mOplusOutLineRect;
    private OplusOutlineAdapter mOplusOutline;
    private int mPressColor;
    private float mRadius;
    private float mRadiusOffset;
    private COUIMaskRippleDrawable mRippleBackgroundDrawable;
    private int mRoundType;
    private boolean mScaleEnable;
    private COUIStateEffectDrawable mStateEffectBackground;
    private int mStrokeColor;
    private COUIStrokeDrawable mStrokeDrawable;
    private Path mStrokePath;
    private RectF mStrokeRectF;
    private float mStrokeWidth;
    private int mStyle;
    private String mText;
    private Rect mTmpRect;
    private RectF mTmpRectF;
    private float mWeight;

    public COUIButton(Context context) {
        this(context, null);
    }

    private void adapterDisableColor(TypedArray typedArray) {
        Context context = getContext();
        int i = R$attr.couiColorDisable;
        int attrId = COUIContextUtil.getAttrId(context, i, 0);
        int i2 = R$styleable.COUIButton_disabledColor;
        int resourceId = typedArray.getResourceId(i2, 0);
        if (attrId == 0 || attrId != resourceId) {
            this.mDisabledColor = typedArray.getColor(i2, 0);
        } else {
            this.mDisabledColor = COUIContextUtil.getAttrColor(getContext(), i);
        }
    }

    private void drawButtonBackground(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.mAnimEnable) {
            int save = canvas.save();
            canvas.translate((float) getScrollX(), (float) getScrollY());
            this.mFillPaint.setStyle(Paint.Style.FILL);
            this.mFillPaint.setAntiAlias(true);
            if (this.mAnimType == 1) {
                Paint paint = this.mFillPaint;
                if (isEnabled()) {
                    i4 = this.mDrawableColor;
                } else {
                    i4 = this.mDisabledColor;
                }
                paint.setColor(i4);
            } else {
                this.mFillPaint.setColor(getStrokeButtonAnimatorColor(this.mDrawableColor));
            }
            if (this.mRoundType == 1) {
                float drawableRadius = getDrawableRadius();
                canvas.drawRoundRect(this.mTmpRectF, drawableRadius, drawableRadius, this.mFillPaint);
                if (this.mAnimType != 1) {
                    float drawableRadius2 = (getDrawableRadius(this.mStrokeRectF) + this.mRadiusOffset) - this.mStrokeWidth;
                    Paint paint2 = this.mFillPaint;
                    if (isEnabled()) {
                        i3 = this.mStrokeColor;
                    } else {
                        i3 = this.mDisabledColor;
                    }
                    paint2.setColor(i3);
                    this.mFillPaint.setStrokeWidth(this.mStrokeWidth);
                    this.mFillPaint.setStyle(Paint.Style.STROKE);
                    canvas.drawRoundRect(this.mStrokeRectF, drawableRadius2, drawableRadius2, this.mFillPaint);
                }
            } else if (isOs16()) {
                canvas.drawRect(this.mTmpRect, this.mFillPaint);
                if (this.mAnimType == 0) {
                    canvas.save();
                    Path path = this.mStrokePath;
                    RectF rectF = this.mStrokeRectF;
                    COUIShapePath.getSmoothRoundRectPath(path, rectF, getDrawableRadius(rectF), this.mWeight);
                    canvas.clipOutPath(this.mStrokePath);
                    if (isEnabled()) {
                        i2 = this.mStrokeColor;
                    } else {
                        i2 = this.mDisabledColor;
                    }
                    canvas.drawColor(i2);
                    canvas.restore();
                }
            } else {
                canvas.drawPath(this.mBackgroundPath, this.mFillPaint);
                if (this.mAnimType != 1) {
                    Paint paint3 = this.mFillPaint;
                    if (isEnabled()) {
                        i = this.mStrokeColor;
                    } else {
                        i = this.mDisabledColor;
                    }
                    paint3.setColor(i);
                    this.mFillPaint.setStrokeWidth(this.mStrokeWidth);
                    this.mFillPaint.setStyle(Paint.Style.STROKE);
                    COUIRoundRectUtil instance = COUIRoundRectUtil.getInstance();
                    RectF rectF2 = this.mStrokeRectF;
                    canvas.drawPath(instance.getPath(rectF2, (getDrawableRadius(rectF2) + this.mRadiusOffset) - this.mStrokeWidth), this.mFillPaint);
                }
            }
            canvas.restoreToCount(save);
        }
    }

    private void drawMaskAndStroke(Canvas canvas) {
        int save = canvas.save();
        canvas.translate((float) getScrollX(), (float) getScrollY());
        this.mMaskDrawable.draw(canvas);
        this.mStrokeDrawable.draw(canvas);
        canvas.restoreToCount(save);
    }

    private int getAnimatorColor() {
        if (!isEnabled()) {
            return this.mDisabledColor;
        }
        return ColorUtils.compositeColors(this.mMaskDrawable.getCompositeMaskColor(), this.mDrawableColor);
    }

    private SpannableString getDescTypeText(String str) {
        int paddingStart = (this.mButtonWidth - getPaddingStart()) - getPaddingRight();
        DescButtonTextSpan descButtonTextSpan = new DescButtonTextSpan(getContext(), str, this.mDescText, (this.mButtonMaxWidth - getPaddingStart()) - getPaddingRight(), paddingStart, (this.mButtonHeight - getPaddingBottom()) - getPaddingTop(), getCurrentTextColor(), getPaint(), isLayoutRTL());
        SpannableString spannableString = new SpannableString("  ");
        spannableString.setSpan(descButtonTextSpan, spannableString.length() - 1, spannableString.length(), 33);
        return spannableString;
    }

    private int getStrokeButtonAnimatorColor(int i) {
        return 0;
    }

    private void initStatefulBackground(Context context) {
        this.mFocusedStrokeRadius = context.getResources().getDimension(R$dimen.default_focus_stroke_radius);
        Drawable background = getBackground();
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = new COUIMaskEffectDrawable(context, 0);
        this.mMaskDrawable = cOUIMaskEffectDrawable;
        cOUIMaskEffectDrawable.setMaskPath(this.mBackgroundPath);
        this.mMaskDrawable.setCallback(this);
        COUIStrokeDrawable cOUIStrokeDrawable = new COUIStrokeDrawable(context);
        this.mStrokeDrawable = cOUIStrokeDrawable;
        cOUIStrokeDrawable.setStrokePath(this.mBackgroundPath);
        this.mStrokeDrawable.setCallback(this);
        COUIMaskRippleDrawable cOUIMaskRippleDrawable = new COUIMaskRippleDrawable(context);
        this.mRippleBackgroundDrawable = cOUIMaskRippleDrawable;
        cOUIMaskRippleDrawable.setCustomRippleMask();
        this.mRippleBackgroundDrawable.setMaskPath(this.mBackgroundPath);
        Drawable[] drawableArr = new Drawable[2];
        if (background == null) {
            background = new ColorDrawable(0);
        }
        drawableArr[0] = background;
        drawableArr[1] = this.mRippleBackgroundDrawable;
        this.mStateEffectBackground = new COUIStateEffectDrawable(drawableArr);
        setScaleEnable(this.mScaleEnable);
        super.setBackground(this.mStateEffectBackground);
        setAnimType(this.mAnimType);
    }

    private boolean isLayoutRTL() {
        if (ViewCompat.getLayoutDirection(this) == 1) {
            return true;
        }
        return false;
    }

    private boolean isOs16() {
        if (RoundCornerUtil.getSmoothStyleType() == 1) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setText$0(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(getDescTypeText(charSequence.toString()), bufferType);
    }

    private int limitLargeButtonMaxWidth(int i) {
        if (!this.mNeedLimitMaxWidth || i == 0 || getLayoutParams() == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int i2 = this.mButtonMaxWidth;
        int i3 = this.mMaxSingleLargeWidth;
        if (i2 <= i3) {
            return 0;
        }
        layoutParams.width = i3;
        return View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
    }

    private void performHapticFeedback() {
        if (this.mIsNeedVibrate) {
            performHapticFeedback(302);
        }
    }

    private void setIsDescTypeStyle() {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_btn_desc_padding_horizontal);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_btn_desc_padding_vertical);
        setPaddingRelative(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        setGravity(17);
        int dpG2Size = (int) COUIChangeTextUtil.getDpG2Size((float) getResources().getDimensionPixelSize(R$dimen.coui_btn_desc_height_min), getResources().getConfiguration().fontScale);
        setMinHeight(dpG2Size);
        setMinimumHeight(dpG2Size);
        setMinWidth(0);
        setMinimumWidth(0);
        requestLayout();
    }

    private void startAnimMode() {
        if (this.mAnimType == 1) {
            setBackgroundDrawable(null);
        }
    }

    private boolean supportAddOnSmoothRound() {
        if (!isOs16() || this.mRoundType != 0) {
            return false;
        }
        return true;
    }

    private void updateRoundRectPath() {
        COUIShapePath.getRoundRectPath(this.mBackgroundPath, this.mTmpRectF, getDrawableRadius());
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (isEnabled() && motionEvent.getActionMasked() == 9) {
            this.mMaskDrawable.setHoverEntered();
        }
        if (motionEvent.getActionMasked() == 10 && isHovered()) {
            this.mMaskDrawable.setHoverExited();
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        updateRoundRectPath();
        super.draw(canvas);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = this.mMaskDrawable;
        if (cOUIMaskEffectDrawable != null) {
            cOUIMaskEffectDrawable.setState(getDrawableState());
        }
        COUIStrokeDrawable cOUIStrokeDrawable = this.mStrokeDrawable;
        if (cOUIStrokeDrawable != null) {
            cOUIStrokeDrawable.setState(getDrawableState());
        }
    }

    public String getDescText() {
        return this.mDescText;
    }

    public int getDrawableColor() {
        return this.mDrawableColor;
    }

    public float getDrawableRadius() {
        return getDrawableRadius(this.mTmpRect);
    }

    public int getMeasureMaxHeight() {
        return this.mButtonMaxHeight;
    }

    public int getMeasureMaxWidth() {
        return this.mButtonMaxWidth;
    }

    public int getRoundType() {
        return this.mRoundType;
    }

    @Override // android.view.View
    public int getSolidColor() {
        if (!this.mAnimEnable || this.mAnimType != 1) {
            return super.getSolidColor();
        }
        return getAnimatorColor();
    }

    public float getStrokeWidth() {
        return this.mStrokeWidth;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        if (isDescType()) {
            return this.mText;
        }
        return super.getText();
    }

    @Override // android.widget.TextView, android.graphics.drawable.Drawable.Callback, android.view.View
    public void invalidateDrawable(@NonNull Drawable drawable) {
        super.invalidateDrawable(drawable);
        invalidate();
    }

    public boolean isDescType() {
        if (!this.mIsDescType || TextUtils.isEmpty(this.mText) || TextUtils.isEmpty(this.mDescText)) {
            return false;
        }
        return true;
    }

    public boolean isLimitHeight() {
        return this.isLimitHeight;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        drawButtonBackground(canvas);
        drawMaskAndStroke(canvas);
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z) {
            this.mStrokeDrawable.setFocusEntered();
            this.mMaskDrawable.setFocusEntered();
        } else {
            this.mStrokeDrawable.setFocusExited();
            this.mMaskDrawable.setFocusExited();
        }
        ViewParent parent = getParent();
        if (this.mAnimType == 1 && (parent instanceof ViewGroup) && !((ViewGroup) parent).getClipChildren()) {
            COUILog.w(TAG, "Button parent view should set clip children false to make drawing focused stroke effect works.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mTmpRect.right = getWidth();
        this.mTmpRect.bottom = getHeight();
        this.mTmpRectF.set(this.mTmpRect);
        if (supportAddOnSmoothRound()) {
            RectF rectF = this.mStrokeRectF;
            Rect rect = this.mTmpRect;
            float f = this.mStrokeWidth;
            rectF.top = ((float) rect.top) + f;
            rectF.left = ((float) rect.left) + f;
            rectF.right = ((float) rect.right) - f;
            rectF.bottom = ((float) rect.bottom) - f;
            return;
        }
        RectF rectF2 = this.mStrokeRectF;
        Rect rect2 = this.mTmpRect;
        float f2 = this.mStrokeWidth;
        rectF2.top = (f2 / 2.0f) + ((float) rect2.top);
        rectF2.left = (f2 / 2.0f) + ((float) rect2.left);
        rectF2.right = ((float) rect2.right) - (f2 / 2.0f);
        rectF2.bottom = ((float) rect2.bottom) - (f2 / 2.0f);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        this.mButtonMaxWidth = View.MeasureSpec.getSize(i);
        this.mButtonMaxHeight = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i);
        if (mode2 == 1073741824) {
            this.mButtonWidth = this.mButtonMaxWidth;
        } else {
            this.mButtonWidth = 0;
        }
        if (mode == 1073741824) {
            this.mButtonHeight = this.mButtonMaxHeight;
        } else {
            this.mButtonHeight = 0;
        }
        int limitLargeButtonMaxWidth = limitLargeButtonMaxWidth(mode2);
        if (limitLargeButtonMaxWidth != 0) {
            i = limitLargeButtonMaxWidth;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        OnSizeChangeListener onSizeChangeListener = this.mOnSizeChangeListener;
        if (onSizeChangeListener != null) {
            onSizeChangeListener.onSizeChanged(this, i, i2, i3, i4);
        }
        if (isDescType()) {
            setText(this.mText);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        OnTextChangeListener onTextChangeListener = this.mOnTextChangeListener;
        if (onTextChangeListener != null) {
            onTextChangeListener.onTextChanged(this, charSequence, i, i2, i3);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.mAnimEnable) {
            int action = motionEvent.getAction();
            if (action == 0) {
                performHapticFeedback();
                this.mMaskDrawable.setTouchEntered();
                this.mStateEffectBackground.setTouched(true);
            } else if (action == 1 || action == 3) {
                performHapticFeedback();
                this.mMaskDrawable.setTouchExited();
                this.mStateEffectBackground.setTouched(false);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void refresh() {
        String resourceTypeName = getResources().getResourceTypeName(this.mStyle);
        TypedArray typedArray = null;
        if ("attr".equals(resourceTypeName)) {
            typedArray = getContext().obtainStyledAttributes(null, R$styleable.COUIButton, this.mStyle, 0);
        } else if (TtmlNode.TAG_STYLE.equals(resourceTypeName)) {
            typedArray = getContext().obtainStyledAttributes(null, R$styleable.COUIButton, 0, this.mStyle);
        }
        if (typedArray != null) {
            adapterDisableColor(typedArray);
            this.mDrawableColor = typedArray.getColor(R$styleable.COUIButton_drawableColor, 0);
            this.mStrokeColor = typedArray.getColor(R$styleable.COUIButton_strokeColor, 0);
            setTextColor(typedArray.getColorStateList(R$styleable.COUIButton_android_textColor));
            typedArray.recycle();
        }
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable != null) {
            cOUIStateEffectDrawable.refresh(getContext());
        }
    }

    public void setAnimEnable(boolean z) {
        this.mAnimEnable = z;
    }

    public void setAnimType(int i) {
        this.mAnimType = i;
        if (i == 1 || i == 0) {
            this.mMaskDrawable.setDrawableEnabled(true);
            this.mMaskDrawable.setMaskType(0);
            this.mStrokeDrawable.setDrawableEnabled(true);
            this.mRippleBackgroundDrawable.setDrawableEnabled(false);
        } else if (i == 2) {
            this.mMaskDrawable.setDrawableEnabled(true);
            this.mMaskDrawable.setMaskType(1);
            this.mStrokeDrawable.setDrawableEnabled(false);
            this.mRippleBackgroundDrawable.setDrawableEnabled(false);
        }
        updateRoundRectPath();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            cOUIStateEffectDrawable.setViewBackground(new ColorDrawable(0));
        } else {
            cOUIStateEffectDrawable.setViewBackground(drawable);
        }
    }

    public void setDescText(String str) {
        this.mDescText = str;
        if (isDescType()) {
            setText(getText());
        }
    }

    public void setDescType(boolean z, String str) {
        if (z && !TextUtils.isEmpty(getText()) && !TextUtils.isEmpty(str)) {
            this.mIsDescType = true;
            this.mDescText = str;
            setIsDescTypeStyle();
            setText(getText());
        }
    }

    public void setDisabledColor(int i) {
        this.mDisabledColor = i;
    }

    public void setDrawableColor(int i) {
        this.mDrawableColor = i;
    }

    public void setDrawableRadius(int i) {
        this.mRadius = (float) i;
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        if (z != isEnabled() && isDescType()) {
            setText(this.mText);
        }
        super.setEnabled(z);
    }

    public void setIsNeedVibrate(boolean z) {
        this.mIsNeedVibrate = z;
    }

    public void setLimitHeight(boolean z) {
        this.isLimitHeight = z;
    }

    public void setMaxBrightness(int i) {
        this.mMaxBrightness = (float) i;
    }

    @Override // android.widget.TextView
    public void setMinHeight(int i) {
        int dimensionPixelSize;
        if (isDescType() && i < (dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_btn_large_height_min))) {
            i = dimensionPixelSize;
        }
        super.setMinHeight(i);
    }

    public void setNeedLimitMaxWidth(boolean z) {
        this.mNeedLimitMaxWidth = z;
    }

    public void setOnSizeChangeListener(OnSizeChangeListener onSizeChangeListener) {
        this.mOnSizeChangeListener = onSizeChangeListener;
    }

    public void setOnTextChangeListener(OnTextChangeListener onTextChangeListener) {
        this.mOnTextChangeListener = onTextChangeListener;
    }

    public void setRoundType(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(bic.a("Invalid roundType", i));
        } else if (this.mRoundType != i) {
            this.mRoundType = i;
            invalidate();
        }
    }

    public void setScaleEnable(boolean z) {
        this.mScaleEnable = z;
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable == null) {
            return;
        }
        if (z) {
            cOUIStateEffectDrawable.enableScaleEffect(this, 2);
        } else {
            cOUIStateEffectDrawable.disableScaleEffect();
        }
    }

    public void setStrokeColor(int i) {
        this.mStrokeColor = i;
    }

    public void setStrokeWidth(@Px float f) {
        this.mStrokeWidth = f;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        String str;
        if (!this.mIsDescType || TextUtils.isEmpty(charSequence) || TextUtils.isEmpty(this.mDescText)) {
            super.setText(charSequence, bufferType);
        } else {
            post(new oj2(0, this, charSequence, bufferType));
        }
        if (charSequence == null) {
            str = null;
        } else {
            str = charSequence.toString();
        }
        this.mText = str;
    }

    public COUIButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    private float getDrawableRadius(@NonNull RectF rectF) {
        if (this.mRadius < 0.0f && supportAddOnSmoothRound()) {
            return rectF.height() / 2.0f;
        }
        float f = this.mRadius;
        return f < 0.0f ? (rectF.height() / 2.0f) - this.mRadiusOffset : f;
    }

    public COUIButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        boolean z;
        this.mBackgroundPath = new Path();
        this.mStrokePath = new Path();
        this.mScaleEnable = true;
        this.mFillPaint = new Paint(1);
        this.mRadius = 21.0f;
        this.mCurrentBrightness = 1.0f;
        this.mCurrentScale = 1.0f;
        this.mPressColor = 0;
        this.mTmpRect = new Rect();
        this.mTmpRectF = new RectF();
        this.mStrokeRectF = new RectF();
        this.mColorHsl = new float[3];
        this.isLimitHeight = true;
        this.mNeedLimitMaxWidth = false;
        this.mOplusOutLineRect = new Rect();
        if (attributeSet == null || attributeSet.getStyleAttribute() == 0) {
            this.mStyle = i;
        } else {
            this.mStyle = attributeSet.getStyleAttribute();
        }
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIButton, i, 0);
        this.mAnimEnable = obtainStyledAttributes.getBoolean(R$styleable.COUIButton_animEnable, false);
        this.mAnimType = obtainStyledAttributes.getInteger(R$styleable.COUIButton_animType, 1);
        this.mRoundType = obtainStyledAttributes.getInteger(R$styleable.COUIButton_couiRoundType, 0);
        this.mIsNeedVibrate = obtainStyledAttributes.getBoolean(R$styleable.COUIButton_needVibrate, true);
        this.mScaleEnable = obtainStyledAttributes.getBoolean(R$styleable.COUIButton_scaleEnable, this.mScaleEnable);
        if (this.mAnimEnable) {
            this.mMaxBrightness = obtainStyledAttributes.getFloat(R$styleable.COUIButton_brightness, 0.8f);
            this.mRadius = obtainStyledAttributes.getDimension(R$styleable.COUIButton_drawableRadius, -1.0f);
            adapterDisableColor(obtainStyledAttributes);
            this.mDrawableColor = obtainStyledAttributes.getColor(R$styleable.COUIButton_drawableColor, 0);
            this.mStrokeColor = obtainStyledAttributes.getColor(R$styleable.COUIButton_strokeColor, 0);
            this.mPressColor = obtainStyledAttributes.getInteger(R$styleable.COUIButton_pressColor, 0);
            z = obtainStyledAttributes.getBoolean(R$styleable.COUIButton_closeLimitTextSize, false);
            startAnimMode();
        } else {
            z = false;
        }
        this.mStrokeWidth = obtainStyledAttributes.getDimension(R$styleable.COUIButton_strokeWidth, context.getResources().getDimension(R$dimen.coui_bordless_btn_stroke_width));
        this.mMaxSingleLargeWidth = getResources().getDimensionPixelSize(R$dimen.coui_single_larger_btn_width);
        boolean z2 = obtainStyledAttributes.getBoolean(R$styleable.COUIButton_isDescType, false);
        this.mIsDescType = z2;
        if (z2 && !TextUtils.isEmpty(getText())) {
            this.mDescText = obtainStyledAttributes.getString(R$styleable.COUIButton_descText);
            this.mText = getText().toString();
            if (isDescType()) {
                setDescType(this.mIsDescType, this.mDescText);
            }
        }
        obtainStyledAttributes.recycle();
        this.mRadiusOffset = getResources().getDimension(R$dimen.coui_button_radius_offset);
        if (!z) {
            COUIChangeTextUtil.adaptFontSize(this, 4);
        }
        initStatefulBackground(context);
        if (supportAddOnSmoothRound()) {
            setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.button.COUIButton.1
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    COUIButton.this.mOplusOutline = new OplusOutlineAdapter(outline, 1);
                    COUIButton.this.mOplusOutLineRect.left = (int) COUIButton.this.mTmpRectF.left;
                    COUIButton.this.mOplusOutLineRect.top = (int) COUIButton.this.mTmpRectF.top;
                    COUIButton.this.mOplusOutLineRect.right = (int) COUIButton.this.mTmpRectF.right;
                    COUIButton.this.mOplusOutLineRect.bottom = (int) COUIButton.this.mTmpRectF.bottom;
                    COUIButton.this.mOplusOutline.setSmoothRoundRect(COUIButton.this.mOplusOutLineRect, COUIButton.this.getDrawableRadius());
                }
            });
            setClipToOutline(true);
            ShadowUtils.clearShadow(this);
            this.mWeight = COUIContextUtil.getAttrFloat(getContext(), R$attr.couiRoundCornerXXLWeight);
        }
    }

    private float getDrawableRadius(@NonNull Rect rect) {
        if (this.mRadius < 0.0f && supportAddOnSmoothRound()) {
            return ((float) rect.height()) / 2.0f;
        }
        float f = this.mRadius;
        return f < 0.0f ? (((float) rect.height()) / 2.0f) - this.mRadiusOffset : f;
    }
}
