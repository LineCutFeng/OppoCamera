package com.coui.appcompat.couiswitch;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.widget.Switch;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.coui.appcompat.animation.COUILinearInterpolator;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.soundloadutil.COUIAsyncSoundUtil;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.state.COUIStrokeDrawable;
import com.coui.appcompat.state.DrawableStateProxy;
import com.coui.appcompat.state.StateEffectAnimator;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.oplus.graphics.OplusOutlineAdapter;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$bool;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$drawable;
import com.support.appcompat.R$raw;
import com.support.appcompat.R$string;
import com.support.appcompat.R$styleable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes5.dex */
public class COUISwitch extends SwitchCompat {
    private static final int ALPHA_VALUE_30 = 1308622847;
    private static final float DEFAULT_STATE_SPRING_BOUNCE = 0.0f;
    private static final float DEFAULT_STATE_SPRING_RESPONSE = 0.3f;
    private static final String TAG = "COUISwitch";
    private int mBarCheckedColor;
    private int mBarCheckedDisabledColor;
    private int mBarHeight;
    private int mBarTrackCurrentColor;
    private int mBarUnCheckedColor;
    private int mBarUncheckedDisabledColor;
    private Drawable mCheckedDrawable;
    private int mCirclePadding;
    private float mCircleScale;
    private float mCircleScaleX;
    private int mCircleTranslation;
    private int mDefaultTranslation;
    private boolean mEnableHapticFeedback;
    private AtomicBoolean mFeedBackSwitch;
    private StateEffectAnimator mHoverAnimator;
    private float mInnerCircleAlpha;
    private int mInnerCircleCheckedDisabledColor;
    private int mInnerCircleColor;
    private Paint mInnerCirclePaint;
    private RectF mInnerCircleRectF;
    private int mInnerCircleUncheckedDisabledColor;
    private int mInnerCircleWidth;
    private boolean mIsAttachedToWindow;
    private boolean mIsLoading;
    private boolean mIsLoadingStyle;
    private boolean mIsMeasured;
    private boolean mIsThemedEnabled;
    private float mLoadingAlpha;
    private Drawable mLoadingDrawable;
    private float mLoadingRotation;
    private float mLoadingScale;
    private AccessibilityManager mManager;
    private OnLoadingStateChangedListener mOnLoadingStateChangedListener;
    private int mOuterCircleCheckedDisabledColor;
    private int mOuterCircleColor;
    private Paint mOuterCirclePaint;
    private RectF mOuterCircleRectF;
    private int mOuterCircleStrokeWidth;
    private int mOuterCircleUnCheckedColor;
    private int mOuterCircleUncheckedDisabledColor;
    private int mOuterCircleWidth;
    private int mPadding;
    private StateEffectAnimator mPressAnimator;
    private boolean mShouldPlaySound;
    private AnimatorSet mStartLoadingAnimator;
    private COUIStateEffectDrawable mStateEffectBackground;
    private AnimatorSet mStopLoadingAnimator;
    private COUIStrokeDrawable mStrokeDrawable;
    private int mStyle;
    private String mSwitchLoadingStr;
    private String mSwitchOffStr;
    private String mSwitchOnStr;
    private final RectF mSwitchRect;
    private AnimatorSet mThemedLoadingAnimator;
    private Drawable mThemedLoadingCheckedBackground;
    private Drawable mThemedLoadingDrawable;
    private Drawable mThemedLoadingUncheckedBackground;
    private AnimatorSet mToggleAnimator;
    private Drawable mUncheckedDrawable;
    private ExecutorService mVibratorExecutor;

    /* loaded from: classes5.dex */
    public interface OnLoadingStateChangedListener {
        void onStartLoading();

        void onStopLoading();
    }

    public COUISwitch(Context context) {
        this(context, null);
    }

    private void animateWhenStateChanged(boolean z) {
        int i;
        int i2;
        if (this.mToggleAnimator == null) {
            this.mToggleAnimator = new AnimatorSet();
        }
        float f = 0.0f;
        Interpolator create = PathInterpolatorCompat.create(0.3f, 0.0f, 0.1f, 1.0f);
        int i3 = this.mCircleTranslation;
        if (isRtlMode()) {
            if (!z) {
                i = this.mDefaultTranslation;
            }
            i = 0;
        } else {
            if (z) {
                i = this.mDefaultTranslation;
            }
            i = 0;
        }
        this.mToggleAnimator.setInterpolator(create);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "circleScaleX", 1.0f, 1.3f);
        ofFloat.setDuration(133L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "circleScaleX", 1.3f, 1.0f);
        ofFloat2.setStartDelay(133);
        ofFloat2.setDuration(250L);
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "circleTranslation", i3, i);
        ofInt.setDuration(383L);
        float f2 = this.mInnerCircleAlpha;
        if (!z) {
            f = 1.0f;
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this, "innerCircleAlpha", f2, f);
        ofFloat3.setDuration(100L);
        int barColor = getBarColor();
        if (z) {
            i2 = this.mBarCheckedColor;
        } else {
            i2 = this.mBarUnCheckedColor;
        }
        ObjectAnimator ofArgb = ObjectAnimator.ofArgb(this, "barColor", barColor, i2);
        ofArgb.setDuration(450L);
        this.mToggleAnimator.play(ofFloat).with(ofFloat2).with(ofInt).with(ofFloat3).with(ofArgb);
        this.mToggleAnimator.start();
    }

    private Drawable backgroundDrawable() {
        if (isLoading()) {
            if (isChecked()) {
                return this.mThemedLoadingCheckedBackground;
            }
            return this.mThemedLoadingUncheckedBackground;
        } else if (isChecked()) {
            return this.mCheckedDrawable;
        } else {
            return this.mUncheckedDrawable;
        }
    }

    private boolean canDrawBar() {
        return true;
    }

    private void configStateEffectAnimator() {
        this.mHoverAnimator = new StateEffectAnimator(this, "hover", 0, COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorHover));
        this.mPressAnimator = new StateEffectAnimator(this, "press", 0, COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorPress));
        this.mHoverAnimator.setSpringResponse(0.3f);
        this.mHoverAnimator.setSpringBounce(0.0f);
        this.mPressAnimator.setSpringResponse(0.3f);
        this.mPressAnimator.setSpringBounce(0.0f);
    }

    private void drawBar() {
        Drawable trackDrawable;
        int i;
        if (!canDrawBar() || (trackDrawable = getTrackDrawable()) == null) {
            return;
        }
        if (isEnabled()) {
            trackDrawable.setTint(ColorUtils.compositeColors(this.mPressAnimator.getCurrentMaskColor(), ColorUtils.compositeColors(this.mHoverAnimator.getCurrentMaskColor(), this.mBarTrackCurrentColor)));
            return;
        }
        if (isChecked()) {
            i = this.mBarCheckedDisabledColor;
        } else {
            i = this.mBarUncheckedDisabledColor;
        }
        trackDrawable.setTint(i);
    }

    private void drawLoading(Canvas canvas) {
        if (this.mIsLoading) {
            canvas.save();
            float f = this.mLoadingScale;
            canvas.scale(f, f, this.mOuterCircleRectF.centerX(), this.mOuterCircleRectF.centerY());
            canvas.rotate(this.mLoadingRotation, this.mOuterCircleRectF.centerX(), this.mOuterCircleRectF.centerY());
            Drawable drawable = this.mLoadingDrawable;
            if (drawable != null) {
                RectF rectF = this.mOuterCircleRectF;
                drawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.mLoadingDrawable.setAlpha((int) (this.mLoadingAlpha * 255.0f));
                this.mLoadingDrawable.draw(canvas);
            }
            canvas.restore();
        }
    }

    private void drawOuterCircle(Canvas canvas) {
        int i;
        int i2;
        canvas.save();
        float f = this.mCircleScale;
        canvas.scale(f, f, this.mOuterCircleRectF.centerX(), this.mOuterCircleRectF.centerY());
        Paint paint = this.mOuterCirclePaint;
        if (isChecked()) {
            i = this.mOuterCircleColor;
        } else {
            i = this.mOuterCircleUnCheckedColor;
        }
        paint.setColor(i);
        if (!isEnabled()) {
            Paint paint2 = this.mOuterCirclePaint;
            if (isChecked()) {
                i2 = this.mOuterCircleCheckedDisabledColor;
            } else {
                i2 = this.mOuterCircleUncheckedDisabledColor;
            }
            paint2.setColor(i2);
        }
        float f2 = ((float) this.mOuterCircleWidth) / 2.0f;
        canvas.drawRoundRect(this.mOuterCircleRectF, f2, f2, this.mOuterCirclePaint);
        canvas.restore();
    }

    private void drawThemedBackground(Canvas canvas) {
        canvas.save();
        Drawable backgroundDrawable = backgroundDrawable();
        backgroundDrawable.setAlpha(drawableAlpha());
        int i = this.mPadding;
        int switchMinWidth = getSwitchMinWidth();
        int i2 = this.mPadding;
        backgroundDrawable.setBounds(i, i, switchMinWidth + i2, this.mBarHeight + i2);
        backgroundDrawable().draw(canvas);
        canvas.restore();
    }

    private void drawThemedLoading(Canvas canvas) {
        if (this.mIsLoading) {
            int height = (getHeight() - this.mOuterCircleWidth) / 2;
            canvas.save();
            canvas.rotate(this.mLoadingRotation, (float) (getWidth() / 2), (float) (getHeight() / 2));
            this.mThemedLoadingDrawable.setBounds((getWidth() - this.mOuterCircleWidth) / 2, height, (getWidth() + this.mOuterCircleWidth) / 2, (getHeight() + this.mOuterCircleWidth) / 2);
            this.mThemedLoadingDrawable.draw(canvas);
            canvas.restore();
        }
    }

    private int drawableAlpha() {
        float f;
        if (isEnabled()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        return (int) (f * 255.0f);
    }

    private int getBarColor() {
        return this.mBarTrackCurrentColor;
    }

    private void initAnimator() {
        initStartLoadingAnimator();
        initStopLoadingAnimator();
        initThemedLoadingAnimator();
    }

    private void initAttr(TypedArray typedArray, Context context) {
        this.mLoadingDrawable = typedArray.getDrawable(R$styleable.COUISwitch_loadingDrawable);
        this.mBarHeight = typedArray.getDimensionPixelSize(R$styleable.COUISwitch_barHeight, 0);
        this.mOuterCircleStrokeWidth = typedArray.getDimensionPixelSize(R$styleable.COUISwitch_outerCircleStrokeWidth, 0);
        this.mOuterCircleWidth = typedArray.getDimensionPixelOffset(R$styleable.COUISwitch_outerCircleWidth, 0);
        this.mInnerCircleWidth = typedArray.getDimensionPixelSize(R$styleable.COUISwitch_innerCircleWidth, 0);
        this.mCirclePadding = typedArray.getDimensionPixelSize(R$styleable.COUISwitch_circlePadding, 0);
        this.mInnerCircleColor = typedArray.getColor(R$styleable.COUISwitch_innerCircleColor, 0);
        this.mOuterCircleColor = typedArray.getColor(R$styleable.COUISwitch_outerCircleColor, 0);
        this.mInnerCircleUncheckedDisabledColor = typedArray.getColor(R$styleable.COUISwitch_innerCircleUncheckedDisabledColor, 0);
        this.mOuterCircleUnCheckedColor = typedArray.getColor(R$styleable.COUISwitch_outerUnCheckedCircleColor, 0);
        this.mInnerCircleCheckedDisabledColor = typedArray.getColor(R$styleable.COUISwitch_innerCircleCheckedDisabledColor, 0);
        this.mOuterCircleUncheckedDisabledColor = typedArray.getColor(R$styleable.COUISwitch_outerCircleUncheckedDisabledColor, 0);
        this.mOuterCircleCheckedDisabledColor = typedArray.getColor(R$styleable.COUISwitch_outerCircleCheckedDisabledColor, 0);
        this.mBarCheckedDisabledColor = typedArray.getColor(R$styleable.COUISwitch_barUncheckedDisabledColor, COUIContextUtil.getAttrColor(context, R$attr.couiColorPrimary) & ALPHA_VALUE_30);
        boolean z = getContext().getResources().getBoolean(R$bool.coui_switch_theme_enable);
        this.mIsThemedEnabled = z;
        if (z) {
            this.mThemedLoadingDrawable = typedArray.getDrawable(R$styleable.COUISwitch_themedLoadingDrawable);
            this.mThemedLoadingCheckedBackground = typedArray.getDrawable(R$styleable.COUISwitch_themedLoadingCheckedBackground);
            this.mThemedLoadingUncheckedBackground = typedArray.getDrawable(R$styleable.COUISwitch_themedLoadingUncheckedBackground);
            this.mCheckedDrawable = typedArray.getDrawable(R$styleable.COUISwitch_themedCheckedDrawable);
            this.mUncheckedDrawable = typedArray.getDrawable(R$styleable.COUISwitch_themedUncheckedDrawable);
        }
    }

    private void initOutLine() {
        if (isOs16() && !this.mIsThemedEnabled) {
            setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.couiswitch.COUISwitch.1
                private final Rect mOplusOutLineRect = new Rect();
                private OplusOutlineAdapter mOplusOutline;

                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    this.mOplusOutline = new OplusOutlineAdapter(outline, 1);
                    this.mOplusOutLineRect.left = (int) COUISwitch.this.mSwitchRect.left;
                    this.mOplusOutLineRect.top = (int) COUISwitch.this.mSwitchRect.top;
                    this.mOplusOutLineRect.right = (int) COUISwitch.this.mSwitchRect.right;
                    this.mOplusOutLineRect.bottom = (int) COUISwitch.this.mSwitchRect.bottom;
                    float scaleY = COUISwitch.this.getScaleY();
                    this.mOplusOutline.setSmoothRoundRect(this.mOplusOutLineRect, (scaleY * ((float) this.mOplusOutLineRect.height())) / 2.0f);
                }
            });
            setClipToOutline(true);
            ShadowUtils.clearShadow(this);
        }
    }

    private void initPaint() {
        this.mOuterCirclePaint = new Paint(1);
        setPaintShadowLayer();
        this.mInnerCirclePaint = new Paint(1);
    }

    private void initResValue(Context context) {
        int i;
        this.mPadding = context.getResources().getDimensionPixelSize(R$dimen.coui_switch_padding);
        this.mSwitchOnStr = getResources().getString(R$string.switch_on);
        this.mSwitchOffStr = getResources().getString(R$string.switch_off);
        this.mSwitchLoadingStr = getResources().getString(R$string.switch_loading);
        this.mDefaultTranslation = (getSwitchMinWidth() - (this.mCirclePadding * 2)) - this.mOuterCircleWidth;
        this.mBarCheckedColor = COUIContextUtil.getAttrColor(context, R$attr.couiColorPrimary);
        this.mBarUnCheckedColor = COUIContextUtil.getAttrColor(context, R$attr.couiColorControls);
        if (isChecked()) {
            i = this.mBarCheckedColor;
        } else {
            i = this.mBarUnCheckedColor;
        }
        this.mBarTrackCurrentColor = i;
        this.mBarUncheckedDisabledColor = COUIContextUtil.getAttrColor(context, R$attr.couiColorPressBackground);
        setTrackTintMode(PorterDuff.Mode.SRC);
    }

    private void initStartLoadingAnimator() {
        Interpolator create = PathInterpolatorCompat.create(0.3f, 0.0f, 0.1f, 1.0f);
        this.mStartLoadingAnimator = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "circleScale", 1.0f, 0.0f);
        ofFloat.setInterpolator(create);
        ofFloat.setDuration(433L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "loadingScale", 0.5f, 1.0f);
        ofFloat2.setInterpolator(create);
        ofFloat2.setDuration(550L);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this, "loadingAlpha", 0.0f, 1.0f);
        ofFloat3.setInterpolator(create);
        ofFloat3.setDuration(550L);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this, "loadingRotation", 0.0f, 360.0f);
        ofFloat4.setRepeatCount(-1);
        ofFloat4.setDuration(800L);
        ofFloat4.setInterpolator(new COUILinearInterpolator());
        this.mStartLoadingAnimator.play(ofFloat).with(ofFloat3).with(ofFloat2).with(ofFloat4);
    }

    private void initStateEffectBackground() {
        Drawable background = getBackground();
        COUIStrokeDrawable cOUIStrokeDrawable = new COUIStrokeDrawable(getContext());
        this.mStrokeDrawable = cOUIStrokeDrawable;
        RectF rectF = this.mSwitchRect;
        Resources resources = getContext().getResources();
        int i = R$dimen.bar_radius;
        cOUIStrokeDrawable.setStrokeRect(rectF, (float) resources.getDimensionPixelOffset(i), (float) getContext().getResources().getDimensionPixelOffset(i));
        Drawable[] drawableArr = new Drawable[2];
        if (background == null) {
            background = new ColorDrawable(0);
        }
        drawableArr[0] = background;
        drawableArr[1] = this.mStrokeDrawable;
        setDefaultFocusHighlightEnabled(false);
        COUIStateEffectDrawable cOUIStateEffectDrawable = new COUIStateEffectDrawable(drawableArr);
        this.mStateEffectBackground = cOUIStateEffectDrawable;
        super.setBackground(cOUIStateEffectDrawable);
    }

    private void initStopLoadingAnimator() {
        Interpolator create = PathInterpolatorCompat.create(0.3f, 0.0f, 0.1f, 1.0f);
        this.mStopLoadingAnimator = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "loadingAlpha", 1.0f, 0.0f);
        ofFloat.setInterpolator(create);
        ofFloat.setDuration(100L);
        this.mStopLoadingAnimator.play(ofFloat);
    }

    private void initThemedLoadingAnimator() {
        this.mThemedLoadingAnimator = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "loadingRotation", 0.0f, 360.0f);
        ofFloat.setRepeatCount(-1);
        ofFloat.setDuration(800L);
        ofFloat.setInterpolator(new COUILinearInterpolator());
        this.mThemedLoadingAnimator.play(ofFloat);
    }

    private boolean isOs16() {
        if (RoundCornerUtil.getSmoothStyleType() == 1) {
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

    private void performFeedBack() {
        if (isTactileFeedbackEnabled()) {
            if (this.mVibratorExecutor == null) {
                this.mVibratorExecutor = Executors.newSingleThreadExecutor();
            }
            this.mFeedBackSwitch.set(true);
            this.mVibratorExecutor.execute(new Runnable() { // from class: com.coui.appcompat.couiswitch.COUISwitch.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Thread.sleep(263);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    if (COUISwitch.this.mToggleAnimator != null && COUISwitch.this.mToggleAnimator.isRunning() && COUISwitch.this.mFeedBackSwitch.get()) {
                        COUISwitch.this.mFeedBackSwitch.set(false);
                        COUISwitch.this.performHapticFeedback(302);
                    }
                }
            });
        }
    }

    private void playSoundEffect(boolean z) {
        int i;
        Context context = getContext();
        if (z) {
            i = R$raw.coui_switch_sound_on;
        } else {
            i = R$raw.coui_switch_sound_off;
        }
        COUIAsyncSoundUtil.play(context, i, 1.0f, 1.0f, 0, 0, 1.0f);
    }

    private void setBarColor(int i) {
        this.mBarTrackCurrentColor = i;
        invalidate();
    }

    private void setInnerCircleRectF() {
        RectF rectF = this.mOuterCircleRectF;
        float f = rectF.left;
        int i = this.mOuterCircleStrokeWidth;
        float f2 = rectF.right - ((float) i);
        RectF rectF2 = this.mInnerCircleRectF;
        rectF2.set(f + ((float) i), rectF.top + ((float) i), f2, rectF.bottom - ((float) i));
    }

    private void setOuterCircleRectF() {
        float f;
        float f2;
        float f3;
        float f4;
        if (isChecked()) {
            if (isRtlMode()) {
                f2 = (float) (this.mCirclePadding + this.mCircleTranslation + this.mPadding);
                f4 = (float) this.mOuterCircleWidth;
                f3 = this.mCircleScaleX;
                f = (f4 * f3) + f2;
            } else {
                f = (float) (((getSwitchMinWidth() - this.mCirclePadding) - (this.mDefaultTranslation - this.mCircleTranslation)) + this.mPadding);
                f2 = f - (((float) this.mOuterCircleWidth) * this.mCircleScaleX);
            }
        } else if (isRtlMode()) {
            int switchMinWidth = (getSwitchMinWidth() - this.mCirclePadding) - (this.mDefaultTranslation - this.mCircleTranslation);
            int i = this.mPadding;
            float f5 = (float) (switchMinWidth + i);
            float f6 = ((float) i) + (f5 - (((float) this.mOuterCircleWidth) * this.mCircleScaleX));
            f = f5;
            f2 = f6;
        } else {
            f2 = (float) (this.mCirclePadding + this.mCircleTranslation + this.mPadding);
            f4 = (float) this.mOuterCircleWidth;
            f3 = this.mCircleScaleX;
            f = (f4 * f3) + f2;
        }
        int i2 = this.mBarHeight;
        int i3 = this.mOuterCircleWidth;
        float f7 = (((float) (i2 - i3)) / 2.0f) + ((float) this.mPadding);
        this.mOuterCircleRectF.set(f2, f7, f, ((float) i3) + f7);
    }

    private void setPaintShadowLayer() {
        this.mOuterCirclePaint.setShadowLayer(8.0f, 0.0f, 4.0f, Color.argb(25, 0, 0, 0));
    }

    public void disableThemed() {
        this.mIsThemedEnabled = false;
    }

    public void enableThemed() {
        this.mIsThemedEnabled = true;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.widget.Button, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Switch.class.getName();
    }

    public final int getOuterCircleUncheckedColor() {
        return this.mOuterCircleUnCheckedColor;
    }

    public boolean isLoading() {
        return this.mIsLoading;
    }

    public boolean isTactileFeedbackEnabled() {
        return this.mEnableHapticFeedback;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mIsAttachedToWindow = true;
        COUIAsyncSoundUtil.register(getContext(), R$raw.coui_switch_sound_on, R$raw.coui_switch_sound_off);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mIsAttachedToWindow = false;
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.mIsThemedEnabled) {
            drawThemedBackground(canvas);
            drawThemedLoading(canvas);
            return;
        }
        drawBar();
        setOuterCircleRectF();
        setInnerCircleRectF();
        super.onDraw(canvas);
        drawOuterCircle(canvas);
        drawLoading(canvas);
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        String str2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.mIsLoadingStyle) {
            accessibilityNodeInfo.setCheckable(false);
            if (isChecked()) {
                str2 = this.mSwitchOnStr;
            } else {
                str2 = this.mSwitchOffStr;
            }
            accessibilityNodeInfo.setText(str2);
            return;
        }
        if (isChecked()) {
            str = this.mSwitchOnStr;
        } else {
            str = this.mSwitchOffStr;
        }
        accessibilityNodeInfo.setText(str);
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        float f;
        super.onMeasure(i, i2);
        int switchMinWidth = getSwitchMinWidth();
        int i3 = this.mPadding;
        setMeasuredDimension((i3 * 2) + switchMinWidth, (i3 * 2) + this.mBarHeight);
        if (!this.mIsMeasured) {
            this.mIsMeasured = true;
            int i4 = 0;
            if (isRtlMode()) {
                if (!isChecked()) {
                    i4 = this.mDefaultTranslation;
                }
                this.mCircleTranslation = i4;
            } else {
                if (isChecked()) {
                    i4 = this.mDefaultTranslation;
                }
                this.mCircleTranslation = i4;
            }
            if (isChecked()) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            this.mInnerCircleAlpha = f;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mSwitchRect.set(0.0f, 0.0f, (float) i, (float) i2);
        if (isOs16()) {
            invalidateOutline();
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isClickable() || isFocusable()) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.mPressAnimator.animateToProgress(10000.0f, true);
            } else if (actionMasked == 1) {
                this.mShouldPlaySound = true;
                this.mPressAnimator.animateToProgress(0.0f, true);
                if (this.mIsLoadingStyle && isEnabled()) {
                    startLoading();
                    return false;
                }
            } else if (actionMasked == 3) {
                this.mPressAnimator.animateToProgress(0.0f, true);
            }
        }
        if (this.mIsLoading) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public void onVisibilityChanged(View view, int i) {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        AnimatorSet animatorSet3;
        AnimatorSet animatorSet4;
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            if (this.mIsThemedEnabled && (animatorSet4 = this.mThemedLoadingAnimator) != null && animatorSet4.isPaused()) {
                this.mThemedLoadingAnimator.resume();
            } else if (!this.mIsThemedEnabled && (animatorSet3 = this.mStartLoadingAnimator) != null && animatorSet3.isPaused()) {
                this.mStartLoadingAnimator.resume();
            }
        } else if (this.mIsThemedEnabled && (animatorSet2 = this.mThemedLoadingAnimator) != null && animatorSet2.isRunning()) {
            this.mThemedLoadingAnimator.pause();
        } else if (!this.mIsThemedEnabled && (animatorSet = this.mStartLoadingAnimator) != null && animatorSet.isRunning()) {
            this.mStartLoadingAnimator.pause();
        }
    }

    public void refresh() {
        String resourceTypeName = getResources().getResourceTypeName(this.mStyle);
        TypedArray typedArray = null;
        if ("attr".equals(resourceTypeName)) {
            typedArray = getContext().obtainStyledAttributes(null, R$styleable.COUISwitch, this.mStyle, 0);
        } else if (TtmlNode.TAG_STYLE.equals(resourceTypeName)) {
            typedArray = getContext().obtainStyledAttributes(null, R$styleable.COUISwitch, 0, this.mStyle);
        }
        if (typedArray != null) {
            initAttr(typedArray, getContext());
            typedArray.recycle();
            initResValue(getContext());
        }
        StateEffectAnimator stateEffectAnimator = this.mPressAnimator;
        if (stateEffectAnimator != null) {
            stateEffectAnimator.setEndMaskColor(COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorPress));
        }
        StateEffectAnimator stateEffectAnimator2 = this.mHoverAnimator;
        if (stateEffectAnimator2 != null) {
            stateEffectAnimator2.setEndMaskColor(COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorHover));
        }
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable != null) {
            cOUIStateEffectDrawable.refresh(getContext());
        }
        invalidate();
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

    public final void setBarCheckedColor(int i) {
        this.mBarCheckedColor = i;
        if (isChecked()) {
            this.mBarTrackCurrentColor = this.mBarCheckedColor;
        }
        setBarStateListDrawable();
        invalidate();
    }

    public final void setBarCheckedDisabledColor(int i) {
        this.mBarCheckedDisabledColor = i;
        setBarStateListDrawable();
        invalidate();
    }

    public void setBarStateListDrawable() {
        Drawable drawable = ContextCompat.getDrawable(getContext(), R$drawable.switch_custom_track_on);
        Drawable drawable2 = ContextCompat.getDrawable(getContext(), R$drawable.switch_custom_track_off);
        Drawable drawable3 = ContextCompat.getDrawable(getContext(), R$drawable.switch_custom_track_on_disable);
        Drawable drawable4 = ContextCompat.getDrawable(getContext(), R$drawable.switch_custom_track_off_disable);
        StateListDrawable stateListDrawable = new StateListDrawable();
        if (this.mBarCheckedColor != 0) {
            GradientDrawable gradientDrawable = (GradientDrawable) drawable.mutate();
            gradientDrawable.setColor(this.mBarCheckedColor);
            stateListDrawable.addState(new int[]{16842912, DrawableStateProxy.STATE_ENABLED}, gradientDrawable);
        } else {
            stateListDrawable.addState(new int[]{16842912, DrawableStateProxy.STATE_ENABLED}, drawable);
        }
        if (this.mBarUnCheckedColor != 0) {
            GradientDrawable gradientDrawable2 = (GradientDrawable) drawable2.mutate();
            gradientDrawable2.setColor(this.mBarUnCheckedColor);
            stateListDrawable.addState(new int[]{-16842912, DrawableStateProxy.STATE_ENABLED}, gradientDrawable2);
        } else {
            stateListDrawable.addState(new int[]{-16842912, DrawableStateProxy.STATE_ENABLED}, drawable2);
        }
        if (this.mBarCheckedDisabledColor != 0) {
            GradientDrawable gradientDrawable3 = (GradientDrawable) drawable3.mutate();
            gradientDrawable3.setColor(this.mBarCheckedDisabledColor);
            stateListDrawable.addState(new int[]{-16842910, 16842912}, gradientDrawable3);
        } else {
            stateListDrawable.addState(new int[]{-16842910, 16842912}, drawable3);
        }
        if (this.mBarUncheckedDisabledColor != 0) {
            GradientDrawable gradientDrawable4 = (GradientDrawable) drawable4.mutate();
            gradientDrawable4.setColor(this.mBarUncheckedDisabledColor);
            stateListDrawable.addState(new int[]{-16842910, -16842912}, gradientDrawable4);
        } else {
            stateListDrawable.addState(new int[]{-16842910, -16842912}, drawable4);
        }
        setTrackDrawable(stateListDrawable);
    }

    public final void setBarUnCheckedColor(int i) {
        this.mBarUnCheckedColor = i;
        if (!isChecked()) {
            this.mBarTrackCurrentColor = this.mBarUnCheckedColor;
        }
        setBarStateListDrawable();
        invalidate();
    }

    public final void setBarUncheckedDisabledColor(int i) {
        this.mBarUncheckedDisabledColor = i;
        setBarStateListDrawable();
        invalidate();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        setChecked(z, true);
    }

    public void setCheckedDrawable(Drawable drawable) {
        this.mCheckedDrawable = drawable;
    }

    public void setCircleScale(float f) {
        this.mCircleScale = f;
        invalidate();
    }

    public void setCircleScaleX(float f) {
        this.mCircleScaleX = f;
        invalidate();
    }

    public void setCircleTranslation(int i) {
        this.mCircleTranslation = i;
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (this.mOuterCirclePaint == null) {
            this.mOuterCirclePaint = new Paint(1);
        }
        if (z) {
            setPaintShadowLayer();
        } else {
            this.mOuterCirclePaint.clearShadowLayer();
        }
    }

    @Override // android.view.View
    public void setHovered(boolean z) {
        float f;
        super.setHovered(z);
        if (isEnabled()) {
            StateEffectAnimator stateEffectAnimator = this.mHoverAnimator;
            if (z) {
                f = 10000.0f;
            } else {
                f = 0.0f;
            }
            stateEffectAnimator.animateToProgress(f, true);
        }
    }

    public void setInnerCircleAlpha(float f) {
        this.mInnerCircleAlpha = f;
        invalidate();
    }

    public void setInnerCircleColor(int i) {
        this.mInnerCircleColor = i;
    }

    public void setLoadingAlpha(float f) {
        this.mLoadingAlpha = f;
        invalidate();
    }

    public void setLoadingDrawable(Drawable drawable) {
        this.mLoadingDrawable = drawable;
    }

    public void setLoadingRotation(float f) {
        this.mLoadingRotation = f;
        invalidate();
    }

    public void setLoadingScale(float f) {
        this.mLoadingScale = f;
        invalidate();
    }

    public void setLoadingStyle(boolean z) {
        this.mIsLoadingStyle = z;
    }

    public void setOnLoadingStateChangedListener(OnLoadingStateChangedListener onLoadingStateChangedListener) {
        this.mOnLoadingStateChangedListener = onLoadingStateChangedListener;
    }

    public void setOuterCircleColor(int i) {
        this.mOuterCircleColor = i;
    }

    public void setOuterCircleStrokeWidth(int i) {
        this.mOuterCircleStrokeWidth = i;
    }

    public final void setOuterCircleUncheckedColor(int i) {
        this.mOuterCircleUnCheckedColor = i;
        invalidate();
    }

    public void setShouldPlaySound(boolean z) {
        this.mShouldPlaySound = z;
    }

    public void setTactileFeedbackEnabled(boolean z) {
        this.mEnableHapticFeedback = z;
    }

    public void setThemedLoadingCheckedBackground(Drawable drawable) {
        this.mThemedLoadingCheckedBackground = drawable;
    }

    public void setThemedLoadingUncheckedBackground(Drawable drawable) {
        this.mThemedLoadingUncheckedBackground = drawable;
    }

    public void setUncheckedDrawable(Drawable drawable) {
        this.mUncheckedDrawable = drawable;
    }

    public void startLoading() {
        if (!this.mIsLoading) {
            AccessibilityManager accessibilityManager = this.mManager;
            if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                announceForAccessibility(this.mSwitchLoadingStr);
            }
            this.mIsLoading = true;
            if (this.mIsThemedEnabled) {
                this.mThemedLoadingAnimator.start();
            } else {
                this.mStartLoadingAnimator.start();
            }
            OnLoadingStateChangedListener onLoadingStateChangedListener = this.mOnLoadingStateChangedListener;
            if (onLoadingStateChangedListener != null) {
                onLoadingStateChangedListener.onStartLoading();
            }
            invalidate();
        }
    }

    public void stopLoading() {
        AccessibilityManager accessibilityManager;
        String str;
        if (this.mIsLoadingStyle && (accessibilityManager = this.mManager) != null && accessibilityManager.isEnabled()) {
            if (isChecked()) {
                str = this.mSwitchOffStr;
            } else {
                str = this.mSwitchOnStr;
            }
            announceForAccessibility(str);
        }
        AnimatorSet animatorSet = this.mStartLoadingAnimator;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.mStartLoadingAnimator.cancel();
        }
        AnimatorSet animatorSet2 = this.mThemedLoadingAnimator;
        if (animatorSet2 != null && animatorSet2.isRunning()) {
            this.mThemedLoadingAnimator.cancel();
        }
        if (this.mIsLoading) {
            if (!this.mIsThemedEnabled) {
                this.mStopLoadingAnimator.start();
            }
            setCircleScale(1.0f);
            this.mIsLoading = false;
            toggle();
            OnLoadingStateChangedListener onLoadingStateChangedListener = this.mOnLoadingStateChangedListener;
            if (onLoadingStateChangedListener != null) {
                onLoadingStateChangedListener.onStopLoading();
            }
        }
    }

    public COUISwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiSwitchStyle);
    }

    public void setChecked(boolean z, boolean z2) {
        int i;
        if (z != isChecked()) {
            super.setChecked(z);
            if (!this.mIsThemedEnabled) {
                z = isChecked();
                AnimatorSet animatorSet = this.mToggleAnimator;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    this.mToggleAnimator.cancel();
                    this.mToggleAnimator.end();
                }
                if (!this.mIsAttachedToWindow || !z2 || !ViewCompat.isLaidOut(this)) {
                    if (isRtlMode()) {
                        if (z) {
                            i = 0;
                        } else {
                            i = this.mDefaultTranslation;
                        }
                        setCircleTranslation(i);
                    } else {
                        setCircleTranslation(z ? this.mDefaultTranslation : 0);
                    }
                    setInnerCircleAlpha(z ? 0.0f : 1.0f);
                    setBarColor(z ? this.mBarCheckedColor : this.mBarUnCheckedColor);
                } else {
                    animateWhenStateChanged(z);
                }
            }
            if (this.mShouldPlaySound && this.mIsAttachedToWindow) {
                playSoundEffect(z);
                this.mShouldPlaySound = false;
            }
            performFeedBack();
            invalidate();
        }
    }

    public COUISwitch(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mSwitchRect = new RectF();
        this.mEnableHapticFeedback = true;
        this.mIsLoading = false;
        this.mIsLoadingStyle = false;
        this.mToggleAnimator = new AnimatorSet();
        this.mOuterCircleRectF = new RectF();
        this.mInnerCircleRectF = new RectF();
        this.mCircleScaleX = 1.0f;
        this.mCircleScale = 1.0f;
        this.mIsMeasured = false;
        this.mFeedBackSwitch = new AtomicBoolean(false);
        setSoundEffectsEnabled(false);
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        this.mManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        if (attributeSet == null || attributeSet.getStyleAttribute() == 0) {
            this.mStyle = i;
        } else {
            this.mStyle = attributeSet.getStyleAttribute();
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISwitch, i, 0);
        initAttr(obtainStyledAttributes, context);
        obtainStyledAttributes.recycle();
        initAnimator();
        initPaint();
        initResValue(context);
        initStateEffectBackground();
        configStateEffectAnimator();
        initOutLine();
    }
}
