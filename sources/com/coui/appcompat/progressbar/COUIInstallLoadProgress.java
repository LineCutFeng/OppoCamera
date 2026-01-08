package com.coui.appcompat.progressbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.widget.ProgressBar;
import androidx.annotation.ColorInt;
import androidx.appcompat.widget.ViewUtils;
import androidx.core.graphics.ColorUtils;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.tintimageview.COUITintUtil;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.wdo;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.support.appcompat.R$attr;
import com.support.progressbar.R$color;
import com.support.progressbar.R$dimen;
import com.support.progressbar.R$drawable;
import com.support.progressbar.R$string;
import com.support.progressbar.R$style;
import com.support.progressbar.R$styleable;
import java.util.Locale;

/* loaded from: classes5.dex */
public class COUIInstallLoadProgress extends COUILoadProgress {
    private static final String CIRCLE_BRIGHTNESS_HOLDER = "circleBrightnessHolder";
    private static final String CIRCLE_IN_ALPHA_HOLDER = "circleInAlphaHolder";
    private static final int CIRCLE_MAX_ALPHA = 255;
    private static final String CIRCLE_OUT_ALPHA_HOLDER = "circleOutAlphaHolder";
    private static final String CIRCLE_RADIUS_HOLDER = "circleRadiusHolder";
    private static final float DEFAULT_BRIGHTNESS_MAX_VALUE = 0.8f;
    private static final float DEFAULT_MIN_PRESS_FEEDBACK = 0.005f;
    private static final float DEFAULT_NARROW_FINAL_VALUE = 0.92f;
    private static final float DEFAULT_SCALE_PARAMETER = 0.05f;
    private static final float DEFAULT_SCALE_PERCENT = 0.4f;
    private static final String HOLDER_BRIGHTNESS = "brightnessHolder";
    private static final String HOLDER_NARROW_FONT = "narrowHolderFont";
    private static final String HOLDER_NARROW_X = "narrowHolderX";
    private static final String HOLDER_NARROW_Y = "narrowHolderY";
    public static final int LOAD_STYLE_BIG_ROUND = 1;
    public static final int LOAD_STYLE_CIRCLE = 2;
    public static final int LOAD_STYLE_DEFAULT = 0;
    private static final int MAX_COLOR = 255;
    private static final int NORMAL_ANIMATOR_DURATION = 340;
    private static final float ONE_POINT_FIVE = 1.5f;
    private static final double POINT_FIVE = 0.5d;
    private static final int PRESS_ANIMATOR_DURATION = 200;
    private static final int[] mAttrArray = {R$attr.couiColorPrimary, R$attr.couiColorSecondary};
    private final boolean DEBUG;
    private final String TAG;
    private String mApostrophe;
    private int mBtnTextColor;
    private boolean mBtnTextColorChanged;
    private ColorStateList mBtnTextColorStateList;
    private Bitmap mCircleLoadBitmap;
    private Paint mCirclePaint;
    private Bitmap mCirclePauseBitmap;
    private Bitmap mCircleReloadBitmap;
    private float[] mColorHsl;
    private int mColorPrimary;
    private int mColorSecondary;
    private int mColorWhite;
    private Context mContext;
    private float mCurrentBrightness;
    private float mCurrentCircleRadius;
    private int mCurrentInBitmapAlpha;
    private int mCurrentOutBitmapAlpha;
    private int mCurrentRoundBorderRadius;
    private int mDefaultCircleRadius;
    private ColorStateList mDefaultTextColor;
    private int mDefaultTextSize;
    private int mDefaultWidth;
    private int mDisabledColor;
    private String mDownloadingContentDecrpition;
    private int mExpandOffsetX;
    private int mExpandOffsetY;
    private Paint.FontMetricsInt mFmi;
    private boolean mHasBrightness;
    private Paint mInBitmapPaint;
    private Drawable mInstallGiftBg;
    private boolean mIsChangeTextColor;
    private boolean mIsNeedVibrate;
    private int mLoadStyle;
    private Locale mLocale;
    private float mMaxBrightness;
    private float mNarrowOffsetFont;
    private Interpolator mNormalAnimationInterpolator;
    private ValueAnimator mNormalAnimator;
    private OplusPathAdapter mOplusPath;
    private Paint mOutBitmapPaint;
    private Interpolator mPressAnimationInterpolator;
    private ValueAnimator mPressedAnimator;
    private float mRadiusOffset;
    private Paint mRoundRectPaint;
    private Path mRoundRectPath;
    private int mSpace;
    private int mStyle;
    private int mSurpassProgressColor;
    private int mTextColor;
    private int mTextPadding;
    private TextPaint mTextPaint;
    private String mTextView;
    private int mThemeColor;
    private ColorStateList mThemeColorStateList;
    private int mThemeSecondaryColor;
    private ColorStateList mThemeSecondaryColorStateList;
    private int mTouchModeCircleRadius;
    private int mTouchModeHeight;
    private int mTouchModeWidth;
    private int mUserTextColor;
    private int mUserTextSize;

    public COUIInstallLoadProgress(Context context) {
        this(context, null);
    }

    private void addApostrophe() {
        String displayText = getDisplayText(this.mTextView, this.mDefaultWidth);
        if (displayText.length() > 0 && displayText.length() < this.mTextView.length()) {
            StringBuilder a2 = wdo.a(isEnglish(getDisplayText(displayText, (this.mDefaultWidth - (this.mTextPadding * 2)) - ((int) this.mTextPaint.measureText(this.mApostrophe)))));
            a2.append(this.mApostrophe);
            this.mTextView = a2.toString();
        }
    }

    private void cancelAnim(ValueAnimator valueAnimator) {
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
    }

    private int dip2px(Context context, float f) {
        return (int) (((double) (f * context.getResources().getDisplayMetrics().density)) + POINT_FIVE);
    }

    private Bitmap getBitmapFromVectorDrawable(int i) {
        Drawable drawable = getContext().getDrawable(i);
        Bitmap createBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return createBitmap;
    }

    private int getCurrentColor(int i) {
        if (!isEnabled()) {
            return this.mDisabledColor;
        }
        ColorUtils.colorToHSL(i, this.mColorHsl);
        float[] fArr = this.mColorHsl;
        fArr[2] = fArr[2] * this.mCurrentBrightness;
        int HSLToColor = ColorUtils.HSLToColor(fArr);
        int red = Color.red(HSLToColor);
        int green = Color.green(HSLToColor);
        int blue = Color.blue(HSLToColor);
        int alpha = Color.alpha(i);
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

    private int getDefaultSize(int i, float f, boolean z) {
        int i2;
        if (z) {
            i2 = dip2px(getContext(), f);
        } else {
            i2 = dip2px(getContext(), f) * 2;
        }
        return i - i2;
    }

    private String getDisplayText(String str, int i) {
        int breakText = this.mTextPaint.breakText(str, true, (float) i, null);
        if (breakText == 0 || breakText == str.length()) {
            return str;
        }
        return str.substring(0, breakText - 1);
    }

    private void init() {
        if (this.mLoadStyle != 2) {
            TextPaint textPaint = new TextPaint(1);
            this.mTextPaint = textPaint;
            textPaint.setAntiAlias(true);
            int i = this.mUserTextSize;
            if (i == 0) {
                i = this.mDefaultTextSize;
            }
            int i2 = this.mUserTextColor;
            this.mTextColor = i2;
            if (i2 == -1) {
                this.mTextColor = this.mDefaultTextColor.getColorForState(getDrawableState(), COUIContextUtil.getAttrColor(getContext(), R$attr.couiDefaultTextColor, 0));
            }
            this.mTextPaint.setTextSize((float) i);
            COUIChangeTextUtil.adaptBoldAndMediumFont((Paint) this.mTextPaint, true);
            this.mFmi = this.mTextPaint.getFontMetricsInt();
            addApostrophe();
        }
    }

    private static boolean isChinese(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (Character.toString(str.charAt(i2)).matches("^[一-龥]{1}$")) {
                i++;
            }
        }
        if (i > 0) {
            return true;
        }
        return false;
    }

    private String isEnglish(String str) {
        int lastIndexOf;
        if (isChinese(str) || (lastIndexOf = str.lastIndexOf(32)) <= 0) {
            return str;
        }
        return str.substring(0, lastIndexOf);
    }

    private boolean isOs16() {
        if (RoundCornerUtil.getSmoothStyleType() == 1) {
            return true;
        }
        return false;
    }

    private boolean isZhLanguage(Locale locale) {
        return "zh".equalsIgnoreCase(locale.getLanguage());
    }

    private void onDrawButtonDrawable(Canvas canvas, float f, float f2, float f3, float f4) {
        Drawable drawable = this.mButtonDrawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = this.mButtonDrawable.getIntrinsicHeight();
            int i = ((int) (f3 - ((float) intrinsicWidth))) / 2;
            int i2 = ((int) (f4 - ((float) intrinsicHeight))) / 2;
            int i3 = intrinsicWidth + i;
            int i4 = intrinsicHeight + i2;
            this.mButtonDrawable.setBounds(i, i2, i3, i4);
            this.mButtonDrawable.setColorFilter(this.mTextColor, PorterDuff.Mode.SRC_IN);
            this.mButtonDrawable.draw(canvas);
            if (this.mIsChangeTextColor) {
                canvas.save();
                this.mButtonDrawableReverseColor.setBounds(i, i2, i3, i4);
                this.mButtonDrawableReverseColor.setColorFilter(this.mSurpassProgressColor, PorterDuff.Mode.SRC_IN);
                if (!ViewUtils.isLayoutRtl(this)) {
                    canvas.clipRect(f, f2, (float) this.mSpace, f4);
                } else {
                    canvas.clipRect(f3 - ((float) this.mSpace), f2, f3, f4);
                }
                this.mButtonDrawableReverseColor.draw(canvas);
                canvas.restore();
                this.mIsChangeTextColor = false;
            }
        }
    }

    private void onDrawCircle(Canvas canvas, float f, float f2, boolean z, Bitmap bitmap, Bitmap bitmap2) {
        int i;
        int i2;
        if (bitmap != null && !bitmap.isRecycled() && bitmap2 != null && !bitmap2.isRecycled()) {
            Paint paint = this.mCirclePaint;
            if (this.mThemeColorStateList == null) {
                i = getCurrentColor(this.mColorPrimary);
            } else {
                i = this.mThemeColor;
            }
            paint.setColor(i);
            if (!z) {
                Paint paint2 = this.mCirclePaint;
                if (this.mThemeSecondaryColorStateList == null) {
                    i2 = getCurrentColor(this.mColorSecondary);
                } else {
                    i2 = this.mThemeSecondaryColor;
                }
                paint2.setColor(i2);
            }
            this.mInBitmapPaint.setAlpha(this.mCurrentInBitmapAlpha);
            this.mOutBitmapPaint.setAlpha(this.mCurrentOutBitmapAlpha);
            canvas.save();
            canvas.clipPath(this.mRoundRectPath);
            canvas.drawColor(this.mCirclePaint.getColor());
            float width = (float) ((this.mTouchModeWidth - bitmap.getWidth()) / 2);
            float height = (float) ((this.mTouchModeHeight - bitmap.getHeight()) / 2);
            canvas.drawBitmap(bitmap, width, height, this.mInBitmapPaint);
            canvas.drawBitmap(bitmap2, width, height, this.mOutBitmapPaint);
            canvas.restore();
            canvas.save();
        }
    }

    private void onDrawRoundRect(Canvas canvas, float f, float f2, float f3, float f4, boolean z, float f5, float f6) {
        int i;
        int i2;
        canvas.translate(f5, f6);
        Paint paint = this.mRoundRectPaint;
        if (this.mThemeColorStateList == null) {
            i = getCurrentColor(this.mColorPrimary);
        } else {
            i = this.mThemeColor;
        }
        paint.setColor(i);
        if (!z) {
            Paint paint2 = this.mRoundRectPaint;
            if (this.mThemeSecondaryColorStateList == null) {
                i2 = getCurrentColor(this.mColorSecondary);
            } else {
                i2 = this.mThemeSecondaryColor;
            }
            paint2.setColor(i2);
        }
        canvas.drawPath(this.mRoundRectPath, this.mRoundRectPaint);
        canvas.translate(-f5, -f6);
    }

    private void onDrawText(Canvas canvas, float f, float f2, float f3, float f4) {
        if (this.mTextView != null) {
            this.mTextPaint.setTextSize(((float) this.mDefaultTextSize) * this.mNarrowOffsetFont);
            float measureText = this.mTextPaint.measureText(this.mTextView);
            int i = this.mTextPadding;
            float a2 = vp1.a(f3 - measureText, (float) (i * 2), 2.0f, (float) i);
            Paint.FontMetricsInt fontMetricsInt = this.mFmi;
            float f5 = ((f4 - ((float) fontMetricsInt.descent)) - ((float) fontMetricsInt.ascent)) / 2.0f;
            canvas.drawText(this.mTextView, a2, f5, this.mTextPaint);
            if (this.mIsChangeTextColor) {
                this.mTextPaint.setColor(this.mSurpassProgressColor);
                canvas.save();
                if (!ViewUtils.isLayoutRtl(this)) {
                    canvas.clipRect(f, f2, (float) this.mSpace, f4);
                } else {
                    canvas.clipRect(f3 - ((float) this.mSpace), f2, f3, f4);
                }
                canvas.drawText(this.mTextView, a2, f5, this.mTextPaint);
                canvas.restore();
                this.mIsChangeTextColor = false;
            }
        }
    }

    private void performHapticFeedback() {
        if (this.mIsNeedVibrate) {
            performHapticFeedback(302);
        }
    }

    private void performTouchEndAnim(final boolean z) {
        performHapticFeedback();
        if (this.mHasBrightness) {
            cancelAnim(this.mPressedAnimator);
            int i = this.mLoadStyle;
            if (i == 0 || i == 1) {
                ValueAnimator ofPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat(HOLDER_BRIGHTNESS, this.mCurrentBrightness, 1.0f), PropertyValuesHolder.ofFloat(HOLDER_NARROW_X, (float) this.mExpandOffsetX, 0.0f), PropertyValuesHolder.ofFloat(HOLDER_NARROW_Y, (float) this.mExpandOffsetY, 0.0f), PropertyValuesHolder.ofFloat(HOLDER_NARROW_FONT, this.mNarrowOffsetFont, 1.0f));
                this.mNormalAnimator = ofPropertyValuesHolder;
                ofPropertyValuesHolder.setInterpolator(this.mNormalAnimationInterpolator);
                this.mNormalAnimator.setDuration(340L);
                this.mNormalAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.progressbar.COUIInstallLoadProgress.4
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        COUIInstallLoadProgress.this.mCurrentBrightness = ((Float) valueAnimator.getAnimatedValue(COUIInstallLoadProgress.HOLDER_BRIGHTNESS)).floatValue();
                        float floatValue = ((Float) valueAnimator.getAnimatedValue(COUIInstallLoadProgress.HOLDER_NARROW_X)).floatValue();
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue(COUIInstallLoadProgress.HOLDER_NARROW_Y)).floatValue();
                        COUIInstallLoadProgress.this.mNarrowOffsetFont = ((Float) valueAnimator.getAnimatedValue(COUIInstallLoadProgress.HOLDER_NARROW_FONT)).floatValue();
                        COUIInstallLoadProgress.this.mExpandOffsetX = (int) (((double) floatValue) + COUIInstallLoadProgress.POINT_FIVE);
                        COUIInstallLoadProgress.this.mExpandOffsetY = (int) (((double) floatValue2) + COUIInstallLoadProgress.POINT_FIVE);
                        COUIInstallLoadProgress.this.updateRoundRectPath();
                        COUIInstallLoadProgress.this.invalidate();
                    }
                });
                this.mNormalAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.progressbar.COUIInstallLoadProgress.5
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        if (z) {
                            COUIInstallLoadProgress.super.performClick();
                        }
                    }
                });
                this.mNormalAnimator.start();
            } else if (i == 2) {
                ValueAnimator ofPropertyValuesHolder2 = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat(CIRCLE_RADIUS_HOLDER, this.mCurrentCircleRadius, (float) this.mDefaultCircleRadius), PropertyValuesHolder.ofFloat(CIRCLE_BRIGHTNESS_HOLDER, this.mCurrentBrightness, 1.0f), PropertyValuesHolder.ofInt(CIRCLE_IN_ALPHA_HOLDER, 0, 255), PropertyValuesHolder.ofInt(CIRCLE_OUT_ALPHA_HOLDER, 255, 0));
                this.mNormalAnimator = ofPropertyValuesHolder2;
                ofPropertyValuesHolder2.setInterpolator(this.mNormalAnimationInterpolator);
                this.mNormalAnimator.setDuration(340L);
                this.mNormalAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.progressbar.COUIInstallLoadProgress.6
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        COUIInstallLoadProgress.this.mCurrentCircleRadius = ((Float) valueAnimator.getAnimatedValue(COUIInstallLoadProgress.CIRCLE_RADIUS_HOLDER)).floatValue();
                        COUIInstallLoadProgress.this.mCurrentBrightness = ((Float) valueAnimator.getAnimatedValue(COUIInstallLoadProgress.CIRCLE_BRIGHTNESS_HOLDER)).floatValue();
                        COUIInstallLoadProgress.this.mCurrentInBitmapAlpha = ((Integer) valueAnimator.getAnimatedValue(COUIInstallLoadProgress.CIRCLE_IN_ALPHA_HOLDER)).intValue();
                        COUIInstallLoadProgress.this.mCurrentOutBitmapAlpha = ((Integer) valueAnimator.getAnimatedValue(COUIInstallLoadProgress.CIRCLE_OUT_ALPHA_HOLDER)).intValue();
                        COUIInstallLoadProgress.this.invalidate();
                    }
                });
                this.mNormalAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.progressbar.COUIInstallLoadProgress.7
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        COUIInstallLoadProgress.super.performClick();
                    }
                });
                this.mNormalAnimator.start();
            }
            this.mHasBrightness = false;
        }
    }

    private void performTouchStartAnim() {
        if (!this.mHasBrightness) {
            cancelAnim(this.mNormalAnimator);
            int i = this.mLoadStyle;
            if (i == 0 || i == 1) {
                ValueAnimator ofPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat(HOLDER_BRIGHTNESS, 1.0f, this.mMaxBrightness), PropertyValuesHolder.ofFloat(HOLDER_NARROW_X, 0.0f, ((float) getMeasuredWidth()) * 0.05f), PropertyValuesHolder.ofFloat(HOLDER_NARROW_Y, 0.0f, ((float) getMeasuredHeight()) * 0.05f), PropertyValuesHolder.ofFloat(HOLDER_NARROW_FONT, 1.0f, DEFAULT_NARROW_FINAL_VALUE));
                this.mPressedAnimator = ofPropertyValuesHolder;
                ofPropertyValuesHolder.setInterpolator(this.mPressAnimationInterpolator);
                this.mPressedAnimator.setDuration(200L);
                this.mPressedAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.progressbar.COUIInstallLoadProgress.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        COUIInstallLoadProgress.this.mCurrentBrightness = ((Float) valueAnimator.getAnimatedValue(COUIInstallLoadProgress.HOLDER_BRIGHTNESS)).floatValue();
                        float floatValue = ((Float) valueAnimator.getAnimatedValue(COUIInstallLoadProgress.HOLDER_NARROW_X)).floatValue();
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue(COUIInstallLoadProgress.HOLDER_NARROW_Y)).floatValue();
                        float floatValue3 = ((Float) valueAnimator.getAnimatedValue(COUIInstallLoadProgress.HOLDER_NARROW_FONT)).floatValue();
                        if (floatValue < ((float) COUIInstallLoadProgress.this.getMeasuredWidth()) * COUIInstallLoadProgress.DEFAULT_MIN_PRESS_FEEDBACK && floatValue2 < ((float) COUIInstallLoadProgress.this.getMeasuredHeight()) * COUIInstallLoadProgress.DEFAULT_MIN_PRESS_FEEDBACK) {
                            floatValue = ((float) COUIInstallLoadProgress.this.getMeasuredWidth()) * COUIInstallLoadProgress.DEFAULT_MIN_PRESS_FEEDBACK;
                            floatValue2 = ((float) COUIInstallLoadProgress.this.getMeasuredHeight()) * COUIInstallLoadProgress.DEFAULT_MIN_PRESS_FEEDBACK;
                        }
                        COUIInstallLoadProgress.this.mExpandOffsetX = (int) (((double) floatValue) + COUIInstallLoadProgress.POINT_FIVE);
                        COUIInstallLoadProgress.this.mExpandOffsetY = (int) (((double) floatValue2) + COUIInstallLoadProgress.POINT_FIVE);
                        COUIInstallLoadProgress.this.mNarrowOffsetFont = floatValue3;
                        COUIInstallLoadProgress.this.updateRoundRectPath();
                        COUIInstallLoadProgress.this.invalidate();
                    }
                });
                this.mPressedAnimator.start();
            } else if (i == 2) {
                ValueAnimator ofPropertyValuesHolder2 = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat(CIRCLE_RADIUS_HOLDER, this.mCurrentCircleRadius, ((float) this.mDefaultCircleRadius) * 0.9f), PropertyValuesHolder.ofFloat(CIRCLE_BRIGHTNESS_HOLDER, this.mCurrentBrightness, this.mMaxBrightness));
                this.mPressedAnimator = ofPropertyValuesHolder2;
                ofPropertyValuesHolder2.setInterpolator(this.mPressAnimationInterpolator);
                this.mPressedAnimator.setDuration(200L);
                this.mPressedAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.progressbar.COUIInstallLoadProgress.3
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        COUIInstallLoadProgress.this.mCurrentCircleRadius = ((Float) valueAnimator.getAnimatedValue(COUIInstallLoadProgress.CIRCLE_RADIUS_HOLDER)).floatValue();
                        COUIInstallLoadProgress.this.mCurrentBrightness = ((Float) valueAnimator.getAnimatedValue(COUIInstallLoadProgress.CIRCLE_BRIGHTNESS_HOLDER)).floatValue();
                        COUIInstallLoadProgress.this.invalidate();
                    }
                });
                this.mPressedAnimator.start();
            }
            this.mHasBrightness = true;
        }
    }

    /* access modifiers changed from: private */
    public void updateRoundRectPath() {
        if (this.mLoadStyle == 2) {
            float f = (float) ((((double) this.mTouchModeWidth) * 1.0d) / 2.0d);
            float f2 = (float) ((((double) this.mTouchModeHeight) * 1.0d) / 2.0d);
            float f3 = this.mCurrentCircleRadius;
            COUIShapePath.getRoundRectPath(this.mRoundRectPath, new RectF(f - f3, f2 - f3, f + f3, f2 + f3), (float) this.mCurrentRoundBorderRadius);
            return;
        }
        float f4 = (float) this.mExpandOffsetY;
        float height = (float) (getHeight() - this.mExpandOffsetY);
        RectF rectF = new RectF((float) this.mExpandOffsetX, f4, (float) (getWidth() - this.mExpandOffsetX), height);
        if (isOs16()) {
            this.mRoundRectPath.reset();
            this.mOplusPath.addSmoothRoundRect(rectF, (getScaleY() * rectF.height()) / 2.0f, (getScaleY() * rectF.height()) / 2.0f, Path.Direction.CCW);
            invalidateOutline();
            return;
        }
        COUIShapePath.getRoundRectPath(this.mRoundRectPath, rectF, ((height - f4) / 2.0f) - this.mRadiusOffset);
    }

    @Override // com.coui.appcompat.progressbar.COUILoadProgress, androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return ProgressBar.class.getName();
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        if (this.mLoadStyle == 2) {
            Bitmap bitmap = this.mCircleLoadBitmap;
            if (bitmap == null || bitmap.isRecycled()) {
                Bitmap bitmapFromVectorDrawable = getBitmapFromVectorDrawable(R$drawable.coui_install_load_progress_circle_load);
                this.mCircleLoadBitmap = bitmapFromVectorDrawable;
                if (this.mThemeColorStateList == null) {
                    i = this.mColorPrimary;
                } else {
                    i = this.mThemeColor;
                }
                this.mCircleLoadBitmap = COUITintUtil.tintBitmap(bitmapFromVectorDrawable, i);
            }
            Bitmap bitmap2 = this.mCircleReloadBitmap;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                this.mCircleReloadBitmap = getBitmapFromVectorDrawable(R$drawable.coui_install_load_progress_circle_reload);
            }
            Bitmap bitmap3 = this.mCirclePauseBitmap;
            if (bitmap3 == null || bitmap3.isRecycled()) {
                this.mCirclePauseBitmap = getBitmapFromVectorDrawable(R$drawable.coui_install_load_progress_circle_pause);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Locale locale = Locale.getDefault();
        if (this.mLoadStyle == 0 && !this.mLocale.getLanguage().equalsIgnoreCase(locale.getLanguage())) {
            this.mLocale = locale;
            int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_width_in_foreign_language);
            if (!isZhLanguage(this.mLocale)) {
                this.mTouchModeWidth += dimensionPixelSize;
                this.mDefaultWidth += dimensionPixelSize;
            } else {
                this.mTouchModeWidth -= dimensionPixelSize;
                this.mDefaultWidth -= dimensionPixelSize;
            }
            invalidate();
        }
    }

    @Override // com.coui.appcompat.progressbar.COUILoadProgress, android.view.View
    public void onDetachedFromWindow() {
        if (this.mLoadStyle == 2) {
            Bitmap bitmap = this.mCircleLoadBitmap;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.mCircleLoadBitmap.recycle();
            }
            Bitmap bitmap2 = this.mCirclePauseBitmap;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                this.mCirclePauseBitmap.recycle();
            }
            Bitmap bitmap3 = this.mCircleReloadBitmap;
            if (bitmap3 != null && !bitmap3.isRecycled()) {
                this.mCircleReloadBitmap.recycle();
            }
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARNING: Removed duplicated region for block: B:65:0x01cd  */
    /* JADX WARNING: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    @Override // com.coui.appcompat.progressbar.COUILoadProgress, android.widget.TextView, android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onDraw(android.graphics.Canvas r23) {
        /*
        // Method dump skipped, instructions count: 497
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.progressbar.COUIInstallLoadProgress.onDraw(android.graphics.Canvas):void");
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setItemCount(this.mMax);
        accessibilityEvent.setCurrentItemIndex(this.mProgress);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        String str2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        int i = this.mState;
        if ((i == 0 || i == 3 || i == 2) && (str2 = this.mTextView) != null) {
            accessibilityNodeInfo.setContentDescription(str2);
        } else if (i == 1 && (str = this.mDownloadingContentDecrpition) != null) {
            accessibilityNodeInfo.setContentDescription(str);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(this.mTouchModeWidth, this.mTouchModeHeight);
        init();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        updateRoundRectPath();
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            boolean z = false;
            if (action == 1) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (x >= 0.0f && x <= ((float) this.mTouchModeWidth) && y >= 0.0f && y <= ((float) this.mTouchModeHeight)) {
                    z = true;
                }
                performTouchEndAnim(z);
            } else if (action == 3) {
                performTouchEndAnim(false);
            }
        } else {
            performHapticFeedback();
            performTouchStartAnim();
        }
        return true;
    }

    public void refresh() {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(mAttrArray);
        this.mColorPrimary = obtainStyledAttributes.getColor(0, 0);
        this.mColorSecondary = obtainStyledAttributes.getColor(1, 0);
        obtainStyledAttributes.recycle();
        String resourceTypeName = getResources().getResourceTypeName(this.mStyle);
        TypedArray typedArray = null;
        if ("attr".equals(resourceTypeName)) {
            typedArray = this.mContext.obtainStyledAttributes(null, R$styleable.COUIInstallLoadProgress, this.mStyle, 0);
        } else if (TtmlNode.TAG_STYLE.equals(resourceTypeName)) {
            typedArray = this.mContext.obtainStyledAttributes(null, R$styleable.COUIInstallLoadProgress, 0, this.mStyle);
        }
        if (typedArray != null) {
            this.mDisabledColor = typedArray.getColor(R$styleable.COUIInstallLoadProgress_disabledColor, 0);
            typedArray.recycle();
        }
    }

    @Deprecated
    public void setBtnTextColor(@ColorInt int i) {
        this.mBtnTextColor = i;
        this.mBtnTextColorChanged = true;
        invalidate();
    }

    public void setBtnTextColorBySurpassProgress(@ColorInt int i) {
        this.mSurpassProgressColor = i;
        invalidate();
    }

    public void setBtnTextColorStateList(ColorStateList colorStateList) {
        this.mBtnTextColorStateList = colorStateList;
        if (colorStateList == null) {
            setBtnTextColor(-1);
        } else {
            setBtnTextColor(colorStateList.getDefaultColor());
        }
    }

    public void setDefaultTextSize(int i) {
        this.mDefaultTextSize = i;
    }

    public void setDisabledColor(int i) {
        this.mDisabledColor = i;
    }

    public void setDownloadingContentDecrpition(String str) {
        this.mDownloadingContentDecrpition = str;
    }

    public void setIsNeedVibrate(boolean z) {
        this.mIsNeedVibrate = z;
    }

    public void setLoadStyle(int i) {
        if (i == 2) {
            this.mLoadStyle = 2;
            Paint paint = new Paint(1);
            this.mCirclePaint = paint;
            paint.setAntiAlias(true);
            Paint paint2 = new Paint(1);
            this.mInBitmapPaint = paint2;
            paint2.setAntiAlias(true);
            Paint paint3 = new Paint(1);
            this.mOutBitmapPaint = paint3;
            paint3.setAntiAlias(true);
            this.mCircleLoadBitmap = getBitmapFromVectorDrawable(R$drawable.coui_install_load_progress_circle_load);
            this.mCircleReloadBitmap = getBitmapFromVectorDrawable(R$drawable.coui_install_load_progress_circle_reload);
            this.mCirclePauseBitmap = getBitmapFromVectorDrawable(R$drawable.coui_install_load_progress_circle_pause);
            int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_default_circle_radius);
            this.mTouchModeCircleRadius = dimensionPixelSize;
            int defaultSize = getDefaultSize(dimensionPixelSize, 1.5f, true);
            this.mDefaultCircleRadius = defaultSize;
            this.mCurrentCircleRadius = (float) defaultSize;
            return;
        }
        this.mLoadStyle = i;
        this.mRoundRectPaint = new Paint(1);
    }

    public void setMaxBrightness(int i) {
        this.mMaxBrightness = (float) i;
    }

    public void setText(String str) {
        if (!str.equals(this.mTextView)) {
            this.mTextView = str;
            if (this.mTextPaint != null) {
                addApostrophe();
            }
            invalidate();
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        if (i != 0) {
            this.mUserTextColor = i;
        }
    }

    public void setTextId(int i) {
        setText(getResources().getString(i));
    }

    public void setTextPadding(int i) {
        this.mTextPadding = i;
    }

    public void setTextSize(int i) {
        if (i != 0) {
            this.mUserTextSize = i;
        }
    }

    @Deprecated
    public void setThemeColor(int i) {
        this.mThemeColor = i;
        Bitmap bitmap = this.mCircleLoadBitmap;
        if (bitmap == null || bitmap.isRecycled()) {
            this.mCircleLoadBitmap = getBitmapFromVectorDrawable(R$drawable.coui_install_load_progress_circle_load);
        }
        this.mCircleLoadBitmap = COUITintUtil.tintBitmap(this.mCircleLoadBitmap, this.mThemeColor);
        invalidate();
    }

    public void setThemeColorStateList(ColorStateList colorStateList) {
        this.mThemeColorStateList = colorStateList;
        if (colorStateList == null) {
            setThemeColor(-1);
        } else {
            setThemeColor(colorStateList.getDefaultColor());
        }
    }

    @Deprecated
    public void setThemeSecondaryColor(int i) {
        this.mThemeSecondaryColor = i;
        invalidate();
    }

    public void setThemeSecondaryColorStateList(ColorStateList colorStateList) {
        this.mThemeSecondaryColorStateList = colorStateList;
        if (colorStateList == null) {
            setThemeSecondaryColor(-1);
        } else {
            setThemeSecondaryColor(colorStateList.getDefaultColor());
        }
    }

    public void setTouchModeHeight(int i) {
        this.mTouchModeHeight = i;
    }

    public void setTouchModeWidth(int i) {
        this.mTouchModeWidth = i;
    }

    public COUIInstallLoadProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.support.progressbar.R$attr.couiInstallLoadProgressStyle);
    }

    public COUIInstallLoadProgress(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.Widget_COUI_COUILoadProgress_InstallDownload);
    }

    public COUIInstallLoadProgress(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.TAG = "COUIInstallLoadProgress";
        this.DEBUG = true;
        this.mTextPaint = null;
        this.mUserTextSize = 0;
        this.mTextPadding = 0;
        this.mApostrophe = null;
        this.mFmi = null;
        this.mCurrentRoundBorderRadius = 0;
        this.mRoundRectPaint = null;
        this.mSpace = 0;
        this.mIsChangeTextColor = false;
        this.mRoundRectPath = new Path();
        this.mTouchModeCircleRadius = 0;
        this.mDefaultCircleRadius = 0;
        this.mCurrentCircleRadius = 0.0f;
        this.mCurrentInBitmapAlpha = 255;
        this.mCurrentOutBitmapAlpha = 0;
        this.mCirclePaint = null;
        this.mInBitmapPaint = null;
        this.mOutBitmapPaint = null;
        this.mInstallGiftBg = null;
        this.mLoadStyle = 0;
        this.mBtnTextColorChanged = false;
        this.mCurrentBrightness = 1.0f;
        this.mUserTextColor = -1;
        this.mExpandOffsetY = 0;
        this.mExpandOffsetX = 0;
        this.mNarrowOffsetFont = 1.0f;
        this.mColorHsl = new float[3];
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        if (attributeSet == null || attributeSet.getStyleAttribute() == 0) {
            this.mStyle = i;
        } else {
            this.mStyle = attributeSet.getStyleAttribute();
        }
        this.mContext = context;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(mAttrArray);
        this.mColorPrimary = obtainStyledAttributes.getColor(0, 0);
        this.mColorSecondary = obtainStyledAttributes.getColor(1, 0);
        obtainStyledAttributes.recycle();
        this.mLocale = Locale.getDefault();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUILoadProgress, i, i2);
        Resources resources = getResources();
        int i3 = R$color.coui_install_load_progress_text_color_in_progress;
        this.mColorWhite = resources.getColor(i3);
        this.mSurpassProgressColor = getResources().getColor(i3);
        this.mIsNeedVibrate = obtainStyledAttributes2.getBoolean(R$styleable.COUILoadProgress_loadingButtonNeedVibrate, false);
        Drawable drawable = obtainStyledAttributes2.getDrawable(R$styleable.COUILoadProgress_couiDefaultDrawable);
        if (drawable != null) {
            setButtonDrawable(drawable);
        }
        setState(obtainStyledAttributes2.getInteger(R$styleable.COUILoadProgress_couiState, 0));
        obtainStyledAttributes2.recycle();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_textsize);
        TypedArray obtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, R$styleable.COUIInstallLoadProgress, i, i2);
        setLoadStyle(obtainStyledAttributes3.getInteger(R$styleable.COUIInstallLoadProgress_couiStyle, 0));
        this.mInstallGiftBg = obtainStyledAttributes3.getDrawable(R$styleable.COUIInstallLoadProgress_couiInstallGiftBg);
        this.mTouchModeHeight = obtainStyledAttributes3.getDimensionPixelSize(R$styleable.COUIInstallLoadProgress_couiInstallViewHeight, 0);
        int dimensionPixelOffset = obtainStyledAttributes3.getDimensionPixelOffset(R$styleable.COUIInstallLoadProgress_couiInstallViewWidth, 0);
        this.mTouchModeWidth = dimensionPixelOffset;
        this.mDefaultWidth = getDefaultSize(dimensionPixelOffset, 1.5f, false);
        this.mMaxBrightness = obtainStyledAttributes3.getFloat(R$styleable.COUIInstallLoadProgress_brightness, 0.8f);
        this.mDisabledColor = obtainStyledAttributes3.getColor(R$styleable.COUIInstallLoadProgress_disabledColor, 0);
        this.mPressAnimationInterpolator = new COUIMoveEaseInterpolator();
        this.mNormalAnimationInterpolator = new COUIMoveEaseInterpolator();
        int i4 = this.mLoadStyle;
        if (i4 != 2) {
            if (i4 == 1) {
                this.mCurrentRoundBorderRadius = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_round_border_radius);
            } else {
                this.mCurrentRoundBorderRadius = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_round_border_radius_small);
                if (!isZhLanguage(this.mLocale)) {
                    int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_width_in_foreign_language);
                    this.mTouchModeWidth += dimensionPixelSize2;
                    this.mDefaultWidth += dimensionPixelSize2;
                }
            }
            this.mDefaultTextColor = obtainStyledAttributes3.getColorStateList(R$styleable.COUIInstallLoadProgress_couiInstallDefaultColor);
            this.mTextPadding = obtainStyledAttributes3.getDimensionPixelOffset(R$styleable.COUIInstallLoadProgress_couiInstallPadding, 0);
            this.mTextView = obtainStyledAttributes3.getString(R$styleable.COUIInstallLoadProgress_couiInstallTextview);
            this.mDefaultTextSize = obtainStyledAttributes3.getDimensionPixelSize(R$styleable.COUIInstallLoadProgress_couiInstallTextsize, dimensionPixelSize);
            this.mDefaultTextSize = (int) COUIChangeTextUtil.getSuitableFontSize((float) this.mDefaultTextSize, getResources().getConfiguration().fontScale, 2);
            if (this.mApostrophe == null) {
                this.mApostrophe = getResources().getString(R$string.coui_install_load_progress_apostrophe);
            }
        } else {
            this.mCurrentRoundBorderRadius = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_circle_round_border_radius);
        }
        setThemeColorStateList(obtainStyledAttributes3.getColorStateList(R$styleable.COUIInstallLoadProgress_couiThemeColor));
        setThemeSecondaryColorStateList(obtainStyledAttributes3.getColorStateList(R$styleable.COUIInstallLoadProgress_couiThemeColorSecondary));
        setBtnTextColorStateList(obtainStyledAttributes3.getColorStateList(R$styleable.COUIInstallLoadProgress_couiThemeTextColor));
        obtainStyledAttributes3.recycle();
        this.mRadiusOffset = getResources().getDimension(R$dimen.coui_install_download_progress_round_border_radius_offset);
        if (isOs16()) {
            this.mOplusPath = new OplusPathAdapter(this.mRoundRectPath, 1);
            setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.progressbar.COUIInstallLoadProgress.1
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    outline.setPath(COUIInstallLoadProgress.this.mRoundRectPath);
                }
            });
            setClipToOutline(true);
        }
    }
}
