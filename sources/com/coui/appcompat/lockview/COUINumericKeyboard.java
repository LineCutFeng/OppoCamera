package com.coui.appcompat.lockview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.accessibilityutil.COUIAccessibilityUtil;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.lockview.COUINumericKeyboard;
import com.coui.appcompat.lockview.LightEffectHelper;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.google.android.material.timepicker.TimeModel;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.xj2;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.support.lockview.R$array;
import com.support.lockview.R$attr;
import com.support.lockview.R$color;
import com.support.lockview.R$dimen;
import com.support.lockview.R$drawable;
import com.support.lockview.R$integer;
import com.support.lockview.R$string;
import com.support.lockview.R$style;
import com.support.lockview.R$styleable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes5.dex */
public class COUINumericKeyboard extends View {
    public static final long ALPHA_DELAY = 166;
    public static final long ALPHA_DURATION = 167;
    public static final long ALPHA_OFFSET = 16;
    private static final float BLUR_END_SCALE = 2.0f;
    private static final float BLUR_START_SCALE = 1.0f;
    public static final int CELL_COLUMN_COUNT = 3;
    public static final int CELL_ROW_COUNT = 4;
    public static final float DEFAULT_ALPHA_VALUE = 255.0f;
    private static final int ELEVEN = 11;
    @Deprecated
    public static final int EMPTY_NINE_AND_ELEVEN = 1;
    private static final int FADE_ANIMATOR_TIME = 160;
    private static final int FADE_BLUR_ANIMATOR_TIME = 400;
    private static final float FADE_END_SCALE = 2.5f;
    private static final float FADE_START_SCALE = 2.15f;
    public static final int FONT_VARIATION_DEFAULT = 550;
    public static final int FONT_VARIATION_DEFAULT_PLUS = 200;
    public static final String FONT_VARIATION_SETTINGS = "font_variation_settings";
    private static final float GRADIENT_COLOR_STOP_END = 1.0f;
    private static final float GRADIENT_COLOR_STOP_START = 0.0f;
    private static final float GRADIENT_INNER_STOP_1 = 0.7f;
    private static final float GRADIENT_OUTER_STOP_1 = 0.3f;
    private static final float GRADIENT_OUTER_STOP_2 = 0.6f;
    private static final float GRADIENT_OUTER_STOP_3 = 0.8f;
    private static final float INNER_SHADOW_DX = 0.0f;
    private static final float INNER_SHADOW_DY_1 = -8.0f;
    private static final float INNER_SHADOW_DY_2 = 2.0f;
    private static final float INNER_SHADOW_RADIUS_1 = 32.0f;
    private static final float INNER_SHADOW_RADIUS_2 = 8.0f;
    private static final float INNER_SHADOW_STROKE_WIDTH_1 = 20.0f;
    private static final float INNER_SHADOW_STROKE_WIDTH_2 = 12.0f;
    private static final int KEYCODE_0_COLUMN = 1;
    private static final int KEYCODE_0_ROW = 3;
    private static final int LIGHT_EFFECT = 1;
    private static final int NINE = 9;
    @Deprecated
    public static final int RETAIN_ELEVEN = 3;
    @Deprecated
    public static final int RETAIN_NINE = 2;
    private static final int RIPPLE_EFFECT = 0;
    private static final int SHOW_ANIMATOR_TIME = 100;
    private static final float SHOW_END_SCALE = 2.15f;
    private static final float SHOW_START_SCALE = 1.0f;
    private static final float SIDE_STYLE_SPRING_RESPONSE = 0.2f;
    public static final int SIDE_TYPE_DELETE = 1;
    public static final int SIDE_TYPE_FINISH = 2;
    public static final int SIDE_TYPE_NONE = 0;
    private static final String TAG = "COUINumericKeyboard";
    private static final int TEN = 10;
    public static final long TRANSLATE_Y_DURATION = 500;
    public static final long TRANSLATE_Y_OFFSET = 16;
    @Deprecated
    public int NUMERIC;
    @Deprecated
    public int WORD;
    private final AccessibilityManager mAccessibilityManagerService;
    private int mAdditionalPressableArea;
    private Interpolator mAlphaInterpolator;
    private int mBorderLineAlpha;
    private int mBorderLineColor;
    private int mBorderLineHighLightAlpha;
    private int mBorderLineHighLightColor;
    private final Paint mBorderLinePaint;
    private final float mButtonBorderWidth;
    private final Path mButtonPath;
    private int mCellHeight;
    private int mCellWidth;
    private float mCircleMaxAlpha;
    private int mCircleRadius;
    private final Paint mClipPaint;
    private Context mContext;
    private Typeface mCustomTypeface;
    private int mDefaultHeight;
    private int mDefaultWidth;
    public SideStyle mDeleteStyle;
    private boolean mDownState;
    private KeyboardDrawDelegate mDrawDelegate;
    private float mDrawableAlpha;
    private int mDrawableTranslateX;
    private int mDrawableTranslateY;
    private boolean mEnableHapticFeedback;
    private PatternExploreByTouchHelper mExploreByTouchHelper;
    public final SideStyle mFinishStyle;
    public int mFontVariationDefaultPlus;
    private RadialGradient mGradient;
    private RadialGradient mGradient2;
    private boolean mHasCustomTypeface;
    private int mHorizontalSpacing;
    private final int mInnerGradientColor1;
    private final int mInnerGradientColor2;
    private Bitmap mInnerShadowBitmap;
    private Paint mInnerShadowBitmapPaint;
    private InnerShadowHelper mInnerShadowHelper;
    private Matrix mInnerShadowMatrix;
    private boolean mIsLinearMotorVersion;
    private Drawable mKeyboardDelete;
    private int mKeyboardLineColor;
    private int mKeyboardNumberTextAlpha;
    private int mKeyboardNumberTextColor;
    private float mKeyboardNumberTextSize;
    private int[] mKeyboardNumbers;
    private SideStyle mLeftStyle;
    private int mLightShaderRadius;
    private Paint mLinePaint;
    private final int mLowerInnerShadowColor;
    private int mMaxTranslateY;
    private float mNormalAlpha;
    private GradientDrawable mNumberBackground;
    private int mNumberBackgroundAlpha;
    private int mNumberBackgroundColor;
    private int mNumberBackgroundRadius;
    private final RectF mNumberBounds;
    private float mNumberOffsetY;
    private Paint.FontMetrics mNumberTextFontMetrics;
    private TextPaint mNumberTextPaint;
    private OnClickItemListener mOnClickItemListener;
    private final int mOuterGradientColor1;
    private final int mOuterGradientColor2;
    private final int mOuterGradientColor3;
    private Paint mPaint;
    private int mPreVariation;
    private int mPressEffectStyle;
    private int mPressedColor;
    private SideStyle mRightStyle;
    private Path mShadowLayerPath;
    private int mSideBackgroundColor;
    private int mStyle;
    private float mTextAlpha;
    private int mTextTranslateX;
    private int mTextTranslateY;
    private Cell mTouchCell;
    private final RectF mTranslateBounds;
    private Interpolator mTranslateYInterpolator;
    private String mTtfPath;
    private final int mUpperInnerShadowColor;
    private int mVerticalSpacing;
    private int mViewSize;
    private Paint.FontMetricsInt mWordTextFontMetrics;
    private TextPaint mWordTextPaint;
    private Cell[][] sCells;
    private static final Interpolator DEFAULT_OUT_EASE_INTERPOLATOR = new COUIOutEaseInterpolator();
    private static final Interpolator PATH_INTERPOLATOR = new PathInterpolator(0.0f, 0.0f, 0.6f, 1.0f);

    /* loaded from: classes5.dex */
    public class Cell {
        float blurAlpha;
        Drawable blurCircle;
        ValueAnimator blurFadeAnimator;
        float blurScale;
        String cellLettersStr;
        float cellNumberAlpha;
        String cellNumberStr;
        int cellNumberTranslateX;
        int cellNumberTranslateY;
        int column;
        ValueAnimator fadeAnimator;
        float mButtonScale;
        COUIPressFeedbackHelper mButtonScaleHelper;
        float mInnerLightAlpha;
        boolean mInvalidatePaths;
        LightEffectHelper mLightEffectHelper;
        Path mLightEffectPath;
        Path mNumberPaths;
        float normalAlpha;
        Drawable normalCircle;
        float normalScale;
        int pointerId;
        int pressedColor;
        int row;
        ValueAnimator showAnimator;

        /* access modifiers changed from: private */
        public void refreshLightEffectDrawPath() {
            if (this.mInvalidatePaths) {
                refreshNumberPaths();
                this.mLightEffectPath.reset();
                this.mLightEffectPath.addOval((float) (-COUINumericKeyboard.this.mLightShaderRadius), (float) (-COUINumericKeyboard.this.mLightShaderRadius), (float) COUINumericKeyboard.this.mLightShaderRadius, (float) COUINumericKeyboard.this.mLightShaderRadius, Path.Direction.CCW);
                this.mLightEffectPath.op(this.mNumberPaths, Path.Op.INTERSECT);
                this.mInvalidatePaths = false;
            }
        }

        private void refreshNumberPaths() {
            this.mNumberPaths.reset();
            float centerXForColumn = COUINumericKeyboard.this.getCenterXForColumn(this.column);
            float centerYForRow = COUINumericKeyboard.this.getCenterYForRow(this.row);
            for (int i = 0; i < 4; i++) {
                for (int i2 = 0; i2 < 3; i2++) {
                    if (!((i == 3 && i2 == 0) || ((i == 3 && i2 == 2) || (i == this.row && i2 == this.column)))) {
                        this.mNumberPaths.addOval((COUINumericKeyboard.this.getCenterXForColumn(i2) - (((float) COUINumericKeyboard.this.mNumberBackgroundRadius) * COUINumericKeyboard.this.sCells[i][i2].mButtonScale)) - centerXForColumn, (COUINumericKeyboard.this.getCenterYForRow(i) - (((float) COUINumericKeyboard.this.mNumberBackgroundRadius) * COUINumericKeyboard.this.sCells[i][i2].mButtonScale)) - centerYForRow, ((((float) COUINumericKeyboard.this.mNumberBackgroundRadius) * COUINumericKeyboard.this.sCells[i][i2].mButtonScale) + COUINumericKeyboard.this.getCenterXForColumn(i2)) - centerXForColumn, ((((float) COUINumericKeyboard.this.mNumberBackgroundRadius) * COUINumericKeyboard.this.sCells[i][i2].mButtonScale) + COUINumericKeyboard.this.getCenterYForRow(i)) - centerYForRow, Path.Direction.CCW);
                    }
                }
            }
        }

        public boolean equals(Cell cell) {
            if (cell == null) {
                return false;
            }
            if (this == cell) {
                return true;
            }
            return this.row == cell.row && this.column == cell.column;
        }

        public int getColumn() {
            return this.column;
        }

        public int getRow() {
            return this.row;
        }

        public int hashCode() {
            return (this.row * 31) + this.column;
        }

        public void setCellNumberAlpha(float f) {
            this.cellNumberAlpha = f;
            COUINumericKeyboard.this.invalidate();
        }

        public void setCellNumberTranslateX(int i) {
            this.cellNumberTranslateX = i;
            COUINumericKeyboard.this.invalidate();
        }

        public void setCellNumberTranslateY(int i) {
            this.cellNumberTranslateY = i;
            COUINumericKeyboard.this.invalidate();
        }

        public void setCircleColor(int i) {
            if (i != 0) {
                this.pressedColor = i;
                Drawable drawable = this.normalCircle;
                if (drawable != null) {
                    drawable.mutate().setTint(i);
                }
                Drawable drawable2 = this.blurCircle;
                if (drawable2 != null) {
                    drawable2.mutate().setTint(i);
                }
            }
        }

        public String toString() {
            return "row " + this.row + "column " + this.column;
        }

        private Cell(int i, int i2) {
            this.cellNumberStr = "";
            this.cellLettersStr = "";
            this.cellNumberAlpha = 1.0f;
            this.mButtonScale = 1.0f;
            this.normalAlpha = -1.0f;
            this.blurAlpha = -1.0f;
            this.mInnerLightAlpha = 0.0f;
            this.pointerId = -1;
            this.mLightEffectPath = new Path();
            this.mNumberPaths = new Path();
            this.mInvalidatePaths = true;
            COUINumericKeyboard.this.checkRange(i, i2);
            this.row = i;
            this.column = i2;
            this.normalCircle = COUINumericKeyboard.this.getContext().getDrawable(R$drawable.coui_number_keyboard_normal_circle);
            this.blurCircle = COUINumericKeyboard.this.getContext().getDrawable(R$drawable.coui_number_keyboard_blur_circle);
            this.normalCircle.setTint(COUINumericKeyboard.this.mPressedColor);
            this.blurCircle.setTint(COUINumericKeyboard.this.mPressedColor);
            this.pressedColor = COUINumericKeyboard.this.mPressedColor;
        }

        public boolean equals(Object obj) {
            try {
                return equals((Cell) obj);
            } catch (ClassCastException unused) {
                Log.e(COUINumericKeyboard.TAG, "ClassCastException when equals");
                return false;
            }
        }
    }

    /* loaded from: classes5.dex */
    public interface KeyboardDrawDelegate {
        Paint[] getCustomKeyboardPaint(int i, int i2, RectF rectF);
    }

    /* loaded from: classes5.dex */
    public interface OnClickItemListener {
        void onClickLeft();

        void onClickNumber(int i);

        void onClickRight();
    }

    @Deprecated
    /* loaded from: classes5.dex */
    public interface OnItemTouchListener {
        void OnItemTouch();
    }

    @Deprecated
    /* loaded from: classes5.dex */
    public interface OnTouchTextListener {
        void onTouchText(int i);
    }

    @Deprecated
    /* loaded from: classes5.dex */
    public interface OnTouchUpListener {
        void OnTouchUp();
    }

    /* loaded from: classes5.dex */
    public final class PatternExploreByTouchHelper extends ExploreByTouchHelper {
        private Rect mTempRect = new Rect();

        public PatternExploreByTouchHelper(View view) {
            super(view);
        }

        private Rect getBoundsForVirtualView(int i) {
            int i2;
            int i3;
            Rect rect = this.mTempRect;
            if (i != -1) {
                Cell of = COUINumericKeyboard.this.of(i / 3, i % 3);
                i3 = (int) COUINumericKeyboard.this.getCenterXForColumn(of.column);
                i2 = (int) COUINumericKeyboard.this.getCenterYForRow(of.row);
            } else {
                i3 = 0;
                i2 = 0;
            }
            rect.left = i3 - COUINumericKeyboard.this.mCircleRadius;
            rect.right = COUINumericKeyboard.this.mCircleRadius + i3;
            rect.top = i2 - COUINumericKeyboard.this.mCircleRadius;
            rect.bottom = COUINumericKeyboard.this.mCircleRadius + i2;
            return rect;
        }

        private int getVirtualViewIdForHit(float f, float f2) {
            Cell checkForNewHit = COUINumericKeyboard.this.checkForNewHit(f, f2);
            if (checkForNewHit == null) {
                return -1;
            }
            int row = (checkForNewHit.getRow() * 3) + checkForNewHit.getColumn();
            if (row == 9) {
                COUINumericKeyboard cOUINumericKeyboard = COUINumericKeyboard.this;
                if (cOUINumericKeyboard.isEmptyStyle(cOUINumericKeyboard.mLeftStyle)) {
                    row = -1;
                }
            }
            if (row == 11) {
                COUINumericKeyboard cOUINumericKeyboard2 = COUINumericKeyboard.this;
                if (cOUINumericKeyboard2.isEmptyStyle(cOUINumericKeyboard2.mRightStyle)) {
                    return -1;
                }
            }
            return row;
        }

        public int getItemCounts() {
            return 12;
        }

        public CharSequence getItemDescription(int i) {
            if (i == 9) {
                COUINumericKeyboard cOUINumericKeyboard = COUINumericKeyboard.this;
                if (!cOUINumericKeyboard.isEmptyStyle(cOUINumericKeyboard.mLeftStyle)) {
                    return COUINumericKeyboard.this.mLeftStyle.mDescription;
                }
            }
            if (i == 11) {
                COUINumericKeyboard cOUINumericKeyboard2 = COUINumericKeyboard.this;
                if (!cOUINumericKeyboard2.isEmptyStyle(cOUINumericKeyboard2.mRightStyle)) {
                    return COUINumericKeyboard.this.mRightStyle.mDescription;
                }
            }
            if (i == -1) {
                return PatternExploreByTouchHelper.class.getSimpleName();
            }
            return cic.a(new StringBuilder(), COUINumericKeyboard.this.mKeyboardNumbers[i], "");
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public int getVirtualViewAt(float f, float f2) {
            return getVirtualViewIdForHit(f, f2);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void getVisibleVirtualViews(List<Integer> list) {
            for (int i = 0; i < getItemCounts(); i++) {
                if (i == 9) {
                    COUINumericKeyboard cOUINumericKeyboard = COUINumericKeyboard.this;
                    if (cOUINumericKeyboard.isEmptyStyle(cOUINumericKeyboard.mLeftStyle)) {
                        list.add(-1);
                    }
                }
                if (i == 11) {
                    COUINumericKeyboard cOUINumericKeyboard2 = COUINumericKeyboard.this;
                    if (cOUINumericKeyboard2.isEmptyStyle(cOUINumericKeyboard2.mRightStyle)) {
                        list.add(-1);
                    }
                }
                list.add(Integer.valueOf(i));
            }
        }

        public boolean onItemClicked(int i) {
            invalidateVirtualView(i);
            if (COUINumericKeyboard.this.isEnabled()) {
                COUINumericKeyboard.this.callback(i);
                COUINumericKeyboard.this.announceForAccessibility(getItemDescription(i));
            }
            sendEventForVirtualView(i, 1);
            return true;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            if (i2 != 16) {
                return false;
            }
            return onItemClicked(i);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.getText().add(getItemDescription(i));
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateNodeForVirtualView(int i, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.setContentDescription(getItemDescription(i));
            accessibilityNodeInfoCompat.setClassName(COUIAccessibilityUtil.BUTTON_CLASS_NAME);
            accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
            accessibilityNodeInfoCompat.setClickable(true);
            accessibilityNodeInfoCompat.setBoundsInParent(getBoundsForVirtualView(i));
        }
    }

    /* loaded from: classes5.dex */
    public static class SideStyle {
        private float mAlpha;
        private String mDescription;
        private Drawable mDrawable;
        private boolean mIsDisappearing;
        private COUISpringAnimation mSideStyleAlphaAnimator;
        private String mText;
        private int mTextColor;
        private float mTextSize;
        private int mType;

        /* loaded from: classes5.dex */
        public static class Builder {
            private String mDescription;
            private Drawable mDrawable;
            private String mText;
            private int mTextColor;
            private float mTextSize;
            private int mType = 0;

            public SideStyle build() {
                return new SideStyle(this);
            }

            public Builder description(String str) {
                this.mDescription = str;
                return this;
            }

            public Builder drawable(Drawable drawable) {
                this.mDrawable = drawable;
                return this;
            }

            public Builder text(String str) {
                this.mText = str;
                return this;
            }

            public Builder textColor(int i) {
                this.mTextColor = i;
                return this;
            }

            public Builder textSize(float f) {
                this.mTextSize = f;
                return this;
            }

            public Builder type(int i) {
                this.mType = i;
                return this;
            }
        }

        private SideStyle(Builder builder) {
            this.mAlpha = 0.0f;
            this.mSideStyleAlphaAnimator = null;
            this.mIsDisappearing = false;
            this.mDrawable = builder.mDrawable;
            this.mText = builder.mText;
            this.mTextColor = builder.mTextColor;
            this.mTextSize = builder.mTextSize;
            this.mDescription = builder.mDescription;
            this.mType = builder.mType;
        }
    }

    public COUINumericKeyboard(Context context) {
        this(context, null);
    }

    /* access modifiers changed from: private */
    public void callback(int i) {
        OnClickItemListener onClickItemListener = this.mOnClickItemListener;
        if (onClickItemListener != null) {
            if (i >= 0 && i <= 8) {
                onClickItemListener.onClickNumber(i + 1);
            }
            if (i == 10) {
                this.mOnClickItemListener.onClickNumber(0);
            }
            if (i == 9) {
                this.mOnClickItemListener.onClickLeft();
            }
            if (i == 11) {
                this.mOnClickItemListener.onClickRight();
            }
        }
    }

    /* access modifiers changed from: private */
    public Cell checkForNewHit(float f, float f2) {
        int columnHit;
        int rowHit = getRowHit(f2);
        if (rowHit >= 0 && (columnHit = getColumnHit(f)) >= 0) {
            return of(rowHit, columnHit);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public void checkRange(int i, int i2) {
        if (i < 0 || i > 3) {
            throw new IllegalArgumentException("row must be in range 0-3");
        } else if (i2 < 0 || i2 > 2) {
            throw new IllegalArgumentException("column must be in range 0-2");
        }
    }

    private void drawBackground(Canvas canvas, float f, float f2, int i, int i2, int i3, float f3) {
        int i4 = this.mNumberBackgroundRadius;
        this.mNumberBackground.setBounds(((int) (f - (((float) i4) * f3))) + i2, ((int) (f2 - (((float) i4) * f3))) + i3, ((int) ((((float) i4) * f3) + f)) + i2, ((int) ((((float) i4) * f3) + f2)) + i3);
        this.mNumberBackground.setAlpha(i);
        this.mNumberBackground.draw(canvas);
    }

    private void drawCell(Canvas canvas, int i, int i2) {
        Paint[] paintArr;
        Cell cell = this.sCells[i2][i];
        float centerXForColumn = getCenterXForColumn(i);
        float centerYForRow = getCenterYForRow(i2);
        int i3 = (i2 * 3) + i;
        if (i3 == 9) {
            drawSide(this.mLeftStyle, canvas, centerXForColumn, centerYForRow, cell);
        } else if (i3 == 11) {
            drawSide(this.mRightStyle, canvas, centerXForColumn, centerYForRow, cell);
        } else if (i3 != -1) {
            this.mNumberTextPaint.setTextSize(this.mKeyboardNumberTextSize * cell.mButtonScale);
            float measureText = this.mNumberTextPaint.measureText(cell.cellNumberStr);
            Paint.FontMetrics fontMetrics = this.mNumberTextFontMetrics;
            float f = (centerYForRow - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f)) - this.mNumberOffsetY;
            this.mNumberTextPaint.setAlpha((int) (cell.cellNumberAlpha * ((float) this.mKeyboardNumberTextAlpha)));
            int i4 = this.mPressEffectStyle;
            if (i4 == 0) {
                this.mNumberBackground.setColor(this.mNumberBackgroundColor);
                drawBackground(canvas, centerXForColumn, centerYForRow, (int) (cell.cellNumberAlpha * ((float) this.mNumberBackgroundAlpha)), cell.cellNumberTranslateX, cell.cellNumberTranslateY, 1.0f);
            } else if (i4 == 1) {
                KeyboardDrawDelegate keyboardDrawDelegate = this.mDrawDelegate;
                if (keyboardDrawDelegate != null) {
                    RectF rectF = this.mNumberBounds;
                    int i5 = this.mNumberBackgroundRadius;
                    float f2 = cell.mButtonScale;
                    rectF.left = (float) ((int) (centerXForColumn - (((float) i5) * f2)));
                    rectF.top = (float) ((int) (centerYForRow - (((float) i5) * f2)));
                    rectF.right = (float) ((int) ((((float) i5) * f2) + centerXForColumn));
                    rectF.bottom = (float) ((int) ((((float) i5) * f2) + centerYForRow));
                    Paint[] customKeyboardPaint = keyboardDrawDelegate.getCustomKeyboardPaint(i2, i, rectF);
                    if (customKeyboardPaint != null && customKeyboardPaint.length > 0) {
                        canvas.save();
                        int length = customKeyboardPaint.length;
                        int i6 = 0;
                        while (i6 < length) {
                            Paint paint = customKeyboardPaint[i6];
                            if (paint == null) {
                                paintArr = customKeyboardPaint;
                            } else {
                                paint.setAlpha((int) (((float) paint.getAlpha()) * cell.cellNumberAlpha));
                                RectF rectF2 = this.mTranslateBounds;
                                RectF rectF3 = this.mNumberBounds;
                                float f3 = rectF3.left;
                                int i7 = cell.cellNumberTranslateX;
                                rectF2.left = f3 + ((float) i7);
                                float f4 = rectF3.top;
                                int i8 = cell.cellNumberTranslateY;
                                paintArr = customKeyboardPaint;
                                rectF2.top = f4 + ((float) i8);
                                rectF2.right = rectF3.right + ((float) i7);
                                rectF2.bottom = rectF3.bottom + ((float) i8);
                                canvas.drawOval(rectF2, paint);
                            }
                            i6++;
                            customKeyboardPaint = paintArr;
                        }
                        canvas.restore();
                    }
                }
                drawInnerShadowLayer(canvas, centerXForColumn, centerYForRow, cell, cell.cellNumberTranslateX, cell.cellNumberTranslateY, cell.cellNumberAlpha);
                drawInnerBorder(canvas, centerXForColumn, centerYForRow, cell, cell.cellNumberTranslateX, cell.cellNumberTranslateY, cell.cellNumberAlpha);
            }
            this.mNumberTextPaint.setAlpha((int) (cell.cellNumberAlpha * ((float) this.mKeyboardNumberTextAlpha)));
            canvas.drawText(cell.cellNumberStr, (centerXForColumn - (measureText / 2.0f)) + ((float) cell.cellNumberTranslateX), f + ((float) cell.cellNumberTranslateY), this.mNumberTextPaint);
        }
    }

    private void drawInnerBorder(Canvas canvas, float f, float f2, Cell cell, int i, int i2, float f3) {
        int save = canvas.save();
        this.mButtonPath.reset();
        this.mButtonPath.addCircle(f + ((float) i), f2 + ((float) i2), ((float) this.mNumberBackgroundRadius) * cell.mButtonScale, Path.Direction.CW);
        canvas.clipPath(this.mButtonPath);
        this.mBorderLinePaint.setStyle(Paint.Style.STROKE);
        this.mBorderLinePaint.setStrokeWidth(this.mButtonBorderWidth * 2.0f);
        if (cell.mInnerLightAlpha > 0.0f) {
            this.mBorderLinePaint.setColor(this.mBorderLineHighLightAlpha);
            this.mBorderLinePaint.setAlpha((int) cell.mInnerLightAlpha);
            this.mBorderLinePaint.setBlendMode(BlendMode.LUMINOSITY);
            canvas.drawPath(this.mButtonPath, this.mBorderLinePaint);
        }
        this.mBorderLinePaint.setColor(this.mBorderLineColor);
        this.mBorderLinePaint.setAlpha((int) (((float) this.mBorderLineAlpha) * f3));
        canvas.drawPath(this.mButtonPath, this.mBorderLinePaint);
        canvas.restoreToCount(save);
    }

    private void drawInnerShadowLayer(Canvas canvas, float f, float f2, Cell cell, int i, int i2, float f3) {
        int save = canvas.save();
        if (this.mInnerShadowBitmapPaint == null) {
            this.mInnerShadowBitmapPaint = new Paint();
        }
        this.mInnerShadowBitmapPaint.setAlpha((int) (f3 * 255.0f));
        Matrix matrix = this.mInnerShadowMatrix;
        if (matrix == null) {
            this.mInnerShadowMatrix = new Matrix();
        } else {
            matrix.reset();
        }
        Matrix matrix2 = this.mInnerShadowMatrix;
        float f4 = cell.mButtonScale;
        matrix2.postScale(f4, f4);
        Matrix matrix3 = this.mInnerShadowMatrix;
        float f5 = f + ((float) i);
        int i3 = this.mNumberBackgroundRadius;
        float f6 = cell.mButtonScale;
        matrix3.postTranslate(f5 - (((float) i3) * f6), (f2 + ((float) i2)) - (((float) i3) * f6));
        canvas.drawBitmap(this.mInnerShadowBitmap, this.mInnerShadowMatrix, this.mInnerShadowBitmapPaint);
        canvas.clipPath(this.mShadowLayerPath);
        canvas.restoreToCount(save);
    }

    private void drawLightEffect(Canvas canvas, int i, int i2) {
        Cell cell = this.sCells[i2][i];
        if (cell != null && getTouchIndex(cell) != -1 && cell.mInnerLightAlpha > 0.0f) {
            cell.refreshLightEffectDrawPath();
            float centerXForColumn = getCenterXForColumn(cell.column);
            float centerYForRow = getCenterYForRow(cell.row);
            canvas.save();
            canvas.translate(centerXForColumn, centerYForRow);
            cell.mLightEffectHelper.drawLightEffect(canvas, cell.mButtonScale, cell.mLightEffectPath, this.mClipPaint, 0.0f, 0.0f);
            canvas.restore();
        }
    }

    private void drawPressCircle(Canvas canvas, int i, int i2) {
        Cell cell = this.sCells[i2][i];
        if (cell != null) {
            float centerXForColumn = getCenterXForColumn(cell.column);
            float centerYForRow = getCenterYForRow(cell.row);
            if (getTouchIndex(cell) == -1) {
                return;
            }
            if (cell.normalAlpha >= 0.0f || cell.blurAlpha >= 0.0f) {
                int i3 = this.mCircleRadius;
                int i4 = (int) (centerXForColumn - ((float) i3));
                int i5 = (int) (centerYForRow - ((float) i3));
                int i6 = (int) (((float) i3) + centerXForColumn);
                int i7 = (int) (((float) i3) + centerYForRow);
                canvas.save();
                int i8 = this.mPressedColor;
                if (i8 != cell.pressedColor) {
                    cell.setCircleColor(i8);
                }
                float f = cell.normalScale;
                canvas.scale(f, f, centerXForColumn, centerYForRow);
                cell.normalCircle.setAlpha((int) Math.max(0.0f, cell.normalAlpha * 255.0f));
                cell.normalCircle.setBounds(i4, i5, i6, i7);
                cell.normalCircle.draw(canvas);
                canvas.restore();
                canvas.save();
                float f2 = cell.blurScale;
                canvas.scale(f2, f2, centerXForColumn, centerYForRow);
                cell.blurCircle.setBounds(i4, i5, i6, i7);
                cell.blurCircle.setAlpha((int) Math.max(0.0f, cell.blurAlpha * 255.0f));
                cell.blurCircle.draw(canvas);
                canvas.restore();
                if (cell.normalAlpha == 0.0f) {
                    cell.normalAlpha = -1.0f;
                }
                if (cell.blurAlpha == 0.0f) {
                    cell.blurAlpha = -1.0f;
                }
            }
        }
    }

    private void drawSide(SideStyle sideStyle, Canvas canvas, float f, float f2, Cell cell) {
        if (!isEmptyStyle(sideStyle)) {
            this.mNumberBackground.setColor(this.mSideBackgroundColor);
            if (sideStyle.mDrawable != null) {
                int intrinsicWidth = (int) (f - ((((float) sideStyle.mDrawable.getIntrinsicWidth()) * cell.mButtonScale) / 2.0f));
                int intrinsicWidth2 = (int) ((((float) sideStyle.mDrawable.getIntrinsicWidth()) * cell.mButtonScale) + ((float) intrinsicWidth));
                int intrinsicHeight = (int) (f2 - ((((float) sideStyle.mDrawable.getIntrinsicHeight()) * cell.mButtonScale) / 2.0f));
                int intrinsicHeight2 = (int) ((((float) sideStyle.mDrawable.getIntrinsicHeight()) * cell.mButtonScale) + ((float) intrinsicHeight));
                drawBackground(canvas, f, f2, (int) (sideStyle.mAlpha * this.mDrawableAlpha), this.mDrawableTranslateX, this.mDrawableTranslateY, cell.mButtonScale);
                Drawable drawable = sideStyle.mDrawable;
                int i = this.mDrawableTranslateX;
                int i2 = this.mDrawableTranslateY;
                drawable.setBounds(intrinsicWidth + i, intrinsicHeight + i2, intrinsicWidth2 + i, intrinsicHeight2 + i2);
                sideStyle.mDrawable.setAlpha((int) (sideStyle.mAlpha * this.mDrawableAlpha));
                sideStyle.mDrawable.draw(canvas);
            } else if (!TextUtils.isEmpty(sideStyle.mText)) {
                this.mWordTextPaint.setTextSize(sideStyle.mTextSize * cell.mButtonScale);
                this.mWordTextPaint.setColor(sideStyle.mTextColor);
                this.mWordTextPaint.setAlpha((int) (sideStyle.mAlpha * this.mTextAlpha));
                float measureText = this.mWordTextPaint.measureText(sideStyle.mText);
                Paint.FontMetricsInt fontMetricsInt = this.mWordTextPaint.getFontMetricsInt();
                this.mWordTextFontMetrics = fontMetricsInt;
                float f3 = f - (measureText / 2.0f);
                float f4 = f2 - ((float) ((fontMetricsInt.descent + fontMetricsInt.ascent) / 2));
                drawBackground(canvas, f, f2, (int) (sideStyle.mAlpha * this.mTextAlpha), this.mTextTranslateX, this.mTextTranslateY, cell.mButtonScale);
                canvas.drawText(sideStyle.mText, f3 + ((float) this.mTextTranslateX), f4 + ((float) this.mTextTranslateY), this.mWordTextPaint);
            }
            if (this.mPressEffectStyle == 1) {
                drawInnerBorder(canvas, f, f2, cell, 0, 0, 0.0f);
            }
        }
    }

    private void ensureButtonScaleAnimator(final Cell cell) {
        if (cell != null && cell.mButtonScaleHelper == null) {
            COUIPressFeedbackHelper cOUIPressFeedbackHelper = new COUIPressFeedbackHelper(getContext());
            cell.mButtonScaleHelper = cOUIPressFeedbackHelper;
            cOUIPressFeedbackHelper.setCallback(new COUIPressFeedbackHelper.COUIPressFeedbackHelperCallback() { // from class: com.coui.appcompat.lockview.COUINumericKeyboard.5
                @Override // com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper.COUIPressFeedbackHelperCallback
                public int getTargetHeight() {
                    return COUINumericKeyboard.this.mNumberBackgroundRadius * 2;
                }

                @Override // com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper.COUIPressFeedbackHelperCallback
                public int getTargetWidth() {
                    return COUINumericKeyboard.this.mNumberBackgroundRadius * 2;
                }

                @Override // com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper.COUIPressFeedbackHelperCallback
                public void onScaleUpdate(float f) {
                    Cell cell2 = cell;
                    cell2.mButtonScale = f;
                    COUINumericKeyboard.this.invalidatePaths(cell2);
                    COUINumericKeyboard.this.invalidate();
                }
            });
        }
    }

    private void ensureLightEffectAnimator(final Cell cell) {
        if (cell != null && cell.mLightEffectHelper == null) {
            LightEffectHelper lightEffectHelper = new LightEffectHelper(this, (float) this.mNumberBackgroundRadius, (float) this.mLightShaderRadius, this.mGradient2, this.mGradient);
            cell.mLightEffectHelper = lightEffectHelper;
            lightEffectHelper.setCallback(new LightEffectHelper.LightEffectHelperCallback() { // from class: com.coui.appcompat.lockview.COUINumericKeyboard.4
                @Override // com.coui.appcompat.lockview.LightEffectHelper.LightEffectHelperCallback
                public void onInnerLightUpdate(float f) {
                    cell.mInnerLightAlpha = f;
                }
            });
        }
    }

    private void ensureRightStyleAnimator(SideStyle sideStyle) {
        if (sideStyle.mSideStyleAlphaAnimator == null) {
            COUISpringForce a2 = xj2.a(0.0f, 0.2f);
            sideStyle.mSideStyleAlphaAnimator = new COUISpringAnimation(new FloatValueHolder(sideStyle.mAlpha));
            sideStyle.mSideStyleAlphaAnimator.setSpring(a2);
            sideStyle.mSideStyleAlphaAnimator.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener(sideStyle) { // from class: com.oplus.aiunit.vision.rk2
                public final /* synthetic */ COUINumericKeyboard.SideStyle b;

                {
                    this.b = r2;
                }

                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
                public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                    COUINumericKeyboard.a(COUINumericKeyboard.this, this.b, cOUIDynamicAnimation, f, f2);
                }
            });
        }
    }

    private void executeLightEffectAnimator(Cell cell, boolean z) {
        if (cell != null) {
            ensureLightEffectAnimator(cell);
            ensureButtonScaleAnimator(cell);
            cell.mLightEffectHelper.executeLightEffectAnimator(z);
            cell.mButtonScaleHelper.executeFeedbackAnimator(z);
            if (!z) {
                cell.pointerId = -1;
            }
        }
    }

    private Cell findCellByPointerId(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            for (int i3 = 0; i3 < 3; i3++) {
                Cell cell = this.sCells[i2][i3];
                if (cell.pointerId == i) {
                    return cell;
                }
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public float getCenterXForColumn(int i) {
        int i2 = this.mCellWidth;
        return (((float) i2) / 2.0f) + ((float) getPaddingLeft()) + ((float) (i2 * i)) + ((float) (this.mHorizontalSpacing * i));
    }

    /* access modifiers changed from: private */
    public float getCenterYForRow(int i) {
        int i2 = this.mCellHeight;
        return (((float) i2) / 2.0f) + ((float) getPaddingTop()) + ((float) (i2 * i)) + ((float) (this.mVerticalSpacing * i));
    }

    private int getColumnHit(float f) {
        for (int i = 0; i < 3; i++) {
            int centerXForColumn = (int) getCenterXForColumn(i);
            int max = Math.max(0, Math.min(this.mHorizontalSpacing / 2, this.mAdditionalPressableArea));
            int max2 = Math.max((centerXForColumn - (this.mCellWidth / 2)) - max, 0);
            int i2 = (this.mCellWidth / 2) + centerXForColumn + max;
            if (((float) max2) <= f && f <= ((float) i2)) {
                return i;
            }
        }
        return -1;
    }

    private int[] getDeleteCellIndex() {
        SideStyle sideStyle = this.mLeftStyle;
        if (sideStyle != null && sideStyle.mType == 1) {
            return new int[]{0, 3};
        }
        SideStyle sideStyle2 = this.mRightStyle;
        if (sideStyle2 == null || sideStyle2.mType != 1) {
            return null;
        }
        return new int[]{2, 3};
    }

    private int[] getFinishCellIndex() {
        SideStyle sideStyle = this.mLeftStyle;
        if (sideStyle != null && sideStyle.mType == 2) {
            return new int[]{0, 3};
        }
        SideStyle sideStyle2 = this.mRightStyle;
        if (sideStyle2 == null || sideStyle2.mType != 2) {
            return null;
        }
        return new int[]{2, 3};
    }

    private float[] getKeyboardNumberPosition(int i) {
        int i2;
        int i3 = 3;
        if (i >= 8 && i <= 16) {
            int i4 = i - 8;
            i2 = i4 % 3;
            i3 = i4 / 3;
        } else if (i >= 145 && i <= 153) {
            int i5 = i - 145;
            i2 = i5 % 3;
            i3 = i5 / 3;
        } else if (i == 67) {
            int[] deleteCellIndex = getDeleteCellIndex();
            if (deleteCellIndex == null || deleteCellIndex.length != 2) {
                return new float[]{-1.0f, -1.0f};
            }
            i2 = deleteCellIndex[0];
            i3 = deleteCellIndex[1];
        } else if (i == 7 || i == 144) {
            i2 = 1;
        } else if (i != 66 && i != FADE_ANIMATOR_TIME) {
            return new float[]{-1.0f, -1.0f};
        } else {
            int[] finishCellIndex = getFinishCellIndex();
            if (finishCellIndex == null || finishCellIndex.length != 2) {
                return new float[]{-1.0f, -1.0f};
            }
            i2 = finishCellIndex[0];
            i3 = finishCellIndex[1];
        }
        Cell cell = this.sCells[i3][i2];
        float centerXForColumn = getCenterXForColumn(i2);
        float centerYForRow = getCenterYForRow(i3);
        Paint.FontMetrics fontMetrics = this.mNumberTextFontMetrics;
        return new float[]{centerXForColumn + ((float) cell.cellNumberTranslateX), (centerYForRow - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f)) + ((float) cell.cellNumberTranslateY)};
    }

    private int getRowHit(float f) {
        for (int i = 0; i < 4; i++) {
            int centerYForRow = (int) getCenterYForRow(i);
            int max = Math.max(0, Math.min(this.mVerticalSpacing / 2, this.mAdditionalPressableArea));
            int max2 = Math.max((centerYForRow - (this.mCellHeight / 2)) - max, 0);
            int i2 = (this.mCellHeight / 2) + centerYForRow + max;
            if (((float) max2) <= f && f <= ((float) i2)) {
                return i;
            }
        }
        return -1;
    }

    private Typeface getTypeface(int[] iArr) {
        Typeface typeface = Typeface.DEFAULT;
        if (iArr[0] == 0) {
            return new Typeface.Builder(this.mTtfPath).build();
        }
        return new Typeface.Builder(this.mTtfPath).setFontVariationSettings(bic.a("'wght' ", iArr[1] + this.mFontVariationDefaultPlus)).build();
    }

    private synchronized void handleActionCancel(int i) {
        Cell findCellByPointerId = findCellByPointerId(i);
        int i2 = this.mPressEffectStyle;
        if (i2 == 0) {
            initFadeAnimator(findCellByPointerId);
        } else if (i2 == 1) {
            executeLightEffectAnimator(findCellByPointerId, false);
        }
        int touchIndex = getTouchIndex(findCellByPointerId);
        if (this.mAccessibilityManagerService.isTouchExplorationEnabled() && findCellByPointerId != null) {
            this.mExploreByTouchHelper.invalidateRoot();
            if (this.mEnableHapticFeedback && touchIndex != -1) {
                setTouchFeedback();
            }
        }
        invalidate();
    }

    private void handleActionDown(MotionEvent motionEvent, int i) {
        handleActionDown(motionEvent.getX(i), motionEvent.getY(i), motionEvent.getPointerId(i));
    }

    private void handleActionMove(MotionEvent motionEvent, int i) {
        int findPointerIndex = motionEvent.findPointerIndex(i);
        if (findPointerIndex >= 0) {
            handleActionMove(motionEvent.getX(findPointerIndex), motionEvent.getY(findPointerIndex), i);
        }
    }

    private void handleActionUp(MotionEvent motionEvent, int i) {
        handleActionUp(motionEvent.getX(i), motionEvent.getY(i), motionEvent.getPointerId(i));
    }

    private void handleKeyEvent(int i, boolean z) {
        if (isValidKeyCode(i)) {
            float[] keyboardNumberPosition = getKeyboardNumberPosition(i);
            if (z) {
                handleActionDown(keyboardNumberPosition[0], keyboardNumberPosition[1], -1);
            } else {
                handleActionUp(keyboardNumberPosition[0], keyboardNumberPosition[1], -1);
            }
        }
    }

    private void initCellAnim(Cell cell, List<Animator> list, int i) {
        int i2;
        cell.setCellNumberAlpha(0.0f);
        cell.setCellNumberTranslateY(this.mMaxTranslateY);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cell, "cellNumberAlpha", 0.0f, 1.0f);
        if (i != 10 || !isEmptyStyle(this.mLeftStyle)) {
            i2 = i;
        } else {
            i2 = i - 1;
        }
        ofFloat.setStartDelay((((long) i2) * 16) + 166);
        ofFloat.setDuration(167L);
        ofFloat.setInterpolator(this.mAlphaInterpolator);
        list.add(ofFloat);
        ObjectAnimator ofInt = ObjectAnimator.ofInt(cell, "cellNumberTranslateY", this.mMaxTranslateY, 0);
        if (i == 10 && isEmptyStyle(this.mLeftStyle)) {
            i--;
        }
        ofInt.setStartDelay(16 * ((long) i));
        ofInt.setDuration(500L);
        ofInt.setInterpolator(this.mTranslateYInterpolator);
        list.add(ofInt);
    }

    private void initFadeAnimator(final Cell cell) {
        if (cell != null) {
            cell.pointerId = -1;
            if (cell.fadeAnimator == null) {
                ValueAnimator ofPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("scaleHolder", 2.15f, FADE_END_SCALE), PropertyValuesHolder.ofFloat("alphaHolder", this.mCircleMaxAlpha, 0.0f));
                ofPropertyValuesHolder.setDuration(160L);
                ofPropertyValuesHolder.setInterpolator(PATH_INTERPOLATOR);
                ofPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUINumericKeyboard.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        Cell cell2 = cell;
                        if (cell2 != null) {
                            cell2.normalAlpha = ((Float) valueAnimator.getAnimatedValue("alphaHolder")).floatValue();
                            cell.normalScale = ((Float) valueAnimator.getAnimatedValue("scaleHolder")).floatValue();
                            COUINumericKeyboard.this.invalidate();
                        }
                    }
                });
                cell.fadeAnimator = ofPropertyValuesHolder;
            }
            if (cell.blurFadeAnimator == null) {
                ValueAnimator ofPropertyValuesHolder2 = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofKeyframe("blurAlpha", Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.5f, this.mCircleMaxAlpha), Keyframe.ofFloat(1.0f, 0.0f)), PropertyValuesHolder.ofFloat("blurScale", 1.0f, 2.0f));
                ofPropertyValuesHolder2.setDuration(400L);
                ofPropertyValuesHolder2.setInterpolator(PATH_INTERPOLATOR);
                ofPropertyValuesHolder2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUINumericKeyboard.3
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        Cell cell2 = cell;
                        if (cell2 != null) {
                            cell2.blurAlpha = ((Float) valueAnimator.getAnimatedValue("blurAlpha")).floatValue();
                            cell.blurScale = ((Float) valueAnimator.getAnimatedValue("blurScale")).floatValue();
                            COUINumericKeyboard.this.invalidate();
                        }
                    }
                });
                cell.blurFadeAnimator = ofPropertyValuesHolder2;
            }
            ValueAnimator valueAnimator = cell.showAnimator;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                cell.showAnimator.end();
            }
            cell.fadeAnimator.start();
            cell.blurFadeAnimator.start();
        }
    }

    private void initInnerShadowBitmap() {
        Path path = this.mShadowLayerPath;
        if (path == null) {
            this.mShadowLayerPath = new Path();
        } else {
            path.reset();
        }
        Path path2 = this.mShadowLayerPath;
        int i = this.mNumberBackgroundRadius;
        path2.addCircle((float) i, (float) i, (float) i, Path.Direction.CCW);
        InnerShadowHelper innerShadowHelper = this.mInnerShadowHelper;
        if (innerShadowHelper == null) {
            this.mInnerShadowHelper = new InnerShadowHelper(this.mCellWidth, this.mCellHeight);
        } else {
            innerShadowHelper.reset();
        }
        this.mInnerShadowHelper.addInnerShadowLayer(INNER_SHADOW_RADIUS_1, 0.0f, INNER_SHADOW_DY_1, this.mUpperInnerShadowColor, 0, 20.0f, this.mShadowLayerPath);
        this.mInnerShadowHelper.addInnerShadowLayer(8.0f, 0.0f, 2.0f, this.mLowerInnerShadowColor, 0, 12.0f, this.mShadowLayerPath);
        this.mInnerShadowBitmap = this.mInnerShadowHelper.createInnerShadowBitmap();
    }

    private void initPaint() {
        Paint paint = new Paint(5);
        this.mPaint = paint;
        paint.setColor(this.mPressedColor);
        this.mPaint.setMaskFilter(new BlurMaskFilter(20.0f, BlurMaskFilter.Blur.NORMAL));
        this.mPaint.setAlpha(0);
        this.mNumberTextPaint.setTextSize(this.mKeyboardNumberTextSize);
        this.mNumberTextPaint.setColor(this.mKeyboardNumberTextColor);
        this.mNumberTextPaint.setAntiAlias(true);
        this.mKeyboardNumberTextAlpha = this.mNumberTextPaint.getAlpha();
        if (!this.mHasCustomTypeface) {
            updateNumberTextTypeface();
        } else {
            Typeface typeface = this.mCustomTypeface;
            if (typeface != null) {
                this.mNumberTextPaint.setTypeface(typeface);
                invalidate();
            }
        }
        this.mNumberTextFontMetrics = this.mNumberTextPaint.getFontMetrics();
        this.mLinePaint.setColor(this.mKeyboardLineColor);
        this.mLinePaint.setAntiAlias(true);
        this.mLinePaint.setStyle(Paint.Style.STROKE);
        this.mWordTextPaint.setFakeBoldText(true);
        this.mWordTextPaint.setAntiAlias(true);
    }

    private void initRadialGradient() {
        this.mGradient = new RadialGradient(0.0f, 0.0f, (float) this.mLightShaderRadius, new int[]{0, this.mOuterGradientColor1, this.mOuterGradientColor2, this.mOuterGradientColor3, 0}, new float[]{0.0f, 0.3f, 0.6f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
        this.mGradient2 = new RadialGradient(0.0f, 0.0f, (float) this.mNumberBackgroundRadius, new int[]{0, this.mInnerGradientColor1, this.mInnerGradientColor2}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
    }

    private void initShowAnimator(final Cell cell) {
        if (cell != null) {
            if (cell.showAnimator == null) {
                ValueAnimator ofPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("scaleHolder", 1.0f, 2.15f), PropertyValuesHolder.ofFloat("alphaHolder", 0.0f, this.mCircleMaxAlpha));
                ofPropertyValuesHolder.setDuration(100L);
                ofPropertyValuesHolder.setInterpolator(DEFAULT_OUT_EASE_INTERPOLATOR);
                ofPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUINumericKeyboard.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        Cell cell2 = cell;
                        if (cell2 != null) {
                            cell2.normalAlpha = ((Float) valueAnimator.getAnimatedValue("alphaHolder")).floatValue();
                            cell.normalScale = ((Float) valueAnimator.getAnimatedValue("scaleHolder")).floatValue();
                            COUINumericKeyboard.this.invalidate();
                        }
                    }
                });
                cell.showAnimator = ofPropertyValuesHolder;
            }
            cell.showAnimator.removeAllListeners();
            if (cell.showAnimator.isRunning()) {
                cell.showAnimator.end();
            }
            ValueAnimator valueAnimator = cell.fadeAnimator;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                cell.fadeAnimator.end();
            }
            cell.showAnimator.start();
        }
    }

    private void initSideAnim(SideStyle sideStyle, List<Animator> list, int i) {
        if (isEmptyStyle(sideStyle)) {
            return;
        }
        if (sideStyle.mDrawable != null) {
            setDrawableAlpha(0.0f);
            setDrawableTranslateY(this.mMaxTranslateY);
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "drawableAlpha", 0.0f, 1.0f);
            long j = ((long) i) * 16;
            ofFloat.setStartDelay(166 + j);
            ofFloat.setDuration(167L);
            ofFloat.setInterpolator(this.mAlphaInterpolator);
            list.add(ofFloat);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "drawableTranslateY", this.mMaxTranslateY, 0);
            ofInt.setStartDelay(j);
            ofInt.setDuration(500L);
            ofInt.setInterpolator(this.mTranslateYInterpolator);
            list.add(ofInt);
        } else if (!TextUtils.isEmpty(sideStyle.mText)) {
            setTextAlpha(0.0f);
            setTextTranslateY(this.mMaxTranslateY);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "textAlpha", 0.0f, 1.0f);
            long j2 = ((long) i) * 16;
            ofFloat2.setStartDelay(166 + j2);
            ofFloat2.setDuration(167L);
            ofFloat2.setInterpolator(this.mAlphaInterpolator);
            list.add(ofFloat2);
            ObjectAnimator ofInt2 = ObjectAnimator.ofInt(this, "textTranslateY", this.mMaxTranslateY, 0);
            ofInt2.setStartDelay(j2);
            ofInt2.setDuration(500L);
            ofInt2.setInterpolator(this.mTranslateYInterpolator);
            list.add(ofInt2);
        }
    }

    /* access modifiers changed from: private */
    public void invalidatePaths(Cell cell) {
        Cell cell2;
        int i;
        if (cell != null) {
            for (int i2 = 0; i2 < 4; i2++) {
                for (int i3 = 0; i3 < 3; i3++) {
                    int i4 = cell.row;
                    if (!(i2 == i4 && i3 == cell.column) && (i = (cell2 = this.sCells[i2][i3]).row) >= i4 - 1) {
                        int i5 = cell2.column;
                        int i6 = cell.column;
                        if (i5 >= i6 - 1 && i <= i4 + 1 && i5 <= i6 + 1) {
                            cell2.mInvalidatePaths = true;
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public boolean isEmptyStyle(SideStyle sideStyle) {
        if (sideStyle == null || ((sideStyle.mDrawable == null && TextUtils.isEmpty(sideStyle.mText)) || sideStyle.mAlpha == 0.0f)) {
            return true;
        }
        return false;
    }

    private boolean isMultiPointerEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerId(motionEvent.getActionIndex()) > 0) {
            return true;
        }
        return false;
    }

    private boolean isValidKeyCode(int i) {
        if ((i < 7 || i > 16) && ((i < 144 || i > 153) && i != 67 && i != 66 && i != FADE_ANIMATOR_TIME)) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureRightStyleAnimator$0(SideStyle sideStyle, COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        sideStyle.mAlpha = f;
        invalidate();
    }

    private boolean needFadeWhenDisabled(int i) {
        if (this.mNormalAlpha <= 0.0f || (1 != i && 3 != i && i != 0)) {
            return false;
        }
        return true;
    }

    private void setTouchFeedback() {
        if (this.mIsLinearMotorVersion) {
            performHapticFeedback(302);
        } else {
            performHapticFeedback(301);
        }
    }

    private void setTouchSoundFeedBack() {
        playSoundEffect(0);
    }

    private void showSideStyle(SideStyle sideStyle, boolean z) {
        float f;
        if (sideStyle != null) {
            ensureRightStyleAnimator(sideStyle);
            COUISpringAnimation cOUISpringAnimation = sideStyle.mSideStyleAlphaAnimator;
            if (z) {
                f = 255.0f;
            } else {
                f = 0.0f;
            }
            cOUISpringAnimation.animateToFinalPosition(f);
            sideStyle.mIsDisappearing = !z;
        }
    }

    private void updateNumberTextTypeface() {
        int[] statusAndVariation = getStatusAndVariation();
        if (statusAndVariation != null) {
            this.mNumberTextPaint.setFontVariationSettings(bic.a("'wght' ", statusAndVariation[1] + this.mFontVariationDefaultPlus));
            invalidate();
        }
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.mExploreByTouchHelper.dispatchHoverEvent(motionEvent) | super.dispatchHoverEvent(motionEvent);
    }

    public AnimatorSet getEnterAnim() {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                Cell of = of(i, i2);
                int i3 = (i * 3) + i2;
                if (i3 == 9) {
                    initSideAnim(this.mLeftStyle, arrayList, i3);
                } else if (i3 == 11) {
                    SideStyle sideStyle = this.mRightStyle;
                    if (isEmptyStyle(this.mLeftStyle)) {
                        i3--;
                    }
                    initSideAnim(sideStyle, arrayList, i3);
                } else {
                    initCellAnim(of, arrayList, i3);
                }
            }
        }
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    public int[] getStatusAndVariation() {
        int i = Settings.System.getInt(this.mContext.getContentResolver(), "font_variation_settings", 550);
        int[] iArr = {(61440 & i) >> 12, i & GalleryOpenProvider.TYPE_RECOMMEND_ALL};
        int i2 = this.mPreVariation;
        int i3 = iArr[1];
        if (i2 == i3) {
            return null;
        }
        this.mPreVariation = i3;
        return iArr;
    }

    @Deprecated
    public int getTouchIndex() {
        return 0;
    }

    public boolean isTactileFeedbackEnabled() {
        return this.mEnableHapticFeedback;
    }

    public synchronized Cell of(int i, int i2) {
        checkRange(i, i2);
        return this.sCells[i][i2];
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!this.mHasCustomTypeface) {
            updateNumberTextTypeface();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mPaint != null) {
            this.mPaint = null;
        }
        if (this.mTouchCell != null) {
            this.mTouchCell = null;
        }
        this.mDownState = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.mPressEffectStyle;
        if (i == 0) {
            for (int i2 = 0; i2 < 4; i2++) {
                for (int i3 = 0; i3 < 3; i3++) {
                    drawPressCircle(canvas, i3, i2);
                    drawCell(canvas, i3, i2);
                }
            }
        } else if (i == 1) {
            for (int i4 = 0; i4 < 4; i4++) {
                for (int i5 = 0; i5 < 3; i5++) {
                    drawCell(canvas, i5, i4);
                }
            }
            for (int i6 = 0; i6 < 4; i6++) {
                for (int i7 = 0; i7 < 3; i7++) {
                    drawLightEffect(canvas, i7, i6);
                }
            }
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (this.mAccessibilityManagerService.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7) {
                motionEvent.setAction(2);
            } else if (action == 9) {
                motionEvent.setAction(0);
            } else if (action == 10) {
                motionEvent.setAction(1);
            }
            onTouchEvent(motionEvent);
            motionEvent.setAction(action);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() == 0) {
            handleKeyEvent(i, true);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (keyEvent.getScanCode() != 0) {
            handleKeyEvent(i, false);
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE) {
            size = this.mDefaultWidth;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = this.mDefaultHeight;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5 = this.mViewSize;
        this.mCellWidth = i5;
        this.mCellHeight = i5;
        this.mNumberBackgroundRadius = i5 / 2;
        this.mHorizontalSpacing = (((getWidth() - getPaddingLeft()) - getPaddingRight()) - (this.mCellWidth * 3)) / 2;
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int i6 = this.mCellHeight;
        this.mVerticalSpacing = (height - (i6 * 4)) / 3;
        this.mCircleRadius = i6 / 2;
        if (this.mPressEffectStyle == 1) {
            initRadialGradient();
            initInnerShadowBitmap();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0096, code lost:
        if (r1 != 6) goto L_0x00c8;
     */
    @Override // android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getActionIndex()
            int r1 = r7.getActionMasked()
            boolean r2 = r6.isEnabled()
            r3 = 0
            if (r2 != 0) goto L_0x0027
            boolean r0 = r6.needFadeWhenDisabled(r1)
            if (r0 == 0) goto L_0x0026
            int r0 = r7.getPointerCount()
            r1 = r3
        L_0x001a:
            if (r1 >= r0) goto L_0x0026
            int r2 = r7.getPointerId(r1)
            r6.handleActionCancel(r2)
            int r1 = r1 + 1
            goto L_0x001a
        L_0x0026:
            return r3
        L_0x0027:
            float r2 = r7.getX(r0)
            float r4 = r7.getY(r0)
            com.coui.appcompat.lockview.COUINumericKeyboard$Cell r2 = r6.checkForNewHit(r2, r4)
            int r4 = r6.getTouchIndex(r2)
            r5 = 9
            if (r4 != r5) goto L_0x0058
            com.coui.appcompat.lockview.COUINumericKeyboard$SideStyle r5 = r6.mLeftStyle
            com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation r5 = com.coui.appcompat.lockview.COUINumericKeyboard.SideStyle.access$900(r5)
            if (r5 == 0) goto L_0x0058
            com.coui.appcompat.lockview.COUINumericKeyboard$SideStyle r5 = r6.mLeftStyle
            com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation r5 = com.coui.appcompat.lockview.COUINumericKeyboard.SideStyle.access$900(r5)
            boolean r5 = r5.isRunning()
            if (r5 == 0) goto L_0x0058
            com.coui.appcompat.lockview.COUINumericKeyboard$SideStyle r5 = r6.mLeftStyle
            boolean r5 = com.coui.appcompat.lockview.COUINumericKeyboard.SideStyle.access$1000(r5)
            if (r5 == 0) goto L_0x0058
            return r3
        L_0x0058:
            r5 = 11
            if (r4 != r5) goto L_0x0079
            com.coui.appcompat.lockview.COUINumericKeyboard$SideStyle r5 = r6.mRightStyle
            com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation r5 = com.coui.appcompat.lockview.COUINumericKeyboard.SideStyle.access$900(r5)
            if (r5 == 0) goto L_0x0079
            com.coui.appcompat.lockview.COUINumericKeyboard$SideStyle r5 = r6.mRightStyle
            com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation r5 = com.coui.appcompat.lockview.COUINumericKeyboard.SideStyle.access$900(r5)
            boolean r5 = r5.isRunning()
            if (r5 == 0) goto L_0x0079
            com.coui.appcompat.lockview.COUINumericKeyboard$SideStyle r5 = r6.mRightStyle
            boolean r5 = com.coui.appcompat.lockview.COUINumericKeyboard.SideStyle.access$1000(r5)
            if (r5 == 0) goto L_0x0079
            return r3
        L_0x0079:
            r5 = -1
            if (r4 == r5) goto L_0x0087
            if (r2 == 0) goto L_0x0087
            float r2 = r2.cellNumberAlpha
            r4 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L_0x0087
            return r3
        L_0x0087:
            r2 = 1
            if (r1 == 0) goto L_0x00c3
            if (r1 == r2) goto L_0x00bd
            r4 = 2
            if (r1 == r4) goto L_0x00ad
            r4 = 3
            if (r1 == r4) goto L_0x0099
            r4 = 5
            if (r1 == r4) goto L_0x00c3
            r4 = 6
            if (r1 == r4) goto L_0x00bd
            goto L_0x00c8
        L_0x0099:
            int r0 = r7.getPointerCount()
            r1 = r3
        L_0x009e:
            if (r1 >= r0) goto L_0x00aa
            int r4 = r7.getPointerId(r1)
            r6.handleActionCancel(r4)
            int r1 = r1 + 1
            goto L_0x009e
        L_0x00aa:
            r6.mDownState = r3
            goto L_0x00c8
        L_0x00ad:
            int r0 = r7.getPointerCount()
        L_0x00b1:
            if (r3 >= r0) goto L_0x00c8
            int r1 = r7.getPointerId(r3)
            r6.handleActionMove(r7, r1)
            int r3 = r3 + 1
            goto L_0x00b1
        L_0x00bd:
            r6.mDownState = r3
            r6.handleActionUp(r7, r0)
            goto L_0x00c8
        L_0x00c3:
            r6.mDownState = r2
            r6.handleActionDown(r7, r0)
        L_0x00c8:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.lockview.COUINumericKeyboard.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void refresh() {
        String resourceTypeName = getResources().getResourceTypeName(this.mStyle);
        TypedArray typedArray = null;
        if ("attr".equals(resourceTypeName)) {
            typedArray = this.mContext.obtainStyledAttributes(null, R$styleable.COUINumericKeyboard, this.mStyle, 0);
        } else if (TtmlNode.TAG_STYLE.equals(resourceTypeName)) {
            typedArray = this.mContext.obtainStyledAttributes(null, R$styleable.COUINumericKeyboard, 0, this.mStyle);
        }
        if (typedArray != null) {
            this.mPressedColor = typedArray.getColor(R$styleable.COUINumericKeyboard_couiNumPressColor, 0);
            this.mKeyboardNumberTextColor = typedArray.getColor(R$styleable.COUINumericKeyboard_couiNumberColor, 0);
            this.mKeyboardLineColor = typedArray.getColor(R$styleable.COUINumericKeyboard_couiLineColor, 0);
            this.mCircleMaxAlpha = typedArray.getFloat(R$styleable.COUINumericKeyboard_couiCircleMaxAlpha, 0.0f);
            this.mNumberBackgroundColor = typedArray.getColor(R$styleable.COUINumericKeyboard_couiNumberBackgroundColor, 0);
            this.mSideBackgroundColor = typedArray.getColor(R$styleable.COUINumericKeyboard_couiSideBackgroundColor, 0);
            typedArray.recycle();
        }
        this.mKeyboardDelete.setTint(this.mKeyboardNumberTextColor);
        initPaint();
    }

    public void setCellViewSize(int i) {
        this.mViewSize = i;
    }

    public void setCircleMaxAlpha(int i) {
        setCircleMaxAlpha(((float) i) / 255.0f);
    }

    public void setCustomTypeFace(Typeface typeface) {
        if (this.mHasCustomTypeface) {
            this.mCustomTypeface = typeface;
            this.mNumberTextPaint.setTypeface(typeface);
            invalidate();
        }
    }

    public void setDeleteStyle(Drawable drawable) {
        this.mDeleteStyle = new SideStyle.Builder().drawable(drawable).description(getResources().getString(R$string.coui_number_keyboard_delete)).type(1).build();
    }

    public void setDrawableAlpha(float f) {
        this.mDrawableAlpha = f;
        invalidate();
    }

    public void setDrawableTranslateX(int i) {
        this.mDrawableTranslateX = i;
        invalidate();
    }

    public void setDrawableTranslateY(int i) {
        this.mDrawableTranslateY = i;
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        Paint paint;
        if (!z && this.mDownState && (paint = this.mPaint) != null) {
            paint.setAlpha(0);
            this.mDownState = false;
            invalidate();
        }
        super.setEnabled(z);
    }

    public void setKeyboardDrawDelegate(KeyboardDrawDelegate keyboardDrawDelegate) {
        this.mDrawDelegate = keyboardDrawDelegate;
    }

    public void setKeyboardLineColor(int i) {
        this.mKeyboardLineColor = i;
        initPaint();
    }

    public void setKeyboardNumberTextColor(int i) {
        this.mKeyboardNumberTextColor = i;
        this.mKeyboardDelete.setTint(i);
    }

    public void setLeftStyle(SideStyle sideStyle) {
        this.mLeftStyle = sideStyle;
        this.mExploreByTouchHelper.invalidateVirtualView(9);
        invalidate();
    }

    public void setNumberBackgroundColor(int i) {
        this.mNumberBackgroundColor = i;
    }

    public void setNumberOffsetY(float f) {
        if (this.mNumberOffsetY != f) {
            this.mNumberOffsetY = f;
            invalidate();
        }
    }

    public void setOnClickItemListener(OnClickItemListener onClickItemListener) {
        this.mOnClickItemListener = onClickItemListener;
    }

    public void setPressedColor(int i) {
        this.mPressedColor = i;
        initPaint();
    }

    public void setRightStyle(SideStyle sideStyle) {
        this.mRightStyle = sideStyle;
        this.mExploreByTouchHelper.invalidateVirtualView(11);
        if (sideStyle != null) {
            sideStyle.mAlpha = 255.0f;
        }
        invalidate();
    }

    public void setSideBackgroundColor(int i) {
        this.mSideBackgroundColor = i;
    }

    public void setTactileFeedbackEnabled(boolean z) {
        this.mEnableHapticFeedback = z;
    }

    public void setTextAlpha(float f) {
        this.mTextAlpha = f;
        invalidate();
    }

    public void setTextTranslateX(int i) {
        this.mTextTranslateX = i;
        invalidate();
    }

    public void setTextTranslateY(int i) {
        this.mTextTranslateY = i;
        invalidate();
    }

    public void setWordTextNormalColor(int i) {
        this.mFinishStyle.mTextColor = i;
    }

    public COUINumericKeyboard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiNumericKeyboardStyle);
    }

    private int getTouchIndex(Cell cell) {
        if (cell == null) {
            return -1;
        }
        int row = (cell.getRow() * 3) + cell.getColumn();
        if (row == 9 && isEmptyStyle(this.mLeftStyle)) {
            row = -1;
        }
        if (row != 11 || !isEmptyStyle(this.mRightStyle)) {
            return row;
        }
        return -1;
    }

    private void handleActionDown(float f, float f2, int i) {
        if (!this.mAccessibilityManagerService.isTouchExplorationEnabled()) {
            Cell checkForNewHit = checkForNewHit(f, f2);
            if (checkForNewHit != null) {
                int touchIndex = getTouchIndex(checkForNewHit);
                this.mExploreByTouchHelper.invalidateRoot();
                if (this.mEnableHapticFeedback && touchIndex != -1) {
                    setTouchFeedback();
                }
                if (i != -1) {
                    checkForNewHit.pointerId = i;
                }
                int i2 = this.mPressEffectStyle;
                if (i2 == 0) {
                    initShowAnimator(checkForNewHit);
                } else if (i2 == 1) {
                    executeLightEffectAnimator(checkForNewHit, true);
                }
            }
            invalidate();
        }
    }

    private void handleActionUp(float f, float f2, int i) {
        int i2;
        Cell checkForNewHit = checkForNewHit(f, f2);
        int touchIndex = getTouchIndex(checkForNewHit);
        if (!this.mAccessibilityManagerService.isTouchExplorationEnabled()) {
            if (checkForNewHit != null && checkForNewHit.pointerId == i) {
                callback(touchIndex);
            }
            if (i != -1 && (checkForNewHit == null || checkForNewHit.pointerId != i)) {
                checkForNewHit = findCellByPointerId(i);
            }
            int i3 = this.mPressEffectStyle;
            if (i3 == 0) {
                initFadeAnimator(checkForNewHit);
            } else if (i3 == 1) {
                executeLightEffectAnimator(checkForNewHit, false);
            }
            if (touchIndex != -1 && isEnabled() && !hasOnClickListeners()) {
                setTouchSoundFeedBack();
            }
            invalidate();
        } else if (checkForNewHit != null && (i2 = checkForNewHit.pointerId) != -1 && i2 == i) {
            this.mExploreByTouchHelper.invalidateRoot();
            if (this.mEnableHapticFeedback && touchIndex != -1) {
                setTouchFeedback();
            }
        }
    }

    public void setCircleMaxAlpha(float f) {
        if (f < 0.0f || f > 1.0f) {
            COUILog.e(TAG, "The alpha value must be greater than or equal to 0 and less than or equal to 1");
            return;
        }
        this.mCircleMaxAlpha = f;
        for (int i = 0; i < 4; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                Cell cell = this.sCells[i][i2];
                if (cell != null) {
                    ValueAnimator valueAnimator = cell.showAnimator;
                    if (valueAnimator != null && !valueAnimator.isRunning()) {
                        this.sCells[i][i2].showAnimator = null;
                    }
                    ValueAnimator valueAnimator2 = this.sCells[i][i2].fadeAnimator;
                    if (valueAnimator2 != null && !valueAnimator2.isRunning()) {
                        this.sCells[i][i2].fadeAnimator = null;
                    }
                    ValueAnimator valueAnimator3 = this.sCells[i][i2].blurFadeAnimator;
                    if (valueAnimator3 != null && !valueAnimator3.isRunning()) {
                        this.sCells[i][i2].blurFadeAnimator = null;
                    }
                }
            }
        }
    }

    public COUINumericKeyboard(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.Widget_COUI_COUINumericKeyboard);
    }

    private void handleActionMove(float f, float f2, int i) {
        Cell checkForNewHit = checkForNewHit(f, f2);
        if (i == -1) {
            return;
        }
        if (checkForNewHit == null || checkForNewHit.pointerId != i) {
            handleActionCancel(i);
        }
    }

    public COUINumericKeyboard(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mClipPaint = new Paint(1);
        this.mNumberBounds = new RectF();
        this.mTranslateBounds = new RectF();
        this.mButtonPath = new Path();
        this.NUMERIC = 1;
        this.WORD = 2;
        AnonymousClass1 r6 = null;
        this.mPaint = null;
        this.mTouchCell = null;
        this.mDrawDelegate = null;
        this.mEnableHapticFeedback = true;
        int i3 = 0;
        this.mDownState = false;
        this.sCells = (Cell[][]) Array.newInstance(Cell.class, 4, 3);
        this.mKeyboardDelete = null;
        this.mNumberBackgroundAlpha = 255;
        this.mKeyboardNumbers = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, -1, 0, -1};
        this.mNumberTextPaint = new TextPaint();
        this.mNumberTextFontMetrics = null;
        this.mWordTextFontMetrics = null;
        this.mLinePaint = new Paint();
        this.mKeyboardNumberTextSize = -1.0f;
        this.mKeyboardNumberTextColor = -1;
        this.mKeyboardNumberTextAlpha = 255;
        this.mKeyboardLineColor = -1;
        this.mBorderLineColor = 0;
        this.mBorderLineAlpha = 0;
        this.mBorderLineHighLightAlpha = 0;
        this.mBorderLineHighLightColor = 0;
        this.mWordTextPaint = new TextPaint();
        this.mNormalAlpha = 0.12f;
        this.mPreVariation = -1;
        this.mDrawableAlpha = 1.0f;
        this.mTextAlpha = 1.0f;
        this.mAlphaInterpolator = new COUIEaseInterpolator();
        this.mTranslateYInterpolator = new COUIInEaseInterpolator();
        this.mLightShaderRadius = 0;
        this.mPressEffectStyle = 0;
        if (attributeSet == null || attributeSet.getStyleAttribute() == 0) {
            this.mStyle = i;
        } else {
            this.mStyle = attributeSet.getStyleAttribute();
        }
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        this.mContext = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUINumericKeyboard, i, i2);
        this.mPressedColor = obtainStyledAttributes.getColor(R$styleable.COUINumericKeyboard_couiNumPressColor, 0);
        Resources resources = context.getResources();
        this.mLightShaderRadius = resources.getDimensionPixelOffset(R$dimen.coui_numeric_light_shader_radius);
        this.mDefaultWidth = resources.getDimensionPixelSize(R$dimen.coui_numeric_keyboard_view_width);
        this.mDefaultHeight = resources.getDimensionPixelSize(R$dimen.coui_numeric_keyboard_view_height);
        this.mViewSize = resources.getDimensionPixelSize(R$dimen.coui_numeric_keyboard_view_size);
        this.mAdditionalPressableArea = resources.getDimensionPixelOffset(R$dimen.coui_additional_pressable_area);
        this.mKeyboardNumberTextSize = (float) obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUINumericKeyboard_couiNumberTextSize, resources.getDimensionPixelSize(R$dimen.number_keyboard_number_size));
        this.mMaxTranslateY = resources.getDimensionPixelSize(R$dimen.coui_numeric_keyboard_max_translate_y);
        this.mFontVariationDefaultPlus = resources.getInteger(R$integer.font_variation_default_plus);
        this.mNumberOffsetY = obtainStyledAttributes.getDimension(R$styleable.COUINumericKeyboard_couiNumberOffsetY, (float) resources.getDimensionPixelOffset(R$dimen.coui_numeric_keyboard_number_offset_y));
        this.mKeyboardNumberTextColor = obtainStyledAttributes.getColor(R$styleable.COUINumericKeyboard_couiNumberColor, 0);
        this.mKeyboardLineColor = obtainStyledAttributes.getColor(R$styleable.COUINumericKeyboard_couiLineColor, 0);
        int color = obtainStyledAttributes.getColor(R$styleable.COUINumericKeyboard_couiWordTextNormalColor, 0);
        this.mCircleMaxAlpha = obtainStyledAttributes.getFloat(R$styleable.COUINumericKeyboard_couiCircleMaxAlpha, 0.0f);
        this.mNumberBackgroundColor = obtainStyledAttributes.getColor(R$styleable.COUINumericKeyboard_couiNumberBackgroundColor, 0);
        this.mSideBackgroundColor = obtainStyledAttributes.getColor(R$styleable.COUINumericKeyboard_couiSideBackgroundColor, 0);
        this.mKeyboardDelete = obtainStyledAttributes.getDrawable(R$styleable.COUINumericKeyboard_couiKeyboardDelete);
        this.mHasCustomTypeface = obtainStyledAttributes.getBoolean(R$styleable.COUINumericKeyboard_couiSetCustomTypeface, false);
        this.mPressEffectStyle = obtainStyledAttributes.getInt(R$styleable.COUINumericKeyboard_couiPressEffect, 0);
        if (!UIUtil.confirmLevelAnim(UIUtil.ANIM_LEVEL_SUPPORT_BLUR_MIN)) {
            this.mPressEffectStyle = 0;
        }
        obtainStyledAttributes.recycle();
        this.mButtonBorderWidth = resources.getDimension(R$dimen.coui_keyboard_button_border_width);
        int color2 = resources.getColor(R$color.coui_numeric_keyboard_border_color);
        this.mBorderLineColor = color2;
        this.mBorderLineAlpha = Color.alpha(color2);
        int color3 = resources.getColor(R$color.coui_numeric_keyboard_border_highlight_color);
        this.mBorderLineHighLightColor = color3;
        this.mBorderLineHighLightAlpha = Color.alpha(color3);
        this.mUpperInnerShadowColor = resources.getColor(R$color.coui_numeric_keyboard_upper_inner_shadow_color);
        this.mLowerInnerShadowColor = resources.getColor(R$color.coui_numeric_keyboard_lower_inner_shadow_color);
        this.mOuterGradientColor1 = resources.getColor(R$color.coui_numeric_keyboard_outer_gradient_color_1);
        this.mOuterGradientColor2 = resources.getColor(R$color.coui_numeric_keyboard_outer_gradient_color_2);
        this.mOuterGradientColor3 = resources.getColor(R$color.coui_numeric_keyboard_outer_gradient_color_3);
        this.mInnerGradientColor1 = resources.getColor(R$color.coui_numeric_keyboard_inner_gradient_color_1);
        this.mInnerGradientColor2 = resources.getColor(R$color.coui_numeric_keyboard_inner_gradient_color_2);
        if (this.mKeyboardDelete == null) {
            this.mKeyboardDelete = context.getDrawable(R$drawable.ic_coui_number_keyboard_launhcer_delete);
        }
        PatternExploreByTouchHelper patternExploreByTouchHelper = new PatternExploreByTouchHelper(this);
        this.mExploreByTouchHelper = patternExploreByTouchHelper;
        ViewCompat.setAccessibilityDelegate(this, patternExploreByTouchHelper);
        setImportantForAccessibility(1);
        this.mExploreByTouchHelper.invalidateRoot();
        String[] stringArray = context.getResources().getStringArray(R$array.coui_number_keyboard_letters);
        this.mIsLinearMotorVersion = VibrateUtils.isLinearMotorVersion(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.mNumberBackground = gradientDrawable;
        gradientDrawable.setShape(1);
        this.mNumberBackground.setCornerRadius((float) this.mNumberBackgroundRadius);
        int i4 = 0;
        while (i4 < 4) {
            int i5 = i3;
            while (i5 < 3) {
                this.sCells[i4][i5] = new Cell(i4, i5);
                Cell cell = this.sCells[i4][i5];
                int i6 = (i4 * 3) + i5;
                cell.cellLettersStr = stringArray[i6];
                int i7 = this.mKeyboardNumbers[i6];
                if (i7 > -1) {
                    cell.cellNumberStr = String.format(Locale.getDefault(), TimeModel.NUMBER_FORMAT, Integer.valueOf(i7));
                }
                i5++;
                r6 = null;
            }
            i4++;
            r6 = null;
            i3 = 0;
        }
        this.mTtfPath = getResources().getString(R$string.ttf_path);
        String string = getResources().getString(R$string.coui_numeric_keyboard_sure);
        this.mFinishStyle = new SideStyle.Builder().text(string).textColor(color).textSize((float) resources.getDimensionPixelSize(R$dimen.coui_number_keyboard_finish_text_size)).description(string).type(2).build();
        this.mKeyboardDelete.setTint(this.mKeyboardNumberTextColor);
        this.mDeleteStyle = new SideStyle.Builder().drawable(this.mKeyboardDelete).description(getResources().getString(R$string.coui_number_keyboard_delete)).type(1).build();
        this.mAccessibilityManagerService = (AccessibilityManager) context.getSystemService("accessibility");
        initPaint();
        this.mInnerShadowMatrix = new Matrix();
        this.mBorderLinePaint = new Paint();
    }

    public void setRightStyle(SideStyle sideStyle, boolean z) {
        if (!z) {
            setRightStyle(sideStyle);
            return;
        }
        if (sideStyle != null) {
            this.mRightStyle = sideStyle;
            showSideStyle(sideStyle, true);
        } else {
            showSideStyle(this.mRightStyle, false);
        }
        this.mExploreByTouchHelper.invalidateVirtualView(11);
        invalidate();
    }

    @Deprecated
    public void setHasFinishButton(boolean z) {
    }

    @Deprecated
    public void setItemTouchListener(OnItemTouchListener onItemTouchListener) {
    }

    @Deprecated
    public void setTouchTextListener(OnTouchTextListener onTouchTextListener) {
    }

    @Deprecated
    public void setTouchUpListener(OnTouchUpListener onTouchUpListener) {
    }

    @Deprecated
    public void setType(int i) {
    }
}
