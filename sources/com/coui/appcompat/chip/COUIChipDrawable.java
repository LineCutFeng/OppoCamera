package com.coui.appcompat.chip;

import android.animation.ArgbEvaluator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.BoringLayout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.StyleRes;
import androidx.annotation.XmlRes;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.text.BidiFormatter;
import androidx.core.view.ViewCompat;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.reddot.COUIHintRedDotHelper;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.state.COUIStrokeDrawable;
import com.coui.appcompat.state.DrawableStateProxy;
import com.coui.appcompat.state.StatefulDrawableListener;
import com.google.android.material.canvas.CanvasCompat;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.resources.TextAppearance;
import com.oplus.aiunit.vision.xj2;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.support.chip.R$attr;
import com.support.chip.R$dimen;
import com.support.chip.R$style;
import com.support.chip.R$styleable;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* loaded from: classes5.dex */
public class COUIChipDrawable extends Drawable implements Drawable.Callback, TextDrawableHelper.TextDrawableDelegate, StatefulDrawableListener {
    private static final boolean DEBUG;
    private static final int[] DEFAULT_STATE;
    private static final int ELLIPSIZE_END;
    private static final int ELLIPSIZE_MARQUEE;
    private static final int ELLIPSIZE_MIDDLE;
    private static final int ELLIPSIZE_START;
    private static final float FLOATING_PRECISE;
    private static final float FULL_ALPHA;
    private static final float INVALID_VALUE;
    private static final String TAG;
    private int mBackgroundTintCurrentValue;
    private int mCheckedBackgroundColor;
    private int mCheckedChipIconTint;
    private int mCheckedDisabledBackgroundColor;
    private int mCheckedDisabledChipIconTint;
    private int mCheckedDisabledTextColor;
    @SuppressLint({"RestrictedApi"})
    private TextAppearance mCheckedTextAppearance;
    private int mCheckedTextColor;
    private float mChipCornerRadius;
    private float mChipEndPadding;
    private float mChipIconEndPadding;
    private float mChipIconSize;
    private float mChipIconStartPadding;
    private int mChipIconTintCurrentValue;
    private float mChipMinHeight;
    private float mChipStartPadding;
    private CharSequence mCloseIconContentDescription;
    private final COUIMaskEffectDrawable mCloseIconEffectDrawable;
    private float mCloseIconEndPadding;
    private float mCloseIconSize;
    private float mCloseIconStartPadding;
    private int[] mCloseIconStateSet;
    private float mCloseIconTouchBoundsSize;
    private boolean mCloseIconVisible;
    @NonNull
    private Context mContext;
    @Nullable
    private Paint mDebugPaint;
    @SuppressLint({"RestrictedApi"})
    private TextAppearance mDefaultTextAppearance;
    private final COUIMaskEffectDrawable mMaskEffectDrawable;
    private final int mRedDotOffsetHorizontal;
    private final int mRedDotOffsetVertical;
    private int mRefreshStyle;
    private boolean mShouldDrawText;
    private boolean mShowRedDot;
    private final SmoothRoundCornerHelper mSmoothRoundCornerHelper;
    private final COUIStrokeDrawable mStrokeDrawable;
    @NonNull
    @SuppressLint({"RestrictedApi"})
    private final TextDrawableHelper mTextDrawableHelper;
    private float mTextEndPadding;
    private int mTextMaxWidth;
    private float mTextStartPadding;
    private int mTextTintCurrentValue;
    private TextUtils.TruncateAt mTruncateAt;
    private int mUncheckedBackgroundColor;
    private int mUncheckedChipIconTint;
    private int mUncheckedDisabledBackgroundColor;
    private int mUncheckedDisabledChipIconTint;
    private int mUncheckedDisabledTextColor;
    private int mUncheckedTextColor;
    private final Paint.FontMetrics mFontMetrics = new Paint.FontMetrics();
    private final PointF mTmpLocation = new PointF();
    private final RectF mTmpBounds = new RectF();
    private final RectF mCloseIconTouchRect = new RectF();
    private final Paint mBackgroundPaint = new Paint(1);
    private final Path mBackgroundPath = new Path();
    private float mChipBackgroundWidthCloseIconInvisible = -1.0f;
    private float mChipBackgroundWidthCloseIconVisible = -1.0f;
    private float mChipBackgroundCurrentWidth = -1.0f;
    private float mChipTextDrawTranslationX = 0.0f;
    private float mChipTextDrawTranslationY = 0.0f;
    private float mChipTextPaddingStartCloseIconInvisible = -1.0f;
    private float mChipTextPaddingStartCloseIconVisible = -1.0f;
    private float mChipTextPaddingEndCloseIconInvisible = -1.0f;
    private float mChipTextPaddingEndCloseIconVisible = -1.0f;
    private TintAnimation mTintAnimation = null;
    private CloseIconAnimation mCloseIconAnimation = null;
    private Drawable mChipBackground = null;
    private Drawable mChipIcon = new ColorDrawable(-16711936);
    private Drawable mCloseIcon = new ColorDrawable(ViewCompat.MEASURED_STATE_MASK);
    private boolean mCheckable = false;
    private boolean mIsChecked = false;
    private boolean mChipIconApplyTint = false;
    private boolean mChipIconVisible = true;
    private int mIntrinsicWidth = 0;
    private int mMinWidth = 0;
    private int mMaxWidth = Integer.MAX_VALUE;
    private int mAlpha = 255;
    private COUIHintRedDotHelper mHintRedDotHelper = null;
    @NonNull
    private WeakReference<COUIChipDrawableDelegate> mDelegate = new WeakReference<>(null);
    private CharSequence mText = "";

    /* loaded from: classes5.dex */
    public interface COUIChipDrawableDelegate {
        void onChipDrawableSizeChange();

        void onChipTextColorChange(int i);

        void onChipTextFontChanged(Typeface typeface);

        void onChipTextOffsetChanged(float f, float f2);
    }

    /* loaded from: classes5.dex */
    public static abstract class ChipAnimation {
        static final ArgbEvaluator DEFAULT_ARGB_EVALUATOR = new ArgbEvaluator();
        static final float DEFAULT_CHIP_SPRING_ANIMATION_BOUNCE;
        static final float DEFAULT_CHIP_SPRING_ANIMATION_RANGE;
        static final float DEFAULT_CHIP_SPRING_ANIMATION_RESPONSE;
        COUISpringAnimation mAnimation;
        final String mAnimationTag;
        float mCurrentProgress = 0.0f;
        final FloatPropertyCompat<ChipAnimation> mTransition;

        public ChipAnimation(String str) {
            this.mAnimationTag = str;
            this.mTransition = new FloatPropertyCompat<ChipAnimation>(str) { // from class: com.coui.appcompat.chip.COUIChipDrawable.ChipAnimation.1
                public float getValue(ChipAnimation chipAnimation) {
                    return chipAnimation.getValue();
                }

                public void setValue(ChipAnimation chipAnimation, float f) {
                    chipAnimation.setValue(f);
                }
            };
        }

        @NonNull
        public COUISpringAnimation getAnimation() {
            return this.mAnimation;
        }

        public float getFraction() {
            return this.mCurrentProgress / 10000.0f;
        }

        public float getValue() {
            return this.mCurrentProgress;
        }

        public void setValue(float f) {
            this.mCurrentProgress = f;
        }
    }

    /* loaded from: classes5.dex */
    public final class CloseIconAnimation extends ChipAnimation {
        private static final float CLOSE_ICON_SCALE_MIN_VALUE;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public CloseIconAnimation() {
            super("CloseIconAnimation");
            COUIChipDrawable.this = r3;
            COUISpringForce a2 = xj2.a(0.0f, 0.3f);
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(this, this.mTransition);
            this.mAnimation = cOUISpringAnimation;
            cOUISpringAnimation.setSpring(a2);
            this.mAnimation.addEndListener(new b(this));
        }

        public /* synthetic */ void lambda$new$0(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            COUIChipDrawable.this.onChipTextOffsetChanged(0.0f, 0.0f);
        }

        public float getCloseIconScaleFraction() {
            return (getFraction() * 0.7f) + 0.3f;
        }

        @Override // com.coui.appcompat.chip.COUIChipDrawable.ChipAnimation
        public void setValue(float f) {
            super.setValue(f);
            COUIChipDrawable cOUIChipDrawable = COUIChipDrawable.this;
            cOUIChipDrawable.mChipBackgroundCurrentWidth = COUIChipDrawable.this.mChipBackgroundWidthCloseIconInvisible + ((cOUIChipDrawable.mChipBackgroundWidthCloseIconVisible - COUIChipDrawable.this.mChipBackgroundWidthCloseIconInvisible) * getFraction());
            if (!COUIChipDrawable.this.isRTL() && COUIChipDrawable.this.mChipTextPaddingStartCloseIconInvisible != COUIChipDrawable.this.mChipTextPaddingStartCloseIconVisible) {
                COUIChipDrawable cOUIChipDrawable2 = COUIChipDrawable.this;
                cOUIChipDrawable2.onChipTextOffsetChanged((1.0f - getFraction()) * ((float) ((int) (cOUIChipDrawable2.mChipTextPaddingStartCloseIconInvisible - COUIChipDrawable.this.mChipTextPaddingStartCloseIconVisible))), 0.0f);
            } else if (COUIChipDrawable.this.isRTL() && COUIChipDrawable.this.mChipTextPaddingEndCloseIconInvisible != COUIChipDrawable.this.mChipTextPaddingEndCloseIconVisible) {
                COUIChipDrawable cOUIChipDrawable3 = COUIChipDrawable.this;
                cOUIChipDrawable3.onChipTextOffsetChanged((1.0f - getFraction()) * ((float) ((int) (cOUIChipDrawable3.mChipTextPaddingEndCloseIconInvisible - COUIChipDrawable.this.mChipTextPaddingEndCloseIconVisible))), 0.0f);
            }
            if (f == 0.0f) {
                COUIChipDrawable.this.onSizeChange();
            }
            COUIChipDrawable.this.invalidateSelf();
        }
    }

    /* loaded from: classes5.dex */
    public final class SmoothRoundCornerHelper {
        private OplusPathAdapter mPathAdapter;
        private final int mSmoothStyleType;

        public SmoothRoundCornerHelper() {
            COUIChipDrawable.this = r3;
            this.mPathAdapter = null;
            int smoothStyleType = RoundCornerUtil.getSmoothStyleType();
            this.mSmoothStyleType = smoothStyleType;
            if (smoothStyleType == 1) {
                this.mPathAdapter = new OplusPathAdapter(r3.mBackgroundPath, smoothStyleType);
            }
        }

        public OplusPathAdapter getPathAdapter() {
            return this.mPathAdapter;
        }

        public int getSmoothStyleType() {
            return this.mSmoothStyleType;
        }

        public void updatePath(float f) {
            COUIShapePath.getRoundRectPath(COUIChipDrawable.this.mBackgroundPath, COUIChipDrawable.this.mTmpBounds, f);
        }
    }

    /* loaded from: classes5.dex */
    public final class TintAnimation extends ChipAnimation {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public TintAnimation() {
            super("TintAnimation");
            COUIChipDrawable.this = r3;
            COUISpringForce a2 = xj2.a(0.0f, 0.3f);
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(this, this.mTransition);
            this.mAnimation = cOUISpringAnimation;
            cOUISpringAnimation.setSpring(a2);
        }

        @Override // com.coui.appcompat.chip.COUIChipDrawable.ChipAnimation
        public void setValue(float f) {
            super.setValue(f);
            COUIChipDrawable cOUIChipDrawable = COUIChipDrawable.this;
            ArgbEvaluator argbEvaluator = ChipAnimation.DEFAULT_ARGB_EVALUATOR;
            cOUIChipDrawable.mBackgroundTintCurrentValue = ((Integer) argbEvaluator.evaluate(getFraction(), Integer.valueOf(COUIChipDrawable.this.mUncheckedBackgroundColor), Integer.valueOf(COUIChipDrawable.this.mCheckedBackgroundColor))).intValue();
            COUIChipDrawable.this.mChipIconTintCurrentValue = ((Integer) argbEvaluator.evaluate(getFraction(), Integer.valueOf(COUIChipDrawable.this.mUncheckedChipIconTint), Integer.valueOf(COUIChipDrawable.this.mCheckedChipIconTint))).intValue();
            COUIChipDrawable.this.mTextTintCurrentValue = ((Integer) argbEvaluator.evaluate(getFraction(), Integer.valueOf(COUIChipDrawable.this.mUncheckedTextColor), Integer.valueOf(COUIChipDrawable.this.mCheckedTextColor))).intValue();
            COUIChipDrawable cOUIChipDrawable2 = COUIChipDrawable.this;
            cOUIChipDrawable2.onChipTextColorChange(cOUIChipDrawable2.mTextTintCurrentValue);
            COUIChipDrawable.this.invalidateSelf();
        }
    }

    static {
        boolean z;
        if (COUILog.LOG_DEBUG || COUILog.isLoggable(TAG, 3)) {
            z = true;
        } else {
            z = false;
        }
        DEBUG = z;
        DEFAULT_STATE = new int[]{DrawableStateProxy.STATE_ENABLED};
    }

    @SuppressLint({"RestrictedApi"})
    private COUIChipDrawable(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        Paint paint = null;
        this.mDebugPaint = null;
        this.mContext = context;
        TextDrawableHelper textDrawableHelper = new TextDrawableHelper(this);
        this.mTextDrawableHelper = textDrawableHelper;
        textDrawableHelper.getTextPaint().density = context.getResources().getDisplayMetrics().density;
        paint = DEBUG ? new Paint(1) : paint;
        this.mDebugPaint = paint;
        if (paint != null) {
            paint.setStyle(Paint.Style.STROKE);
        }
        int[] iArr = DEFAULT_STATE;
        setCloseIconState(iArr);
        setState(iArr);
        this.mSmoothRoundCornerHelper = new SmoothRoundCornerHelper();
        setShouldDrawText(true);
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = new COUIMaskEffectDrawable(context, 0);
        this.mMaskEffectDrawable = cOUIMaskEffectDrawable;
        COUIStrokeDrawable cOUIStrokeDrawable = new COUIStrokeDrawable(context);
        this.mStrokeDrawable = cOUIStrokeDrawable;
        cOUIMaskEffectDrawable.setStatefulDrawableListener(this);
        cOUIStrokeDrawable.setStatefulDrawableListener(this);
        COUIMaskEffectDrawable cOUIMaskEffectDrawable2 = new COUIMaskEffectDrawable(context, 1);
        this.mCloseIconEffectDrawable = cOUIMaskEffectDrawable2;
        cOUIMaskEffectDrawable2.setStatefulDrawableListener(this);
        this.mRedDotOffsetHorizontal = context.getResources().getDimensionPixelOffset(R$dimen.coui_chip_red_dot_offset_horizontal);
        this.mRedDotOffsetVertical = context.getResources().getDimensionPixelOffset(R$dimen.coui_chip_red_dot_offset_vertical);
        loadFromAttributes(attributeSet, i, i2);
    }

    private void applyChildDrawable(@Nullable Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(this);
            DrawableCompat.setLayoutDirection(drawable, DrawableCompat.getLayoutDirection(this));
            drawable.setLevel(getLevel());
            drawable.setVisible(isVisible(), false);
            if (drawable == this.mChipIcon && drawable.isStateful()) {
                drawable.setState(getState());
            }
            if (drawable == this.mCloseIcon && drawable.isStateful()) {
                drawable.setState(getCloseIconState());
            }
        }
    }

    private void calculateChipIconBounds(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (showsChipIcon()) {
            float f = this.mChipIconStartPadding;
            float currentChipIconWidth = getCurrentChipIconWidth();
            if (!isRTL()) {
                float f2 = ((float) rect.left) + f;
                rectF.left = f2;
                rectF.right = f2 + currentChipIconWidth;
            } else {
                float f3 = ((float) rect.right) - f;
                rectF.right = f3;
                rectF.left = f3 - currentChipIconWidth;
            }
            float currentChipIconHeight = getCurrentChipIconHeight();
            float exactCenterY = rect.exactCenterY() - (currentChipIconHeight / 2.0f);
            rectF.top = exactCenterY;
            rectF.bottom = exactCenterY + currentChipIconHeight;
        }
    }

    private void calculateChipTouchBounds(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.set(rect);
        if (showsCloseIcon()) {
            float f = this.mCloseIconEndPadding + this.mCloseIconSize + this.mCloseIconStartPadding;
            if (!isRTL()) {
                rectF.right = ((float) rect.right) - f;
            } else {
                rectF.left = ((float) rect.left) + f;
            }
        }
    }

    private void calculateCloseIconBounds(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (showsCloseIcon() || closeIconIsVisibleAndAnimating()) {
            float f = this.mCloseIconEndPadding;
            if (!isRTL()) {
                float f2 = ((float) rect.right) - f;
                rectF.right = f2;
                rectF.left = f2 - this.mCloseIconSize;
            } else {
                float f3 = ((float) rect.left) + f;
                rectF.left = f3;
                rectF.right = f3 + this.mCloseIconSize;
            }
            float exactCenterY = rect.exactCenterY();
            float f4 = this.mCloseIconSize;
            float f5 = exactCenterY - (f4 / 2.0f);
            rectF.top = f5;
            rectF.bottom = f5 + f4;
        }
    }

    private void calculateCloseIconTouchBounds(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (showsCloseIcon()) {
            float closeIconSize = getCloseIconSize() + this.mCloseIconEndPadding + this.mCloseIconStartPadding;
            if (!isRTL()) {
                float f = (float) rect.right;
                rectF.right = f;
                rectF.left = f - closeIconSize;
            } else {
                int i = rect.left;
                rectF.left = (float) i;
                rectF.right = ((float) i) + closeIconSize;
            }
            rectF.top = (float) rect.top;
            rectF.bottom = (float) rect.bottom;
        }
    }

    private int calculateMinTextWidth() {
        float f;
        float f2;
        if (TextUtils.isEmpty(getText())) {
            return 0;
        }
        float f3 = (float) this.mMinWidth;
        if (showsChipIcon()) {
            f = calculateChipIconWidth();
        } else {
            f = this.mChipStartPadding;
        }
        float f4 = ((f3 - f) - this.mTextStartPadding) - this.mTextEndPadding;
        if (showsCloseIcon() || closeIconIsVisibleAndAnimating()) {
            f2 = calculateCloseIconWidth();
        } else {
            f2 = this.mChipEndPadding;
        }
        return Math.max((int) (f4 - f2), 0);
    }

    private void calculateRedDotBounds(@NonNull Rect rect, @NonNull RectF rectF) {
        if (isShowRedDot()) {
            rectF.setEmpty();
            int viewWidth = this.mHintRedDotHelper.getViewWidth(1, 0);
            int viewHeight = this.mHintRedDotHelper.getViewHeight(1);
            if (!TextUtils.isEmpty(this.mText)) {
                calculateTextBounds(rect, rectF);
            } else if (showsChipIcon()) {
                calculateChipIconBounds(rect, rectF);
            } else {
                return;
            }
            if (!isRTL()) {
                float f = rectF.right + ((float) this.mRedDotOffsetHorizontal);
                rectF.left = f;
                rectF.right = f + ((float) viewWidth);
            } else {
                float f2 = rectF.left - ((float) this.mRedDotOffsetHorizontal);
                rectF.right = f2;
                rectF.left = f2 - ((float) viewWidth);
            }
            float f3 = (float) this.mRedDotOffsetVertical;
            rectF.top = f3;
            rectF.bottom = f3 + ((float) viewHeight);
        }
    }

    @SuppressLint({"RestrictedApi"})
    private void calculateTextBounds(@NonNull Rect rect, @NonNull RectF rectF) {
        float f;
        float f2;
        rectF.setEmpty();
        if (this.mText != null) {
            float measureText = this.mTextDrawableHelper.getTextPaint().measureText(getText().toString());
            if (showsChipIcon()) {
                f = calculateChipIconWidth();
            } else {
                f = this.mChipStartPadding;
            }
            float f3 = f + this.mTextStartPadding;
            if (showsCloseIcon() || closeIconIsVisibleAndAnimating()) {
                f2 = calculateCloseIconWidth();
            } else {
                f2 = this.mChipEndPadding;
            }
            float f4 = f2 + this.mTextEndPadding;
            if (!TextUtils.isEmpty(getText().toString()) && (((float) rect.width()) - f4) - f3 > measureText) {
                float width = (((((float) rect.width()) - f4) - f3) - measureText) / 2.0f;
                f3 += width;
                f4 += width;
            }
            if (!isRTL()) {
                rectF.left = ((float) rect.left) + f3;
                rectF.right = ((float) rect.right) - f4;
            } else {
                rectF.left = ((float) rect.left) + f4;
                rectF.right = ((float) rect.right) - f3;
            }
            rectF.top = (float) rect.top;
            rectF.bottom = (float) rect.bottom;
        }
    }

    @SuppressLint({"RestrictedApi"})
    private float calculateTextCenterFromBaseline() {
        this.mTextDrawableHelper.getTextPaint().getFontMetrics(this.mFontMetrics);
        Paint.FontMetrics fontMetrics = this.mFontMetrics;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private void clipSmoothRoundRect(@NonNull Canvas canvas, float f) {
        canvas.save();
        this.mBackgroundPath.reset();
        OplusPathAdapter pathAdapter = this.mSmoothRoundCornerHelper.getPathAdapter();
        RectF rectF = this.mTmpBounds;
        pathAdapter.addSmoothRoundRect(rectF.left, rectF.top, rectF.right, rectF.bottom, f, f, Path.Direction.CCW);
        canvas.clipPath(this.mBackgroundPath);
        canvas.drawColor(this.mBackgroundPaint.getColor());
        canvas.restore();
    }

    @NonNull
    public static COUIChipDrawable createFromAttributes(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        return new COUIChipDrawable(context, attributeSet, i, i2);
    }

    @NonNull
    @SuppressLint({"RestrictedApi"})
    public static COUIChipDrawable createFromResource(@NonNull Context context, @XmlRes int i) {
        AttributeSet parseDrawableXml = DrawableUtils.parseDrawableXml(context, i, "chip");
        int styleAttribute = parseDrawableXml.getStyleAttribute();
        if (styleAttribute == 0) {
            styleAttribute = R$style.Widget_COUI_Chip_Suggestion;
        }
        return createFromAttributes(context, parseDrawableXml, R$attr.couiChipStyle, styleAttribute);
    }

    private void drawChipBackground(@NonNull Canvas canvas, @NonNull Rect rect) {
        float f;
        if (this.mChipBackgroundCurrentWidth == -1.0f) {
            if (showsCloseIcon()) {
                f = this.mChipBackgroundWidthCloseIconVisible;
            } else {
                f = this.mChipBackgroundWidthCloseIconInvisible;
            }
            this.mChipBackgroundCurrentWidth = f;
        }
        Drawable drawable = this.mChipBackground;
        if (drawable != null) {
            drawable.setBounds(rect);
            this.mChipBackground.draw(canvas);
            return;
        }
        this.mBackgroundPaint.setColor(this.mBackgroundTintCurrentValue);
        if (this.mCloseIcon == null) {
            this.mTmpBounds.set(rect);
        } else if (!isRTL()) {
            RectF rectF = this.mTmpBounds;
            int i = rect.left;
            rectF.set((float) i, (float) rect.top, ((float) i) + this.mChipBackgroundCurrentWidth, (float) rect.bottom);
        } else {
            RectF rectF2 = this.mTmpBounds;
            int i2 = rect.right;
            rectF2.set(((float) i2) - this.mChipBackgroundCurrentWidth, (float) rect.top, (float) i2, (float) rect.bottom);
        }
        float f2 = this.mChipCornerRadius;
        if (f2 < 0.0f) {
            f2 = Math.min(this.mTmpBounds.width(), this.mTmpBounds.height()) / 2.0f;
        }
        int smoothStyleType = this.mSmoothRoundCornerHelper.getSmoothStyleType();
        if (smoothStyleType == 0) {
            drawSmoothRoundRect(canvas, f2);
        } else if (smoothStyleType != 1) {
            drawRoundRect(canvas, f2);
        } else {
            clipSmoothRoundRect(canvas, f2);
        }
    }

    private void drawChipIcon(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (showsChipIcon()) {
            calculateChipIconBounds(rect, this.mTmpBounds);
            RectF rectF = this.mTmpBounds;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.mChipIcon.setBounds(0, 0, (int) this.mTmpBounds.width(), (int) this.mTmpBounds.height());
            if (this.mChipIconApplyTint) {
                this.mChipIcon.setTint(this.mChipIconTintCurrentValue);
            }
            this.mChipIcon.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    private void drawCloseIcon(@NonNull Canvas canvas, @NonNull Rect rect) {
        float f;
        float f2;
        float f3;
        if (showsCloseIcon() || closeIconIsVisibleAndAnimating()) {
            CloseIconAnimation closeIconAnimation = this.mCloseIconAnimation;
            if (closeIconAnimation != null) {
                f = closeIconAnimation.getFraction();
            } else {
                f = 1.0f;
            }
            CloseIconAnimation closeIconAnimation2 = this.mCloseIconAnimation;
            if (closeIconAnimation2 != null) {
                f2 = closeIconAnimation2.getCloseIconScaleFraction();
            } else {
                f2 = 1.0f;
            }
            calculateCloseIconBounds(rect, this.mTmpBounds);
            RectF rectF = this.mTmpBounds;
            float f4 = rectF.left;
            float f5 = rectF.top;
            float centerX = rectF.centerX() - (this.mChipBackgroundWidthCloseIconVisible / 2.0f);
            if (isRTL()) {
                f3 = this.mChipBackgroundWidthCloseIconVisible - (this.mChipBackgroundCurrentWidth / 2.0f);
            } else {
                f3 = this.mChipBackgroundCurrentWidth / 2.0f;
            }
            float f6 = (f3 + centerX) - f4;
            float height = (float) ((int) (((1.0f - f2) * this.mTmpBounds.height()) / 2.0f));
            canvas.translate(f4, f5);
            this.mCloseIcon.setAlpha((int) (f * 255.0f));
            this.mCloseIcon.setBounds((int) (f6 - ((this.mTmpBounds.width() * f2) / 2.0f)), (int) height, (int) (((this.mTmpBounds.width() * f2) / 2.0f) + f6), (int) ((this.mTmpBounds.height() * f2) + height));
            float f7 = this.mCloseIconTouchBoundsSize;
            this.mCloseIconTouchRect.set(f6 - ((this.mCloseIconTouchBoundsSize * f2) / 2.0f), (this.mTmpBounds.height() / 2.0f) - ((f7 * f2) / 2.0f), ((f7 * f2) / 2.0f) + f6, ((this.mCloseIconTouchBoundsSize * f2) / 2.0f) + (this.mTmpBounds.height() / 2.0f));
            COUIMaskEffectDrawable cOUIMaskEffectDrawable = this.mCloseIconEffectDrawable;
            RectF rectF2 = this.mCloseIconTouchRect;
            cOUIMaskEffectDrawable.setMaskRect(rectF2, rectF2.width() / 2.0f, this.mCloseIconTouchRect.height() / 2.0f);
            this.mCloseIconEffectDrawable.draw(canvas);
            this.mCloseIcon.draw(canvas);
            canvas.translate(-f4, -f5);
        }
    }

    @SuppressLint({"RestrictedApi"})
    private void drawDebug(@NonNull Canvas canvas, @NonNull Rect rect) {
        Paint paint = this.mDebugPaint;
        if (paint != null) {
            paint.setColor(ColorUtils.setAlphaComponent(ViewCompat.MEASURED_STATE_MASK, 127));
            canvas.drawRect(rect, this.mDebugPaint);
            if (showsChipIcon()) {
                calculateChipIconBounds(rect, this.mTmpBounds);
                canvas.drawRect(this.mTmpBounds, this.mDebugPaint);
            }
            if (showsCloseIcon() || closeIconIsVisibleAndAnimating()) {
                calculateCloseIconBounds(rect, this.mTmpBounds);
                canvas.drawRect(this.mTmpBounds, this.mDebugPaint);
            }
            this.mDebugPaint.setColor(ColorUtils.setAlphaComponent(-65536, 127));
            calculateCloseIconTouchBounds(rect, this.mTmpBounds);
            canvas.drawRect(this.mTmpBounds, this.mDebugPaint);
            if (this.mText != null) {
                calculateTextOriginAndAlignment(rect, this.mTmpLocation);
                float f = (float) rect.left;
                float f2 = this.mFontMetrics.top;
                float f3 = this.mTmpLocation.y;
                canvas.drawLine(f, f2 + f3, (float) rect.right, f2 + f3, this.mDebugPaint);
                float f4 = (float) rect.left;
                float f5 = this.mFontMetrics.ascent;
                float f6 = this.mTmpLocation.y;
                canvas.drawLine(f4, f5 + f6, (float) rect.right, f5 + f6, this.mDebugPaint);
                float f7 = (float) rect.left;
                float f8 = this.mFontMetrics.descent;
                float f9 = this.mTmpLocation.y;
                canvas.drawLine(f7, f8 + f9, (float) rect.right, f8 + f9, this.mDebugPaint);
                float f10 = (float) rect.left;
                float f11 = this.mFontMetrics.bottom;
                float f12 = this.mTmpLocation.y;
                canvas.drawLine(f10, f11 + f12, (float) rect.right, f11 + f12, this.mDebugPaint);
                float f13 = (float) rect.left;
                float f14 = this.mFontMetrics.leading;
                float f15 = this.mTmpLocation.y;
                canvas.drawLine(f13, f14 + f15, (float) rect.right, f14 + f15, this.mDebugPaint);
                this.mDebugPaint.setColor(ColorUtils.setAlphaComponent(ViewCompat.MEASURED_STATE_MASK, 127));
                canvas.drawLine((float) rect.left, rect.exactCenterY(), (float) rect.right, rect.exactCenterY(), this.mDebugPaint);
            }
        }
    }

    private void drawRedDot(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (this.mShowRedDot && this.mHintRedDotHelper != null) {
            calculateRedDotBounds(rect, this.mTmpBounds);
            this.mHintRedDotHelper.drawRedPoint(canvas, 1, 1, this.mTmpBounds);
        }
    }

    private void drawRoundRect(@NonNull Canvas canvas, float f) {
        canvas.drawRoundRect(this.mTmpBounds, f, f, this.mBackgroundPaint);
    }

    private void drawSmoothRoundRect(@NonNull Canvas canvas, float f) {
        canvas.save();
        this.mBackgroundPath.reset();
        this.mSmoothRoundCornerHelper.updatePath(f);
        canvas.drawPath(this.mBackgroundPath, this.mBackgroundPaint);
        canvas.restore();
    }

    private void drawStateEffects(@NonNull Canvas canvas, @NonNull Rect rect) {
        float f = this.mChipCornerRadius;
        if (f < 0.0f) {
            f = ((float) Math.min(rect.width(), rect.height())) / 2.0f;
        }
        if (this.mChipBackground != null) {
            this.mTmpBounds.set(rect);
        } else if (this.mCloseIcon == null) {
            this.mTmpBounds.set(rect);
        } else if (!isRTL()) {
            RectF rectF = this.mTmpBounds;
            int i = rect.left;
            rectF.set((float) i, (float) rect.top, ((float) i) + this.mChipBackgroundCurrentWidth, (float) rect.bottom);
        } else {
            RectF rectF2 = this.mTmpBounds;
            int i2 = rect.right;
            rectF2.set(((float) i2) - this.mChipBackgroundCurrentWidth, (float) rect.top, (float) i2, (float) rect.bottom);
        }
        this.mMaskEffectDrawable.setMaskRect(this.mTmpBounds, f, f);
        this.mStrokeDrawable.setStrokeRect(this.mTmpBounds, f, f);
        this.mMaskEffectDrawable.draw(canvas);
        this.mStrokeDrawable.draw(canvas);
    }

    @SuppressLint({"RestrictedApi"})
    private void drawText(@NonNull Canvas canvas, @NonNull Rect rect) {
        boolean z;
        if (this.mText != null) {
            calculateTextBounds(rect, this.mTmpBounds);
            Paint.Align calculateTextOriginAndAlignment = calculateTextOriginAndAlignment(rect, this.mTmpLocation);
            if (this.mTextDrawableHelper.getTextAppearance() != null) {
                this.mTextDrawableHelper.getTextPaint().drawableState = getState();
                this.mTextDrawableHelper.updateTextPaintDrawState(this.mContext);
            }
            this.mTextDrawableHelper.getTextPaint().setTextAlign(calculateTextOriginAndAlignment);
            int i = 0;
            if (Math.round(getTextWidth()) > Math.round(this.mTmpBounds.width())) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                i = canvas.save();
                canvas.clipRect(this.mTmpBounds);
            }
            CharSequence charSequence = this.mText;
            if (z && this.mTruncateAt != null) {
                charSequence = TextUtils.ellipsize(charSequence, this.mTextDrawableHelper.getTextPaint(), this.mTmpBounds.width(), this.mTruncateAt);
            }
            canvas.translate(this.mChipTextDrawTranslationX, this.mChipTextDrawTranslationY);
            int length = charSequence.length();
            PointF pointF = this.mTmpLocation;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.mTextDrawableHelper.getTextPaint());
            if (z) {
                canvas.restoreToCount(i);
            }
        }
    }

    private boolean equals(float f, float f2) {
        if (Math.abs(f - f2) < FLOATING_PRECISE) {
            return true;
        }
        return false;
    }

    private float getCurrentChipIconHeight() {
        Drawable drawable;
        float f = this.mChipIconSize;
        if (f > 0.0f || (drawable = this.mChipIcon) == null) {
            return f;
        }
        return (float) Math.min(drawable.getIntrinsicHeight(), getIntrinsicHeight());
    }

    private float getCurrentChipIconWidth() {
        Drawable drawable;
        float f = this.mChipIconSize;
        if (f > 0.0f || (drawable = this.mChipIcon) == null) {
            return f;
        }
        return (float) drawable.getIntrinsicWidth();
    }

    @SuppressLint({"RestrictedApi"})
    private float getTextWidth() {
        COUIChipDrawableDelegate cOUIChipDrawableDelegate = this.mDelegate.get();
        if (shouldDrawText() || !(cOUIChipDrawableDelegate instanceof TextView)) {
            return Math.min(this.mTextDrawableHelper.getTextWidth(getText().toString()), (float) this.mTextMaxWidth);
        }
        TextView textView = (TextView) cOUIChipDrawableDelegate;
        if (TextUtils.isEmpty(textView.getText())) {
            return 0.0f;
        }
        BoringLayout.Metrics isBoring = BoringLayout.isBoring(textView.getText(), textView.getPaint());
        if (isBoring != null) {
            return (float) Math.min(isBoring.width, this.mTextMaxWidth);
        }
        return Math.min(measureWithStaticLayout(textView), (float) this.mTextMaxWidth);
    }

    public boolean isRTL() {
        if (DrawableCompat.getLayoutDirection(this) == 1) {
            return true;
        }
        return false;
    }

    @SuppressLint({"RestrictedApi", "VisibleForTests"})
    private void loadFromAttributes(@Nullable AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        float f;
        if (attributeSet != null) {
            this.mRefreshStyle = attributeSet.getStyleAttribute();
        }
        if (this.mRefreshStyle == 0) {
            this.mRefreshStyle = i;
        }
        TypedArray obtainStyledAttributes = this.mContext.obtainStyledAttributes(attributeSet, R$styleable.COUIChip, i, i2);
        setCheckable(obtainStyledAttributes.getBoolean(R$styleable.COUIChip_android_checkable, false));
        this.mIsChecked = obtainStyledAttributes.getBoolean(R$styleable.COUIChip_android_checked, false);
        this.mUncheckedBackgroundColor = obtainStyledAttributes.getColor(R$styleable.COUIChip_uncheckedBackgroundColor, 0);
        this.mCheckedBackgroundColor = obtainStyledAttributes.getColor(R$styleable.COUIChip_checkedBackgroundColor, 0);
        this.mUncheckedDisabledBackgroundColor = obtainStyledAttributes.getColor(R$styleable.COUIChip_uncheckedDisabledBackgroundColor, 0);
        this.mCheckedDisabledBackgroundColor = obtainStyledAttributes.getColor(R$styleable.COUIChip_checkedDisabledBackgroundColor, 0);
        this.mChipIconApplyTint = obtainStyledAttributes.getBoolean(R$styleable.COUIChip_chipIconApplyTint, true);
        this.mUncheckedChipIconTint = obtainStyledAttributes.getColor(R$styleable.COUIChip_uncheckedChipIconTint, 0);
        this.mCheckedChipIconTint = obtainStyledAttributes.getColor(R$styleable.COUIChip_checkedChipIconTint, 0);
        this.mUncheckedDisabledChipIconTint = obtainStyledAttributes.getColor(R$styleable.COUIChip_uncheckedDisabledChipIconTint, 0);
        this.mCheckedDisabledChipIconTint = obtainStyledAttributes.getColor(R$styleable.COUIChip_checkedDisabledChipIconTint, 0);
        this.mUncheckedTextColor = obtainStyledAttributes.getColor(R$styleable.COUIChip_uncheckedTextColor, 0);
        this.mCheckedTextColor = obtainStyledAttributes.getColor(R$styleable.COUIChip_checkedTextColor, 0);
        this.mUncheckedDisabledTextColor = obtainStyledAttributes.getColor(R$styleable.COUIChip_uncheckedDisabledTextColor, 0);
        this.mCheckedDisabledTextColor = obtainStyledAttributes.getColor(R$styleable.COUIChip_checkedDisabledTextColor, 0);
        this.mTextMaxWidth = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIChip_chipTextMaxWidth, Integer.MAX_VALUE);
        this.mChipMinHeight = obtainStyledAttributes.getDimension(R$styleable.COUIChip_android_minHeight, 0.0f);
        this.mMinWidth = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIChip_android_minWidth, 0);
        this.mMaxWidth = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIChip_android_maxWidth, Integer.MAX_VALUE);
        this.mChipStartPadding = obtainStyledAttributes.getDimension(R$styleable.COUIChip_chipStartPadding, 0.0f);
        this.mChipEndPadding = obtainStyledAttributes.getDimension(R$styleable.COUIChip_chipEndPadding, 0.0f);
        this.mChipCornerRadius = obtainStyledAttributes.getDimension(R$styleable.COUIChip_chipCornerRadius, -1.0f);
        this.mChipIcon = obtainStyledAttributes.getDrawable(R$styleable.COUIChip_chipIcon);
        this.mChipIconVisible = obtainStyledAttributes.getBoolean(R$styleable.COUIChip_chipIconVisible, false);
        this.mChipIconSize = obtainStyledAttributes.getDimension(R$styleable.COUIChip_chipIconSize, -1.0f);
        this.mChipIconStartPadding = obtainStyledAttributes.getDimension(R$styleable.COUIChip_chipIconStartPadding, 0.0f);
        this.mChipIconEndPadding = obtainStyledAttributes.getDimension(R$styleable.COUIChip_chipIconEndPadding, 0.0f);
        CharSequence text = obtainStyledAttributes.getText(R$styleable.COUIChip_android_text);
        this.mText = text;
        if (text == null) {
            this.mText = "";
        }
        this.mTextStartPadding = obtainStyledAttributes.getDimension(R$styleable.COUIChip_textStartPadding, 0.0f);
        this.mTextEndPadding = obtainStyledAttributes.getDimension(R$styleable.COUIChip_textEndPadding, 0.0f);
        setTextAppearance(MaterialResources.getTextAppearance(this.mContext, obtainStyledAttributes, R$styleable.COUIChip_android_textAppearance));
        setCheckedTextAppearance(MaterialResources.getTextAppearance(this.mContext, obtainStyledAttributes, R$styleable.COUIChip_checkedTextAppearance));
        int i3 = R$styleable.COUIChip_android_textSize;
        TextAppearance textAppearance = this.mDefaultTextAppearance;
        if (textAppearance != null) {
            f = textAppearance.getTextSize();
        } else {
            f = 0.0f;
        }
        setTextSize(obtainStyledAttributes.getDimension(i3, f));
        int i4 = obtainStyledAttributes.getInt(R$styleable.COUIChip_android_ellipsize, 0);
        if (i4 == 1) {
            setEllipsize(TextUtils.TruncateAt.START);
        } else if (i4 == 2) {
            setEllipsize(TextUtils.TruncateAt.MIDDLE);
        } else if (i4 == 3) {
            setEllipsize(TextUtils.TruncateAt.END);
        }
        this.mCloseIcon = obtainStyledAttributes.getDrawable(R$styleable.COUIChip_closeIcon);
        this.mCloseIconVisible = obtainStyledAttributes.getBoolean(R$styleable.COUIChip_closeIconVisible, false);
        this.mCloseIconSize = obtainStyledAttributes.getDimension(R$styleable.COUIChip_closeIconSize, 0.0f);
        this.mCloseIconStartPadding = obtainStyledAttributes.getDimension(R$styleable.COUIChip_closeIconStartPadding, 0.0f);
        this.mCloseIconEndPadding = obtainStyledAttributes.getDimension(R$styleable.COUIChip_closeIconEndPadding, 0.0f);
        this.mCloseIconTouchBoundsSize = (float) obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIChip_closeIconTouchBoundsSize, 0);
        onTextSizeChange();
        obtainStyledAttributes.recycle();
    }

    @RequiresApi(api = 23)
    private float measureWithStaticLayout(TextView textView) {
        float f = 0.0f;
        if (textView.getText() != null && !TextUtils.isEmpty(textView.getText().toString())) {
            StaticLayout build = StaticLayout.Builder.obtain(textView.getText(), 0, textView.getText().length(), textView.getPaint(), Integer.MAX_VALUE).build();
            for (int i = 0; i < build.getLineCount(); i++) {
                float lineWidth = build.getLineWidth(i);
                if (lineWidth > f) {
                    f = lineWidth;
                }
            }
        }
        return f;
    }

    public void onChipTextOffsetChanged(float f, float f2) {
        this.mChipTextDrawTranslationX = f;
        this.mChipTextDrawTranslationY = f2;
        COUIChipDrawableDelegate cOUIChipDrawableDelegate = this.mDelegate.get();
        if (cOUIChipDrawableDelegate != null) {
            cOUIChipDrawableDelegate.onChipTextOffsetChanged(f, f2);
        }
    }

    private void unapplyChildDrawable(@Nullable Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    @SuppressLint({"RestrictedApi"})
    private void updateChipTextOffsetRange(int i) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float textWidth = getTextWidth();
        float f6 = this.mChipBackgroundWidthCloseIconInvisible;
        if (showsChipIcon()) {
            f = calculateChipIconWidth();
        } else {
            f = this.mChipStartPadding;
        }
        float f7 = (((f6 - f) - this.mTextStartPadding) - this.mTextEndPadding) - this.mChipEndPadding;
        float f8 = this.mChipBackgroundWidthCloseIconVisible;
        if (showsChipIcon()) {
            f2 = calculateChipIconWidth();
        } else {
            f2 = this.mChipStartPadding;
        }
        float f9 = ((f8 - f2) - this.mTextStartPadding) - this.mTextEndPadding;
        if (this.mCloseIcon != null) {
            f3 = this.mCloseIconStartPadding + this.mCloseIconSize + this.mCloseIconEndPadding;
        } else {
            f3 = this.mChipEndPadding;
        }
        float f10 = f9 - f3;
        if (showsChipIcon()) {
            f4 = calculateChipIconWidth();
        } else {
            f4 = this.mChipStartPadding;
        }
        this.mChipTextPaddingStartCloseIconInvisible = (Math.max(f7 - textWidth, 0.0f) / 2.0f) + f4 + this.mTextStartPadding;
        if (showsChipIcon()) {
            f5 = calculateChipIconWidth();
        } else {
            f5 = this.mChipStartPadding;
        }
        this.mChipTextPaddingStartCloseIconVisible = (Math.max(f10 - textWidth, 0.0f) / 2.0f) + f5 + this.mTextStartPadding;
        float f11 = ((float) i) - textWidth;
        this.mChipTextPaddingEndCloseIconInvisible = Math.max(this.mChipEndPadding, f11 - this.mChipTextPaddingStartCloseIconInvisible);
        this.mChipTextPaddingEndCloseIconVisible = Math.max(this.mChipEndPadding, f11 - this.mChipTextPaddingStartCloseIconVisible);
    }

    @SuppressLint({"RestrictedApi"})
    private void updateIntrinsicWidth() {
        float f;
        float f2;
        updateIntrinsicWidthCloseIconInvisible();
        updateIntrinsicWidthCloseIconVisible();
        if (showsChipIcon()) {
            f = calculateChipIconWidth();
        } else {
            f = this.mChipStartPadding;
        }
        float textWidth = f + this.mTextStartPadding + getTextWidth() + this.mTextEndPadding;
        if (showsCloseIcon() || closeIconIsVisibleAndAnimating()) {
            f2 = calculateCloseIconWidth();
        } else {
            f2 = this.mChipEndPadding;
        }
        int min = Math.min(Math.max(Math.round(textWidth + f2), this.mMinWidth), this.mMaxWidth);
        this.mIntrinsicWidth = min;
        updateChipTextOffsetRange(min);
    }

    @SuppressLint({"RestrictedApi"})
    private void updateIntrinsicWidthCloseIconInvisible() {
        float f;
        if (showsChipIcon()) {
            f = calculateChipIconWidth();
        } else {
            f = this.mChipStartPadding;
        }
        this.mChipBackgroundWidthCloseIconInvisible = (float) Math.min(Math.max(Math.round(f + this.mTextStartPadding + getTextWidth() + this.mTextEndPadding + this.mChipEndPadding), this.mMinWidth), this.mMaxWidth);
    }

    @SuppressLint({"RestrictedApi"})
    private void updateIntrinsicWidthCloseIconVisible() {
        float f;
        float f2;
        if (showsChipIcon()) {
            f = calculateChipIconWidth();
        } else {
            f = this.mChipStartPadding;
        }
        float textWidth = f + this.mTextStartPadding + getTextWidth() + this.mTextEndPadding;
        if (this.mCloseIcon != null) {
            f2 = this.mCloseIconStartPadding + this.mCloseIconSize + this.mCloseIconEndPadding;
        } else {
            f2 = this.mChipEndPadding;
        }
        this.mChipBackgroundWidthCloseIconVisible = (float) Math.min(Math.max(Math.round(textWidth + f2), this.mMinWidth), this.mMaxWidth);
    }

    public float calculateChipIconWidth() {
        if (showsChipIcon()) {
            return this.mChipIconStartPadding + getCurrentChipIconWidth() + this.mChipIconEndPadding;
        }
        return 0.0f;
    }

    public float calculateCloseIconWidth() {
        return this.mCloseIconStartPadding + this.mCloseIconSize + this.mCloseIconEndPadding;
    }

    @NonNull
    public Paint.Align calculateTextOriginAndAlignment(@NonNull Rect rect, @NonNull PointF pointF) {
        Paint.Align align;
        Paint.Align align2 = Paint.Align.LEFT;
        pointF.set(0.0f, 0.0f);
        if (this.mText == null) {
            return Paint.Align.LEFT;
        }
        if (!isRTL()) {
            pointF.x = ((float) rect.left) + this.mTmpBounds.left;
            align = Paint.Align.LEFT;
        } else {
            pointF.x = ((float) rect.right) - this.mTmpBounds.right;
            align = Paint.Align.RIGHT;
        }
        pointF.y = ((float) rect.centerY()) - calculateTextCenterFromBaseline();
        return align;
    }

    public boolean closeIconIsVisibleAndAnimating() {
        CloseIconAnimation closeIconAnimation = this.mCloseIconAnimation;
        if (closeIconAnimation == null || closeIconAnimation.getFraction() <= 0.0f) {
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    @SuppressLint({"RestrictedApi"})
    public void draw(@NonNull Canvas canvas) {
        int i;
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && getAlpha() != 0) {
            int i2 = this.mAlpha;
            if (((float) i2) < 255.0f) {
                i = CanvasCompat.saveLayerAlpha(canvas, (float) bounds.left, (float) bounds.top, (float) bounds.right, (float) bounds.bottom, i2);
            } else {
                i = 0;
            }
            drawChipBackground(canvas, bounds);
            drawStateEffects(canvas, bounds);
            drawChipIcon(canvas, bounds);
            if (this.mShouldDrawText) {
                drawText(canvas, bounds);
            }
            drawCloseIcon(canvas, bounds);
            drawRedDot(canvas, bounds);
            drawDebug(canvas, bounds);
            if (((float) this.mAlpha) < 255.0f) {
                canvas.restoreToCount(i);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.mAlpha;
    }

    @ColorInt
    public int getCheckedBackgroundColor() {
        return this.mCheckedBackgroundColor;
    }

    @ColorInt
    public int getCheckedChipIconTint() {
        return this.mCheckedChipIconTint;
    }

    @ColorInt
    public int getCheckedDisabledBackgroundColor() {
        return this.mCheckedDisabledBackgroundColor;
    }

    @ColorInt
    public int getCheckedDisabledChipIconTint() {
        return this.mCheckedDisabledChipIconTint;
    }

    @ColorInt
    public int getCheckedDisabledTextColor() {
        return this.mCheckedDisabledTextColor;
    }

    @SuppressLint({"RestrictedApi"})
    public TextAppearance getCheckedTextAppearance() {
        return this.mCheckedTextAppearance;
    }

    @ColorInt
    public int getCheckedTextColor() {
        return this.mCheckedTextColor;
    }

    public Drawable getChipBackground() {
        return this.mChipBackground;
    }

    public float getChipCornerRadius() {
        return this.mChipCornerRadius;
    }

    public float getChipEndPadding() {
        return this.mChipEndPadding;
    }

    public Drawable getChipIcon() {
        Drawable drawable = this.mChipIcon;
        if (drawable != null) {
            return DrawableCompat.unwrap(drawable);
        }
        return null;
    }

    public float getChipIconEndPadding() {
        return this.mChipIconEndPadding;
    }

    public float getChipIconSize() {
        return this.mChipIconSize;
    }

    public float getChipIconStartPadding() {
        return this.mChipIconStartPadding;
    }

    public float getChipMinHeight() {
        return this.mChipMinHeight;
    }

    public float getChipStartPadding() {
        return this.mChipStartPadding;
    }

    public void getChipTouchBounds(@NonNull RectF rectF) {
        calculateChipTouchBounds(getBounds(), rectF);
    }

    @Nullable
    public Drawable getCloseIcon() {
        Drawable drawable = this.mCloseIcon;
        if (drawable != null) {
            return DrawableCompat.unwrap(drawable);
        }
        return null;
    }

    @Nullable
    public CharSequence getCloseIconContentDescription() {
        return this.mCloseIconContentDescription;
    }

    public float getCloseIconEndPadding() {
        return this.mCloseIconEndPadding;
    }

    public float getCloseIconSize() {
        return this.mCloseIconSize;
    }

    public float getCloseIconStartPadding() {
        return this.mCloseIconStartPadding;
    }

    public int[] getCloseIconState() {
        return this.mCloseIconStateSet;
    }

    public void getCloseIconTouchBounds(@NonNull RectF rectF) {
        if (showsCloseIcon()) {
            calculateCloseIconTouchBounds(getBounds(), rectF);
            float width = rectF.width();
            float f = this.mCloseIconTouchBoundsSize;
            if (width < f) {
                float width2 = (f - rectF.width()) / 2.0f;
                rectF.left -= width2;
                rectF.right += width2;
            }
            float height = rectF.height();
            float f2 = this.mCloseIconTouchBoundsSize;
            if (height < f2) {
                float height2 = (f2 - rectF.height()) / 2.0f;
                rectF.top -= height2;
                rectF.bottom += height2;
            }
        }
    }

    public float getCurrentChipBackgroundWidth() {
        return this.mChipBackgroundCurrentWidth;
    }

    @SuppressLint({"RestrictedApi"})
    public void getDeterminateChipSize(int[] iArr) {
        float f;
        float f2;
        if (showsChipIcon()) {
            f = calculateChipIconWidth();
        } else {
            f = this.mChipStartPadding;
        }
        float textWidth = f + this.mTextStartPadding + getTextWidth() + this.mTextEndPadding;
        if (showsCloseIcon()) {
            f2 = calculateCloseIconWidth();
        } else {
            f2 = this.mChipEndPadding;
        }
        iArr[0] = Math.min(Math.max(Math.round(textWidth + f2), this.mMinWidth), this.mMaxWidth);
        iArr[1] = getIntrinsicHeight();
    }

    public TextUtils.TruncateAt getEllipsize() {
        return this.mTruncateAt;
    }

    public float getEndPaddingForTextCloseIconInvisible() {
        return this.mChipTextPaddingEndCloseIconInvisible;
    }

    public float getEndPaddingForTextCloseIconVisible() {
        return this.mChipTextPaddingEndCloseIconVisible;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.mChipMinHeight;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        updateIntrinsicWidth();
        return this.mIntrinsicWidth;
    }

    @Px
    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public float getStartPaddingForTextCloseIconInvisible() {
        return this.mChipTextPaddingStartCloseIconInvisible;
    }

    public float getStartPaddingForTextCloseIconVisible() {
        return this.mChipTextPaddingStartCloseIconVisible;
    }

    @NonNull
    public CharSequence getText() {
        return this.mText;
    }

    @SuppressLint({"RestrictedApi"})
    public TextAppearance getTextAppearance() {
        return this.mDefaultTextAppearance;
    }

    public float getTextEndPadding() {
        return this.mTextEndPadding;
    }

    @Px
    public int getTextMaxWidth() {
        return this.mTextMaxWidth;
    }

    @SuppressLint({"RestrictedApi"})
    public float getTextSize() {
        return this.mTextDrawableHelper.getTextPaint().getTextSize();
    }

    public float getTextStartPadding() {
        return this.mTextStartPadding;
    }

    @ColorInt
    public int getUncheckedBackgroundColor() {
        return this.mUncheckedBackgroundColor;
    }

    @ColorInt
    public int getUncheckedChipIconTint() {
        return this.mUncheckedChipIconTint;
    }

    @ColorInt
    public int getUncheckedDisabledBackgroundColor() {
        return this.mUncheckedDisabledBackgroundColor;
    }

    @ColorInt
    public int getUncheckedDisabledChipIconTint() {
        return this.mUncheckedDisabledChipIconTint;
    }

    @ColorInt
    public int getUncheckedDisabledTextColor() {
        return this.mUncheckedDisabledTextColor;
    }

    @ColorInt
    public int getUncheckedTextColor() {
        return this.mUncheckedTextColor;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    public boolean isCheckable() {
        return this.mCheckable;
    }

    public boolean isChipIconStateful() {
        return isStateful(this.mChipIcon);
    }

    public boolean isChipIconVisible() {
        return this.mChipIconVisible;
    }

    public boolean isCloseIconStateful() {
        return true;
    }

    public boolean isCloseIconVisible() {
        return this.mCloseIconVisible;
    }

    public boolean isShowRedDot() {
        return this.mShowRedDot;
    }

    @Override // android.graphics.drawable.Drawable
    @SuppressLint({"RestrictedApi"})
    public boolean isStateful() {
        return true;
    }

    @SuppressLint({"RestrictedApi"})
    public void onChipTextColorChange(int i) {
        COUIChipDrawableDelegate cOUIChipDrawableDelegate = this.mDelegate.get();
        if (cOUIChipDrawableDelegate != null) {
            cOUIChipDrawableDelegate.onChipTextColorChange(i);
        }
        if (this.mShouldDrawText) {
            TextAppearance textAppearance = this.mDefaultTextAppearance;
            if (textAppearance != null) {
                textAppearance.setTextColor(ColorStateList.valueOf(i));
            }
            TextAppearance textAppearance2 = this.mCheckedTextAppearance;
            if (textAppearance2 != null) {
                textAppearance2.setTextColor(ColorStateList.valueOf(i));
            }
        }
        invalidateSelf();
    }

    @SuppressLint({"RestrictedApi", "VisibleForTests"})
    public void onChipTextFontChanged() {
        COUIChipDrawableDelegate cOUIChipDrawableDelegate = this.mDelegate.get();
        if (cOUIChipDrawableDelegate != null && this.mTextDrawableHelper.getTextAppearance() != null) {
            cOUIChipDrawableDelegate.onChipTextFontChanged(this.mTextDrawableHelper.getTextAppearance().getFont(this.mContext));
        }
    }

    @Override // com.coui.appcompat.state.StatefulDrawableListener
    public void onDrawableUpdate() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        Drawable drawable = this.mChipBackground;
        if (drawable != null) {
            onLayoutDirectionChanged |= DrawableCompat.setLayoutDirection(drawable, i);
        }
        if (showsChipIcon()) {
            onLayoutDirectionChanged |= DrawableCompat.setLayoutDirection(this.mChipIcon, i);
        }
        if (showsCloseIcon()) {
            onLayoutDirectionChanged |= DrawableCompat.setLayoutDirection(this.mCloseIcon, i);
        }
        if (!onLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        boolean onLevelChange = super.onLevelChange(i);
        Drawable drawable = this.mChipBackground;
        if (drawable != null) {
            onLevelChange |= drawable.setLevel(i);
        }
        if (showsChipIcon()) {
            onLevelChange |= this.mChipIcon.setLevel(i);
        }
        if (showsCloseIcon()) {
            onLevelChange |= this.mCloseIcon.setLevel(i);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    public void onSizeChange() {
        updateIntrinsicWidth();
        CloseIconAnimation closeIconAnimation = this.mCloseIconAnimation;
        if (closeIconAnimation == null || !closeIconAnimation.getAnimation().isRunning()) {
            this.mChipBackgroundCurrentWidth = -1.0f;
        }
        COUIChipDrawableDelegate cOUIChipDrawableDelegate = this.mDelegate.get();
        if (cOUIChipDrawableDelegate != null) {
            cOUIChipDrawableDelegate.onChipDrawableSizeChange();
        }
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public boolean onStateChange(int[] iArr) {
        return onStateChange(iArr, getCloseIconState());
    }

    @Override // com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    @SuppressLint({"RestrictedApi"})
    public void onTextSizeChange() {
        onSizeChange();
        invalidateSelf();
    }

    public void refresh(Context context) {
        int i;
        int i2;
        this.mContext = context;
        this.mMaskEffectDrawable.refresh(context);
        this.mStrokeDrawable.refresh(context);
        this.mCloseIconEffectDrawable.refresh(context);
        String resourceTypeName = context.getResources().getResourceTypeName(this.mRefreshStyle);
        if (TextUtils.equals(resourceTypeName, "attr")) {
            i2 = this.mRefreshStyle;
            i = 0;
        } else if (TextUtils.equals(resourceTypeName, TtmlNode.TAG_STYLE)) {
            i = this.mRefreshStyle;
            i2 = 0;
        } else {
            i2 = 0;
            i = 0;
        }
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, R$styleable.COUIChip, i2, i);
        this.mUncheckedBackgroundColor = obtainStyledAttributes.getColor(R$styleable.COUIChip_uncheckedBackgroundColor, 0);
        this.mCheckedBackgroundColor = obtainStyledAttributes.getColor(R$styleable.COUIChip_checkedBackgroundColor, 0);
        this.mUncheckedDisabledBackgroundColor = obtainStyledAttributes.getColor(R$styleable.COUIChip_uncheckedDisabledBackgroundColor, 0);
        this.mCheckedDisabledBackgroundColor = obtainStyledAttributes.getColor(R$styleable.COUIChip_checkedDisabledBackgroundColor, 0);
        this.mChipIconApplyTint = obtainStyledAttributes.getBoolean(R$styleable.COUIChip_chipIconApplyTint, true);
        this.mUncheckedChipIconTint = obtainStyledAttributes.getColor(R$styleable.COUIChip_uncheckedChipIconTint, 0);
        this.mCheckedChipIconTint = obtainStyledAttributes.getColor(R$styleable.COUIChip_checkedChipIconTint, 0);
        this.mUncheckedDisabledChipIconTint = obtainStyledAttributes.getColor(R$styleable.COUIChip_uncheckedDisabledChipIconTint, 0);
        this.mCheckedDisabledChipIconTint = obtainStyledAttributes.getColor(R$styleable.COUIChip_checkedDisabledChipIconTint, 0);
        this.mUncheckedTextColor = obtainStyledAttributes.getColor(R$styleable.COUIChip_uncheckedTextColor, 0);
        this.mCheckedTextColor = obtainStyledAttributes.getColor(R$styleable.COUIChip_checkedTextColor, 0);
        this.mUncheckedDisabledTextColor = obtainStyledAttributes.getColor(R$styleable.COUIChip_uncheckedDisabledTextColor, 0);
        this.mCheckedDisabledTextColor = obtainStyledAttributes.getColor(R$styleable.COUIChip_checkedDisabledTextColor, 0);
        this.mCloseIcon = obtainStyledAttributes.getDrawable(R$styleable.COUIChip_closeIcon);
        onStateChange(getState());
        invalidateSelf();
        obtainStyledAttributes.recycle();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.mAlpha != i) {
            this.mAlpha = i;
            invalidateSelf();
        }
    }

    public void setCheckable(boolean z) {
        if (this.mCheckable != z) {
            this.mCheckable = z;
            if (!z && this.mIsChecked) {
                this.mIsChecked = false;
            }
        }
    }

    public void setCheckedBackgroundColor(@ColorInt int i) {
        if (this.mCheckedBackgroundColor != i) {
            this.mCheckedBackgroundColor = i;
            if (this.mIsChecked) {
                TintAnimation tintAnimation = this.mTintAnimation;
                if (tintAnimation == null || !tintAnimation.getAnimation().isRunning()) {
                    this.mBackgroundTintCurrentValue = this.mCheckedBackgroundColor;
                    invalidateSelf();
                }
            }
        }
    }

    public void setCheckedChipIconTint(@ColorInt int i) {
        if (this.mCheckedChipIconTint != i) {
            this.mCheckedChipIconTint = i;
            if (this.mIsChecked) {
                TintAnimation tintAnimation = this.mTintAnimation;
                if (tintAnimation == null || !tintAnimation.getAnimation().isRunning()) {
                    this.mChipIconTintCurrentValue = this.mCheckedChipIconTint;
                    invalidateSelf();
                }
            }
        }
    }

    public void setCheckedDisabledBackgroundColor(@ColorInt int i) {
        if (this.mCheckedDisabledBackgroundColor != i) {
            this.mCheckedDisabledBackgroundColor = i;
            if (this.mIsChecked) {
                TintAnimation tintAnimation = this.mTintAnimation;
                if (tintAnimation == null || !tintAnimation.getAnimation().isRunning()) {
                    this.mBackgroundTintCurrentValue = this.mCheckedDisabledBackgroundColor;
                    invalidateSelf();
                }
            }
        }
    }

    public void setCheckedDisabledChipIconTint(@ColorInt int i) {
        if (this.mCheckedDisabledChipIconTint != i) {
            this.mCheckedDisabledChipIconTint = i;
            if (this.mIsChecked) {
                TintAnimation tintAnimation = this.mTintAnimation;
                if (tintAnimation == null || !tintAnimation.getAnimation().isRunning()) {
                    this.mChipIconTintCurrentValue = this.mCheckedDisabledChipIconTint;
                    invalidateSelf();
                }
            }
        }
    }

    public void setCheckedDisabledTextColor(@ColorInt int i) {
        if (this.mCheckedDisabledTextColor != i) {
            this.mCheckedDisabledTextColor = i;
            if (this.mIsChecked) {
                TintAnimation tintAnimation = this.mTintAnimation;
                if (tintAnimation == null || !tintAnimation.getAnimation().isRunning()) {
                    this.mTextTintCurrentValue = this.mCheckedDisabledTextColor;
                    invalidateSelf();
                }
            }
        }
    }

    @SuppressLint({"RestrictedApi"})
    public void setCheckedTextAppearance(@Nullable TextAppearance textAppearance) {
        if (isCheckable() && this.mIsChecked) {
            this.mTextDrawableHelper.setTextAppearance(textAppearance, this.mContext);
        }
        this.mCheckedTextAppearance = textAppearance;
    }

    public void setCheckedTextColor(@ColorInt int i) {
        if (this.mCheckedTextColor != i) {
            this.mCheckedTextColor = i;
            if (this.mIsChecked) {
                TintAnimation tintAnimation = this.mTintAnimation;
                if (tintAnimation == null || !tintAnimation.getAnimation().isRunning()) {
                    this.mTextTintCurrentValue = this.mCheckedTextColor;
                    invalidateSelf();
                }
            }
        }
    }

    public void setChipBackground(Drawable drawable) {
        this.mChipBackground = drawable;
        onStateChange(getState());
    }

    public void setChipCornerRadius(float f) {
        this.mChipCornerRadius = f;
        invalidateSelf();
    }

    public void setChipEndPadding(float f) {
        if (this.mChipEndPadding != f) {
            this.mChipEndPadding = f;
            invalidateSelf();
            onSizeChange();
        }
    }

    public void setChipIcon(Drawable drawable) {
        Drawable drawable2 = this.mChipIcon;
        if (drawable2 != drawable) {
            float calculateChipIconWidth = calculateChipIconWidth();
            this.mChipIcon = drawable;
            float calculateChipIconWidth2 = calculateChipIconWidth();
            unapplyChildDrawable(drawable2);
            applyChildDrawable(this.mChipIcon);
            onStateChange(getState());
            if (calculateChipIconWidth != calculateChipIconWidth2) {
                onSizeChange();
            }
        }
    }

    public void setChipIconEndPadding(float f) {
        if (this.mChipIconEndPadding != f) {
            this.mChipIconEndPadding = f;
            invalidateSelf();
            onSizeChange();
        }
    }

    public void setChipIconSize(float f) {
        if (this.mChipIconSize != f) {
            float calculateChipIconWidth = calculateChipIconWidth();
            this.mChipIconSize = f;
            float calculateChipIconWidth2 = calculateChipIconWidth();
            invalidateSelf();
            if (showsChipIcon() && calculateChipIconWidth != calculateChipIconWidth2) {
                onSizeChange();
            }
        }
    }

    public void setChipIconStartPadding(float f) {
        if (this.mChipIconStartPadding != f) {
            this.mChipIconStartPadding = f;
            invalidateSelf();
            onSizeChange();
        }
    }

    public void setChipIconVisible(boolean z) {
        boolean z2;
        if (this.mChipIconVisible != z) {
            boolean showsChipIcon = showsChipIcon();
            this.mChipIconVisible = z;
            boolean showsChipIcon2 = showsChipIcon();
            if (showsChipIcon != showsChipIcon2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (showsChipIcon2) {
                    applyChildDrawable(this.mChipIcon);
                } else {
                    unapplyChildDrawable(this.mChipIcon);
                }
                invalidateSelf();
                onSizeChange();
            }
        }
    }

    public void setChipMinHeight(float f) {
        if (this.mChipMinHeight != f) {
            this.mChipMinHeight = f;
            invalidateSelf();
            onSizeChange();
        }
    }

    public void setChipStartPadding(float f) {
        if (this.mChipStartPadding != f) {
            this.mChipStartPadding = f;
            invalidateSelf();
            onSizeChange();
        }
    }

    public void setCloseIcon(Drawable drawable) {
        Drawable drawable2 = this.mCloseIcon;
        if (drawable2 != drawable) {
            float calculateCloseIconWidth = calculateCloseIconWidth();
            this.mCloseIcon = drawable;
            float calculateCloseIconWidth2 = calculateCloseIconWidth();
            unapplyChildDrawable(drawable2);
            applyChildDrawable(this.mCloseIcon);
            onStateChange(getState());
            if (calculateCloseIconWidth != calculateCloseIconWidth2) {
                onSizeChange();
            }
        }
    }

    public void setCloseIconContentDescription(@Nullable CharSequence charSequence) {
        if (this.mCloseIconContentDescription != charSequence) {
            this.mCloseIconContentDescription = BidiFormatter.getInstance().unicodeWrap(charSequence);
            invalidateSelf();
        }
    }

    public void setCloseIconEndPadding(float f) {
        if (this.mCloseIconEndPadding != f) {
            this.mCloseIconEndPadding = f;
            if (showsCloseIcon() || closeIconIsVisibleAndAnimating()) {
                invalidateSelf();
                onSizeChange();
            }
        }
    }

    public void setCloseIconSize(float f) {
        if (this.mCloseIconSize != f) {
            float calculateCloseIconWidth = calculateCloseIconWidth();
            this.mCloseIconSize = f;
            float calculateCloseIconWidth2 = calculateCloseIconWidth();
            invalidateSelf();
            if (showsCloseIcon() && calculateCloseIconWidth != calculateCloseIconWidth2) {
                onSizeChange();
            }
        }
    }

    public void setCloseIconStartPadding(float f) {
        if (this.mCloseIconStartPadding != f) {
            this.mCloseIconStartPadding = f;
            if (showsCloseIcon() || closeIconIsVisibleAndAnimating()) {
                invalidateSelf();
                onSizeChange();
            }
        }
    }

    public final boolean setCloseIconState(@NonNull int[] iArr) {
        if (Arrays.equals(this.mCloseIconStateSet, iArr)) {
            return false;
        }
        this.mCloseIconStateSet = iArr;
        if (showsCloseIcon()) {
            return onStateChange(getState(), iArr);
        }
        return false;
    }

    public void setCloseIconTouched(boolean z) {
        if (showsCloseIcon() || closeIconIsVisibleAndAnimating()) {
            if (z) {
                this.mCloseIconEffectDrawable.setTouchEntered();
            } else {
                this.mCloseIconEffectDrawable.setTouchExited();
            }
        } else if (!closeIconIsVisibleAndAnimating()) {
            this.mCloseIconEffectDrawable.reset();
        }
    }

    public void setCloseIconVisible(boolean z) {
        setCloseIconVisible(z, true);
    }

    public void setDelegate(@Nullable COUIChipDrawableDelegate cOUIChipDrawableDelegate) {
        this.mDelegate = new WeakReference<>(cOUIChipDrawableDelegate);
    }

    public void setEllipsize(@Nullable TextUtils.TruncateAt truncateAt) {
        this.mTruncateAt = truncateAt;
    }

    public void setMaxWidth(@Px int i) {
        this.mMaxWidth = i;
    }

    public final void setShouldDrawText(boolean z) {
        if (this.mShouldDrawText != z) {
            this.mShouldDrawText = z;
            invalidateSelf();
        }
    }

    public void setShowRedDot(boolean z) {
        this.mShowRedDot = z;
        if (z && this.mHintRedDotHelper == null) {
            this.mHintRedDotHelper = new COUIHintRedDotHelper(this.mContext, null, com.support.reddot.R$styleable.COUIHintRedDot, 0, com.support.reddot.R$style.Widget_COUI_COUIHintRedDot_Small);
        }
        invalidateSelf();
    }

    @SuppressLint({"RestrictedApi"})
    public void setText(@Nullable CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.equals(this.mText, charSequence)) {
            this.mText = charSequence;
            this.mTextDrawableHelper.setTextWidthDirty(true);
            invalidateSelf();
            onSizeChange();
        }
    }

    @SuppressLint({"RestrictedApi"})
    public void setTextAppearance(@Nullable TextAppearance textAppearance) {
        if (!isCheckable() || !this.mIsChecked) {
            this.mTextDrawableHelper.setTextAppearance(textAppearance, this.mContext);
        }
        this.mDefaultTextAppearance = textAppearance;
    }

    public void setTextEndPadding(float f) {
        if (this.mTextEndPadding != f) {
            this.mTextEndPadding = f;
            invalidateSelf();
            onSizeChange();
        }
    }

    public void setTextMaxWidth(@Px int i) {
        if (this.mTextMaxWidth != i) {
            this.mTextMaxWidth = i;
            invalidateSelf();
            onSizeChange();
        }
    }

    @SuppressLint({"RestrictedApi"})
    public void setTextSize(@Dimension float f) {
        TextAppearance textAppearance = this.mDefaultTextAppearance;
        if (textAppearance != null) {
            textAppearance.setTextSize(f);
        }
        TextAppearance textAppearance2 = this.mCheckedTextAppearance;
        if (textAppearance2 != null) {
            textAppearance2.setTextSize(f);
        }
        this.mTextDrawableHelper.getTextPaint().setTextSize(f);
        this.mTextDrawableHelper.setTextWidthDirty(true);
        onTextSizeChange();
    }

    public void setTextStartPadding(float f) {
        if (this.mTextStartPadding != f) {
            this.mTextStartPadding = f;
            invalidateSelf();
            onSizeChange();
        }
    }

    public void setTouched(boolean z) {
        if (z) {
            this.mMaskEffectDrawable.setTouchEntered();
        } else {
            this.mMaskEffectDrawable.setTouchExited();
        }
    }

    public void setUncheckedBackgroundColor(@ColorInt int i) {
        if (this.mUncheckedBackgroundColor != i) {
            this.mUncheckedBackgroundColor = i;
            if (!this.mIsChecked) {
                TintAnimation tintAnimation = this.mTintAnimation;
                if (tintAnimation == null || !tintAnimation.getAnimation().isRunning()) {
                    this.mBackgroundTintCurrentValue = this.mUncheckedBackgroundColor;
                    invalidateSelf();
                }
            }
        }
    }

    public void setUncheckedChipIconTint(@ColorInt int i) {
        if (this.mUncheckedChipIconTint != i) {
            this.mUncheckedChipIconTint = i;
            if (!this.mIsChecked) {
                TintAnimation tintAnimation = this.mTintAnimation;
                if (tintAnimation == null || !tintAnimation.getAnimation().isRunning()) {
                    this.mChipIconTintCurrentValue = this.mUncheckedChipIconTint;
                    invalidateSelf();
                }
            }
        }
    }

    public void setUncheckedDisabledBackgroundColor(@ColorInt int i) {
        if (this.mUncheckedDisabledBackgroundColor != i) {
            this.mUncheckedDisabledBackgroundColor = i;
            if (!this.mIsChecked) {
                TintAnimation tintAnimation = this.mTintAnimation;
                if (tintAnimation == null || !tintAnimation.getAnimation().isRunning()) {
                    this.mBackgroundTintCurrentValue = this.mUncheckedDisabledBackgroundColor;
                    invalidateSelf();
                }
            }
        }
    }

    public void setUncheckedDisabledChipIconTint(@ColorInt int i) {
        if (this.mUncheckedDisabledChipIconTint != i) {
            this.mUncheckedDisabledChipIconTint = i;
            if (!this.mIsChecked) {
                TintAnimation tintAnimation = this.mTintAnimation;
                if (tintAnimation == null || !tintAnimation.getAnimation().isRunning()) {
                    this.mChipIconTintCurrentValue = this.mUncheckedDisabledChipIconTint;
                    invalidateSelf();
                }
            }
        }
    }

    public void setUncheckedDisabledTextColor(@ColorInt int i) {
        if (this.mUncheckedDisabledTextColor != i) {
            this.mUncheckedDisabledTextColor = i;
            if (!this.mIsChecked) {
                TintAnimation tintAnimation = this.mTintAnimation;
                if (tintAnimation == null || !tintAnimation.getAnimation().isRunning()) {
                    this.mTextTintCurrentValue = this.mUncheckedDisabledTextColor;
                    invalidateSelf();
                }
            }
        }
    }

    public void setUncheckedTextColor(@ColorInt int i) {
        if (this.mUncheckedTextColor != i) {
            this.mUncheckedTextColor = i;
            if (!this.mIsChecked) {
                TintAnimation tintAnimation = this.mTintAnimation;
                if (tintAnimation == null || !tintAnimation.getAnimation().isRunning()) {
                    this.mTextTintCurrentValue = this.mUncheckedTextColor;
                    invalidateSelf();
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.mChipBackground;
        if (drawable != null) {
            visible |= drawable.setVisible(z, z2);
        }
        if (showsChipIcon()) {
            visible |= this.mChipIcon.setVisible(z, z2);
        }
        if (showsCloseIcon()) {
            visible |= this.mCloseIcon.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public boolean shouldDrawText() {
        return this.mShouldDrawText;
    }

    public final boolean showsChipIcon() {
        if (!this.mChipIconVisible || this.mChipIcon == null) {
            return false;
        }
        return true;
    }

    public final boolean showsCloseIcon() {
        if (!this.mCloseIconVisible || this.mCloseIcon == null) {
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    private static boolean isStateful(@Nullable Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    @SuppressLint({"RestrictedApi"})
    private boolean onStateChange(@NonNull int[] iArr, @NonNull int[] iArr2) {
        TextAppearance textAppearance;
        boolean z = false;
        boolean z2 = false;
        for (int i : iArr2) {
            if (z && z2) {
                break;
            }
            if (i == 16843623) {
                z2 = true;
            } else if (i == 16842908) {
                z = true;
            }
        }
        int[] iArr3 = new int[iArr.length];
        boolean z3 = false;
        boolean z4 = false;
        int i2 = 0;
        for (int i3 : iArr) {
            if (i3 == 16842912) {
                z4 = true;
            } else if (i3 == 16842910) {
                z3 = true;
            }
            if ((!z || i3 != 16842908) && (!z2 || i3 != 16843623)) {
                iArr3[i2] = i3;
                i2++;
            }
        }
        super.onStateChange(iArr3);
        float f = 10000.0f;
        if (!z3 || !isVisible()) {
            TintAnimation tintAnimation = this.mTintAnimation;
            if (tintAnimation != null) {
                tintAnimation.getAnimation().cancel();
                COUISpringAnimation animation = this.mTintAnimation.getAnimation();
                if (!z4) {
                    f = 0.0f;
                }
                animation.setStartValue(f);
            }
            if (z3) {
                this.mBackgroundTintCurrentValue = z4 ? this.mCheckedBackgroundColor : this.mUncheckedBackgroundColor;
                this.mTextTintCurrentValue = z4 ? this.mCheckedTextColor : this.mUncheckedTextColor;
                this.mChipIconTintCurrentValue = z4 ? this.mCheckedChipIconTint : this.mUncheckedChipIconTint;
            } else {
                this.mBackgroundTintCurrentValue = z4 ? this.mCheckedDisabledBackgroundColor : this.mUncheckedDisabledBackgroundColor;
                this.mTextTintCurrentValue = z4 ? this.mCheckedDisabledTextColor : this.mUncheckedDisabledTextColor;
                this.mChipIconTintCurrentValue = z4 ? this.mCheckedDisabledChipIconTint : this.mUncheckedDisabledChipIconTint;
            }
            onChipTextColorChange(this.mTextTintCurrentValue);
        } else {
            if (z4 != this.mIsChecked && this.mTintAnimation == null) {
                TintAnimation tintAnimation2 = new TintAnimation();
                this.mTintAnimation = tintAnimation2;
                tintAnimation2.setValue(z4 ? 10000.0f : 0.0f);
            }
            TintAnimation tintAnimation3 = this.mTintAnimation;
            if (tintAnimation3 != null) {
                COUISpringAnimation animation2 = tintAnimation3.getAnimation();
                if (!z4) {
                    f = 0.0f;
                }
                animation2.animateToFinalPosition(f);
            } else {
                this.mBackgroundTintCurrentValue = z4 ? this.mCheckedBackgroundColor : this.mUncheckedBackgroundColor;
                int i4 = z4 ? this.mCheckedTextColor : this.mUncheckedTextColor;
                this.mTextTintCurrentValue = i4;
                this.mChipIconTintCurrentValue = z4 ? this.mCheckedChipIconTint : this.mUncheckedChipIconTint;
                onChipTextColorChange(i4);
            }
        }
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = this.mMaskEffectDrawable;
        if (cOUIMaskEffectDrawable != null) {
            cOUIMaskEffectDrawable.setState(iArr3);
        }
        COUIStrokeDrawable cOUIStrokeDrawable = this.mStrokeDrawable;
        if (cOUIStrokeDrawable != null) {
            cOUIStrokeDrawable.setState(iArr3);
        }
        COUIMaskEffectDrawable cOUIMaskEffectDrawable2 = this.mCloseIconEffectDrawable;
        if (cOUIMaskEffectDrawable2 != null) {
            cOUIMaskEffectDrawable2.setState(iArr2);
        }
        if (this.mChipIconVisible) {
            applyChildDrawable(this.mChipIcon);
        }
        if (this.mCloseIconVisible) {
            applyChildDrawable(this.mCloseIcon);
        }
        if (z4 != this.mIsChecked) {
            if (z4 && (textAppearance = this.mCheckedTextAppearance) != null && textAppearance != this.mTextDrawableHelper.getTextAppearance()) {
                this.mTextDrawableHelper.setTextAppearance(this.mCheckedTextAppearance, this.mContext);
                onChipTextFontChanged();
            } else if (!z4 && this.mDefaultTextAppearance != this.mTextDrawableHelper.getTextAppearance()) {
                this.mTextDrawableHelper.setTextAppearance(this.mDefaultTextAppearance, this.mContext);
                onChipTextFontChanged();
            }
        }
        this.mIsChecked = z4;
        return true;
    }

    public void setCloseIconVisible(boolean z, boolean z2) {
        if (this.mCloseIconVisible != z) {
            boolean showsCloseIcon = showsCloseIcon();
            this.mCloseIconVisible = z;
            boolean showsCloseIcon2 = showsCloseIcon();
            boolean z3 = showsCloseIcon != showsCloseIcon2;
            if (z2) {
                if (this.mCloseIconAnimation == null && z) {
                    this.mCloseIconAnimation = new CloseIconAnimation();
                }
                if (z3) {
                    if (showsCloseIcon2) {
                        CloseIconAnimation closeIconAnimation = this.mCloseIconAnimation;
                        if (closeIconAnimation != null) {
                            closeIconAnimation.getAnimation().animateToFinalPosition(10000.0f);
                        } else {
                            this.mChipBackgroundCurrentWidth = this.mChipBackgroundWidthCloseIconVisible;
                        }
                    } else {
                        CloseIconAnimation closeIconAnimation2 = this.mCloseIconAnimation;
                        if (closeIconAnimation2 != null) {
                            closeIconAnimation2.getAnimation().animateToFinalPosition(0.0f);
                        } else {
                            this.mChipBackgroundCurrentWidth = this.mChipBackgroundWidthCloseIconInvisible;
                        }
                    }
                    invalidateSelf();
                    if (this.mChipBackgroundWidthCloseIconVisible != this.mChipBackgroundWidthCloseIconInvisible) {
                        onSizeChange();
                        if (this.mCloseIconVisible && !isRTL() && !equals(this.mChipTextPaddingStartCloseIconInvisible, this.mChipTextPaddingStartCloseIconVisible)) {
                            onChipTextOffsetChanged((float) ((int) (this.mChipTextPaddingStartCloseIconInvisible - this.mChipTextPaddingStartCloseIconVisible)), 0.0f);
                        } else if (this.mCloseIconVisible && isRTL() && !equals(this.mChipTextPaddingEndCloseIconInvisible, this.mChipTextPaddingEndCloseIconVisible)) {
                            onChipTextOffsetChanged((float) ((int) (this.mChipTextPaddingEndCloseIconInvisible - this.mChipTextPaddingEndCloseIconVisible)), 0.0f);
                        }
                    }
                }
            } else if (z3) {
                if (showsCloseIcon2) {
                    this.mChipBackgroundCurrentWidth = this.mChipBackgroundWidthCloseIconVisible;
                } else {
                    this.mChipBackgroundCurrentWidth = this.mChipBackgroundWidthCloseIconInvisible;
                }
                invalidateSelf();
                if (this.mChipBackgroundWidthCloseIconVisible != this.mChipBackgroundWidthCloseIconInvisible) {
                    onSizeChange();
                }
            }
            if (getCallback() == null) {
                setBounds(0, 0, getIntrinsicWidth(), getIntrinsicHeight());
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
    }
}
