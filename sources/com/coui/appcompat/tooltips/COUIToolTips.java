package com.coui.appcompat.tooltips;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.poplist.COUIPopupWindow;
import com.coui.appcompat.poplist.WindowSpacingControlHelper;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.tooltips.COUIDefaultBubbleStyleImpl;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.aiunit.vision.df1;
import com.oplus.graphics.OplusOutline;
import com.oplus.graphics.OplusOutlineAdapter;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.tips.R$color;
import com.support.tips.R$drawable;
import com.support.tips.R$styleable;

/* loaded from: classes5.dex */
public class COUIToolTips extends COUIPopupWindow {
    public static final int ALIGN_BOTTOM = 128;
    public static final int ALIGN_END = 64;
    public static final int ALIGN_LEFT = 16;
    public static final int ALIGN_RIGHT = 8;
    public static final int ALIGN_START = 32;
    public static final int ALIGN_TOP = 256;
    public static final int ANIMATION_DURATION = 300;
    public static final int ANIMATION_EXIT_DURATION = 20;
    private static final int ARROW_DOWN = 8;
    private static final int ARROW_DOWN_LEFT = 9;
    private static final int ARROW_DOWN_RIGHT = 7;
    private static final int ARROW_LEFT = 11;
    private static final int ARROW_LEFT_DOWN = 10;
    private static final int ARROW_LEFT_UP = 12;
    private static final int ARROW_RIGHT = 5;
    private static final int ARROW_RIGHT_DOWN = 6;
    private static final int ARROW_RIGHT_UP = 4;
    private static final int ARROW_UP = 2;
    private static final int ARROW_UP_LEFT = 1;
    private static final int ARROW_UP_RIGHT = 3;
    public static final int DEFAULT_ALIGN_DIRECTION = 4;
    private static final float DEFAULT_SPRING_FACTOR = 10000.0f;
    private static final float DEFAULT_TOOLTIPS_ALPHA_SPRING_RESPONSE = 0.3f;
    private static final float DEFAULT_TOOLTIPS_SCALE_SPRING_RESPONSE = 0.4f;
    private static final float DEFAULT_TOOLTIPS_SPRING_BOUNCE = 0.2f;
    public static final int MODE_INFO = 1;
    public static final int MODE_TOOLTIPS = 0;
    private static final float ONE = 1.0f;
    private static final float POINT_FIVE = 0.5f;
    private static final float ROTATION_ANGLE_0 = 0.0f;
    private static final float ROTATION_ANGLE_180 = 180.0f;
    private static final float ROTATION_ANGLE_270 = 270.0f;
    private static final float ROTATION_ANGLE_90 = 90.0f;
    private static final String TAG = "COUIToolTips";
    private static final float ZERO = 0.0f;
    private IToolTipsAction mAction;
    private View mAnchor;
    private int mArrowDirection;
    private Drawable mArrowDownDrawable;
    private Drawable mArrowDownLeftDrawable;
    private Drawable mArrowDownRightDrawable;
    private Drawable mArrowLeftDownDrawable;
    private Drawable mArrowLeftDrawable;
    private Drawable mArrowLeftUpDrawable;
    private int mArrowOverflow;
    private Drawable mArrowRightDownDrawable;
    private Drawable mArrowRightDrawable;
    private Drawable mArrowRightUpDrawable;
    private int mArrowType;
    private Drawable mArrowUpDrawable;
    private Drawable mArrowUpLeftDrawable;
    private Drawable mArrowUpRightDrawable;
    private ImageView mArrowView;
    private int mBubbleHorizontalPadding;
    private COUIIBubbleStyle mBubbleStyle;
    private Runnable mCheckAnimateExit;
    private ViewGroup mContentContainer;
    private Rect mContentRectOnScreen;
    private final Context mContext;
    private final Point mCoordsOnWindow;
    private int mEdgeExtraDistance;
    private boolean mHasIndicator;
    private boolean mIfNeedResetTouchableToTrue;
    private int mIndicatorEmbedDistance;
    private boolean mIndicatorFollowContent;
    private boolean mIsDismissing;
    private boolean mIsEntering;
    private ViewGroup mMainPanel;
    private int mMode;
    private int mOffsetX;
    private int mOffsetY;
    private OnCloseIconClickListener mOnCloseIconClickListener;
    private View.OnLayoutChangeListener mOnLayoutChangeListener;
    private PopupWindow.OnDismissListener mOnPopupWindowDismissListener;
    private View mParent;
    private Rect mParentRectOnScreen;
    private float mPivotX;
    private float mPivotY;
    private int mShowDirection;
    private final int[] mTmpCoords;
    private final FloatPropertyCompat<Float> mToolTipsAlphaProperty;
    private float mToolTipsAnimationAlphaProgress;
    private float mToolTipsAnimationScaleProgress;
    private final FloatPropertyCompat<Float> mToolTipsScaleProperty;
    private Rect mViewPortOnScreen;
    private Rect mViewportOffset;
    private int[] mWindowLocationOnScreen;

    /* loaded from: classes5.dex */
    public interface OnCloseIconClickListener {
        void onCloseIconClick();
    }

    @Deprecated
    public COUIToolTips(Window window) {
        this(window, 0);
    }

    private void addIndicator(Rect rect, int i, int i2) {
        if (isLayoutRtl(this.mAnchor)) {
            i = -i;
        }
        int i3 = this.mShowDirection;
        if (i3 == 128 || i3 == 4) {
            i2 = 0;
        } else {
            i = 0;
        }
        this.mArrowView = new ImageView(this.mContext);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i4 = this.mShowDirection;
        if (i4 == 4 || i4 == 128) {
            handleAlignVerticalDirection(rect, layoutParams, i, i2);
        } else if (i4 == 16) {
            handleAlignLeftDirection(rect, layoutParams, i, i2);
        } else {
            handleAlignRightDirection(rect, layoutParams, i, i2);
        }
        this.mContentContainer.addView(this.mArrowView, layoutParams);
        UIUtil.safeForceHasOverlappingRendering(this.mArrowView, false);
    }

    private void animateEnter() {
        ViewGroup viewGroup = this.mMainPanel;
        Resources resources = this.mContext.getResources();
        int i = R$dimen.support_shadow_size_level_four;
        int dimensionPixelOffset = resources.getDimensionPixelOffset(i);
        Resources resources2 = this.mContext.getResources();
        int i2 = R$dimen.support_shadow_size_level_two;
        int dimensionPixelOffset2 = resources2.getDimensionPixelOffset(i2);
        Context context = this.mContext;
        int i3 = R$color.coui_tool_tips_shadow_color;
        ShadowUtils.setElevationToView(viewGroup, 3, dimensionPixelOffset, dimensionPixelOffset2, ContextCompat.getColor(context, i3));
        ShadowUtils.setElevationToView(this.mArrowView, 3, this.mContext.getResources().getDimensionPixelOffset(i), this.mContext.getResources().getDimensionPixelOffset(i2), ContextCompat.getColor(this.mContext, i3));
        animateSpring(true);
    }

    private void animateExit() {
        ShadowUtils.clearShadow(this.mMainPanel);
        ShadowUtils.clearShadow(this.mArrowView);
        animateSpring(false);
        this.mIsDismissing = true;
        if (isTouchable()) {
            setTouchable(false);
            update();
            this.mIfNeedResetTouchableToTrue = true;
        }
        this.mContentContainer.removeCallbacks(this.mCheckAnimateExit);
        this.mContentContainer.postDelayed(this.mCheckAnimateExit, 320);
    }

    private void animateSpring(boolean z) {
        this.mIsEntering = z;
        this.mContentContainer.setPivotX(this.mPivotX * ((float) getWidth()));
        this.mContentContainer.setPivotY(this.mPivotY * ((float) getHeight()));
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(Float.valueOf(this.mToolTipsAnimationScaleProgress), this.mToolTipsScaleProperty);
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setBounce(0.2f);
        cOUISpringForce.setResponse(DEFAULT_TOOLTIPS_SCALE_SPRING_RESPONSE);
        cOUISpringAnimation.setSpring(cOUISpringForce);
        cOUISpringAnimation.setStartValue(0.0f);
        cOUISpringAnimation.animateToFinalPosition(10000.0f);
        COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(Float.valueOf(this.mToolTipsAnimationAlphaProgress), this.mToolTipsAlphaProperty);
        COUISpringForce cOUISpringForce2 = new COUISpringForce();
        cOUISpringForce2.setBounce(0.2f);
        cOUISpringForce2.setResponse(0.3f);
        cOUISpringAnimation2.setSpring(cOUISpringForce2);
        cOUISpringAnimation2.setStartValue(0.0f);
        cOUISpringAnimation2.animateToFinalPosition(10000.0f);
    }

    private void calculatePivot() {
        int i = this.mShowDirection;
        float f = 0.0f;
        if (i == 4 || i == 128) {
            if ((this.mContentRectOnScreen.centerX() - this.mWindowLocationOnScreen[0]) - this.mCoordsOnWindow.x >= getViewportWidth()) {
                this.mPivotX = 1.0f;
            } else if (getViewportWidth() != 0) {
                int centerX = (this.mContentRectOnScreen.centerX() - this.mWindowLocationOnScreen[0]) - this.mCoordsOnWindow.x;
                if (centerX <= 0) {
                    centerX = -centerX;
                }
                this.mPivotX = ((float) centerX) / ((float) getViewportWidth());
            } else {
                this.mPivotX = 0.5f;
            }
            if (this.mCoordsOnWindow.y >= this.mContentRectOnScreen.top - this.mWindowLocationOnScreen[1]) {
                this.mPivotY = 0.0f;
            } else {
                this.mPivotY = 1.0f;
            }
        } else {
            if (i == 16) {
                f = 1.0f;
            }
            this.mPivotX = f;
            this.mPivotY = ((float) ((this.mContentRectOnScreen.centerY() - this.mCoordsOnWindow.y) - this.mWindowLocationOnScreen[1])) / ((float) getViewportHeight());
        }
    }

    private void calculatePosition() {
        this.mParent.getWindowVisibleDisplayFrame(this.mViewPortOnScreen);
        registerOrientationHandler();
        Rect rect = new Rect();
        this.mContentRectOnScreen = rect;
        this.mAnchor.getGlobalVisibleRect(rect);
        Rect rect2 = new Rect();
        this.mParentRectOnScreen = rect2;
        this.mParent.getGlobalVisibleRect(rect2);
        int[] iArr = new int[2];
        this.mParent.getLocationOnScreen(iArr);
        this.mContentRectOnScreen.offset(iArr[0], iArr[1]);
        this.mParentRectOnScreen.offset(iArr[0], iArr[1]);
        int[] iArr2 = new int[2];
        Rect rect3 = this.mContentRectOnScreen;
        this.mWindowSpacingControlHelper.setOriginCenterPoint(new int[]{rect3.left, rect3.top}, iArr2, this.mAnchor);
        int width = this.mAnchor.getWidth();
        int height = this.mAnchor.getHeight();
        Rect rect4 = this.mContentRectOnScreen;
        int i = iArr2[0];
        int i2 = width / 2;
        rect4.left = i - i2;
        int i3 = iArr2[1];
        int i4 = height / 2;
        rect4.top = i3 - i4;
        rect4.right = i + i2;
        rect4.bottom = i3 + i4;
        Rect rect5 = this.mViewPortOnScreen;
        rect5.left = Math.max(rect5.left, this.mParentRectOnScreen.left);
        Rect rect6 = this.mViewPortOnScreen;
        rect6.top = Math.max(rect6.top, this.mParentRectOnScreen.top);
        Rect rect7 = this.mViewPortOnScreen;
        rect7.right = Math.min(rect7.right, this.mParentRectOnScreen.right);
        Rect rect8 = this.mViewPortOnScreen;
        rect8.bottom = Math.min(rect8.bottom, this.mParentRectOnScreen.bottom);
        sizePopupWindow();
        refreshCoordinated(this.mContentRectOnScreen);
        if (this.mIndicatorFollowContent) {
            prepareContent(this.mContentRectOnScreen, this.mHasIndicator, 0, 0);
        } else {
            prepareContent(this.mContentRectOnScreen, this.mHasIndicator, -this.mOffsetX, -this.mOffsetY);
        }
        setContentView(this.mContentContainer);
        calculatePivot();
        animateEnter();
        if (isLayoutRtl(this.mAnchor)) {
            this.mCoordsOnWindow.x -= this.mOffsetX;
        } else {
            this.mCoordsOnWindow.x += this.mOffsetX;
        }
        this.mCoordsOnWindow.y += this.mOffsetY;
    }

    private void checkViewTypeEnum(WindowSpacingControlHelper.AnchorViewTypeEnum anchorViewTypeEnum) {
        WindowSpacingControlHelper.AnchorViewTypeEnum anchorViewTypeEnum2 = this.mWindowSpacingControlHelper.getAnchorViewTypeEnum(this.mAnchor);
        if (anchorViewTypeEnum2 != WindowSpacingControlHelper.AnchorViewTypeEnum.TOOLBAR && anchorViewTypeEnum2 != WindowSpacingControlHelper.AnchorViewTypeEnum.NAVIGATION) {
            this.mArrowOverflow = getAnchorViewSpacing(anchorViewTypeEnum);
        }
    }

    private ViewGroup createContentContainer(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        return frameLayout;
    }

    /* access modifiers changed from: private */
    public void dismissPopupWindow() {
        this.mBubbleStyle.dismissWindow();
        unregisterOrientationHandler();
        this.mParent = null;
        super.dismiss();
        this.mContentContainer.removeAllViews();
        this.mContentContainer.removeCallbacks(this.mCheckAnimateExit);
    }

    private int getViewportHeight() {
        int height = getHeight();
        Rect rect = this.mViewportOffset;
        return (height - rect.top) + rect.bottom;
    }

    private int getViewportWidth() {
        int width = getWidth();
        Rect rect = this.mViewportOffset;
        return (width - rect.left) + rect.right;
    }

    private void handleAlignBottomDirection(FrameLayout.LayoutParams layoutParams, float f, float f2, float f3, int i) {
        int i2 = this.mEdgeExtraDistance;
        if (((float) layoutParams.leftMargin) < f2 + f + ((float) i2)) {
            if (this.mArrowUpLeftDrawable == null) {
                this.mArrowUpLeftDrawable = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpRightDrawable, 0.0f, true);
            }
            this.mArrowDirection = 1;
            this.mArrowView.setBackground(this.mArrowUpLeftDrawable);
            layoutParams.leftMargin = Math.max((int) (f + f3 + ((float) this.mEdgeExtraDistance)), this.mContentRectOnScreen.centerX());
            layoutParams.rightMargin = (getWidth() - layoutParams.leftMargin) - this.mArrowUpLeftDrawable.getIntrinsicWidth();
            layoutParams.topMargin = (this.mMainPanel.getPaddingTop() - this.mArrowUpLeftDrawable.getIntrinsicHeight()) + this.mIndicatorEmbedDistance;
        } else {
            float f4 = f + f3;
            if (((float) layoutParams.rightMargin) < ((float) i2) + f4) {
                this.mArrowDirection = 3;
                this.mArrowView.setBackground(this.mArrowUpRightDrawable);
                layoutParams.rightMargin = Math.max((int) (f4 + ((float) this.mEdgeExtraDistance)), UIUtil.getScreenWidthMetrics(this.mContext) - this.mContentRectOnScreen.centerX());
                layoutParams.leftMargin = (getWidth() - layoutParams.rightMargin) - this.mArrowUpRightDrawable.getIntrinsicWidth();
                layoutParams.topMargin = (this.mMainPanel.getPaddingTop() - this.mArrowUpRightDrawable.getIntrinsicHeight()) + this.mIndicatorEmbedDistance;
            } else {
                this.mArrowDirection = 2;
                this.mArrowView.setBackground(this.mArrowUpDrawable);
                layoutParams.topMargin = (this.mMainPanel.getPaddingTop() - this.mArrowUpDrawable.getIntrinsicHeight()) + this.mIndicatorEmbedDistance;
            }
        }
        layoutParams.topMargin += i;
    }

    private void handleAlignLeftDirection(Rect rect, FrameLayout.LayoutParams layoutParams, int i, int i2) {
        int i3;
        if (this.mArrowRightDrawable == null) {
            this.mArrowRightDrawable = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpDrawable, 90.0f, false);
        }
        layoutParams.rightMargin = ((this.mMainPanel.getPaddingRight() - this.mArrowRightDrawable.getIntrinsicWidth()) - i) + this.mIndicatorEmbedDistance;
        layoutParams.leftMargin = ((getWidth() - layoutParams.rightMargin) - this.mArrowRightDrawable.getIntrinsicWidth()) - this.mIndicatorEmbedDistance;
        layoutParams.topMargin = ((rect.centerY() - this.mCoordsOnWindow.y) - this.mWindowLocationOnScreen[1]) - (this.mArrowRightDrawable.getIntrinsicHeight() / 2);
        layoutParams.bottomMargin = (getHeight() - layoutParams.topMargin) - this.mArrowRightDrawable.getIntrinsicHeight();
        Context context = this.mContext;
        if (RoundCornerUtil.isVersionSupport()) {
            i3 = R$attr.couiRoundCornerMRadius;
        } else {
            i3 = R$attr.couiRoundCornerM;
        }
        float attrDimensFloat = COUIContextUtil.getAttrDimensFloat(context, i3);
        float paddingBottom = (float) this.mMainPanel.getPaddingBottom();
        float paddingTop = ((float) this.mMainPanel.getPaddingTop()) + attrDimensFloat;
        if (((float) layoutParams.topMargin) < paddingTop) {
            if (this.mArrowRightUpDrawable == null) {
                this.mArrowRightUpDrawable = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpRightDrawable, 90.0f, true);
            }
            this.mArrowDirection = 4;
            this.mArrowView.setBackground(this.mArrowRightUpDrawable);
            layoutParams.topMargin = (int) paddingTop;
            layoutParams.bottomMargin = (getHeight() - layoutParams.topMargin) - this.mArrowRightUpDrawable.getIntrinsicHeight();
        } else {
            float f = attrDimensFloat + paddingBottom;
            if (((float) layoutParams.bottomMargin) < f) {
                if (this.mArrowRightDownDrawable == null) {
                    this.mArrowRightDownDrawable = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpRightDrawable, 90.0f, false);
                }
                this.mArrowDirection = 6;
                this.mArrowView.setBackground(this.mArrowRightDownDrawable);
                layoutParams.bottomMargin = (int) f;
                layoutParams.topMargin = (getHeight() - layoutParams.bottomMargin) - this.mArrowRightDownDrawable.getIntrinsicHeight();
            } else {
                this.mArrowDirection = 5;
                this.mArrowView.setBackground(this.mArrowRightDrawable);
            }
        }
        layoutParams.topMargin += i2;
    }

    private void handleAlignRightDirection(Rect rect, FrameLayout.LayoutParams layoutParams, int i, int i2) {
        int i3;
        if (this.mArrowLeftDrawable == null) {
            this.mArrowLeftDrawable = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpDrawable, 270.0f, false);
        }
        layoutParams.leftMargin = (this.mMainPanel.getPaddingLeft() - this.mArrowLeftDrawable.getIntrinsicWidth()) + i + this.mIndicatorEmbedDistance;
        layoutParams.rightMargin = ((getWidth() - layoutParams.leftMargin) - this.mArrowLeftDrawable.getIntrinsicWidth()) - this.mIndicatorEmbedDistance;
        layoutParams.topMargin = ((rect.centerY() - this.mCoordsOnWindow.y) - this.mWindowLocationOnScreen[1]) - (this.mArrowLeftDrawable.getIntrinsicHeight() / 2);
        layoutParams.bottomMargin = (getHeight() - layoutParams.topMargin) - this.mArrowLeftDrawable.getIntrinsicHeight();
        Context context = this.mContext;
        if (RoundCornerUtil.isVersionSupport()) {
            i3 = R$attr.couiRoundCornerMRadius;
        } else {
            i3 = R$attr.couiRoundCornerM;
        }
        float attrDimensFloat = COUIContextUtil.getAttrDimensFloat(context, i3);
        float paddingBottom = (float) this.mMainPanel.getPaddingBottom();
        float paddingTop = ((float) this.mMainPanel.getPaddingTop()) + attrDimensFloat;
        if (((float) layoutParams.topMargin) < paddingTop) {
            if (this.mArrowLeftUpDrawable == null) {
                this.mArrowLeftUpDrawable = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpRightDrawable, 270.0f, false);
            }
            this.mArrowDirection = 12;
            this.mArrowView.setBackground(this.mArrowLeftUpDrawable);
            layoutParams.topMargin = (int) paddingTop;
            layoutParams.bottomMargin = (getHeight() - layoutParams.topMargin) - this.mArrowLeftUpDrawable.getIntrinsicHeight();
        } else if (((float) layoutParams.bottomMargin) < attrDimensFloat + paddingBottom) {
            if (this.mArrowLeftDownDrawable == null) {
                this.mArrowLeftDownDrawable = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpRightDrawable, 270.0f, true);
            }
            this.mArrowDirection = 10;
            this.mArrowView.setBackground(this.mArrowLeftDownDrawable);
            layoutParams.bottomMargin = (int) paddingTop;
            layoutParams.topMargin = (getHeight() - layoutParams.bottomMargin) - this.mArrowLeftDownDrawable.getIntrinsicHeight();
        } else {
            this.mArrowDirection = 11;
            this.mArrowView.setBackground(this.mArrowLeftDrawable);
        }
        layoutParams.topMargin += i2;
    }

    private void handleAlignTopDirection(FrameLayout.LayoutParams layoutParams, float f, float f2, float f3, int i) {
        layoutParams.gravity = 80;
        if (((float) layoutParams.leftMargin) < f2 + f + ((float) this.mEdgeExtraDistance)) {
            if (this.mArrowDownLeftDrawable == null) {
                this.mArrowDownLeftDrawable = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpRightDrawable, 180.0f, false);
            }
            this.mArrowDirection = 9;
            this.mArrowView.setBackground(this.mArrowDownLeftDrawable);
            layoutParams.leftMargin = Math.max((int) (f + f3 + ((float) this.mEdgeExtraDistance)), this.mContentRectOnScreen.centerX());
            layoutParams.rightMargin = (getWidth() - layoutParams.leftMargin) - this.mArrowDownLeftDrawable.getIntrinsicWidth();
            layoutParams.bottomMargin = (this.mMainPanel.getPaddingBottom() - this.mArrowDownLeftDrawable.getIntrinsicHeight()) + this.mIndicatorEmbedDistance;
        } else {
            float f4 = f + f3;
            if (((float) layoutParams.rightMargin) < f4) {
                if (this.mArrowDownRightDrawable == null) {
                    this.mArrowDownRightDrawable = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpRightDrawable, 180.0f, true);
                }
                this.mArrowDirection = 7;
                this.mArrowView.setBackground(this.mArrowDownRightDrawable);
                layoutParams.rightMargin = Math.max((int) (f4 + ((float) this.mEdgeExtraDistance)), UIUtil.getScreenWidthMetrics(this.mContext) - this.mContentRectOnScreen.centerX());
                layoutParams.leftMargin = (getWidth() - layoutParams.rightMargin) - this.mArrowDownRightDrawable.getIntrinsicWidth();
                layoutParams.bottomMargin = (this.mMainPanel.getPaddingBottom() - this.mArrowDownRightDrawable.getIntrinsicHeight()) + this.mIndicatorEmbedDistance;
            } else {
                if (this.mArrowDownDrawable == null) {
                    this.mArrowDownDrawable = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpDrawable, 180.0f, false);
                }
                this.mArrowDirection = 8;
                this.mArrowView.setBackground(this.mArrowDownDrawable);
                layoutParams.bottomMargin = (this.mMainPanel.getPaddingBottom() - this.mArrowDownDrawable.getIntrinsicHeight()) + this.mIndicatorEmbedDistance;
            }
        }
        layoutParams.bottomMargin -= i;
    }

    private void handleAlignVerticalDirection(Rect rect, FrameLayout.LayoutParams layoutParams, int i, int i2) {
        int i3;
        this.mParent.getRootView().getLocationOnScreen(this.mTmpCoords);
        int i4 = this.mTmpCoords[0];
        this.mParent.getRootView().getLocationInWindow(this.mTmpCoords);
        layoutParams.leftMargin = (((rect.centerX() - this.mCoordsOnWindow.x) - (i4 - this.mTmpCoords[0])) - (this.mArrowUpDrawable.getIntrinsicWidth() / 2)) + i;
        layoutParams.rightMargin = (getWidth() - layoutParams.leftMargin) - this.mArrowUpDrawable.getIntrinsicWidth();
        int i5 = rect.top - this.mWindowLocationOnScreen[1];
        Context context = this.mContext;
        if (RoundCornerUtil.isVersionSupport()) {
            i3 = R$attr.couiRoundCornerMRadius;
        } else {
            i3 = R$attr.couiRoundCornerM;
        }
        float attrDimensFloat = COUIContextUtil.getAttrDimensFloat(context, i3);
        float paddingLeft = (float) this.mMainPanel.getPaddingLeft();
        float paddingRight = (float) this.mMainPanel.getPaddingRight();
        if (this.mCoordsOnWindow.y >= i5) {
            handleAlignBottomDirection(layoutParams, attrDimensFloat, paddingLeft, paddingRight, i2);
        } else {
            handleAlignTopDirection(layoutParams, attrDimensFloat, paddingLeft, paddingRight, i2);
        }
    }

    private void offsetRect(@NonNull Rect rect, @Nullable Rect rect2) {
        if (rect2 != null) {
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
    }

    private void prepareContent(Rect rect, boolean z, int i, int i2) {
        this.mContentContainer.removeAllViews();
        this.mContentContainer.addView(this.mMainPanel);
        if (z) {
            addIndicator(rect, i, i2);
        }
    }

    private void refreshCoordinated(Rect rect) {
        int i;
        int i2;
        int i3;
        int viewportHeight;
        int i4;
        this.mArrowType = -1;
        int anchorViewSpacing = getAnchorViewSpacing(this.mWindowSpacingControlHelper.getAnchorViewTypeEnum(this.mAnchor));
        int i5 = this.mShowDirection;
        if (i5 == 4) {
            i2 = Math.min(rect.centerX() - (getViewportWidth() / 2), this.mViewPortOnScreen.right - ((getViewportWidth() - this.mMainPanel.getPaddingRight()) + this.mBubbleHorizontalPadding));
            int i6 = rect.top;
            Rect rect2 = this.mViewPortOnScreen;
            int i7 = i6 - rect2.top;
            int i8 = (rect2.bottom - rect.bottom) - anchorViewSpacing;
            viewportHeight = getViewportHeight();
            if (i7 >= viewportHeight) {
                this.mArrowType = 4;
                i4 = rect.top;
                i = i4 - viewportHeight;
            } else if (i8 >= viewportHeight) {
                this.mArrowType = 128;
                i = rect.bottom;
            } else if (i7 > i8) {
                this.mArrowType = 4;
                i = this.mViewPortOnScreen.top;
                setHeight(i7);
            } else {
                this.mArrowType = 128;
                i = rect.bottom;
                setHeight(i8);
            }
        } else if (i5 == 128) {
            i2 = Math.min(rect.centerX() - (getViewportWidth() / 2), this.mViewPortOnScreen.right - ((getViewportWidth() - this.mMainPanel.getPaddingRight()) + this.mBubbleHorizontalPadding));
            int i9 = rect.top;
            Rect rect3 = this.mViewPortOnScreen;
            int i10 = i9 - rect3.top;
            int i11 = (rect3.bottom - rect.bottom) - anchorViewSpacing;
            viewportHeight = getViewportHeight();
            if (i11 >= viewportHeight) {
                this.mArrowType = 128;
                i = rect.bottom;
            } else if (i10 >= viewportHeight) {
                this.mArrowType = 4;
                i4 = rect.top;
                i = i4 - viewportHeight;
            } else if (i10 > i11) {
                this.mArrowType = 4;
                i = this.mViewPortOnScreen.top;
                setHeight(i10);
            } else {
                this.mArrowType = 128;
                i = rect.bottom;
                setHeight(i11);
            }
        } else {
            if (i5 == 16) {
                i3 = rect.left - getViewportWidth();
            } else {
                i3 = rect.right;
            }
            i2 = i3;
            i = Math.max(rect.centerY() - (((this.mMainPanel.getPaddingTop() + getViewportHeight()) - this.mMainPanel.getPaddingBottom()) / 2), (this.mViewPortOnScreen.top + this.mViewportOffset.top) - this.mMainPanel.getPaddingTop());
        }
        this.mParent.getRootView().getLocationOnScreen(this.mTmpCoords);
        int[] iArr = this.mTmpCoords;
        int i12 = iArr[0];
        int i13 = iArr[1];
        this.mParent.getRootView().getLocationInWindow(this.mTmpCoords);
        int[] iArr2 = this.mTmpCoords;
        int i14 = iArr2[0];
        int i15 = iArr2[1];
        int[] iArr3 = this.mWindowLocationOnScreen;
        int i16 = i12 - i14;
        iArr3[0] = i16;
        int i17 = i13 - i15;
        iArr3[1] = i17;
        int i18 = i2 - i16;
        Rect rect4 = this.mViewportOffset;
        int i19 = i18 - rect4.left;
        int i20 = (i - i17) - rect4.top;
        int i21 = this.mShowDirection;
        if (i21 == 8) {
            checkViewTypeEnum(WindowSpacingControlHelper.AnchorViewTypeEnum.END);
            i19 += this.mArrowOverflow;
        } else if (i21 == 16) {
            checkViewTypeEnum(WindowSpacingControlHelper.AnchorViewTypeEnum.START);
            i19 -= this.mArrowOverflow;
        } else {
            int i22 = this.mArrowType;
            if (i22 == 4) {
                checkViewTypeEnum(WindowSpacingControlHelper.AnchorViewTypeEnum.TOP);
                i20 -= this.mArrowOverflow;
            } else if (i22 == 128) {
                checkViewTypeEnum(WindowSpacingControlHelper.AnchorViewTypeEnum.BOTTOM);
                i20 += this.mArrowOverflow;
            }
        }
        this.mCoordsOnWindow.set(Math.max(this.mBubbleHorizontalPadding - this.mMainPanel.getPaddingLeft(), i19), Math.max(0, i20));
    }

    private void registerOrientationHandler() {
        unregisterOrientationHandler();
        this.mParent.addOnLayoutChangeListener(this.mOnLayoutChangeListener);
    }

    private void setArrowViewDrawable() {
        ImageView imageView = this.mArrowView;
        if (imageView != null) {
            switch (this.mArrowDirection) {
                case 1:
                    Drawable rotateDrawable = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpRightDrawable, 0.0f, true);
                    this.mArrowUpLeftDrawable = rotateDrawable;
                    this.mArrowView.setBackground(rotateDrawable);
                    return;
                case 2:
                    imageView.setBackground(this.mArrowUpDrawable);
                    return;
                case 3:
                    imageView.setBackground(this.mArrowUpRightDrawable);
                    return;
                case 4:
                    Drawable rotateDrawable2 = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpRightDrawable, 90.0f, true);
                    this.mArrowRightUpDrawable = rotateDrawable2;
                    this.mArrowView.setBackground(rotateDrawable2);
                    return;
                case 5:
                    Drawable rotateDrawable3 = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpDrawable, 90.0f, false);
                    this.mArrowRightDrawable = rotateDrawable3;
                    this.mArrowView.setBackground(rotateDrawable3);
                    return;
                case 6:
                    Drawable rotateDrawable4 = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpRightDrawable, 90.0f, false);
                    this.mArrowRightDownDrawable = rotateDrawable4;
                    this.mArrowView.setBackground(rotateDrawable4);
                    return;
                case 7:
                    Drawable rotateDrawable5 = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpRightDrawable, 180.0f, true);
                    this.mArrowDownRightDrawable = rotateDrawable5;
                    this.mArrowView.setBackground(rotateDrawable5);
                    return;
                case 8:
                default:
                    Drawable rotateDrawable6 = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpDrawable, 180.0f, false);
                    this.mArrowDownDrawable = rotateDrawable6;
                    this.mArrowView.setBackground(rotateDrawable6);
                    return;
                case 9:
                    Drawable rotateDrawable7 = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpRightDrawable, 180.0f, false);
                    this.mArrowDownLeftDrawable = rotateDrawable7;
                    this.mArrowView.setBackground(rotateDrawable7);
                    return;
                case 10:
                    Drawable rotateDrawable8 = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpRightDrawable, 270.0f, true);
                    this.mArrowLeftDownDrawable = rotateDrawable8;
                    this.mArrowView.setBackground(rotateDrawable8);
                    return;
                case 11:
                    Drawable rotateDrawable9 = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpDrawable, 270.0f, false);
                    this.mArrowLeftDrawable = rotateDrawable9;
                    this.mArrowView.setBackground(rotateDrawable9);
                    return;
                case 12:
                    Drawable rotateDrawable10 = DrawableUtils.rotateDrawable(this.mContext, this.mArrowUpRightDrawable, 270.0f, false);
                    this.mArrowLeftUpDrawable = rotateDrawable10;
                    this.mArrowView.setBackground(rotateDrawable10);
                    return;
            }
        }
    }

    private void setBackground(int i, final int i2, final int i3, final int i4, final int i5) {
        int i6;
        Context context = this.mContext;
        if (RoundCornerUtil.getSmoothStyleType() == 0) {
            i6 = R$attr.couiRoundCornerMRadius;
        } else {
            i6 = R$attr.couiRoundCornerM;
        }
        final float attrDimensFloat = COUIContextUtil.getAttrDimensFloat(context, i6);
        this.mMainPanel.setBackgroundColor(i);
        this.mMainPanel.setPaddingRelative(i2, i3, i4, i5);
        this.mMainPanel.setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.tooltips.COUIToolTips.7
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                Rect rect = new Rect(i2, i3, view.getWidth() - i4, view.getHeight() - i5);
                if (RoundCornerUtil.getSmoothStyleType() == 1) {
                    new OplusOutlineAdapter(outline, 1).setSmoothRoundRect(rect, attrDimensFloat);
                } else if (RoundCornerUtil.getSmoothStyleType() == 0) {
                    new OplusOutline(outline).setSmoothRoundRect(rect, attrDimensFloat, COUIContextUtil.getFloat(COUIToolTips.this.mContext, R$dimen.coui_round_corner_m_weight));
                } else {
                    outline.setRoundRect(rect, attrDimensFloat);
                }
            }
        });
        this.mMainPanel.setClipToOutline(true);
    }

    /* access modifiers changed from: private */
    public void setToolTipsAlphaProgress(float f) {
        float f2 = f / 10000.0f;
        this.mToolTipsAnimationAlphaProgress = f2;
        float f3 = 0.0f;
        float f4 = 1.0f;
        if (!this.mIsEntering) {
            f4 = 0.0f;
            f3 = 1.0f;
        }
        this.mContentContainer.setAlpha(UIUtil.getConvertedFraction(f3, f4, f2));
    }

    /* access modifiers changed from: private */
    public void setToolTipsScaleProgress(float f) {
        float f2 = f / 10000.0f;
        this.mToolTipsAnimationScaleProgress = f2;
        float f3 = 0.0f;
        float f4 = 1.0f;
        if (!this.mIsEntering) {
            f4 = 0.0f;
            f3 = 1.0f;
        }
        this.mContentContainer.setScaleX(UIUtil.getConvertedFraction(f3, f4, f2));
        this.mContentContainer.setScaleY(UIUtil.getConvertedFraction(f3, f4, this.mToolTipsAnimationScaleProgress));
    }

    private void showToolTips() {
        Activity contextToActivity = UIUtil.contextToActivity(this.mContext);
        if (contextToActivity == null || (!contextToActivity.isFinishing() && !contextToActivity.isDestroyed())) {
            calculatePosition();
            View view = this.mParent;
            Point point = this.mCoordsOnWindow;
            showAtLocation(view, 0, point.x, point.y);
            ViewParent parent = this.mContentContainer.getParent();
            UIUtil.safeForceHasOverlappingRendering(this.mContentContainer, false);
            while (parent != null && (parent instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) parent;
                viewGroup.setClipToOutline(false);
                viewGroup.setClipChildren(false);
                UIUtil.safeForceHasOverlappingRendering((View) parent, false);
                parent = parent.getParent();
            }
        }
    }

    private void sizePopupWindow() {
        int paddingRight = this.mMainPanel.getPaddingRight() + this.mMainPanel.getPaddingLeft() + this.mBubbleStyle.getMaxWidth();
        int i = this.mShowDirection;
        if (i == 8) {
            paddingRight = Math.min((this.mMainPanel.getPaddingRight() + ((this.mViewPortOnScreen.right - this.mContentRectOnScreen.right) - this.mArrowOverflow)) - this.mBubbleHorizontalPadding, paddingRight);
        } else if (i == 16) {
            paddingRight = Math.min(((this.mContentRectOnScreen.left - this.mViewPortOnScreen.left) - this.mArrowOverflow) - (this.mBubbleHorizontalPadding - this.mMainPanel.getPaddingLeft()), paddingRight);
        }
        Rect rect = this.mViewPortOnScreen;
        int max = Math.max(Math.min(rect.right - rect.left, paddingRight), 0);
        this.mBubbleStyle.sizeBubbleStyle(this.mMainPanel, max);
        this.mMainPanel.measure(0, 0);
        setWidth(this.mBubbleStyle.getRealWidth(max, this.mMainPanel));
        int measuredHeight = this.mMainPanel.getMeasuredHeight();
        Rect rect2 = this.mViewPortOnScreen;
        setHeight(Math.min(measuredHeight, rect2.bottom - rect2.top));
        if (((this.mContentRectOnScreen.centerY() - (((this.mMainPanel.getPaddingTop() + getViewportHeight()) - this.mMainPanel.getPaddingBottom()) / 2)) + getViewportHeight()) - this.mMainPanel.getPaddingBottom() >= this.mViewPortOnScreen.bottom) {
            this.mShowDirection = 4;
            int paddingRight2 = this.mMainPanel.getPaddingRight() + this.mMainPanel.getPaddingLeft() + this.mBubbleStyle.getMaxWidth();
            Rect rect3 = this.mViewPortOnScreen;
            int max2 = Math.max(Math.min(rect3.right - rect3.left, paddingRight2), 0);
            this.mBubbleStyle.sizeBubbleStyle(this.mMainPanel, max2);
            this.mMainPanel.measure(0, 0);
            setWidth(this.mBubbleStyle.getRealWidth(max2, this.mMainPanel));
            setHeight(this.mMainPanel.getMeasuredHeight());
        }
    }

    private void unregisterOrientationHandler() {
        View view = this.mParent;
        if (view != null) {
            view.removeOnLayoutChangeListener(this.mOnLayoutChangeListener);
        }
    }

    public void calculateFakeBeyondScreenTips(View view, int i, boolean z, int i2, int i3) {
        if (!isShowing()) {
            this.mShowDirection = i;
            this.mParent = view.getRootView();
            this.mOffsetY = i3;
            int i4 = this.mShowDirection;
            if (i4 == 32 || i4 == 64) {
                int i5 = 16;
                if (isLayoutRtl(view)) {
                    if (this.mShowDirection == 32) {
                        i5 = 8;
                    }
                    this.mShowDirection = i5;
                } else {
                    if (this.mShowDirection != 32) {
                        i5 = 8;
                    }
                    this.mShowDirection = i5;
                }
            } else if (i4 == 256) {
                this.mShowDirection = 4;
            }
            this.mAnchor = view;
            this.mParent.getWindowVisibleDisplayFrame(this.mViewPortOnScreen);
            registerOrientationHandler();
            Rect rect = new Rect();
            this.mContentRectOnScreen = rect;
            view.getGlobalVisibleRect(rect);
            Rect rect2 = new Rect();
            this.mParentRectOnScreen = rect2;
            this.mParent.getGlobalVisibleRect(rect2);
            int[] iArr = new int[2];
            this.mParent.getLocationOnScreen(iArr);
            this.mContentRectOnScreen.offset(iArr[0], iArr[1]);
            this.mParentRectOnScreen.offset(iArr[0], iArr[1]);
            Rect rect3 = this.mViewPortOnScreen;
            rect3.left = Math.max(rect3.left, this.mParentRectOnScreen.left);
            Rect rect4 = this.mViewPortOnScreen;
            rect4.top = Math.max(rect4.top, this.mParentRectOnScreen.top);
            Rect rect5 = this.mViewPortOnScreen;
            rect5.right = Math.min(rect5.right, this.mParentRectOnScreen.right);
            Rect rect6 = this.mViewPortOnScreen;
            rect6.bottom = Math.min(rect6.bottom, this.mParentRectOnScreen.bottom);
            sizePopupWindow();
            refreshCoordinated(this.mContentRectOnScreen);
            prepareContent(this.mContentRectOnScreen, z, -i2, -i3);
            setContentView(this.mContentContainer);
            calculatePivot();
            animateEnter();
        }
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        unregisterOrientationHandler();
        if (!this.mIsDismissing) {
            animateExit();
            return;
        }
        dismissPopupWindow();
        this.mIsDismissing = false;
    }

    public void dismissImmediately() {
        dismissPopupWindow();
        this.mIsDismissing = false;
    }

    @Deprecated
    public TextView getContentTv() {
        return this.mBubbleStyle.getContentView();
    }

    @Deprecated
    public ImageView getDismissIv() {
        return this.mBubbleStyle.getDismissIv();
    }

    @Deprecated
    public void hideDismissButton() {
        this.mBubbleStyle.hideDismissView();
    }

    public void init(int i) {
        int i2;
        int i3;
        int i4 = this.mBubbleStyle.getDefStyleParams()[0];
        int i5 = this.mBubbleStyle.getDefStyleParams()[1];
        this.mMode = i;
        if (this.mBubbleStyle instanceof COUIDefaultBubbleStyleImpl) {
            Context context = this.mContext;
            if (i == 0) {
                i2 = R$drawable.coui_blue_sharp_middle_arrow_up;
            } else {
                i2 = R$drawable.coui_white_sharp_middle_arrow_up;
            }
            this.mArrowUpDrawable = ContextCompat.getDrawable(context, i2);
            Context context2 = this.mContext;
            if (i == 0) {
                i3 = R$drawable.coui_blue_sharp_edges_arrow_up_right;
            } else {
                i3 = R$drawable.coui_white_sharp_edges_arrow_up_right;
            }
            this.mArrowUpRightDrawable = ContextCompat.getDrawable(context2, i3);
        } else {
            this.mArrowUpDrawable = ContextCompat.getDrawable(this.mContext, R$drawable.coui_white_sharp_middle_arrow_up);
            this.mArrowUpRightDrawable = ContextCompat.getDrawable(this.mContext, R$drawable.coui_white_sharp_edges_arrow_up_right);
        }
        TypedArray obtainStyledAttributes = this.mContext.obtainStyledAttributes(null, R$styleable.COUIToolTips, i4, i5);
        int color = obtainStyledAttributes.getColor(R$styleable.COUIToolTips_couiToolTipsBackgroundColor, 0);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolTips_couiToolTipsPaddingStart, -1);
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolTips_couiToolTipsPaddingTop, -1);
        int dimensionPixelSize3 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolTips_couiToolTipsPaddingEnd, -1);
        int dimensionPixelSize4 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolTips_couiToolTipsPaddingBottom, -1);
        int i6 = R$styleable.COUIToolTips_couiToolTipsArrowOverflowOffset;
        this.mArrowOverflow = obtainStyledAttributes.getDimensionPixelSize(i6, 0);
        int dimensionPixelSize5 = obtainStyledAttributes.getDimensionPixelSize(i6, 0);
        int dimensionPixelSize6 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolTips_couiToolTipsMinWidth, 0);
        int dimensionPixelSize7 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolTips_couiToolTipsViewportOffsetStart, 0);
        int dimensionPixelSize8 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolTips_couiToolTipsViewportOffsetTop, 0);
        int dimensionPixelSize9 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolTips_couiToolTipsViewportOffsetEnd, 0);
        int dimensionPixelSize10 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolTips_couiToolTipsViewportOffsetBottom, 0);
        obtainStyledAttributes.recycle();
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.mContext).inflate(this.mBubbleStyle.getLayoutId(), (ViewGroup) null);
        this.mMainPanel = viewGroup;
        viewGroup.setMinimumWidth(dimensionPixelSize6);
        setBackground(color, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
        ViewGroup createContentContainer = createContentContainer(this.mContext);
        this.mContentContainer = createContentContainer;
        COUIDarkModeUtil.setForceDarkAllow(createContentContainer, false);
        this.mBubbleStyle.initBubbleStyle(this.mMainPanel);
        if (!isLayoutRtl(this.mMainPanel)) {
            this.mViewportOffset = new Rect(dimensionPixelSize7, dimensionPixelSize8, dimensionPixelSize9, dimensionPixelSize10);
        } else {
            this.mViewportOffset = new Rect(dimensionPixelSize9, dimensionPixelSize8, dimensionPixelSize7, dimensionPixelSize10);
        }
        setClippingEnabled(false);
        setAnimationStyle(0);
        setElevation((float) this.mContext.getResources().getDimensionPixelOffset(R$dimen.support_shadow_size_level_four));
        setOnDismissListener(this.mOnPopupWindowDismissListener);
        ImageView imageView = this.mArrowView;
        if (imageView != null) {
            imageView.setBackground(this.mArrowUpDrawable);
        }
        this.mIsOutLineBackgroundInPopupWindow = false;
        setElevationInPopupwindow(false);
        addSpacingControlUtil(this.mContext.getResources().getDimensionPixelSize(com.support.tips.R$dimen.coui_tooltips_vertical_and_horizontal_gap_top) + dimensionPixelSize5, WindowSpacingControlHelper.AnchorViewTypeEnum.TOP);
        addSpacingControlUtil(this.mContext.getResources().getDimensionPixelSize(com.support.tips.R$dimen.coui_tooltips_vertical_and_horizontal_gap_bottom) + dimensionPixelSize5, WindowSpacingControlHelper.AnchorViewTypeEnum.BOTTOM);
        addSpacingControlUtil(dimensionPixelSize5, WindowSpacingControlHelper.AnchorViewTypeEnum.START);
        addSpacingControlUtil(dimensionPixelSize5, WindowSpacingControlHelper.AnchorViewTypeEnum.END);
        addSpacingControlUtil(this.mContext.getResources().getDimensionPixelSize(com.support.tips.R$dimen.coui_tooltips_navigation_margin), WindowSpacingControlHelper.AnchorViewTypeEnum.NAVIGATION);
        addSpacingControlUtil(this.mContext.getResources().getDimensionPixelSize(com.support.tips.R$dimen.coui_tooltips_toolbar_margin), WindowSpacingControlHelper.AnchorViewTypeEnum.TOOLBAR);
        this.mIndicatorEmbedDistance = this.mContext.getResources().getDimensionPixelSize(com.support.tips.R$dimen.coui_tooltips_indicator_embed_distance);
        this.mBubbleHorizontalPadding = this.mContext.getResources().getDimensionPixelSize(com.support.tips.R$dimen.coui_tooltips_bubble_horizontal_padding);
        this.mEdgeExtraDistance = this.mContext.getResources().getDimensionPixelSize(com.support.tips.R$dimen.coui_tooltips_edge_extra_distance);
    }

    @Override // com.coui.appcompat.poplist.COUIPopupWindow
    public void initPopupWindowBackground(Context context, TypedArray typedArray) {
        setBackgroundDrawable(new ColorDrawable(0));
    }

    public boolean isLayoutRtl(View view) {
        if (view.getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    public void refresh() {
        int i;
        int i2;
        int i3 = this.mBubbleStyle.getDefStyleParams()[0];
        int i4 = this.mBubbleStyle.getDefStyleParams()[1];
        if (this.mBubbleStyle instanceof COUIDefaultBubbleStyleImpl) {
            Context context = this.mContext;
            if (this.mMode == 0) {
                i = R$drawable.coui_blue_sharp_middle_arrow_up;
            } else {
                i = R$drawable.coui_white_sharp_middle_arrow_up;
            }
            this.mArrowUpDrawable = ContextCompat.getDrawable(context, i);
            Context context2 = this.mContext;
            if (this.mMode == 0) {
                i2 = R$drawable.coui_blue_sharp_edges_arrow_up_right;
            } else {
                i2 = R$drawable.coui_white_sharp_edges_arrow_up_right;
            }
            this.mArrowUpRightDrawable = ContextCompat.getDrawable(context2, i2);
        } else {
            this.mArrowUpDrawable = ContextCompat.getDrawable(this.mContext, R$drawable.coui_white_sharp_middle_arrow_up);
            this.mArrowUpRightDrawable = ContextCompat.getDrawable(this.mContext, R$drawable.coui_white_sharp_edges_arrow_up_right);
        }
        TypedArray obtainStyledAttributes = this.mContext.obtainStyledAttributes(null, R$styleable.COUIToolTips, i3, i4);
        int color = obtainStyledAttributes.getColor(R$styleable.COUIToolTips_couiToolTipsBackgroundColor, 0);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolTips_couiToolTipsPaddingStart, -1);
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolTips_couiToolTipsPaddingTop, -1);
        int dimensionPixelSize3 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolTips_couiToolTipsPaddingEnd, -1);
        int dimensionPixelSize4 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolTips_couiToolTipsPaddingBottom, -1);
        this.mArrowOverflow = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIToolTips_couiToolTipsArrowOverflowOffset, 0);
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(R$styleable.COUIToolTips_couiToolTipsContentTextColor);
        obtainStyledAttributes.recycle();
        setBackground(color, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
        this.mBubbleStyle.refreshBubbleStyle(colorStateList);
        setArrowViewDrawable();
    }

    public void refreshWhileLayoutChange() {
        Activity contextToActivity = UIUtil.contextToActivity(this.mContext);
        if (contextToActivity == null || (!contextToActivity.isFinishing() && !contextToActivity.isDestroyed())) {
            View view = this.mAnchor;
            if (view == null || !UIUtil.isInVisibleRect(view)) {
                dismissImmediately();
                COUILog.e(TAG, "mAnchor is now visible, so dismiss it.");
                return;
            }
            calculatePosition();
            Point point = this.mCoordsOnWindow;
            update(point.x, point.y, getWidth(), getHeight());
            return;
        }
        COUILog.e(TAG, "activity is not active when refreshWhileLayoutChange");
    }

    public void setArrowOverflow(int i) {
        this.mArrowOverflow = i;
    }

    public void setBackgroundColor(@ColorInt int i) {
        setBackgroundColor(ColorStateList.valueOf(i));
    }

    public void setContent(CharSequence charSequence) {
        this.mBubbleStyle.setContentText(charSequence);
    }

    @Deprecated
    public void setContentTextColor(@ColorInt int i) {
        setContentTextColor(ColorStateList.valueOf(i));
    }

    public void setDismissOnTouchOutside(boolean z) {
        if (z) {
            setTouchable(true);
            setFocusable(true);
            setOutsideTouchable(true);
        } else {
            setFocusable(false);
            setOutsideTouchable(false);
        }
        update();
    }

    public void setOnCloseIconClickListener(OnCloseIconClickListener onCloseIconClickListener) {
        this.mOnCloseIconClickListener = onCloseIconClickListener;
    }

    public void show(View view) {
        show(view, true);
    }

    public void showWithDirection(View view, int i) {
        showWithDirection(view, i, true);
    }

    @Deprecated
    public COUIToolTips(Window window, int i) {
        this(window.getContext(), i);
    }

    public void setBackgroundColor(ColorStateList colorStateList) {
        ViewGroup viewGroup = this.mMainPanel;
        if (viewGroup != null) {
            this.mMainPanel.setBackgroundColor(colorStateList.getColorForState(viewGroup.getDrawableState(), 0));
        }
        ImageView imageView = this.mArrowView;
        if (imageView != null) {
            Drawable background = imageView.getBackground();
            if ((background instanceof VectorDrawable) || (background instanceof BitmapDrawable)) {
                DrawableCompat.setTintList(DrawableCompat.wrap(background), colorStateList);
                this.mArrowView.invalidate();
            }
        }
    }

    public void setContent(View view) {
        this.mBubbleStyle.setContentView(view);
    }

    @Deprecated
    public void setContentTextColor(ColorStateList colorStateList) {
        this.mBubbleStyle.setContentTextColor(colorStateList);
    }

    public void show(View view, boolean z) {
        showWithDirection(view, 4, z);
    }

    public void showWithDirection(View view, int i, boolean z) {
        showWithDirection(view, i, z, 0, 0);
    }

    public COUIToolTips(Context context) {
        this(context, 0);
    }

    public void showWithDirection(View view, int i, boolean z, int i2, int i3) {
        showWithDirection(view, i, z, i2, i3, false);
    }

    public COUIToolTips(Context context, int i) {
        this(context, i, new COUIDefaultBubbleStyleImpl.Builder().build());
    }

    public void showWithDirection(View view, int i, boolean z, int i2, int i3, boolean z2) {
        if (!isShowing()) {
            if (this.mIfNeedResetTouchableToTrue) {
                setTouchable(true);
                update();
                this.mIfNeedResetTouchableToTrue = false;
            }
            WindowSpacingControlHelper.AnchorViewTypeEnum anchorViewTypeEnum = this.mWindowSpacingControlHelper.getAnchorViewTypeEnum(view);
            if (anchorViewTypeEnum == WindowSpacingControlHelper.AnchorViewTypeEnum.TOOLBAR) {
                this.mArrowOverflow = getAnchorViewSpacing(anchorViewTypeEnum);
            } else if (anchorViewTypeEnum == WindowSpacingControlHelper.AnchorViewTypeEnum.NAVIGATION) {
                this.mArrowOverflow = getAnchorViewSpacing(view, anchorViewTypeEnum);
            }
            this.mParent = view.getRootView();
            this.mHasIndicator = z;
            this.mIndicatorFollowContent = z2;
            this.mOffsetY = i3;
            this.mOffsetX = i2;
            this.mShowDirection = i;
            if (i == 32 || i == 64) {
                int i4 = 16;
                if (isLayoutRtl(view)) {
                    if (this.mShowDirection == 32) {
                        i4 = 8;
                    }
                    this.mShowDirection = i4;
                } else {
                    if (this.mShowDirection != 32) {
                        i4 = 8;
                    }
                    this.mShowDirection = i4;
                }
            } else if (i == 256) {
                this.mShowDirection = 4;
            }
            this.mAnchor = view;
            try {
                showToolTips();
            } catch (Exception e) {
                df1.a(e, new StringBuilder("showToolTips fail,e:"), TAG);
            }
            this.mContentContainer.removeCallbacks(this.mCheckAnimateExit);
        }
    }

    public COUIToolTips(Context context, COUIIBubbleStyle cOUIIBubbleStyle) {
        this(context, 0, cOUIIBubbleStyle);
    }

    public COUIToolTips(Context context, int i, COUIIBubbleStyle cOUIIBubbleStyle) {
        super(context);
        this.mTmpCoords = new int[2];
        this.mCoordsOnWindow = new Point();
        this.mIfNeedResetTouchableToTrue = false;
        this.mToolTipsScaleProperty = new FloatPropertyCompat<Float>("toolTipsScaleProperty") { // from class: com.coui.appcompat.tooltips.COUIToolTips.1
            public float getValue(Float f) {
                return COUIToolTips.this.mToolTipsAnimationScaleProgress;
            }

            public void setValue(Float f, float f2) {
                COUIToolTips.this.setToolTipsScaleProgress(f2);
            }
        };
        this.mToolTipsAlphaProperty = new FloatPropertyCompat<Float>("toolTipsAlphaProperty") { // from class: com.coui.appcompat.tooltips.COUIToolTips.2
            public float getValue(Float f) {
                return COUIToolTips.this.mToolTipsAnimationAlphaProgress;
            }

            public void setValue(Float f, float f2) {
                COUIToolTips.this.setToolTipsAlphaProgress(f2);
            }
        };
        this.mViewPortOnScreen = new Rect();
        this.mArrowDirection = 2;
        this.mShowDirection = 4;
        this.mWindowLocationOnScreen = new int[2];
        this.mArrowType = -1;
        this.mToolTipsAnimationScaleProgress = 0.0f;
        this.mToolTipsAnimationAlphaProgress = 0.0f;
        this.mOnLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.coui.appcompat.tooltips.COUIToolTips.3
            /* access modifiers changed from: private */
            public /* synthetic */ void lambda$onLayoutChange$0() {
                try {
                    if (COUIToolTips.this.mParent != null) {
                        COUIToolTips.this.refreshWhileLayoutChange();
                    } else {
                        COUILog.e(COUIToolTips.TAG, "onLayoutChange post mParent == null!");
                    }
                } catch (Exception e) {
                    while (true) {
                        df1.a(e, new StringBuilder("refreshWhileLayoutChange fail,e:"), COUIToolTips.TAG);
                        return;
                    }
                }
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                Rect rect = new Rect(i2, i3, i4, i5);
                Rect rect2 = new Rect(i6, i7, i8, i9);
                if (COUIToolTips.this.isShowing() && !rect.equals(rect2) && COUIToolTips.this.mAnchor != null) {
                    view.post(new a(this));
                }
            }
        };
        this.mOnPopupWindowDismissListener = new PopupWindow.OnDismissListener() { // from class: com.coui.appcompat.tooltips.COUIToolTips.4
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                COUIToolTips.this.mContentContainer.removeAllViews();
            }
        };
        this.mAction = new IToolTipsAction() { // from class: com.coui.appcompat.tooltips.COUIToolTips.5
            @Override // com.coui.appcompat.tooltips.IToolTipsAction
            public void onCloseClick() {
                COUIToolTips.this.dismiss();
                if (COUIToolTips.this.mOnCloseIconClickListener != null) {
                    COUIToolTips.this.mOnCloseIconClickListener.onCloseIconClick();
                }
            }
        };
        this.mCheckAnimateExit = new Runnable() { // from class: com.coui.appcompat.tooltips.COUIToolTips.6
            @Override // java.lang.Runnable
            public void run() {
                if (COUIToolTips.this.mIsDismissing) {
                    COUIToolTips.this.dismissPopupWindow();
                    COUIToolTips.this.mIsDismissing = false;
                }
            }
        };
        this.mContext = context;
        this.mBubbleStyle = cOUIIBubbleStyle;
        cOUIIBubbleStyle.setToolTipsAction(this.mAction, context, i);
        init(i);
    }

    @Deprecated
    public void setDelay(int i) {
    }
}
