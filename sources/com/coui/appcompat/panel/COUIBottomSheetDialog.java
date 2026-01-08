package com.coui.appcompat.panel;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.core.math.MathUtils;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.panel.COUIBottomSheetBehavior;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.appcompat.version.COUIVersionUtil;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.oplus.aiunit.vision.ci5;
import com.oplus.aiunit.vision.f4l;
import com.oplus.aiunit.vision.h4l;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.t4l;
import com.oplus.aiunit.vision.u4l;
import com.oplus.aiunit.vision.zr2;
import com.oplus.dynamicframerate.AnimationVelocityCalculator;
import com.oplus.dynamicframerate.DynamicFrameRateManager;
import com.oplus.wrapper.view.ViewTreeObserver;
import com.support.dialog.R$dimen;
import com.support.panel.R$attr;
import com.support.panel.R$bool;
import com.support.panel.R$color;
import com.support.panel.R$drawable;
import com.support.panel.R$id;
import com.support.panel.R$layout;
import com.support.panel.R$style;
import com.support.panel.R$styleable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;

/* loaded from: classes5.dex */
public class COUIBottomSheetDialog extends BottomSheetDialog implements DynamicAnimation.OnAnimationUpdateListener, DynamicAnimation.OnAnimationEndListener {
    private static final float ALPHA_OPAQUE = 1.0f;
    private static final float ALPHA_TRANSPARENT = 0.0f;
    private static final int ANIMATION_TYPE_DIALOG_ALPHA = 8;
    public static final int ANIMATION_TYPE_ID = 10101;
    private static final int ANIMATION_TYPE_OUTSIDE_ALPHA = 2;
    private static final int ANIMATION_TYPE_SCALE = 4;
    private static final int ANIMATION_TYPE_TRANSLATION = 1;
    private static final float DEFAULT_ALPHA_HIDE_SPRING_RESPONSE = 0.25f;
    private static final float DEFAULT_ALPHA_HIDING_ANIMATOR_DURATION = 183.0f;
    private static final float DEFAULT_ALPHA_SHOW_SPRING_RESPONSE = 0.25f;
    private static final float DEFAULT_CENTER_HIDE_SPRING_RESPONSE = 0.25f;
    private static final float DEFAULT_CENTER_SHOW_SPRING_RESPONSE = 0.25f;
    private static final float DEFAULT_MINIMUM_VISIBLE_CHANGE_DISMISS = 10.0f;
    private static final float DEFAULT_MINIMUM_VISIBLE_CHANGE_SHOW = 1.0f;
    private static final int DEFAULT_MOVE_PX = 1;
    private static final float DEFAULT_SPRING_DAMPING_RATIO = 0.7f;
    private static final int DEFAULT_SPRING_FACTOR = 10000;
    private static final float DEFAULT_SPRING_STIFFNESS = 200.0f;
    private static final float DEFAULT_TRANSLATE_HIDING_ANIMATOR_DURATION = 333.0f;
    private static final float DEFAULT_TRANSLATION_HIDE_SPRING_RESPONSE_LARGE = 0.4f;
    private static final float DEFAULT_TRANSLATION_HIDE_SPRING_RESPONSE_SMALL = 0.25f;
    private static final float DEFAULT_TRANSLATION_SHOW_SPRING_RESPONSE_LARGE = 0.45f;
    private static final float DEFAULT_TRANSLATION_SHOW_SPRING_RESPONSE_SMALL = 0.25f;
    private static final float DEFAULT_TRANSLATION_SPRING_BOUNCE = 0.0f;
    private static final float DIALOG_SHOW_SCALE_DELTA = 0.2f;
    private static final float DIALOG_SHOW_SCALE_START = 0.8f;
    private static final Interpolator DISMISS_ALPHA_ANIM_INTERPOLATOR;
    private static final float ELEVATION_VALUE = 24.0f;
    private static final int FINAL_POSITION = 100;
    private static final float FIRST_TIER_ALPHA = 0.75f;
    private static final float FLOAT_ONE = 1.0f;
    private static final float FLOAT_POINT_FIVE = 0.5f;
    private static final int HUNDRED = 100;
    private static final int INT_TWO = 2;
    private static final float MAX_ALPHA = 255.0f;
    private static final long NAV_COLOR_ANIM_DURATION = 200;
    private static final float NO_ELEVATION_VALUE = 0.0f;
    private static final float PHYSICS_UNSET = Float.MIN_VALUE;
    private static final float PULL_UP_FRICTION = 0.8f;
    private static final int PULL_UP_REBOUND_BOUNCINESS = 6;
    private static final int PULL_UP_REBOUND_SPEED = 42;
    private static final int SDK_SUB_VERSION_FOR_COMPUTE = 10;
    private static final int SDK_SUB_VERSION_FOR_FRAME_RATE = 10;
    private static final int SDK_VERSION_FOR_COMPUTE = 34;
    private static final float SECOND_TIER_ALPHA = 0.5f;
    private static final float SHOW_HEIGHT_ANIM_DURATION_IN_TINY_SCREEN = 167.0f;
    private static final Interpolator SHOW_HEIGHT_ANIM_INTERPOLATOR;
    private static final String STATE_FOCUS_CHANGES = "state_focus_changes";
    private static final float THIRD_TIER_ALPHA = 0.25f;
    private static final double THREE_POINT_EIGHT = 3.8d;
    private static final double TWENTY = 20.0d;
    private static final int UNSET_SIZE = -1;
    private static final double ZERO = 0.0d;
    protected boolean isLargeScreenLimitMaxSize;
    private int mADFRFeatureType;
    private WeakReference<Activity> mActivityWeakReference;
    private ViewGroup mAdjustLayout;
    private boolean mAdjustResizeEnable;
    private COUIPanelAdjustResizeHelper mAdjustResizeHelper;
    private COUISpringAnimation mAlphaSpringAnimation;
    private COUIDynamicAnimation.OnAnimationEndListener mAlphaSpringEndListener;
    private COUIDynamicAnimation.OnAnimationUpdateListener mAlphaSpringUpdateListener;
    private View mAnchorView;
    private int mAnimationFlag;
    private OnAnimationListener mAnimationListener;
    private float mAppearDampingRatio;
    private SpringAnimation mAppearSpringAnim;
    private SpringForce mAppearSpringForce;
    private float mAppearStiffness;
    private WindowInsets mApplyWindowInsets;
    private BottomSheetDialogAnimatorListener mBottomSheetDialogAnimatorListener;
    private boolean mCanPerformHapticFeedback;
    private boolean mCanPullUp;
    private boolean mCancelable;
    private boolean mCanceledOnTouchOutside;
    private int mColorMask;
    private ComponentCallbacks mComponentCallbacks;
    private Configuration mConfiguration;
    private IgnoreWindowInsetsFrameLayout mContainerFrameLayout;
    private View mContentView;
    private View mCoordinatorLayout;
    protected int mCoordinatorLayoutMinInsetsTop;
    private int mCoordinatorLayoutPaddingExtra;
    private boolean mCouiPanelEdgeToEdgeEnable;
    private float mCurrentOutSideAlphaStateHidden;
    private float mCurrentOutsideAlpha;
    private float mCurrentParentViewTranslationY;
    private int mCurrentSpringTotalOffset;
    private int mDefaultPaddingBottom;
    private COUIPanelPercentFrameLayout mDesignBottomSheetFrameLayout;
    private DialogOffsetListener mDialogOffsetListener;
    private f4l mDisableFastCloseFeedbackSpring;
    private boolean mDisableSubExpand;
    protected COUIPanelContentLayout mDraggableConstraintLayout;
    private float mEndValueOfTranslateAnimation;
    private View mFeedBackView;
    @ColorInt
    @Deprecated
    private int mFinalNavColorAfterDismiss;
    private boolean mFirstShowCollapsed;
    private Boolean mFocusChange;
    private boolean mFrameRate;
    private boolean mGlobalDrag;
    private GradientDrawable mGradientDrawable;
    private boolean mHandleViewHasPressAnim;
    private int mHideDragViewHeight;
    private InputMethodManager mInputMethodManager;
    private boolean mIsAnimationInFirst;
    private boolean mIsAppearSpringAnimStared;
    private boolean mIsDraggable;
    private boolean mIsEntering;
    @Deprecated
    private boolean mIsExecuteNavColorAnimAfterDismiss;
    private boolean mIsExecutingDismissAnim;
    private boolean mIsFullScreenInTinyScreen;
    private boolean mIsGestureNavigation;
    private boolean mIsHandlePanel;
    private boolean mIsInTinyScreen;
    private boolean mIsInWindowFloatingMode;
    private boolean mIsInterruptingAnim;
    private boolean mIsNeedOutsideViewAnim;
    private boolean mIsNeedShowKeyboard;
    private boolean mIsShowInDialogFragment;
    private boolean mIsShowInMaxHeight;
    private boolean mIsVSdk;
    private int mNavColor;
    private View mNavigationCustomView;
    private ViewTreeObserver.OnComputeInternalInsetsListener mOSDKComputeListener;
    private ViewTreeObserver mOSDKViewTreeObserver;
    private View.OnAttachStateChangeListener mOnAttatchStateChangeListener;
    private OnBackInvokedCallback mOnBackInvokedCallback;
    private OnBackInvokedLocalListener mOnBackInvokedLocalListener;
    private ViewTreeObserver.OnPreDrawListener mOnPreDrawListener;
    private int mOriginWidth;
    private View.OnTouchListener mOutSideViewTouchListener;
    private View mOutsideView;
    private float mOutsideViewBackgroundAlpha;
    private Drawable mPanelBackground;
    @ColorInt
    private int mPanelBackgroundTintColor;
    private COUIPanelBarView mPanelBarView;
    private Drawable mPanelDragViewDrawable;
    @ColorInt
    private int mPanelDragViewDrawableTintColor;
    private int mPanelHeight;
    private int mPanelPaddingBottom;
    private COUIPanelPullUpListener mPanelPullUpListener;
    private f4l mPanelSpringBackAnim;
    private AnimatorSet mPanelViewTranslationAnimationSet;
    private int mPanelWidth;
    private int mParentViewPaddingBottom;
    private int mPeekHeight;
    private float mPhysicsDampingRatio;
    private float mPhysicsFrequency;
    private int mPreferWidth;
    private WindowInsets mProgressWindowInsets;
    private int mPullUpMaxOffset;
    private COUIBottomSheetBehavior.PullUpToDismissPanelListener mPullUpToDismissPanelListener;
    private View mPulledUpView;
    private boolean mRegisterConfigurationChangeCallBack;
    private boolean mShouldRegisterWindowInsetsListener;
    private boolean mSkipCollapsed;
    private int mSnapStartBottom;
    private COUISpringForce mSpringForceAlpha;
    private COUISpringForce mSpringForceTranslationAndScale;
    private float mStartValueOfTranslateAnimation;
    private int mStatusBarHeight;
    private boolean mSupportExitBlockingAnimation;
    private final Rect mTemtRect;
    private float mTranslateHidingDuration;
    private COUIDynamicAnimation.OnAnimationEndListener mTranslationAndScaleEndListener;
    private COUISpringAnimation mTranslationAndScaleSpringAnimation;
    private COUIDynamicAnimation.OnAnimationUpdateListener mTranslationAndScaleUpdateListener;
    private boolean mWindowInsetsAnimEnable;
    private int mWindowInsetsLeft;
    private View.OnApplyWindowInsetsListener mWindowInsetsListener;
    private int mWindowInsetsTop;
    private static final Interpolator OUTSIDE_ALPHA_ANIM_INTERPOLATOR = new COUIEaseInterpolator();
    private static final String TAG = "COUIBottomSheetDialog";
    private static final boolean DEBUG = Log.isLoggable(TAG, 3);

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes5.dex */
    public @interface AnimationType {
    }

    /* loaded from: classes5.dex */
    public interface BottomSheetDialogAnimatorListener {
        void onBottomSheetDialogCollapsed();

        void onBottomSheetDialogExpanded();
    }

    /* loaded from: classes5.dex */
    public interface DialogOffsetListener {
        void onDialogOffsetChanged(float f);
    }

    /* loaded from: classes5.dex */
    public interface OnBackInvokedLocalListener {
        void onBackInvokedLocal();
    }

    static {
        COUIInEaseInterpolator cOUIInEaseInterpolator = new COUIInEaseInterpolator();
        SHOW_HEIGHT_ANIM_INTERPOLATOR = cOUIInEaseInterpolator;
        DISMISS_ALPHA_ANIM_INTERPOLATOR = cOUIInEaseInterpolator;
    }

    public COUIBottomSheetDialog(@NonNull Context context) {
        this(context, 0);
    }

    private void addAnimationFlag(int i) {
        this.mAnimationFlag = i | this.mAnimationFlag;
    }

    /* access modifiers changed from: private */
    public void addOSDKViewTreeObserver() {
        if (this.mOSDKViewTreeObserver == null) {
            com.oplus.wrapper.view.ViewTreeObserver viewTreeObserver = new com.oplus.wrapper.view.ViewTreeObserver(this.mOutsideView.getViewTreeObserver());
            this.mOSDKViewTreeObserver = viewTreeObserver;
            viewTreeObserver.addOnComputeInternalInsetsListener(this.mOSDKComputeListener);
        }
    }

    /* access modifiers changed from: private */
    public void adjustResize(final WindowInsets windowInsets, final ViewGroup viewGroup) {
        if (viewGroup == null || !viewGroup.isLayoutRequested()) {
            getAdjustResizeHelper().adjustResize(getContext(), viewGroup, windowInsets, this.mCoordinatorLayout, getFocusChange());
        } else {
            viewGroup.post(new Runnable() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.9
                @Override // java.lang.Runnable
                public void run() {
                    COUIBottomSheetDialog.this.adjustResize(windowInsets, viewGroup);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void animationEnd() {
        if (this.mDesignBottomSheetFrameLayout != null) {
            if (!isFollowHand() && !isFadeInCenter()) {
                this.mDesignBottomSheetFrameLayout.setTranslationY(this.mCurrentParentViewTranslationY);
            }
            if (getBehavior() != null && getBehavior().getState() == 3 && this.mCanPerformHapticFeedback) {
                this.mDesignBottomSheetFrameLayout.performHapticFeedback(14);
            }
        }
        OnAnimationListener onAnimationListener = this.mAnimationListener;
        if (onAnimationListener != null) {
            onAnimationListener.onShowAnimationEnd();
        }
        if (isFollowHand()) {
            haveEnoughSpace();
        }
    }

    /* access modifiers changed from: private */
    public void animationStart() {
        if (getBehavior() != null && getBehavior().getState() == 5) {
            ((COUIBottomSheetBehavior) getBehavior()).setPanelState(3);
        }
        OnAnimationListener onAnimationListener = this.mAnimationListener;
        if (onAnimationListener != null) {
            onAnimationListener.onShowAnimationStart();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x00ee  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int[] calculateFinalLocationOnScreen(@androidx.annotation.NonNull android.view.View r17) {
        /*
        // Method dump skipped, instructions count: 312
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.panel.COUIBottomSheetDialog.calculateFinalLocationOnScreen(android.view.View):int[]");
    }

    private void cancelAnim(Animator animator) {
        if (animator != null && animator.isRunning()) {
            animator.end();
        }
    }

    private void checkInitState() {
        if (this.mContainerFrameLayout == null) {
            throw new IllegalArgumentException("container can not be null");
        } else if (this.mCoordinatorLayout == null) {
            throw new IllegalArgumentException("coordinator can not be null");
        } else if (this.mOutsideView == null) {
            throw new IllegalArgumentException("panel_outside can not be null");
        } else if (this.mDesignBottomSheetFrameLayout == null) {
            throw new IllegalArgumentException("design_bottom_sheet can not be null");
        }
    }

    private ValueAnimator createNavigationColorAnimation(@ColorInt int i) {
        if (COUINavigationBarUtil.isNavigationBarShow(getContext()) && getWindow() != null) {
            final Window window = getWindow();
            int navigationBarColor = window.getNavigationBarColor();
            if (Color.alpha(i) == 0) {
                i = Color.argb(1, Color.red(i), Color.green(i), Color.blue(i));
            }
            if (navigationBarColor != i) {
                ValueAnimator ofObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(navigationBarColor), Integer.valueOf(i));
                ofObject.setDuration(NAV_COLOR_ANIM_DURATION);
                ofObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.23
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        window.setNavigationBarColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                    }
                });
                return ofObject;
            }
        }
        return null;
    }

    private ValueAnimator createOutsideAlphaAnimation(final boolean z, float f, PathInterpolator pathInterpolator) {
        final float f2;
        final float f3 = this.mCurrentOutsideAlpha;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        if (f3 == f2) {
            COUILog.w(TAG, "StartAlphaValue == endAlphaValue, No need to perform transparency animation anymore");
            return null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
        ofFloat.setDuration((long) f);
        ofFloat.setInterpolator(pathInterpolator);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.21
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float f4;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f5 = f3;
                float f6 = f2;
                if (f5 != f6) {
                    f4 = (floatValue - f5) / (f6 - f5);
                } else {
                    f4 = 0.0f;
                }
                COUIBottomSheetDialog.this.outsideAlphaChange(f4, z);
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.22
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout != null && COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getAlpha() == 0.0f) {
                    COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.setAlpha(1.0f);
                }
                COUIBottomSheetDialog.this.mIsNeedShowKeyboard = false;
            }
        });
        return ofFloat;
    }

    @NonNull
    private void createPanelConstraintLayout() {
        int i;
        LayoutInflater layoutInflater = getLayoutInflater();
        if (this.mIsInTinyScreen) {
            i = R$layout.coui_panel_view_layout_tiny;
        } else {
            i = R$layout.coui_panel_view_layout;
        }
        COUIPanelContentLayout cOUIPanelContentLayout = (COUIPanelContentLayout) layoutInflater.inflate(i, (ViewGroup) null);
        Drawable drawable = this.mPanelDragViewDrawable;
        if (drawable != null) {
            drawable.setTint(this.mPanelDragViewDrawableTintColor);
            cOUIPanelContentLayout.setDragViewDrawable(this.mPanelDragViewDrawable);
        }
        boolean z = true;
        if (this.mHandleViewHasPressAnim) {
            cOUIPanelContentLayout.setDragViewPressAnim(true);
        }
        WindowInsets windowInsets = this.mApplyWindowInsets;
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout == null || cOUIPanelPercentFrameLayout.getRatio() != 1.0f) {
            z = false;
        }
        cOUIPanelContentLayout.setNavigationMargin(null, windowInsets, z, this.mCouiPanelEdgeToEdgeEnable);
        this.mDraggableConstraintLayout = cOUIPanelContentLayout;
        if (!this.mIsHandlePanel) {
            hideDragView();
        }
    }

    private ValueAnimator createPanelTranslateAnimation(float f, float f2, float f3, PathInterpolator pathInterpolator) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.setDuration((long) f3);
        ofFloat.setInterpolator(pathInterpolator);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.16
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUIBottomSheetDialog.this.translateUpdate(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        setFrameRate(ofFloat);
        return ofFloat;
    }

    /* access modifiers changed from: private */
    public void dismissWithAlphaAnim() {
        this.mIsEntering = false;
        AnonymousClass11 r0 = new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.11
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                COUIBottomSheetDialog.this.mIsExecutingDismissAnim = false;
                COUIBottomSheetDialog.this.mCurrentOutSideAlphaStateHidden = 0.0f;
                super.onAnimationCancel(animator);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (COUIBottomSheetDialog.this.mBottomSheetDialogAnimatorListener != null) {
                    COUIBottomSheetDialog.this.mBottomSheetDialogAnimatorListener.onBottomSheetDialogCollapsed();
                }
                COUIBottomSheetDialog.this.mIsExecutingDismissAnim = false;
                COUIBottomSheetDialog.this.mCurrentOutSideAlphaStateHidden = 0.0f;
                COUIBottomSheetDialog.this.superDismiss();
                COUIBottomSheetDialog.this.releaseBehaviorPullUpListener();
                COUIBottomSheetDialog.this.releasePullUpToDismissPanelListener();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUIBottomSheetDialog.this.mIsExecutingDismissAnim = true;
                if (COUIBottomSheetDialog.this.mAnimationListener != null) {
                    COUIBottomSheetDialog.this.mAnimationListener.onDismissAnimationStart();
                }
                super.onAnimationStart(animator);
            }
        };
        stopCurrentRunningViewTranslationAnim();
        this.mCurrentOutSideAlphaStateHidden = this.mCurrentOutsideAlpha;
        resetAnimationFlag();
        addAnimationFlag(2);
        doAlphaSpringAnimaion(r0);
    }

    private void dismissWithInterruptibleAnim() {
        doParentViewTranslationHidingAnim(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.10
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                COUIBottomSheetDialog.this.mIsExecutingDismissAnim = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (COUIBottomSheetDialog.this.mBottomSheetDialogAnimatorListener != null) {
                    COUIBottomSheetDialog.this.mBottomSheetDialogAnimatorListener.onBottomSheetDialogCollapsed();
                }
                COUIBottomSheetDialog.this.mIsExecutingDismissAnim = false;
                COUIBottomSheetDialog.this.superDismiss();
                COUIBottomSheetDialog.this.releaseBehaviorPullUpListener();
                COUIBottomSheetDialog.this.releasePullUpToDismissPanelListener();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                COUIBottomSheetDialog.this.mIsExecutingDismissAnim = true;
                if (COUIBottomSheetDialog.this.mAnimationListener != null) {
                    COUIBottomSheetDialog.this.mAnimationListener.onDismissAnimationStart();
                }
            }
        });
    }

    private void doAlphaSpringAnimaion(final Animator.AnimatorListener animatorListener) {
        if (this.mAlphaSpringAnimation == null) {
            this.mAlphaSpringAnimation = new COUISpringAnimation(new FloatValueHolder());
            COUISpringForce cOUISpringForce = new COUISpringForce();
            this.mSpringForceAlpha = cOUISpringForce;
            cOUISpringForce.setBounce(0.0f);
            this.mAlphaSpringAnimation.setSpring(this.mSpringForceAlpha);
        }
        if (hasAnimationFlag(2)) {
            if (!isFadeInCenter()) {
                this.mSpringForceAlpha.setResponse(getTranslationResponse());
            } else if (this.mIsEntering) {
                this.mSpringForceAlpha.setResponse(0.25f);
            } else {
                this.mSpringForceAlpha.setResponse(0.25f);
            }
        }
        if (animatorListener != null) {
            this.mAlphaSpringAnimation.removeEndListener(this.mAlphaSpringEndListener);
            AnonymousClass14 r0 = new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.14
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
                public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                    if (z) {
                        animatorListener.onAnimationCancel(null);
                    } else {
                        animatorListener.onAnimationEnd(null);
                    }
                    COUIBottomSheetDialog.this.mAlphaSpringAnimation.removeEndListener(COUIBottomSheetDialog.this.mAlphaSpringEndListener);
                    COUIBottomSheetDialog.this.mAlphaSpringAnimation.removeUpdateListener(COUIBottomSheetDialog.this.mAlphaSpringUpdateListener);
                }
            };
            this.mAlphaSpringEndListener = r0;
            this.mAlphaSpringAnimation.addEndListener(r0);
            animatorListener.onAnimationStart(null);
        }
        this.mAlphaSpringAnimation.removeUpdateListener(this.mAlphaSpringUpdateListener);
        AnonymousClass15 r3 = new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.15
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
            public void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                float f3;
                if (COUIBottomSheetDialog.this.mEndValueOfTranslateAnimation != COUIBottomSheetDialog.this.mStartValueOfTranslateAnimation) {
                    f3 = (f - COUIBottomSheetDialog.this.mStartValueOfTranslateAnimation) / (COUIBottomSheetDialog.this.mEndValueOfTranslateAnimation - COUIBottomSheetDialog.this.mStartValueOfTranslateAnimation);
                } else {
                    f3 = 0.0f;
                }
                if (COUIBottomSheetDialog.this.hasAnimationFlag(2)) {
                    COUIBottomSheetDialog cOUIBottomSheetDialog = COUIBottomSheetDialog.this;
                    cOUIBottomSheetDialog.outsideAlphaChange(f3, cOUIBottomSheetDialog.mIsEntering);
                }
                if (COUIBottomSheetDialog.this.hasAnimationFlag(8) && COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout != null) {
                    COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout;
                    if (!COUIBottomSheetDialog.this.mIsEntering) {
                        f3 = Math.max(0.0f, 1.0f - f3);
                    }
                    cOUIPanelPercentFrameLayout.setAlpha(f3);
                }
            }
        };
        this.mAlphaSpringUpdateListener = r3;
        this.mAlphaSpringAnimation.addUpdateListener(r3);
        this.mAlphaSpringAnimation.setStartValue(this.mStartValueOfTranslateAnimation);
        this.mAlphaSpringAnimation.animateToFinalPosition(this.mEndValueOfTranslateAnimation);
    }

    private void doFeedbackAnimation(View view) {
        if (view != null) {
            if (this.mDisableFastCloseFeedbackSpring == null || this.mFeedBackView != view) {
                this.mFeedBackView = view;
                f4l b = u4l.e().b();
                this.mDisableFastCloseFeedbackSpring = b;
                b.f(h4l.a(THREE_POINT_EIGHT, TWENTY));
                this.mDisableFastCloseFeedbackSpring.a(new t4l() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.24
                    @Override // com.oplus.aiunit.vision.t4l
                    public void onSpringUpdate(f4l f4l) {
                        if (COUIBottomSheetDialog.this.mDisableFastCloseFeedbackSpring != null && COUIBottomSheetDialog.this.mFeedBackView != null) {
                            int i = (int) f4l.c.f3991a;
                            if (i >= 100) {
                                COUIBottomSheetDialog.this.mDisableFastCloseFeedbackSpring.e(0.0d);
                            }
                            COUIBottomSheetDialog.this.mFeedBackView.setTranslationY((float) i);
                        }
                    }

                    @Override // com.oplus.aiunit.vision.t4l
                    public void onSpringActivate(f4l f4l) {
                    }

                    @Override // com.oplus.aiunit.vision.t4l
                    public void onSpringAtRest(f4l f4l) {
                    }

                    @Override // com.oplus.aiunit.vision.t4l
                    public void onSpringEndStateChange(f4l f4l) {
                    }
                });
            }
            this.mDisableFastCloseFeedbackSpring.e(100.0d);
        }
    }

    private void doParentViewTranslationHidingAnim(Animator.AnimatorListener animatorListener) {
        if (reversalAnimation(animatorListener, false)) {
            this.mIsExecutingDismissAnim = true;
            return;
        }
        this.mIsEntering = false;
        stopCurrentRunningViewTranslationAnim();
        resetAnimationFlag();
        if (getDialogMaxHeight() == 0) {
            Log.d(TAG, "doParentViewTranslationHidingAnim return directly for dialogMaxHeight is 0, but call superDismiss");
            superDismiss();
            return;
        }
        this.mPanelViewTranslationAnimationSet = new AnimatorSet();
        if (this.mIsInTinyScreen) {
            startReleaseAnimInTinyScreen(this.mStartValueOfTranslateAnimation, this.mEndValueOfTranslateAnimation, this.mTranslateHidingDuration, animatorListener);
            return;
        }
        if (isFollowHand()) {
            setDefaultSpringStartEndValue();
            if (this.mDesignBottomSheetFrameLayout.getAlpha() != 1.0f) {
                this.mDesignBottomSheetFrameLayout.setAlpha(1.0f);
            }
            if (haveEnoughSpace()) {
                addAnimationFlag(8);
            } else {
                addAnimationFlag(8);
                addAnimationFlag(2);
            }
        } else if (isFadeInCenter()) {
            addAnimationFlag(4);
            addAnimationFlag(2);
            addAnimationFlag(8);
            setDefaultSpringStartEndValue();
        } else {
            addAnimationFlag(1);
            addAnimationFlag(2);
            this.mStartValueOfTranslateAnimation = (float) ((int) this.mCurrentParentViewTranslationY);
            this.mEndValueOfTranslateAnimation = (float) getTranslationDistance();
        }
        this.mIsAnimationInFirst = false;
        doTranslationAndScaleSpringAnimaion(animatorListener);
        doAlphaSpringAnimaion(null);
    }

    /* access modifiers changed from: private */
    public void doParentViewTranslationShowingAnim(int i, Animator.AnimatorListener animatorListener) {
        if (reversalAnimation(animatorListener, true)) {
            this.mIsExecutingDismissAnim = false;
            return;
        }
        stopCurrentRunningViewTranslationAnim();
        resetAnimationFlag();
        if (getDialogMaxHeight() == 0) {
            Log.d(TAG, "doParentViewTranslationShowingAnim return directly for dialogMaxHeight is 0");
            return;
        }
        this.mIsEntering = true;
        getContentViewHeightWithMargins();
        this.mPanelViewTranslationAnimationSet = new AnimatorSet();
        if (this.mIsInTinyScreen) {
            startShowingAnimInTinyScreen(i, animatorListener);
            return;
        }
        if (isFollowHand()) {
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
            if (!(cOUIPanelPercentFrameLayout == null || cOUIPanelPercentFrameLayout.getAlpha() == 0.0f)) {
                this.mDesignBottomSheetFrameLayout.setAlpha(0.0f);
                this.mDesignBottomSheetFrameLayout.setScaleX(0.8f);
                this.mDesignBottomSheetFrameLayout.setScaleY(0.8f);
            }
            setDefaultSpringStartEndValue();
            if (haveEnoughSpace()) {
                offsetViewTo();
                addAnimationFlag(8);
                addAnimationFlag(4);
            } else {
                updateBottomSheetCenterVertical();
                addAnimationFlag(8);
                addAnimationFlag(4);
                addAnimationFlag(2);
            }
        } else if (isFadeInCenter()) {
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout2 = this.mDesignBottomSheetFrameLayout;
            if (cOUIPanelPercentFrameLayout2 != null) {
                cOUIPanelPercentFrameLayout2.setAlpha(0.0f);
                this.mDesignBottomSheetFrameLayout.setScaleX(0.8f);
                this.mDesignBottomSheetFrameLayout.setScaleY(0.8f);
            }
            addAnimationFlag(4);
            addAnimationFlag(2);
            addAnimationFlag(8);
            setDefaultSpringStartEndValue();
        } else {
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout3 = this.mDesignBottomSheetFrameLayout;
            if (cOUIPanelPercentFrameLayout3 != null) {
                cOUIPanelPercentFrameLayout3.setAlpha(1.0f);
                this.mDesignBottomSheetFrameLayout.setScaleX(1.0f);
                this.mDesignBottomSheetFrameLayout.setScaleY(1.0f);
            }
            addAnimationFlag(1);
            addAnimationFlag(2);
            this.mStartValueOfTranslateAnimation = (float) getTranslationDistance();
            this.mEndValueOfTranslateAnimation = 0.0f;
        }
        this.mIsAnimationInFirst = true;
        doTranslationAndScaleSpringAnimaion(animatorListener);
        doAlphaSpringAnimaion(null);
    }

    /* access modifiers changed from: private */
    public void doSpringBackReboundAnim(final int i) {
        f4l b = u4l.e().b();
        this.mPanelSpringBackAnim = b;
        b.f(h4l.a(6.0d, 42.0d));
        this.mCurrentSpringTotalOffset = 0;
        this.mPanelSpringBackAnim.a(new t4l() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.28
            @Override // com.oplus.aiunit.vision.t4l
            public void onSpringAtRest(f4l f4l) {
                if ((COUIBottomSheetDialog.this.getBehavior() instanceof COUIBottomSheetBehavior) && COUIBottomSheetDialog.this.mPulledUpView != null) {
                    COUIBottomSheetDialog.this.mParentViewPaddingBottom = 0;
                    COUIBottomSheetDialog.this.setPulledUpViewPaddingBottom(0);
                    ((COUIBottomSheetBehavior) COUIBottomSheetDialog.this.getBehavior()).setStateInternal(3);
                }
                COUIBottomSheetDialog.this.setCanPullUp(true);
            }

            @Override // com.oplus.aiunit.vision.t4l
            public void onSpringUpdate(f4l f4l) {
                if (COUIBottomSheetDialog.this.mPanelSpringBackAnim != null && COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout != null) {
                    boolean z = f4l.g;
                    f4l.a aVar = f4l.c;
                    if (!z || aVar.b != 0.0d) {
                        int i2 = (int) aVar.f3991a;
                        COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.offsetTopAndBottom(i2 - COUIBottomSheetDialog.this.mCurrentSpringTotalOffset);
                        COUIBottomSheetDialog.this.mCurrentSpringTotalOffset = i2;
                        COUIBottomSheetDialog.this.setPulledUpViewPaddingBottom(i - i2);
                        return;
                    }
                    COUIBottomSheetDialog.this.mPanelSpringBackAnim.c();
                }
            }

            @Override // com.oplus.aiunit.vision.t4l
            public void onSpringActivate(f4l f4l) {
            }

            @Override // com.oplus.aiunit.vision.t4l
            public void onSpringEndStateChange(f4l f4l) {
            }
        });
        this.mPanelSpringBackAnim.e((double) i);
    }

    private void doTranslationAndScaleSpringAnimaion(final Animator.AnimatorListener animatorListener) {
        float f;
        initTranslationAndScaleSpringAnimation();
        if (hasAnimationFlag(1)) {
            this.mSpringForceTranslationAndScale.setResponse(getTranslationResponse());
        } else if (hasAnimationFlag(4)) {
            if (this.mIsEntering) {
                this.mSpringForceTranslationAndScale.setResponse(0.25f);
            } else {
                this.mSpringForceTranslationAndScale.setResponse(0.25f);
            }
        }
        this.mTranslationAndScaleSpringAnimation.removeEndListener(this.mTranslationAndScaleEndListener);
        AnonymousClass12 r0 = new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.12
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f2, float f3) {
                if (z) {
                    animatorListener.onAnimationCancel(null);
                } else {
                    animatorListener.onAnimationEnd(null);
                }
                COUIBottomSheetDialog.this.mTranslationAndScaleSpringAnimation.removeEndListener(COUIBottomSheetDialog.this.mTranslationAndScaleEndListener);
                COUIBottomSheetDialog.this.mTranslationAndScaleSpringAnimation.removeUpdateListener(COUIBottomSheetDialog.this.mTranslationAndScaleUpdateListener);
                if (COUIBottomSheetDialog.this.mAlphaSpringAnimation != null && COUIBottomSheetDialog.this.mAlphaSpringAnimation.isRunning()) {
                    COUIBottomSheetDialog.this.mAlphaSpringAnimation.cancelComplete();
                }
            }
        };
        this.mTranslationAndScaleEndListener = r0;
        this.mTranslationAndScaleSpringAnimation.addEndListener(r0);
        animatorListener.onAnimationStart(null);
        this.mTranslationAndScaleSpringAnimation.removeUpdateListener(this.mTranslationAndScaleUpdateListener);
        this.mTranslationAndScaleUpdateListener = new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.13
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
            public void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f2, float f3) {
                float f4;
                float f5;
                if (COUIBottomSheetDialog.this.mEndValueOfTranslateAnimation != COUIBottomSheetDialog.this.mStartValueOfTranslateAnimation) {
                    f4 = (f2 - COUIBottomSheetDialog.this.mStartValueOfTranslateAnimation) / (COUIBottomSheetDialog.this.mEndValueOfTranslateAnimation - COUIBottomSheetDialog.this.mStartValueOfTranslateAnimation);
                } else {
                    f4 = 0.0f;
                }
                if (COUIBottomSheetDialog.this.hasAnimationFlag(1)) {
                    COUIBottomSheetDialog.this.translateUpdate(f2);
                }
                if (COUIBottomSheetDialog.this.hasAnimationFlag(4) && COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout != null) {
                    if (COUIBottomSheetDialog.this.mIsEntering) {
                        f5 = (f4 * 0.2f) + 0.8f;
                    } else {
                        f5 = kw5.a(1.0f, f4, 0.2f, 0.8f);
                    }
                    COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.setScaleX(f5);
                    COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.setScaleY(f5);
                }
            }
        };
        if (!this.mIsEntering) {
            this.mTranslationAndScaleSpringAnimation.setMinimumVisibleChange(10.0f);
        } else {
            this.mTranslationAndScaleSpringAnimation.setMinimumVisibleChange(1.0f);
        }
        this.mTranslationAndScaleSpringAnimation.addUpdateListener(this.mTranslationAndScaleUpdateListener);
        setFrameRate(this.mTranslationAndScaleSpringAnimation);
        this.mTranslationAndScaleSpringAnimation.setStartValue(this.mStartValueOfTranslateAnimation);
        if (this.mIsEntering) {
            f = this.mEndValueOfTranslateAnimation;
        } else {
            f = this.mEndValueOfTranslateAnimation + 1.0f;
        }
        this.mTranslationAndScaleSpringAnimation.animateToFinalPosition(f);
    }

    private void enforceChangeScreenWidth() {
        if (this.mPreferWidth != -1) {
            try {
                Resources resources = getContext().getResources();
                Configuration configuration = resources.getConfiguration();
                this.mOriginWidth = configuration.screenWidthDp;
                configuration.screenWidthDp = this.mPreferWidth;
                resources.updateConfiguration(configuration, resources.getDisplayMetrics());
                Log.d(TAG, "enforceChangeScreenWidth : OriginWidth=" + this.mOriginWidth + " ,PreferWidth:" + this.mPreferWidth);
                COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
                if (cOUIPanelPercentFrameLayout != null) {
                    cOUIPanelPercentFrameLayout.setPreferWidth(this.mPreferWidth);
                }
            } catch (Exception unused) {
                Log.d(TAG, "enforceChangeScreenWidth : failed to updateConfiguration");
            }
        }
    }

    private void ensureDraggableContentLayout() {
        if (this.mDraggableConstraintLayout == null) {
            createPanelConstraintLayout();
        }
    }

    /* access modifiers changed from: private */
    public int getContentViewHeightWithMargins() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout == null) {
            return 0;
        }
        return COUIViewMarginUtil.getMargin(this.mDesignBottomSheetFrameLayout, 3) + cOUIPanelPercentFrameLayout.getMeasuredHeight();
    }

    private boolean getFocusChange() {
        Boolean bool = this.mFocusChange;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    private Rect getLocationRectInScreen(@NonNull View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new Rect(i, iArr[1], view.getMeasuredWidth() + i, view.getMeasuredHeight() + iArr[1]);
    }

    @ColorInt
    private int getNavColor() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout;
        int i = this.mNavColor;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        if (this.mIsHandlePanel || ((cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout) != null && cOUIPanelPercentFrameLayout.getRatio() == 1.0f)) {
            return this.mPanelBackgroundTintColor;
        }
        return this.mColorMask;
    }

    private Drawable getNavigationDrawable(@ColorInt int i) {
        if (this.mGradientDrawable == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            this.mGradientDrawable = gradientDrawable;
            gradientDrawable.setShape(0);
            this.mGradientDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        }
        this.mGradientDrawable.setColors(new int[]{i, i, getSpecifiedTransparencyColor(i, 0.75f), getSpecifiedTransparencyColor(i, 0.5f), getSpecifiedTransparencyColor(i, 0.25f), 0});
        return this.mGradientDrawable;
    }

    private COUIPanelPullUpListener getPanelPullUpListener() {
        return new COUIPanelPullUpListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.27
            private int mLastPosition = -1;

            @Override // com.coui.appcompat.panel.COUIPanelPullUpListener
            public void onCancel() {
                COUIBottomSheetDialog.this.setPulledUpViewPaddingBottom(0);
            }

            @Override // com.coui.appcompat.panel.COUIPanelPullUpListener
            public int onDragging(int i, int i2) {
                if (COUIBottomSheetDialog.this.mPanelSpringBackAnim == null || COUIBottomSheetDialog.this.mPanelSpringBackAnim.c.b == 0.0d) {
                    int clamp = MathUtils.clamp((int) (((float) (COUIBottomSheetDialog.this.mPulledUpView.getPaddingBottom() - COUIBottomSheetDialog.this.mPanelPaddingBottom)) - (((float) i) * 0.19999999f)), 0, Math.min(COUIBottomSheetDialog.this.mPullUpMaxOffset, COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getTop()));
                    if (COUIBottomSheetDialog.this.mParentViewPaddingBottom != clamp) {
                        COUIBottomSheetDialog.this.mParentViewPaddingBottom = clamp;
                        COUIBottomSheetDialog cOUIBottomSheetDialog = COUIBottomSheetDialog.this;
                        cOUIBottomSheetDialog.setPulledUpViewPaddingBottom(cOUIBottomSheetDialog.mParentViewPaddingBottom);
                    }
                    return COUIBottomSheetDialog.this.mParentViewPaddingBottom;
                }
                COUIBottomSheetDialog.this.mPanelSpringBackAnim.c();
                return COUIBottomSheetDialog.this.mParentViewPaddingBottom;
            }

            @Override // com.coui.appcompat.panel.COUIPanelPullUpListener
            public void onDraggingPanel() {
                boolean unused = COUIBottomSheetDialog.this.mIsInTinyScreen;
            }

            @Override // com.coui.appcompat.panel.COUIPanelPullUpListener
            public void onOffsetChanged(float f) {
                if (this.mLastPosition == -1) {
                    this.mLastPosition = COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getHeight();
                }
                if (COUIBottomSheetDialog.this.mDialogOffsetListener != null) {
                    COUIBottomSheetDialog.this.mDialogOffsetListener.onDialogOffsetChanged((float) COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getTop());
                }
                if (COUIBottomSheetDialog.this.mIsNeedOutsideViewAnim && !COUIBottomSheetDialog.this.mIsExecutingDismissAnim) {
                    float max = Math.max(0.0f, COUIBottomSheetDialog.this.getOutsideViewAlpha(f));
                    COUIBottomSheetDialog.this.mOutsideView.setAlpha(max);
                    COUIBottomSheetDialog.this.mCurrentOutsideAlpha = max;
                    if ((!COUIPanelMultiWindowUtils.isSmallScreen(COUIBottomSheetDialog.this.getContext(), null)) && COUINavigationBarUtil.isNavigationBarShow(COUIBottomSheetDialog.this.getContext()) && ((!COUIBottomSheetDialog.this.mIsHandlePanel || COUIBottomSheetDialog.this.shouldHandlePanelUpdateNavBarColor()) && COUIBottomSheetDialog.this.getWindow() != null && ((int) (COUIBottomSheetDialog.this.mOutsideViewBackgroundAlpha * f)) != 0 && !COUINavigationBarUtil.isGestureNavigation(COUIBottomSheetDialog.this.getContext()))) {
                        COUIBottomSheetDialog.this.setNavigationBarColorAlpha(max);
                    }
                }
                if (COUIBottomSheetDialog.this.mPanelBarView != null && f != 1.0f && COUIBottomSheetDialog.this.mIsInTinyScreen) {
                    COUIBottomSheetDialog.this.mPanelBarView.setPanelOffset(this.mLastPosition - ((int) (((float) COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getHeight()) * f)));
                    this.mLastPosition = (int) (((float) COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getHeight()) * f);
                }
            }

            @Override // com.coui.appcompat.panel.COUIPanelPullUpListener
            public void onReleased(int i) {
                COUIBottomSheetDialog.this.setCanPullUp(false);
                int top = COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getTop() - (i - COUIBottomSheetDialog.this.mParentViewPaddingBottom);
                COUIBottomSheetDialog cOUIBottomSheetDialog = COUIBottomSheetDialog.this;
                cOUIBottomSheetDialog.doSpringBackReboundAnim(cOUIBottomSheetDialog.mParentViewPaddingBottom - top);
            }

            @Override // com.coui.appcompat.panel.COUIPanelPullUpListener
            public void onReleasedDrag() {
                boolean unused = COUIBottomSheetDialog.this.mIsInTinyScreen;
            }
        };
    }

    /* access modifiers changed from: private */
    public Animator.AnimatorListener getPanelShowAnimListener() {
        return new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.26
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUIBottomSheetDialog.this.animationEnd();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUIBottomSheetDialog.this.animationStart();
            }
        };
    }

    private float getRevertAnimationFinalPositionToHide() {
        if (this.mIsAnimationInFirst) {
            return this.mStartValueOfTranslateAnimation;
        }
        return this.mEndValueOfTranslateAnimation;
    }

    private float getRevertAnimationFinalPositionToShow() {
        if (this.mIsAnimationInFirst) {
            return this.mEndValueOfTranslateAnimation;
        }
        return this.mStartValueOfTranslateAnimation;
    }

    private int getSpecifiedTransparencyColor(@ColorInt int i, float f) {
        return Color.argb((int) ((((float) Color.alpha(i)) / 255.0f) * f * 255.0f), Color.red(i), Color.green(i), Color.blue(i));
    }

    private int getTranslationDistance() {
        boolean z;
        int height = this.mDesignBottomSheetFrameLayout.getHeight() - this.mPanelPaddingBottom;
        InputMethodManager inputMethodManager = this.mInputMethodManager;
        if (inputMethodManager == null || !inputMethodManager.isAcceptingText()) {
            z = false;
        } else {
            z = true;
        }
        if (!this.mIsEntering && isInMultiWindowMode() && z) {
            this.mDesignBottomSheetFrameLayout.getGlobalVisibleRect(this.mTemtRect);
            height = Math.max(height, UIUtil.getScreenHeightMetrics(getContext()) - this.mTemtRect.top);
        }
        COUIBottomSheetBehavior cOUIBottomSheetBehavior = (COUIBottomSheetBehavior) getBehavior();
        if (cOUIBottomSheetBehavior.getState() == 3) {
            return height;
        }
        if (cOUIBottomSheetBehavior.getState() == 6) {
            return this.mCoordinatorLayout.getMeasuredHeight() - cOUIBottomSheetBehavior.halfExpandedOffset;
        }
        if (cOUIBottomSheetBehavior.getState() == 4) {
            return this.mPeekHeight;
        }
        return height;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0061  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private float getTranslationResponse() {
        /*
            r4 = this;
            boolean r0 = r4.mIsEntering
            if (r0 == 0) goto L_0x0008
            r0 = 1055286886(0x3ee66666, float:0.45)
            goto L_0x000b
        L_0x0008:
            r0 = 1053609165(0x3ecccccd, float:0.4)
        L_0x000b:
            com.google.android.material.bottomsheet.BottomSheetBehavior r1 = r4.getBehavior()
            int r1 = r1.getState()
            r2 = 4
            if (r1 != r2) goto L_0x0019
            int r1 = r4.mPeekHeight
            goto L_0x003b
        L_0x0019:
            com.google.android.material.bottomsheet.BottomSheetBehavior r1 = r4.getBehavior()
            int r1 = r1.getState()
            r2 = 6
            if (r1 != r2) goto L_0x0035
            android.view.View r1 = r4.mCoordinatorLayout
            int r1 = r1.getHeight()
            float r1 = (float) r1
            com.google.android.material.bottomsheet.BottomSheetBehavior r2 = r4.getBehavior()
            float r2 = r2.getHalfExpandedRatio()
            float r2 = r2 * r1
            goto L_0x003c
        L_0x0035:
            com.coui.appcompat.panel.COUIPanelPercentFrameLayout r1 = r4.mDesignBottomSheetFrameLayout
            int r1 = r1.getHeight()
        L_0x003b:
            float r2 = (float) r1
        L_0x003c:
            android.view.View r1 = r4.mCoordinatorLayout
            int r1 = r1.getHeight()
            int r3 = r4.mPeekHeight
            int r1 = r1 - r3
            float r1 = (float) r1
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            float r1 = r1.floatValue()
            int r4 = r4.mPeekHeight
            float r4 = (float) r4
            float r2 = r2 - r4
            java.lang.Float r4 = java.lang.Float.valueOf(r2)
            float r4 = r4.floatValue()
            r2 = 0
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 == 0) goto L_0x0061
            float r4 = r4 / r1
            goto L_0x0063
        L_0x0061:
            r4 = 1065353216(0x3f800000, float:1.0)
        L_0x0063:
            float r4 = java.lang.Math.max(r2, r4)
            float r4 = java.lang.Math.max(r2, r4)
            r1 = 1048576000(0x3e800000, float:0.25)
            float r4 = com.oplus.aiunit.vision.kw5.a(r0, r1, r4, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.panel.COUIBottomSheetDialog.getTranslationResponse():float");
    }

    private Drawable getTypedArrayDrawable(TypedArray typedArray, int i, @DrawableRes int i2) {
        Drawable drawable;
        if (typedArray != null) {
            drawable = typedArray.getDrawable(i);
        } else {
            drawable = null;
        }
        if (drawable == null) {
            return getContext().getResources().getDrawable(i2, getContext().getTheme());
        }
        return drawable;
    }

    /* access modifiers changed from: private */
    public void handleBehaviorStateChange(View view, int i) {
        if (i != 2) {
            if (i == 3) {
                this.mAdjustResizeEnable = true;
                this.mWindowInsetsAnimEnable = false;
            } else if (i == 5) {
                stopFeedbackAnimation();
            }
        } else if (needHideKeyboardWhenSettling()) {
            hideKeyboard();
        }
    }

    /* access modifiers changed from: private */
    public boolean hasAnimationFlag(int i) {
        if ((this.mAnimationFlag & i) > 0) {
            return true;
        }
        return false;
    }

    private boolean hasEditText(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof EditText) || (childAt instanceof COUIInputView)) {
                return true;
            }
            if ((childAt instanceof ViewGroup) && hasEditText((ViewGroup) childAt)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public boolean haveEnoughSpace() {
        View view;
        if (this.mDesignBottomSheetFrameLayout == null || (view = this.mAnchorView) == null) {
            return false;
        }
        Rect locationRectInScreen = getLocationRectInScreen(view);
        int measuredWidth = this.mDesignBottomSheetFrameLayout.getMeasuredWidth();
        int measuredHeight = this.mDesignBottomSheetFrameLayout.getMeasuredHeight();
        Rect locationRectInScreen2 = getLocationRectInScreen(((ViewGroup) this.mAnchorView.getRootView()).getChildAt(0));
        int navigationBarHeight = COUINavigationBarUtil.getNavigationBarHeight(getContext());
        int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_bottom_sheet_dialog_follow_hand_margin_bottom);
        int dimensionPixelOffset2 = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_bottom_sheet_dialog_follow_hand_margin_right);
        if ((locationRectInScreen.left - measuredWidth) - dimensionPixelOffset2 > locationRectInScreen2.left || locationRectInScreen.right + measuredWidth + dimensionPixelOffset2 < locationRectInScreen2.right || ((locationRectInScreen.top - measuredHeight) - this.mCoordinatorLayoutMinInsetsTop) - dimensionPixelOffset > locationRectInScreen2.top || locationRectInScreen.bottom + measuredHeight + navigationBarHeight + dimensionPixelOffset < locationRectInScreen2.bottom) {
            Log.d(TAG, "anchor view haveEnoughSpace");
            this.mDesignBottomSheetFrameLayout.setHasAnchor(true);
            this.mDesignBottomSheetFrameLayout.setTop(0);
            this.mDesignBottomSheetFrameLayout.setBottom(measuredHeight);
            ShadowUtils.setElevationToView(this.mDesignBottomSheetFrameLayout, 3, getContext().getResources().getDimensionPixelOffset(com.support.panel.R$dimen.coui_bottom_sheet_dialog_elevation), ContextCompat.getColor(getContext(), R$color.coui_panel_follow_hand_spot_shadow_color));
            this.mOutsideView.setAlpha(0.0f);
            setCanPullUp(false);
            getBehavior().setDraggable(false);
            return true;
        }
        Log.d(TAG, "anchor view have no enoughSpace anchorContentViewLocationRect: " + locationRectInScreen2);
        this.mDesignBottomSheetFrameLayout.setHasAnchor(false);
        this.mDesignBottomSheetFrameLayout.setElevation(0.0f);
        this.mOutsideView.setAlpha(1.0f);
        return false;
    }

    private void hideKeyboard() {
        InputMethodManager inputMethodManager = this.mInputMethodManager;
        if (inputMethodManager != null && inputMethodManager.isActive()) {
            if (getWindow() != null) {
                this.mAdjustResizeEnable = false;
            }
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
            if (cOUIPanelPercentFrameLayout != null) {
                this.mInputMethodManager.hideSoftInputFromWindow(cOUIPanelPercentFrameLayout.getWindowToken(), 0);
            }
        }
    }

    private void initBehavior() {
        int i;
        boolean z;
        if (getBehavior() instanceof COUIBottomSheetBehavior) {
            COUIBottomSheetBehavior cOUIBottomSheetBehavior = (COUIBottomSheetBehavior) getBehavior();
            cOUIBottomSheetBehavior.applyPhysics(this.mPhysicsFrequency, this.mPhysicsDampingRatio);
            cOUIBottomSheetBehavior.setGlobalDrag(this.mGlobalDrag);
            cOUIBottomSheetBehavior.setIsInTinyScreen(this.mIsInTinyScreen);
            cOUIBottomSheetBehavior.setPanelPeekHeight(this.mPeekHeight);
            cOUIBottomSheetBehavior.setPanelSkipCollapsed(this.mSkipCollapsed);
            cOUIBottomSheetBehavior.setIsHandlePanel(this.mIsHandlePanel);
            cOUIBottomSheetBehavior.setLayoutAtMaxHeight(this.mIsShowInMaxHeight);
            cOUIBottomSheetBehavior.setPanelPaddingBottom(this.mPanelPaddingBottom);
            int i2 = 4;
            if (this.mIsHandlePanel) {
                if (COUIPanelMultiWindowUtils.isNormalLandScreen(getContext(), this.mConfiguration)) {
                    i = 4;
                    z = true;
                } else {
                    i = 6;
                    z = false;
                }
                cOUIBottomSheetBehavior.setFitToContents(z);
                cOUIBottomSheetBehavior.setGestureInsetBottomIgnored(true);
                setIsNeedOutsideViewAnim(false);
            } else {
                i = 3;
            }
            if (!this.mFirstShowCollapsed) {
                i2 = i;
            }
            cOUIBottomSheetBehavior.setPanelState(i2);
            cOUIBottomSheetBehavior.addBottomSheetCallback(new COUIBottomSheetBehavior.COUIBottomSheetCallback() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.3
                @Override // com.coui.appcompat.panel.COUIBottomSheetBehavior.COUIBottomSheetCallback
                public void onStateChanged(@NonNull View view, int i3) {
                    if (COUIBottomSheetDialog.DEBUG) {
                        zr2.c("onStateChanged: newState=", i3, COUIBottomSheetDialog.TAG);
                    }
                    COUIBottomSheetDialog.this.handleBehaviorStateChange(view, i3);
                }

                @Override // com.coui.appcompat.panel.COUIBottomSheetBehavior.COUIBottomSheetCallback
                public void onSlide(@NonNull View view, float f) {
                }
            });
            if (DEBUG) {
                Log.d(TAG, "initBehavior: peekHeight=" + this.mPeekHeight + " mSkipCollapsed=" + this.mSkipCollapsed + " mIsHandlePanel=" + this.mIsHandlePanel + " mFirstShowCollapsed=" + this.mFirstShowCollapsed + " state=" + i2);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Must use COUIBottomSheetBehavior, check value of bottom_sheet_behavior in strings.xml");
    }

    /* access modifiers changed from: private */
    public void initCoordinateInsets(WindowInsets windowInsets) {
        boolean z;
        View view = this.mCoordinatorLayout;
        if (view != null && windowInsets != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            boolean z2 = true;
            if (getContext().getResources().getConfiguration().smallestScreenWidthDp < 600) {
                z = true;
            } else {
                z = false;
            }
            this.mCoordinatorLayoutMinInsetsTop = (int) getContext().getResources().getDimension(com.support.panel.R$dimen.coui_bottom_sheet_margin_top_default);
            if (z && windowInsets.getSystemWindowInsetTop() > 0) {
                this.mCoordinatorLayoutMinInsetsTop = windowInsets.getSystemWindowInsetTop();
            }
            if (this.mIsInTinyScreen) {
                if (this.mIsFullScreenInTinyScreen) {
                    this.mCoordinatorLayoutMinInsetsTop = (int) getContext().getResources().getDimension(com.support.panel.R$dimen.coui_panel_min_padding_top_tiny_screen);
                } else {
                    this.mCoordinatorLayoutMinInsetsTop = (int) getContext().getResources().getDimension(com.support.panel.R$dimen.coui_panel_normal_padding_top_tiny_screen);
                }
            }
            int i = layoutParams.topMargin;
            int i2 = this.mCoordinatorLayoutMinInsetsTop;
            if (i != i2) {
                layoutParams.topMargin = i2;
                this.mCoordinatorLayout.setLayoutParams(layoutParams);
            }
            COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
            if (cOUIPanelContentLayout != null) {
                Configuration configuration = this.mConfiguration;
                COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
                if (cOUIPanelPercentFrameLayout == null || cOUIPanelPercentFrameLayout.getRatio() != 1.0f) {
                    z2 = false;
                }
                cOUIPanelContentLayout.setNavigationMargin(configuration, windowInsets, z2, this.mCouiPanelEdgeToEdgeEnable);
            }
        }
    }

    private void initDraggableConstraintLayoutSize() {
        setPanelWidth();
        setPanelHeight();
    }

    /* access modifiers changed from: private */
    public void initMaxHeight(WindowInsets windowInsets) {
        boolean z;
        int i;
        if (this.mPanelHeight >= COUIPanelMultiWindowUtils.getPanelMaxHeight(getContext(), null, windowInsets, this.mIsHandlePanel, this.mCouiPanelEdgeToEdgeEnable)) {
            z = true;
        } else {
            z = false;
        }
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            ViewGroup.LayoutParams layoutParams = cOUIPanelPercentFrameLayout.getLayoutParams();
            if (this.mIsShowInMaxHeight || z) {
                i = -1;
            } else {
                i = -2;
            }
            layoutParams.height = i;
        }
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout == null) {
            return;
        }
        if (this.mIsShowInMaxHeight || z) {
            cOUIPanelContentLayout.getLayoutParams().height = -1;
        }
    }

    private void initNavigationView() {
        if (!unNeedNavigationCustomView()) {
            if (this.mNavigationCustomView == null) {
                this.mNavigationCustomView = new View(getContext());
            }
            setNavigationBarColor(getNavColor());
            if (this.mContainerFrameLayout.getParent() instanceof FrameLayout) {
                FrameLayout frameLayout = (FrameLayout) this.mContainerFrameLayout.getParent();
                if (frameLayout.indexOfChild(this.mNavigationCustomView) == -1) {
                    frameLayout.addView(this.mNavigationCustomView, new FrameLayout.LayoutParams(-1, Math.max(0, COUINavigationBarUtil.getNavigationBarHeight(getContext())), 80));
                }
            }
        } else if (this.mNavigationCustomView != null && (this.mContainerFrameLayout.getParent() instanceof FrameLayout)) {
            FrameLayout frameLayout2 = (FrameLayout) this.mContainerFrameLayout.getParent();
            if (frameLayout2.indexOfChild(this.mNavigationCustomView) != -1) {
                frameLayout2.removeView(this.mNavigationCustomView);
            }
            this.mNavigationCustomView = null;
        }
    }

    private void initPeekHeight() {
        if (this.mIsGestureNavigation) {
            this.mPeekHeight = getContext().getResources().getDimensionPixelOffset(com.support.panel.R$dimen.coui_panel_default_peek_height_in_gesture);
        } else if (this.mCouiPanelEdgeToEdgeEnable) {
            this.mPeekHeight = getContext().getResources().getDimensionPixelOffset(com.support.panel.R$dimen.coui_panel_default_peek_height_panel_extend_to_navi);
        } else {
            this.mPeekHeight = getContext().getResources().getDimensionPixelOffset(com.support.panel.R$dimen.coui_panel_default_peek_height);
        }
    }

    private void initPhysics() {
        if (this.mAppearStiffness == Float.MIN_VALUE) {
            this.mAppearStiffness = 200.0f;
        }
        if (this.mAppearDampingRatio == Float.MIN_VALUE) {
            this.mAppearDampingRatio = 0.7f;
        }
        this.mAppearSpringForce = new SpringForce(0.0f).setStiffness(this.mAppearStiffness).setDampingRatio(this.mAppearDampingRatio);
        SpringAnimation spring = new SpringAnimation(new FloatValueHolder()).setSpring(this.mAppearSpringForce);
        this.mAppearSpringAnim = spring;
        spring.addUpdateListener(this);
        this.mAppearSpringAnim.addEndListener(this);
    }

    private void initThemeResources(int i) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, R$styleable.COUIBottomSheetDialog, R$attr.couiBottomSheetDialogStyle, i);
        this.mPanelDragViewDrawable = getTypedArrayDrawable(obtainStyledAttributes, R$styleable.COUIBottomSheetDialog_panelDragViewIcon, R$drawable.coui_panel_drag_view);
        int color = obtainStyledAttributes.getColor(R$styleable.COUIBottomSheetDialog_panelDragViewTintColor, COUIContextUtil.getAttrColor(getContext(), com.support.appcompat.R$attr.couiColorControls));
        this.mPanelDragViewDrawableTintColor = color;
        this.mPanelDragViewDrawable.setTint(color);
        this.mPanelBackground = getTypedArrayDrawable(obtainStyledAttributes, R$styleable.COUIBottomSheetDialog_panelBackground, R$drawable.coui_default_panel_bg_without_shadow);
        this.mPanelBackgroundTintColor = obtainStyledAttributes.getColor(R$styleable.COUIBottomSheetDialog_panelBackgroundTintColor, COUIContextUtil.getAttrColor(getContext(), com.support.appcompat.R$attr.couiColorSurface));
        this.mHandleViewHasPressAnim = obtainStyledAttributes.getBoolean(R$styleable.COUIBottomSheetDialog_couiHandleViewHasPressAnim, true);
        this.mIsShowInMaxHeight = obtainStyledAttributes.getBoolean(R$styleable.COUIBottomSheetDialog_couiShowMaxHeight, true);
        this.mIsHandlePanel = obtainStyledAttributes.getBoolean(R$styleable.COUIBottomSheetDialog_couiIsHandlePanel, false);
        this.mDefaultPaddingBottom = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIBottomSheetDialog_couiPanelPaddingBottom, getContext().getResources().getDimensionPixelSize(com.support.panel.R$dimen.coui_panel_padding_bottom));
        this.mCouiPanelEdgeToEdgeEnable = obtainStyledAttributes.getBoolean(R$styleable.COUIBottomSheetDialog_couiPanelEdgeToEdge, false);
        this.mSupportExitBlockingAnimation = obtainStyledAttributes.getBoolean(R$styleable.COUIBottomSheetDialog_couiPanelSupportExitBlockingAnimation, false);
        getAdjustResizeHelper().setCouiPanelEdgeToEdgeEnable(this.mCouiPanelEdgeToEdgeEnable);
        if (this.mIsHandlePanel && this.mSkipCollapsed) {
            this.mSkipCollapsed = false;
        }
        obtainStyledAttributes.recycle();
        Drawable drawable = this.mPanelBackground;
        if (drawable != null) {
            drawable.setTint(this.mPanelBackgroundTintColor);
        }
    }

    private void initTranslationAndScaleSpringAnimation() {
        if (this.mTranslationAndScaleSpringAnimation == null) {
            this.mTranslationAndScaleSpringAnimation = new COUISpringAnimation(new FloatValueHolder());
            COUISpringForce cOUISpringForce = new COUISpringForce();
            this.mSpringForceTranslationAndScale = cOUISpringForce;
            cOUISpringForce.setBounce(0.0f);
            this.mTranslationAndScaleSpringAnimation.setSpring(this.mSpringForceTranslationAndScale);
        }
    }

    private void initValueResources() {
        this.mPullUpMaxOffset = (int) getContext().getResources().getDimension(com.support.panel.R$dimen.coui_panel_pull_up_max_offset);
        this.mCoordinatorLayoutMinInsetsTop = (int) getContext().getResources().getDimension(com.support.panel.R$dimen.coui_panel_min_padding_top);
        this.mCoordinatorLayoutPaddingExtra = getContext().getResources().getDimensionPixelOffset(com.support.panel.R$dimen.coui_panel_normal_padding_top);
        refreshColorMask();
        this.mIsGestureNavigation = COUINavigationBarUtil.isGestureNavigation(getContext());
        initPeekHeight();
    }

    private void initView() {
        int i;
        IgnoreWindowInsetsFrameLayout ignoreWindowInsetsFrameLayout = (IgnoreWindowInsetsFrameLayout) findViewById(R$id.container);
        this.mContainerFrameLayout = ignoreWindowInsetsFrameLayout;
        if (ignoreWindowInsetsFrameLayout != null) {
            ignoreWindowInsetsFrameLayout.setCouiPanelEdgeToEdgeEnable(this.mCouiPanelEdgeToEdgeEnable);
        }
        this.mOutsideView = findViewById(R$id.panel_outside);
        operateBlockingAnimation();
        this.mCoordinatorLayout = findViewById(R$id.coordinator);
        this.mDesignBottomSheetFrameLayout = (COUIPanelPercentFrameLayout) findViewById(com.support.appcompat.R$id.design_bottom_sheet);
        updatePaddingBottom();
        this.mDesignBottomSheetFrameLayout.setIsHandlePanel(this.mIsHandlePanel);
        this.mPanelBarView = (COUIPanelBarView) findViewById(R$id.panel_drag_bar);
        ViewGroup.LayoutParams layoutParams = this.mDesignBottomSheetFrameLayout.getLayoutParams();
        if (this.mIsShowInMaxHeight) {
            i = -1;
        } else {
            i = -2;
        }
        layoutParams.height = i;
        if (isFollowHand()) {
            this.mDesignBottomSheetFrameLayout.post(new Runnable() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.4
                @Override // java.lang.Runnable
                public void run() {
                    if (COUIBottomSheetDialog.this.haveEnoughSpace()) {
                        ShadowUtils.setElevationToView(COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout, 3, COUIBottomSheetDialog.this.getContext().getResources().getDimensionPixelOffset(com.support.panel.R$dimen.coui_bottom_sheet_dialog_elevation), ContextCompat.getColor(COUIBottomSheetDialog.this.getContext(), R$color.coui_panel_follow_hand_spot_shadow_color));
                        COUIBottomSheetDialog.this.setCanPullUp(false);
                        COUIBottomSheetDialog.this.getBehavior().setDraggable(false);
                    }
                }
            });
        }
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout != null) {
            cOUIPanelContentLayout.setLayoutAtMaxHeight(this.mIsShowInMaxHeight);
        }
        this.mPulledUpView = this.mDesignBottomSheetFrameLayout;
        checkInitState();
        this.mOutsideView.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (COUIBottomSheetDialog.this.mCancelable && COUIBottomSheetDialog.this.isShowing() && COUIBottomSheetDialog.this.mCanceledOnTouchOutside) {
                    COUIBottomSheetDialog.this.cancel();
                }
            }
        });
        this.mDesignBottomSheetFrameLayout.setBackground(this.mPanelBackground);
        initNavigationView();
    }

    private void initWindow() {
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
            window.setLayout(-1, -1);
            window.setGravity(80);
        }
    }

    private void initWindowInsetsListener() {
        if (this.mShouldRegisterWindowInsetsListener && getWindow() != null && this.mWindowInsetsListener == null) {
            View decorView = getWindow().getDecorView();
            AnonymousClass8 r1 = new View.OnApplyWindowInsetsListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.8
                @Override // android.view.View.OnApplyWindowInsetsListener
                public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    ViewGroup viewGroup;
                    ViewGroup viewGroup2;
                    if (view == null || view.getLayoutParams() == null) {
                        return windowInsets;
                    }
                    if (windowInsets.equals(COUIBottomSheetDialog.this.mApplyWindowInsets)) {
                        COUILog.d(COUIBottomSheetDialog.TAG, "Window inset is not change, return!");
                        return windowInsets;
                    }
                    COUIBottomSheetDialog.this.initCoordinateInsets(windowInsets);
                    COUIBottomSheetDialog.this.initMaxHeight(windowInsets);
                    if (COUIBottomSheetDialog.this.mInputMethodManager == null) {
                        COUIBottomSheetDialog cOUIBottomSheetDialog = COUIBottomSheetDialog.this;
                        cOUIBottomSheetDialog.mInputMethodManager = (InputMethodManager) cOUIBottomSheetDialog.getContext().getSystemService("input_method");
                    }
                    boolean z = COUIBottomSheetDialog.this.getContext().getResources().getBoolean(R$bool.is_coui_bottom_sheet_ime_adjust_in_constraint_layout);
                    ViewGroup viewGroup3 = (ViewGroup) COUIBottomSheetDialog.this.findViewById(com.support.appcompat.R$id.design_bottom_sheet);
                    ViewGroup viewGroup4 = (ViewGroup) COUIBottomSheetDialog.this.findViewById(R$id.coui_panel_content_layout);
                    if (z) {
                        viewGroup3 = viewGroup4;
                    }
                    ViewGroup viewGroup5 = COUIBottomSheetDialog.this.mAdjustLayout;
                    COUIBottomSheetDialog cOUIBottomSheetDialog2 = COUIBottomSheetDialog.this;
                    if (z) {
                        viewGroup = cOUIBottomSheetDialog2.mDraggableConstraintLayout;
                    } else {
                        viewGroup = cOUIBottomSheetDialog2.mDesignBottomSheetFrameLayout;
                    }
                    if (viewGroup5 != viewGroup) {
                        COUIViewMarginUtil.setMargin(COUIBottomSheetDialog.this.mAdjustLayout, 3, 0);
                    }
                    COUIBottomSheetDialog cOUIBottomSheetDialog3 = COUIBottomSheetDialog.this;
                    if (z) {
                        viewGroup2 = cOUIBottomSheetDialog3.mDraggableConstraintLayout;
                    } else {
                        viewGroup2 = cOUIBottomSheetDialog3.mDesignBottomSheetFrameLayout;
                    }
                    cOUIBottomSheetDialog3.mAdjustLayout = viewGroup2;
                    if (COUIBottomSheetDialog.this.mAdjustLayout != null) {
                        viewGroup3 = COUIBottomSheetDialog.this.mAdjustLayout;
                    }
                    if (COUIBottomSheetDialog.this.mAdjustResizeEnable) {
                        COUIBottomSheetDialog.this.adjustResize(windowInsets, viewGroup3);
                    }
                    COUIBottomSheetDialog.this.largeScreenLimitMaxSize();
                    COUIBottomSheetDialog.this.setNavigationCustomViewHeight(windowInsets);
                    COUIBottomSheetDialog.this.mApplyWindowInsets = windowInsets;
                    view.onApplyWindowInsets(COUIBottomSheetDialog.this.mApplyWindowInsets);
                    if (!COUIBottomSheetDialog.this.mIsExecutingDismissAnim) {
                        COUIBottomSheetDialog cOUIBottomSheetDialog4 = COUIBottomSheetDialog.this;
                        cOUIBottomSheetDialog4.updatePanelMarginBottom(cOUIBottomSheetDialog4.mConfiguration, COUIBottomSheetDialog.this.mApplyWindowInsets);
                    }
                    return COUIBottomSheetDialog.this.mApplyWindowInsets;
                }
            };
            this.mWindowInsetsListener = r1;
            decorView.setOnApplyWindowInsetsListener(r1);
        }
    }

    /* access modifiers changed from: private */
    public boolean isFadeInCenter() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout == null || cOUIPanelPercentFrameLayout.getRatio() != 2.0f || (getBehavior() != null && (getBehavior() == null || getBehavior().getState() == 4))) {
            return false;
        }
        return true;
    }

    private boolean isFadeInCenterAllState() {
        if (this.mDesignBottomSheetFrameLayout.getRatio() == 2.0f) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public boolean isFollowHand() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout;
        if (this.mAnchorView == null || (cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout) == null || cOUIPanelPercentFrameLayout.getRatio() != 2.0f || !this.mAnchorView.isAttachedToWindow()) {
            return false;
        }
        return true;
    }

    private boolean isInMultiWindowMode() {
        WeakReference<Activity> weakReference = this.mActivityWeakReference;
        if (weakReference == null || weakReference.get() == null || !COUIPanelMultiWindowUtils.isInMultiWindowMode(this.mActivityWeakReference.get())) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setFrameRate$0(AnimationVelocityCalculator animationVelocityCalculator, ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        float calculator = animationVelocityCalculator.calculator(this.mDesignBottomSheetFrameLayout.getHeight(), valueAnimator);
        int suggestFrameRate = DynamicFrameRateManager.getSuggestFrameRate(calculator, 2);
        COUILog.d(TAG, "DynamicFrameRateManager.getSuggestFrameRate: v " + calculator + " frame " + suggestFrameRate);
        DynamicFrameRateManager.setFrameRate(this.mDesignBottomSheetFrameLayout, (int) ANIMATION_TYPE_ID, (int) calculator, (Bundle) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setFrameRate$1(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        int suggestFrameRate = DynamicFrameRateManager.getSuggestFrameRate(f2, 2);
        COUILog.d(TAG, "COUISpringAnimation DynamicFrameRateManager.getSuggestFrameRate: v " + Math.abs(f2) + " frame " + suggestFrameRate);
        DynamicFrameRateManager.setFrameRate(this.mDesignBottomSheetFrameLayout, (int) ANIMATION_TYPE_ID, Math.abs((int) f2), (Bundle) null);
    }

    /* access modifiers changed from: private */
    public void largeScreenLimitMaxSize() {
        if (this.mDesignBottomSheetFrameLayout != null) {
            int i = getContext().getResources().getConfiguration().screenWidthDp;
            int i2 = getContext().getResources().getConfiguration().screenHeightDp;
            if (!this.isLargeScreenLimitMaxSize || !COUIResponsiveUtils.isLargePadWindow(getContext(), i, i2) || COUIPanelMultiWindowUtils.isInMultiWindowMode(COUIPanelMultiWindowUtils.contextToActivity(getContext()))) {
                this.mDesignBottomSheetFrameLayout.restoreDefaultMaxSize();
                this.mDesignBottomSheetFrameLayout.setMaxHeight(getContext().getResources().getDimensionPixelOffset(com.support.panel.R$dimen.coui_panel_max_height));
                return;
            }
            int min = Math.min(UIUtil.getScreenHeightRealSize(getContext()), UIUtil.getScreenWidthRealSize(getContext()));
            int max = Math.max(UIUtil.getScreenHeightRealSize(getContext()), UIUtil.getScreenWidthRealSize(getContext()));
            int i3 = min - (this.mCoordinatorLayoutMinInsetsTop * 2);
            this.mDesignBottomSheetFrameLayout.setMaxSize((int) COUIResponsiveUtils.calculateWidth((float) max, (float) min, this.mDesignBottomSheetFrameLayout.getGridNumber(), this.mDesignBottomSheetFrameLayout.getPaddingType(), this.mDesignBottomSheetFrameLayout.getPaddingSize(), getContext()), i3);
        }
    }

    private boolean needHideKeyboardWhenSettling() {
        return ((COUIBottomSheetBehavior) getBehavior()).isCanHideKeyboard();
    }

    private int normalizePoints(int i, int i2) {
        return Math.max(0, Math.min(i, i2));
    }

    private void offsetViewTo() {
        int[] calculateFinalLocationOnScreen = calculateFinalLocationOnScreen(this.mAnchorView);
        this.mDesignBottomSheetFrameLayout.setX((float) calculateFinalLocationOnScreen[0]);
        this.mDesignBottomSheetFrameLayout.setY((float) calculateFinalLocationOnScreen[1]);
        this.mCurrentParentViewTranslationY = this.mDesignBottomSheetFrameLayout.getY();
    }

    private void operateBlockingAnimation() {
        View view = this.mOutsideView;
        if (view != null) {
            if (this.mSupportExitBlockingAnimation) {
                if (this.mOSDKComputeListener == null) {
                    this.mOSDKComputeListener = new ViewTreeObserver.OnComputeInternalInsetsListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.6
                        public void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
                            internalInsetsInfo.setTouchableInsets(ViewTreeObserver.InternalInsetsInfo.TOUCHABLE_INSETS_REGION);
                            if (COUIBottomSheetDialog.this.mIsExecutingDismissAnim) {
                                COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getGlobalVisibleRect(COUIBottomSheetDialog.this.mTemtRect);
                                internalInsetsInfo.getTouchableRegion().set(COUIBottomSheetDialog.this.mTemtRect);
                                return;
                            }
                            internalInsetsInfo.getTouchableRegion().set(0, 0, COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getRootView().getWidth(), COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getRootView().getHeight());
                        }
                    };
                }
                if (this.mOnAttatchStateChangeListener == null) {
                    this.mOnAttatchStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.7
                        @Override // android.view.View.OnAttachStateChangeListener
                        public void onViewAttachedToWindow(@NonNull View view2) {
                            COUIBottomSheetDialog.this.addOSDKViewTreeObserver();
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public void onViewDetachedFromWindow(@NonNull View view2) {
                            COUIBottomSheetDialog.this.removeOSDKViewTreeObserver();
                        }
                    };
                }
                this.mOutsideView.addOnAttachStateChangeListener(this.mOnAttatchStateChangeListener);
                return;
            }
            view.removeOnAttachStateChangeListener(this.mOnAttatchStateChangeListener);
        }
    }

    /* access modifiers changed from: private */
    public void outsideAlphaChange(float f, boolean z) {
        boolean z2;
        View findFocus;
        InputMethodManager inputMethodManager;
        View view;
        float f2 = this.mCurrentOutSideAlphaStateHidden;
        if (f2 <= 0.0f) {
            f2 = 1.0f;
        }
        float outsideViewAlpha = getOutsideViewAlpha(f);
        this.mCurrentOutsideAlpha = outsideViewAlpha;
        if (!z) {
            outsideViewAlpha = Math.max(0.0f, 1.0f - outsideViewAlpha) * f2;
        }
        View view2 = this.mOutsideView;
        if (view2 != null) {
            view2.setAlpha(outsideViewAlpha);
        }
        if (isFollowHand() || isFadeInCenterAllState() || shouldHandlePanelUpdateNavBarColor()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.mOutsideView != null && COUIPanelMultiWindowUtils.isVirtualNavigation(getContext()) && z2 && !this.mIsInTinyScreen) {
            setNavigationBarColorAlpha(outsideViewAlpha);
        } else if (this.mCouiPanelEdgeToEdgeEnable && (view = this.mNavigationCustomView) != null) {
            if (!this.mIsEntering) {
                f = Math.max(0.0f, 1.0f - f);
            }
            view.setAlpha(f);
        }
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout != null && this.mIsNeedShowKeyboard && (findFocus = cOUIPanelContentLayout.findFocus()) != null && z && (inputMethodManager = this.mInputMethodManager) != null) {
            inputMethodManager.showSoftInput(findFocus, 0);
        }
    }

    private void refreshColorMask() {
        int color = getContext().getResources().getColor(com.support.appcompat.R$color.coui_color_mask);
        this.mColorMask = color;
        this.mOutsideViewBackgroundAlpha = (float) Color.alpha(color);
    }

    private void refreshParams() {
        if (!COUIPanelMultiWindowUtils.isVirtualNavigation(getContext())) {
            resetParentViewStyle(getContext().getResources().getConfiguration());
            resetNavigationBarColor();
        }
    }

    private void registerApplicationConfigChangeListener() {
        getContext().registerComponentCallbacks(this.mComponentCallbacks);
    }

    private void registerBehaviorPullUpListener() {
        COUIPanelPullUpListener cOUIPanelPullUpListener;
        if (getBehavior() instanceof COUIBottomSheetBehavior) {
            if (this.mCanPullUp) {
                cOUIPanelPullUpListener = getPanelPullUpListener();
            } else {
                cOUIPanelPullUpListener = null;
            }
            this.mPanelPullUpListener = cOUIPanelPullUpListener;
            ((COUIBottomSheetBehavior) getBehavior()).setPullUpListener(this.mPanelPullUpListener);
        }
    }

    private void registerPreDrawListener() {
        View view = this.mOutsideView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(this.mOnPreDrawListener);
        }
    }

    private void registerPullUpToDismissPanelListener() {
        if (getBehavior() instanceof COUIBottomSheetBehavior) {
            ((COUIBottomSheetBehavior) getBehavior()).setPullUpToDismissPanelListener(this.mPullUpToDismissPanelListener);
        }
    }

    private void releaseApplicationConfigChangeListener() {
        if (this.mComponentCallbacks != null) {
            getContext().unregisterComponentCallbacks(this.mComponentCallbacks);
        }
    }

    private void releaseApplyWindowInsetsListener() {
        Window window = getWindow();
        if (window != null) {
            window.getDecorView().setOnApplyWindowInsetsListener(null);
            this.mWindowInsetsListener = null;
        }
    }

    /* access modifiers changed from: private */
    public void releaseBehaviorPullUpListener() {
        if (getBehavior() instanceof COUIBottomSheetBehavior) {
            ((COUIBottomSheetBehavior) getBehavior()).setPullUpListener(null);
            this.mPanelPullUpListener = null;
        }
    }

    /* access modifiers changed from: private */
    public void releasePullUpToDismissPanelListener() {
        if (getBehavior() instanceof COUIBottomSheetBehavior) {
            ((COUIBottomSheetBehavior) getBehavior()).setPullUpToDismissPanelListener(null);
        }
    }

    private void releaseResizeHelper() {
        COUIPanelAdjustResizeHelper cOUIPanelAdjustResizeHelper = this.mAdjustResizeHelper;
        if (cOUIPanelAdjustResizeHelper != null) {
            cOUIPanelAdjustResizeHelper.releaseData();
            this.mAdjustResizeHelper = null;
        }
    }

    /* access modifiers changed from: private */
    public void removeOSDKViewTreeObserver() {
        com.oplus.wrapper.view.ViewTreeObserver viewTreeObserver = this.mOSDKViewTreeObserver;
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnComputeInternalInsetsListener(this.mOSDKComputeListener);
            this.mOSDKViewTreeObserver = null;
        }
    }

    /* access modifiers changed from: private */
    public void removeOnPreDrawListener() {
        View view = this.mOutsideView;
        if (view != null) {
            view.getViewTreeObserver().removeOnPreDrawListener(this.mOnPreDrawListener);
        }
    }

    private void resetAnimationFlag() {
        this.mAnimationFlag = 0;
    }

    private void resetNavigationBarColor() {
        setNavigationBarColor(getNavColor());
    }

    private void resetParentViewStyle(Configuration configuration) {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            COUIViewMarginUtil.setMargin(cOUIPanelPercentFrameLayout, 3, 0);
        }
    }

    private void resetWindowImeAnimFlags() {
        this.mAdjustResizeEnable = true;
        int i = 0;
        this.mIsNeedShowKeyboard = false;
        Window window = getWindow();
        getAdjustResizeHelper().setWindowType(window.getAttributes().type);
        int i2 = window.getAttributes().softInputMode & 15;
        if (i2 != 5 || isInMultiWindowMode() || this.mIsInWindowFloatingMode) {
            i = i2;
        } else {
            this.mIsNeedShowKeyboard = true;
        }
        window.setSoftInputMode(i | 48);
    }

    static int resolveDialogTheme(@NonNull Context context, @StyleRes int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.couiBottomSheetDialogStyle, typedValue, true);
        return typedValue.resourceId;
    }

    private void restoreScreenWidth() {
        if (this.mOriginWidth != -1) {
            try {
                Resources resources = getContext().getResources();
                Configuration configuration = resources.getConfiguration();
                configuration.screenWidthDp = this.mOriginWidth;
                resources.updateConfiguration(configuration, resources.getDisplayMetrics());
                Log.d(TAG, "restoreScreenWidth : PreferWidth=" + this.mPreferWidth + " ,OriginWidth=" + this.mOriginWidth);
                COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
                if (cOUIPanelPercentFrameLayout != null) {
                    cOUIPanelPercentFrameLayout.delPreferWidth();
                }
            } catch (Exception unused) {
                Log.d(TAG, "restoreScreenWidth : failed to updateConfiguration");
            }
        }
    }

    private boolean reversalAnimation(final Animator.AnimatorListener animatorListener, boolean z) {
        COUISpringAnimation cOUISpringAnimation;
        COUISpringAnimation cOUISpringAnimation2 = this.mTranslationAndScaleSpringAnimation;
        if (cOUISpringAnimation2 == null || !cOUISpringAnimation2.isRunning() || (cOUISpringAnimation = this.mAlphaSpringAnimation) == null || !cOUISpringAnimation.isRunning()) {
            return false;
        }
        if (z) {
            this.mTranslationAndScaleSpringAnimation.animateToFinalPosition(getRevertAnimationFinalPositionToShow());
            this.mAlphaSpringAnimation.animateToFinalPosition(getRevertAnimationFinalPositionToShow());
        } else {
            float max = Math.max(getRevertAnimationFinalPositionToHide(), (float) getTranslationDistance());
            this.mTranslationAndScaleSpringAnimation.animateToFinalPosition(max);
            this.mAlphaSpringAnimation.animateToFinalPosition(max);
            OnAnimationListener onAnimationListener = this.mAnimationListener;
            if (onAnimationListener != null) {
                onAnimationListener.onDismissAnimationStart();
            }
        }
        this.mTranslationAndScaleSpringAnimation.removeEndListener(this.mTranslationAndScaleEndListener);
        AnonymousClass30 r3 = new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.30
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f, float f2) {
                if (z2) {
                    animatorListener.onAnimationCancel(null);
                } else {
                    animatorListener.onAnimationEnd(null);
                }
            }
        };
        this.mTranslationAndScaleEndListener = r3;
        this.mTranslationAndScaleSpringAnimation.addEndListener(r3);
        return true;
    }

    private void saveActivityContextToGetMultiWindowInfo(Context context) {
        Activity contextToActivity = UIUtil.contextToActivity(context);
        if (contextToActivity != null) {
            this.mActivityWeakReference = new WeakReference<>(contextToActivity);
        }
    }

    private void setContentViewLocal(View view) {
        if (!this.mIsShowInDialogFragment) {
            ensureDraggableContentLayout();
            this.mDraggableConstraintLayout.removeContentView();
            this.mDraggableConstraintLayout.addContentView(view);
            super.setContentView(this.mDraggableConstraintLayout);
        } else {
            super.setContentView(view);
        }
        this.mContentView = view;
    }

    private void setDefaultSpringStartEndValue() {
        this.mStartValueOfTranslateAnimation = 0.0f;
        this.mEndValueOfTranslateAnimation = 100.0f;
    }

    private void setFocusChangeFalseIfHasnotEdittext() {
        if (this.mFocusChange == null && hasEditText((ViewGroup) getWindow().getDecorView().getRootView())) {
            this.mFocusChange = Boolean.TRUE;
        }
    }

    private void setFrameRate(ValueAnimator valueAnimator) {
        if (this.mIsVSdk && this.mDesignBottomSheetFrameLayout != null) {
            int i = this.mADFRFeatureType;
            if (i == 2) {
                valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(new AnimationVelocityCalculator(valueAnimator), valueAnimator) { // from class: com.oplus.aiunit.vision.nj2
                    public final /* synthetic */ AnimationVelocityCalculator b;
                    public final /* synthetic */ ValueAnimator c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        COUIBottomSheetDialog.this.lambda$setFrameRate$0(this.b, this.c, valueAnimator2);
                    }
                });
                valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.17
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        COUILog.d(COUIBottomSheetDialog.TAG, "LEVEL_HIGH_PRECISION onAnimatorEnd: DynamicFrameRateManager.FRAME_RATE_END");
                        DynamicFrameRateManager.setFrameRate(COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout, (int) COUIBottomSheetDialog.ANIMATION_TYPE_ID, -2, (Bundle) null);
                    }
                });
            } else if (i == 1) {
                valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.18
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        COUILog.d(COUIBottomSheetDialog.TAG, "LEVEL_LOW_PRECISION onAnimatorEnd: DynamicFrameRateManager.FRAME_RATE_END");
                        DynamicFrameRateManager.setFrameRate(COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout, (int) COUIBottomSheetDialog.ANIMATION_TYPE_ID, -2, (Bundle) null);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        super.onAnimationStart(animator);
                        COUILog.d(COUIBottomSheetDialog.TAG, "LEVEL_LOW_PRECISION onAnimatorStart: DynamicFrameRateManager.LOW_PRECISION_FRAME_RATE");
                        DynamicFrameRateManager.setFrameRate(COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout, (int) COUIBottomSheetDialog.ANIMATION_TYPE_ID, -1, (Bundle) null);
                    }
                });
            } else if (i == 0) {
                COUILog.d(TAG, "LEVEL_DEFAULT do nothing");
            }
        }
    }

    private void setNavigation() {
        if (this.mIsGestureNavigation) {
            getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() | 512);
            getWindow().setNavigationBarContrastEnforced(false);
            setNavigationBarColor(0);
            return;
        }
        getWindow().setDecorFitsSystemWindows(false);
        getWindow().setNavigationBarContrastEnforced(false);
    }

    private void setNavigationBarColor(@ColorInt int i) {
        if (unNeedNavigationCustomView()) {
            getWindow().setNavigationBarColor(i);
        } else {
            getWindow().setNavigationBarColor(0);
        }
        setNavigationCustomViewColor(i);
        COUILog.d(TAG, "setNavigationBarColor color: " + Integer.toHexString(i));
    }

    /* access modifiers changed from: private */
    public void setNavigationBarColorAlpha(float f) {
        int i = (int) (f * this.mOutsideViewBackgroundAlpha);
        if (i > 0) {
            setNavigationBarColor(Color.argb(i, 0, 0, 0));
            return;
        }
        setNavigationBarColor(0);
        getWindow().setNavigationBarContrastEnforced(false);
    }

    private void setNavigationCustomViewColor(@ColorInt int i) {
        View view;
        if (unNeedNavigationCustomView() || (view = this.mNavigationCustomView) == null) {
            return;
        }
        if (this.mCouiPanelEdgeToEdgeEnable) {
            view.setBackground(getNavigationDrawable(i));
        } else {
            view.setBackgroundColor(i);
        }
    }

    /* access modifiers changed from: private */
    public void setNavigationCustomViewHeight(WindowInsets windowInsets) {
        if (!unNeedNavigationCustomView() && windowInsets != null && this.mNavigationCustomView != null) {
            int i = windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom;
            this.mNavigationCustomView.getLayoutParams().height = Math.max(0, i);
        }
    }

    private void setPanelHeight() {
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout != null) {
            ViewGroup.LayoutParams layoutParams = cOUIPanelContentLayout.getLayoutParams();
            int i = this.mPanelHeight;
            if (i != 0) {
                layoutParams.height = i;
            }
            this.mDraggableConstraintLayout.setLayoutParams(layoutParams);
        }
        WindowInsets windowInsets = this.mApplyWindowInsets;
        if (windowInsets != null) {
            initMaxHeight(windowInsets);
        }
    }

    private void setPanelWidth() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            ViewGroup.LayoutParams layoutParams = cOUIPanelPercentFrameLayout.getLayoutParams();
            int i = this.mPanelWidth;
            if (i != 0) {
                layoutParams.width = i;
            }
            this.mDesignBottomSheetFrameLayout.setLayoutParams(layoutParams);
        }
    }

    /* access modifiers changed from: private */
    public void setPulledUpViewPaddingBottom(int i) {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout;
        if (this.mPulledUpView != null && (cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout) != null) {
            if (TextUtils.equals(cOUIPanelPercentFrameLayout.getClass().getSimpleName(), this.mPulledUpView.getClass().getSimpleName())) {
                i += this.mPanelPaddingBottom;
            }
            View view = this.mPulledUpView;
            view.setPadding(view.getPaddingLeft(), this.mPulledUpView.getPaddingTop(), this.mPulledUpView.getPaddingRight(), i);
        }
    }

    private void setSpringStartPosition(float f) {
        this.mAppearSpringAnim.setStartValue(f);
    }

    private void setStatusBarTransparentAndFont(Window window) {
        int i;
        if (window != null) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility() | 1024;
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            if (COUIDarkModeUtil.isNightMode(getContext())) {
                i = systemUiVisibility & -8193 & -17;
            } else {
                i = systemUiVisibility | 256;
            }
            decorView.setSystemUiVisibility(i);
        }
    }

    /* access modifiers changed from: private */
    public boolean shouldHandlePanelUpdateNavBarColor() {
        if (this.mIsHandlePanel) {
            return COUIPanelMultiWindowUtils.isNormalLandScreen(getContext(), this.mConfiguration);
        }
        return false;
    }

    private void snapToTop() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            this.mSnapStartBottom = cOUIPanelPercentFrameLayout.getBottom();
        }
        this.mIsAppearSpringAnimStared = true;
        this.mAppearSpringAnim.start();
    }

    private void startListeningForBackCallbacks(@NonNull View view) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
        if (findOnBackInvokedDispatcher != null) {
            AnonymousClass29 r0 = new OnBackInvokedCallback() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.29
                public void onBackInvoked() {
                    if (COUIBottomSheetDialog.this.mOnBackInvokedLocalListener != null) {
                        COUIBottomSheetDialog.this.mOnBackInvokedLocalListener.onBackInvokedLocal();
                    } else {
                        COUIBottomSheetDialog.this.onBackPressed();
                    }
                }
            };
            this.mOnBackInvokedCallback = r0;
            findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, r0);
        }
    }

    private void startReleaseAnim(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            this.mPanelViewTranslationAnimationSet.addListener(animatorListener);
        }
        this.mPanelViewTranslationAnimationSet.start();
    }

    private void startReleaseAnimInTinyScreen(float f, float f2, float f3, Animator.AnimatorListener animatorListener) {
        this.mPanelViewTranslationAnimationSet.playTogether(createPanelTranslateAnimation(f, f2, this.mTranslateHidingDuration, new COUIOutEaseInterpolator()), createOutsideAlphaAnimation(false, DEFAULT_ALPHA_HIDING_ANIMATOR_DURATION, new COUIEaseInterpolator()));
        startReleaseAnim(animatorListener);
    }

    private void startShowingAnim(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            this.mPanelViewTranslationAnimationSet.addListener(animatorListener);
        }
        this.mPanelViewTranslationAnimationSet.start();
    }

    private void startShowingAnimInTinyScreen(int i, Animator.AnimatorListener animatorListener) {
        float f;
        this.mPanelViewTranslationAnimationSet.playTogether(createOutsideAlphaAnimation(true, SHOW_HEIGHT_ANIM_DURATION_IN_TINY_SCREEN, (PathInterpolator) OUTSIDE_ALPHA_ANIM_INTERPOLATOR));
        if (this.mFirstShowCollapsed) {
            f = (float) this.mPeekHeight;
        } else {
            f = (float) (getContentViewHeightWithMargins() + i);
        }
        setSpringStartPosition(f);
        snapToTop();
        startShowingAnim(animatorListener);
    }

    private void stopCurrentRunningViewTranslationAnim() {
        AnimatorSet animatorSet = this.mPanelViewTranslationAnimationSet;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.mIsInterruptingAnim = true;
            this.mPanelViewTranslationAnimationSet.end();
        }
        COUISpringAnimation cOUISpringAnimation = this.mTranslationAndScaleSpringAnimation;
        if (cOUISpringAnimation != null && cOUISpringAnimation.isRunning()) {
            this.mTranslationAndScaleSpringAnimation.cancel();
        }
        COUISpringAnimation cOUISpringAnimation2 = this.mAlphaSpringAnimation;
        if (cOUISpringAnimation2 != null && cOUISpringAnimation2.isRunning()) {
            this.mAlphaSpringAnimation.cancel();
        }
        if (this.mIsInTinyScreen && this.mIsAppearSpringAnimStared) {
            this.mAppearSpringAnim.cancel();
        }
    }

    private void stopFeedbackAnimation() {
        f4l f4l = this.mDisableFastCloseFeedbackSpring;
        if (f4l != null && f4l.c.b != 0.0d) {
            f4l.c();
            this.mDisableFastCloseFeedbackSpring = null;
        }
    }

    private void stopListeningForBackCallbacks(@NonNull View view) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher findOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
        if (findOnBackInvokedDispatcher != null && (onBackInvokedCallback = this.mOnBackInvokedCallback) != null) {
            findOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(onBackInvokedCallback);
            this.mOnBackInvokedCallback = null;
        }
    }

    /* access modifiers changed from: private */
    public void superDismiss() {
        if (DEBUG) {
            Log.d(TAG, "superDismiss");
        }
        try {
            super.dismiss();
            OnAnimationListener onAnimationListener = this.mAnimationListener;
            if (onAnimationListener != null) {
                onAnimationListener.onDismissAnimationEnd();
            }
        } catch (Exception e) {
            Log.e(TAG, e.getMessage(), e);
        }
    }

    /* access modifiers changed from: private */
    public void translateUpdate(float f) {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            cOUIPanelPercentFrameLayout.setTranslationY(f);
            if (!this.mIsInterruptingAnim) {
                this.mCurrentParentViewTranslationY = f;
            }
            this.mIsInterruptingAnim = false;
        }
    }

    private boolean unNeedNavigationCustomView() {
        if (this.mIsGestureNavigation || this.mDesignBottomSheetFrameLayout == null) {
            return true;
        }
        return false;
    }

    private void updateBottomSheetCenterVertical() {
        int i;
        View view = this.mCoordinatorLayout;
        if (view == null) {
            Log.w(TAG, "updateBottomSheetCenterVertical: directly return for mCoordinatorLayout is null");
        } else if (this.mDesignBottomSheetFrameLayout == null) {
            Log.i(TAG, "updateBottomSheetCenterVertical: directly return for mDesignBottomSheetFrameLayout is null");
        } else {
            int measuredHeight = view.getMeasuredHeight();
            ViewGroup.LayoutParams layoutParams = this.mDesignBottomSheetFrameLayout.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                i = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            } else {
                i = 0;
            }
            int max = (int) Math.max(0.0f, (((float) (measuredHeight - i)) / this.mDesignBottomSheetFrameLayout.getRatio()) - (((float) this.mDesignBottomSheetFrameLayout.getHeight()) / this.mDesignBottomSheetFrameLayout.getRatio()));
            if (this.mDesignBottomSheetFrameLayout.getBottom() + max <= measuredHeight) {
                this.mDesignBottomSheetFrameLayout.setY((float) max);
            }
        }
    }

    private void updateFitToContents() {
        if (this.mIsHandlePanel) {
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
            if (cOUIPanelPercentFrameLayout == null) {
                Log.e(TAG, "updateFitToContents: mDesignBottomSheetFrameLayout is null");
            } else {
                COUIBottomSheetBehavior.from(cOUIPanelPercentFrameLayout).setFitToContents(COUIPanelMultiWindowUtils.isNormalLandScreen(getContext(), this.mConfiguration));
            }
        }
    }

    private void updateListeningForBackCallbacks() {
        if (this.mCancelable) {
            startListeningForBackCallbacks(this.mDesignBottomSheetFrameLayout);
        } else {
            stopListeningForBackCallbacks(this.mDesignBottomSheetFrameLayout);
        }
    }

    private void updatePaddingBottom() {
        boolean z;
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            int i = 0;
            if (cOUIPanelPercentFrameLayout.getRatio() == 2.0f) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                i = this.mDefaultPaddingBottom;
            }
            this.mPanelPaddingBottom = i;
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout2 = this.mDesignBottomSheetFrameLayout;
            cOUIPanelPercentFrameLayout2.setPaddingRelative(cOUIPanelPercentFrameLayout2.getPaddingStart(), this.mDesignBottomSheetFrameLayout.getPaddingTop(), this.mDesignBottomSheetFrameLayout.getPaddingEnd(), this.mPanelPaddingBottom);
            ((COUIBottomSheetBehavior) getBehavior()).setPanelPaddingBottom(this.mPanelPaddingBottom);
        }
    }

    /* access modifiers changed from: private */
    public void updatePanelMarginBottom(Configuration configuration, WindowInsets windowInsets) {
        if (windowInsets != null && configuration != null && this.mDesignBottomSheetFrameLayout != null) {
            int panelMarginBottom = COUIPanelMultiWindowUtils.getPanelMarginBottom(getContext(), configuration, windowInsets, this.mIsHandlePanel, this.mCouiPanelEdgeToEdgeEnable);
            CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) this.mDesignBottomSheetFrameLayout.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin != panelMarginBottom) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = panelMarginBottom;
            }
        }
    }

    public boolean canPullUp() {
        return this.mCanPullUp;
    }

    public void delPreferWidth() {
        restoreScreenWidth();
        this.mPreferWidth = -1;
        this.mOriginWidth = -1;
        Log.d(TAG, "delPreferWidth");
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        stopFeedbackAnimation();
        dismiss(true);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(@NonNull MotionEvent motionEvent) {
        COUIPanelContentLayout cOUIPanelContentLayout;
        int action = motionEvent.getAction();
        if ((action == 1 || action == 3) && (cOUIPanelContentLayout = this.mDraggableConstraintLayout) != null && cOUIPanelContentLayout.mIsTurnOnAnim) {
            cOUIPanelContentLayout.mIsTurnOnAnim = false;
            cOUIPanelContentLayout.dragBgEndAnim();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public COUIPanelAdjustResizeHelper getAdjustResizeHelper() {
        if (this.mAdjustResizeHelper == null) {
            this.mAdjustResizeHelper = new COUIPanelAdjustResizeHelper();
        }
        return this.mAdjustResizeHelper;
    }

    public boolean getCanPerformHapticFeedback() {
        return this.mCanPerformHapticFeedback;
    }

    public Button getCenterButton() {
        if (getWindow() != null) {
            return (Button) getWindow().findViewById(16908315);
        }
        return null;
    }

    public View getContentView() {
        return this.mContentView;
    }

    public int getDialogHeight() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            return cOUIPanelPercentFrameLayout.getHeight();
        }
        return 0;
    }

    public int getDialogMaxHeight() {
        View view = this.mCoordinatorLayout;
        if (view != null) {
            return view.getMeasuredHeight();
        }
        return 0;
    }

    public COUIPanelContentLayout getDragableLinearLayout() {
        return this.mDraggableConstraintLayout;
    }

    public boolean getIsHandlePanel() {
        return this.mIsHandlePanel;
    }

    public boolean getIsInWindowFloatingMode() {
        return this.mIsInWindowFloatingMode;
    }

    public Button getLeftButton() {
        if (getWindow() != null) {
            return (Button) getWindow().findViewById(16908314);
        }
        return null;
    }

    public float getOutsideViewAlpha(float f) {
        if (!this.mIsInTinyScreen) {
            return f;
        }
        return Math.max(0.0f, f - 0.5f) * 2.0f;
    }

    public int getPeekHeight() {
        return this.mPeekHeight;
    }

    public Button getRightButton() {
        if (getWindow() != null) {
            return (Button) getWindow().findViewById(16908313);
        }
        return null;
    }

    @Override // android.app.Dialog
    public void hide() {
        COUIPanelContentLayout cOUIPanelContentLayout;
        if (!this.mIsShowInDialogFragment || (cOUIPanelContentLayout = this.mDraggableConstraintLayout) == null || cOUIPanelContentLayout.findFocus() == null) {
            super.hide();
        }
    }

    public void hideDragView() {
        COUIPanelBarView cOUIPanelBarView = this.mPanelBarView;
        if (cOUIPanelBarView != null) {
            cOUIPanelBarView.setVisibility(4);
        }
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout != null && cOUIPanelContentLayout.getDrawLayout() != null) {
            setHideDragViewHeight();
            this.mDraggableConstraintLayout.getDrawLayout().setVisibility(4);
            if (this.mDraggableConstraintLayout.getDragBgView() != null) {
                this.mDraggableConstraintLayout.getDragBgView().setVisibility(8);
            }
        }
    }

    public boolean isFirstShowCollapsed() {
        return this.mFirstShowCollapsed;
    }

    public boolean isPanelHeightChangeAnimRunning() {
        return ((COUIBottomSheetBehavior) getBehavior()).isPanelHeightChangeAnimRunning();
    }

    public boolean isSkipCollapsed() {
        return this.mSkipCollapsed;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        this.mIsAppearSpringAnimStared = false;
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (!(cOUIPanelPercentFrameLayout == null || this.mSnapStartBottom == -1)) {
            cOUIPanelPercentFrameLayout.layout(cOUIPanelPercentFrameLayout.getLeft(), this.mDesignBottomSheetFrameLayout.getTop(), this.mDesignBottomSheetFrameLayout.getRight(), this.mSnapStartBottom);
        }
        this.mSnapStartBottom = -1;
        BottomSheetDialogAnimatorListener bottomSheetDialogAnimatorListener = this.mBottomSheetDialogAnimatorListener;
        if (bottomSheetDialogAnimatorListener != null) {
            bottomSheetDialogAnimatorListener.onBottomSheetDialogExpanded();
        }
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
    public void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null && this.mSnapStartBottom != -1) {
            if (f < 0.0f) {
                cOUIPanelPercentFrameLayout.layout(cOUIPanelPercentFrameLayout.getLeft(), this.mDesignBottomSheetFrameLayout.getTop(), this.mDesignBottomSheetFrameLayout.getRight(), (int) (((float) this.mSnapStartBottom) - f));
            }
            this.mDesignBottomSheetFrameLayout.setTranslationY(f);
            if (!this.mIsInterruptingAnim) {
                this.mCurrentParentViewTranslationY = this.mDesignBottomSheetFrameLayout.getTranslationY();
            }
            this.mIsInterruptingAnim = false;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        enforceChangeScreenWidth();
        refreshParams();
        resetWindowImeAnimFlags();
        setStatusBarTransparentAndFont(getWindow());
        registerPreDrawListener();
        registerApplicationConfigChangeListener();
        registerBehaviorPullUpListener();
        registerPullUpToDismissPanelListener();
        initWindowInsetsListener();
        setNavigation();
        if (this.mDesignBottomSheetFrameLayout != null) {
            updateListeningForBackCallbacks();
        }
        if (!this.mIsExecutingDismissAnim) {
            updatePanelMarginBottom(this.mConfiguration, this.mApplyWindowInsets);
        }
    }

    @Override // androidx.activity.ComponentDialog, android.app.Dialog
    public void onBackPressed() {
        WeakReference<Activity> weakReference = this.mActivityWeakReference;
        if (!(weakReference == null || weakReference.get() == null || !this.mIsExecutingDismissAnim)) {
            this.mActivityWeakReference.get().onBackPressed();
        }
        super.onBackPressed();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mConfiguration = getContext().getResources().getConfiguration();
        int identifier = getContext().getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            this.mStatusBarHeight = getContext().getResources().getDimensionPixelSize(identifier);
        }
        if (this.mIsInTinyScreen) {
            initPhysics();
        }
        initBehavior();
        initWindow();
        initDraggableConstraintLayoutSize();
        if (this.mFrameRate && COUIVersionUtil.checkOPlusViewSubSDK(34, 10)) {
            this.mADFRFeatureType = DynamicFrameRateManager.getDynamicFrameRateType();
            this.mIsVSdk = true;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        releaseResizeHelper();
        releaseApplyWindowInsetsListener();
        cancelAnim(this.mPanelViewTranslationAnimationSet);
        cancelAnim(this.mTranslationAndScaleSpringAnimation);
        cancelAnim(this.mAlphaSpringAnimation);
        releaseApplicationConfigChangeListener();
        releaseBehaviorPullUpListener();
        releasePullUpToDismissPanelListener();
        restoreScreenWidth();
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            stopListeningForBackCallbacks(cOUIPanelPercentFrameLayout);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.app.Dialog
    public void onRestoreInstanceState(@NonNull Bundle bundle) {
        this.mFocusChange = Boolean.valueOf(bundle.getBoolean(STATE_FOCUS_CHANGES, getFocusChange()));
        super.onRestoreInstanceState(bundle);
    }

    @Override // androidx.activity.ComponentDialog, android.app.Dialog
    @NonNull
    public Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        onSaveInstanceState.putBoolean(STATE_FOCUS_CHANGES, getFocusChange());
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (z) {
            setFocusChangeFalseIfHasnotEdittext();
        }
        super.onWindowFocusChanged(z);
    }

    public void refresh() {
        if (this.mDraggableConstraintLayout != null) {
            Drawable drawable = null;
            TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(null, R$styleable.COUIBottomSheetDialog, 0, R$style.DefaultBottomSheetDialog);
            this.mPanelDragViewDrawable = getTypedArrayDrawable(obtainStyledAttributes, R$styleable.COUIBottomSheetDialog_panelDragViewIcon, R$drawable.coui_panel_drag_view);
            this.mPanelDragViewDrawableTintColor = obtainStyledAttributes.getColor(R$styleable.COUIBottomSheetDialog_panelDragViewTintColor, COUIContextUtil.getAttrColor(getContext(), com.support.appcompat.R$attr.couiColorControls));
            this.mPanelBackground = getTypedArrayDrawable(obtainStyledAttributes, R$styleable.COUIBottomSheetDialog_panelBackground, R$drawable.coui_default_panel_bg_without_shadow);
            this.mPanelBackgroundTintColor = obtainStyledAttributes.getColor(R$styleable.COUIBottomSheetDialog_panelBackgroundTintColor, COUIContextUtil.getAttrColor(getContext(), com.support.appcompat.R$attr.couiColorSurface));
            obtainStyledAttributes.recycle();
            Drawable drawable2 = this.mPanelDragViewDrawable;
            if (!(drawable2 == null || this.mDraggableConstraintLayout == null)) {
                drawable2.setTint(this.mPanelDragViewDrawableTintColor);
                this.mDraggableConstraintLayout.setDragViewDrawable(this.mPanelDragViewDrawable);
                this.mDraggableConstraintLayout.refresh();
            }
            if (this.mPanelBackground != null && this.mDraggableConstraintLayout != null) {
                if (getWindow() != null && !COUINavigationBarUtil.isGestureNavigation(getContext())) {
                    setNavigationBarColor(getNavColor());
                }
                this.mPanelBackground.setTint(this.mPanelBackgroundTintColor);
                COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
                if (this.mIsShowInDialogFragment) {
                    drawable = this.mPanelBackground;
                }
                cOUIPanelContentLayout.setBackground(drawable);
                COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
                if (cOUIPanelPercentFrameLayout != null) {
                    cOUIPanelPercentFrameLayout.setBackground(this.mPanelBackground);
                }
            }
        }
    }

    public void setAnchorView(View view) {
        if (view != null) {
            Log.e(TAG, "setAnchorView: ---------");
            this.mAnchorView = view;
            getBehavior().setDraggable(false);
        }
    }

    public void setAnimationListener(OnAnimationListener onAnimationListener) {
        this.mAnimationListener = onAnimationListener;
    }

    public void setBottomButtonBar(boolean z, String str, View.OnClickListener onClickListener, String str2, View.OnClickListener onClickListener2, String str3, View.OnClickListener onClickListener3) {
        ensureDraggableContentLayout();
        this.mDraggableConstraintLayout.setUpBottomBar(z, str, onClickListener, str2, onClickListener2, str3, onClickListener3);
    }

    public void setBottomSheetDialogAnimatorListener(BottomSheetDialogAnimatorListener bottomSheetDialogAnimatorListener) {
        this.mBottomSheetDialogAnimatorListener = bottomSheetDialogAnimatorListener;
    }

    public void setCanPerformHapticFeedback(boolean z) {
        this.mCanPerformHapticFeedback = z;
    }

    public void setCanPullUp(boolean z) {
        COUIPanelPullUpListener cOUIPanelPullUpListener;
        if (this.mCanPullUp != z) {
            this.mCanPullUp = z;
            if (getBehavior() instanceof COUIBottomSheetBehavior) {
                if (this.mCanPullUp) {
                    cOUIPanelPullUpListener = getPanelPullUpListener();
                } else {
                    cOUIPanelPullUpListener = null;
                }
                this.mPanelPullUpListener = cOUIPanelPullUpListener;
                ((COUIBottomSheetBehavior) getBehavior()).setPullUpListener(this.mPanelPullUpListener);
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.mCancelable != z) {
            this.mCancelable = z;
            if (this.mDesignBottomSheetFrameLayout != null && getWindow() != null) {
                updateListeningForBackCallbacks();
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.mCancelable) {
            this.mCancelable = true;
            if (!(this.mDesignBottomSheetFrameLayout == null || getWindow() == null)) {
                startListeningForBackCallbacks(this.mDesignBottomSheetFrameLayout);
            }
        }
        this.mCanceledOnTouchOutside = z;
    }

    public void setCenterButton(String str, View.OnClickListener onClickListener) {
        ensureDraggableContentLayout();
        this.mDraggableConstraintLayout.setCenterButton(str, onClickListener);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public void setContentView(int i) {
        setContentView(getLayoutInflater().inflate(i, (ViewGroup) null));
    }

    public void setCouiPanelEdgeToEdgeEnable(boolean z) {
        if (this.mCouiPanelEdgeToEdgeEnable != z) {
            this.mCouiPanelEdgeToEdgeEnable = z;
            initPeekHeight();
            getAdjustResizeHelper().setCouiPanelEdgeToEdgeEnable(this.mCouiPanelEdgeToEdgeEnable);
        }
    }

    public void setDialogOffsetListener(DialogOffsetListener dialogOffsetListener) {
        this.mDialogOffsetListener = dialogOffsetListener;
    }

    public void setDisableSubExpand(boolean z) {
        this.mDisableSubExpand = z;
    }

    public void setDragableLinearLayout(COUIPanelContentLayout cOUIPanelContentLayout) {
        setDragableLinearLayout(cOUIPanelContentLayout, false);
    }

    public void setDraggable(boolean z) {
        if (this.mIsDraggable != z) {
            this.mIsDraggable = z;
            getBehavior().setDraggable(this.mIsDraggable);
        }
    }

    @Deprecated
    public void setExecuteNavColorAnimAfterDismiss(boolean z) {
        this.mIsExecuteNavColorAnimAfterDismiss = z;
    }

    @Deprecated
    public void setFinalNavColorAfterDismiss(@ColorInt int i) {
        this.mFinalNavColorAfterDismiss = i;
    }

    public void setFirstShowCollapsed(boolean z) {
        this.mFirstShowCollapsed = z;
    }

    public void setFollowWindowChange(boolean z) {
        this.mFocusChange = Boolean.valueOf(z);
    }

    public void setGlobalDrag(boolean z) {
        this.mGlobalDrag = z;
    }

    public void setHandleViewHasPressAnim(boolean z) {
        if (this.mHandleViewHasPressAnim != z) {
            this.mHandleViewHasPressAnim = z;
            COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
            if (cOUIPanelContentLayout != null) {
                if (z) {
                    cOUIPanelContentLayout.setDragViewPressAnim(true);
                } else {
                    cOUIPanelContentLayout.removeDragViewPressAnim();
                }
            }
        }
    }

    public void setHeight(int i) {
        this.mPanelHeight = i;
        setPanelHeight();
    }

    public void setHeightChangeAnim(boolean z) {
        ((COUIBottomSheetBehavior) getBehavior()).setHeightChangeAnim(z);
    }

    public void setHideDragViewHeight(int i) {
        COUIPanelContentLayout cOUIPanelContentLayout;
        this.mHideDragViewHeight = i;
        if (!this.mIsHandlePanel && (cOUIPanelContentLayout = this.mDraggableConstraintLayout) != null && cOUIPanelContentLayout.getDrawLayout() != null) {
            setHideDragViewHeight();
        }
    }

    public void setIsHandlePanel(boolean z) {
        if (this.mIsHandlePanel != z) {
            this.mIsHandlePanel = z;
            if (this.mDraggableConstraintLayout != null) {
                if (z) {
                    showDragView();
                } else {
                    hideDragView();
                }
            }
        }
    }

    public void setIsInTinyScreen(boolean z, boolean z2) {
        this.mIsInTinyScreen = z;
        this.mIsFullScreenInTinyScreen = z2;
    }

    public void setIsInWindowFloatingMode(boolean z) {
        this.mIsInWindowFloatingMode = z;
    }

    public void setIsNeedOutsideViewAnim(boolean z) {
        this.mIsNeedOutsideViewAnim = z;
    }

    public void setIsShowInMaxHeight(boolean z) {
        int i;
        this.mIsShowInMaxHeight = z;
        if (z) {
            i = -1;
        } else {
            i = -2;
        }
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout != null) {
            cOUIPanelContentLayout.setLayoutAtMaxHeight(z);
        }
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            ViewGroup.LayoutParams layoutParams = cOUIPanelPercentFrameLayout.getLayoutParams();
            layoutParams.height = i;
            this.mDesignBottomSheetFrameLayout.setLayoutParams(layoutParams);
            ((COUIBottomSheetBehavior) getBehavior()).setLayoutAtMaxHeight(this.mIsShowInMaxHeight);
        }
    }

    public void setLeftButton(String str, View.OnClickListener onClickListener) {
        ensureDraggableContentLayout();
        this.mDraggableConstraintLayout.setLeftButton(str, onClickListener);
    }

    public void setNavColor(@ColorInt int i) {
        this.mNavColor = i;
        if (getWindow() != null) {
            setNavigationBarColor(getNavColor());
        }
    }

    public void setOnBackInvokedLocalListener(OnBackInvokedLocalListener onBackInvokedLocalListener) {
        this.mOnBackInvokedLocalListener = onBackInvokedLocalListener;
    }

    public void setOnPanelHeightChangeAnimListener(COUIBottomSheetBehavior.OnPanelHeightChangeAnimListener onPanelHeightChangeAnimListener) {
        ((COUIBottomSheetBehavior) getBehavior()).setOnPanelHeightChangeAnimListener(onPanelHeightChangeAnimListener);
    }

    public void setOutSideViewTouchListener(View.OnTouchListener onTouchListener) {
        if (this.mOutsideView == null) {
            this.mOutsideView = findViewById(R$id.panel_outside);
        }
        this.mOutSideViewTouchListener = onTouchListener;
        View view = this.mOutsideView;
        if (view != null) {
            view.setOnTouchListener(onTouchListener);
        }
    }

    public void setOutsideMaskColor(int i) {
        View view = this.mOutsideView;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setPanelBackground(Drawable drawable) {
        if (this.mDesignBottomSheetFrameLayout != null && drawable != null && this.mPanelBackground != drawable) {
            this.mPanelBackground = drawable;
            COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
            if (cOUIPanelContentLayout != null) {
                if (!this.mIsShowInDialogFragment) {
                    drawable = null;
                }
                cOUIPanelContentLayout.setBackground(drawable);
            }
            this.mDesignBottomSheetFrameLayout.setBackground(this.mPanelBackground);
        }
    }

    public void setPanelBackgroundTintColor(int i) {
        Drawable drawable;
        if (this.mDesignBottomSheetFrameLayout != null && this.mPanelBackground != null && this.mPanelBackgroundTintColor != i) {
            this.mPanelBackgroundTintColor = i;
            if (getWindow() != null && !COUINavigationBarUtil.isGestureNavigation(getContext())) {
                setNavigationBarColor(getNavColor());
            }
            this.mPanelBackground.setTint(this.mPanelBackgroundTintColor);
            COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
            if (cOUIPanelContentLayout != null) {
                if (this.mIsShowInDialogFragment) {
                    drawable = this.mPanelBackground;
                } else {
                    drawable = null;
                }
                cOUIPanelContentLayout.setBackground(drawable);
            }
            this.mDesignBottomSheetFrameLayout.setBackground(this.mPanelBackground);
        }
    }

    public void setPanelBarViewColor(int i) {
        COUIPanelBarView cOUIPanelBarView = this.mPanelBarView;
        if (cOUIPanelBarView != null) {
            cOUIPanelBarView.setBarColor(i);
        }
    }

    public void setPanelDismissTranslateDuration(float f) {
        this.mTranslateHidingDuration = f;
    }

    public void setPanelDragViewDrawable(Drawable drawable) {
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout != null && drawable != null && this.mPanelDragViewDrawable != drawable) {
            this.mPanelDragViewDrawable = drawable;
            cOUIPanelContentLayout.setDragViewDrawable(drawable);
        }
    }

    public void setPanelDragViewDrawableTintColor(int i) {
        Drawable drawable;
        if (this.mDraggableConstraintLayout != null && (drawable = this.mPanelDragViewDrawable) != null && this.mPanelDragViewDrawableTintColor != i) {
            this.mPanelDragViewDrawableTintColor = i;
            drawable.setTint(i);
            this.mDraggableConstraintLayout.setDragViewDrawable(this.mPanelDragViewDrawable);
        }
    }

    public void setPeekHeight(int i) {
        this.mPeekHeight = i;
    }

    public void setPhysicsParams(float f, float f2) {
        this.mAppearStiffness = f;
        this.mAppearDampingRatio = f2;
    }

    public void setPreferWidth(int i) {
        this.mPreferWidth = i;
        ci5.a(new StringBuilder("setPreferWidth =："), this.mPreferWidth, TAG);
    }

    public void setRegisterConfigurationChangeCallBack(boolean z) {
        this.mRegisterConfigurationChangeCallBack = z;
    }

    public void setRightButton(String str, View.OnClickListener onClickListener) {
        ensureDraggableContentLayout();
        this.mDraggableConstraintLayout.setRightButton(str, onClickListener);
    }

    public void setShouldRegisterWindowInsetsListener(boolean z) {
        this.mShouldRegisterWindowInsetsListener = z;
    }

    public void setShowInDialogFragment(boolean z) {
        this.mIsShowInDialogFragment = z;
    }

    public void setSkipCollapsed(boolean z) {
        this.mSkipCollapsed = z;
    }

    public void setSupportExitBlockingAnimation(boolean z) {
        if (COUIVersionUtil.checkOPlusViewSubSDK(34, 10) && this.mSupportExitBlockingAnimation != z) {
            this.mSupportExitBlockingAnimation = z;
            operateBlockingAnimation();
        }
    }

    public void setWidth(int i) {
        this.mPanelWidth = i;
        setPanelWidth();
    }

    @Override // android.app.Dialog
    public void show() {
        if (!isShowing() || !this.mIsExecutingDismissAnim || !this.mSupportExitBlockingAnimation) {
            super.show();
        } else {
            doParentViewTranslationShowingAnim(0, getPanelShowAnimListener());
        }
    }

    public void showDragView() {
        COUIPanelBarView cOUIPanelBarView = this.mPanelBarView;
        if (cOUIPanelBarView != null) {
            cOUIPanelBarView.setVisibility(0);
        }
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout != null && cOUIPanelContentLayout.getDrawLayout() != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mDraggableConstraintLayout.getDrawLayout().getLayoutParams();
            marginLayoutParams.height = getContext().getResources().getDimensionPixelSize(com.support.panel.R$dimen.coui_panel_drag_view_height);
            marginLayoutParams.topMargin = getContext().getResources().getDimensionPixelSize(com.support.panel.R$dimen.coui_panel_drag_view_shadow_margin_top);
            this.mDraggableConstraintLayout.getDrawLayout().setLayoutParams(marginLayoutParams);
            this.mDraggableConstraintLayout.getDrawLayout().setVisibility(0);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public <T> T typeCasting(Class<T> cls, Object obj) {
        if (obj == 0 || !cls.isInstance(obj)) {
            return null;
        }
        return obj;
    }

    public boolean updateFollowHandPanelLocation() {
        if (this.mDesignBottomSheetFrameLayout == null) {
            Log.e(TAG, "update follow hand panel while config change error.");
            return false;
        }
        boolean isFollowHand = isFollowHand();
        this.mDesignBottomSheetFrameLayout.setHasAnchor(isFollowHand);
        boolean haveEnoughSpace = haveEnoughSpace();
        if (!isFollowHand || !haveEnoughSpace) {
            updateBottomSheetCenterVertical();
            this.mDesignBottomSheetFrameLayout.setElevation(0.0f);
            this.mOutsideView.setAlpha(1.0f);
            this.mCurrentOutsideAlpha = 1.0f;
            this.mDesignBottomSheetFrameLayout.setTranslationY(0.0f);
            this.mDesignBottomSheetFrameLayout.setTranslationX(0.0f);
            return true;
        }
        this.mOutsideView.setAlpha(0.0f);
        this.mCurrentOutsideAlpha = 0.0f;
        offsetViewTo();
        return true;
    }

    public void updateLayoutWhileConfigChange(@NonNull Configuration configuration) {
        refreshColorMask();
        enforceChangeScreenWidth(configuration);
        this.mConfiguration = configuration;
        this.mIsGestureNavigation = COUINavigationBarUtil.isGestureNavigation(getContext());
        getAdjustResizeHelper().resetInnerStatus();
        if (this.mDesignBottomSheetFrameLayout != null) {
            largeScreenLimitMaxSize();
            this.mDesignBottomSheetFrameLayout.updateLayoutWhileConfigChange(configuration);
            if (!this.mIsHandlePanel || COUIPanelMultiWindowUtils.isNormalScreen(getContext(), this.mConfiguration)) {
                resetNavigationBarColor();
            }
            setNavigation();
        }
        updateFitToContents();
        initNavigationView();
        updatePaddingBottom();
        initCoordinateInsets(this.mApplyWindowInsets);
        if (!this.mIsExecutingDismissAnim) {
            updatePanelMarginBottom(this.mConfiguration, this.mApplyWindowInsets);
        }
    }

    public COUIBottomSheetDialog(@NonNull Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        this(context, R$style.DefaultBottomSheetDialog);
        setCancelable(z);
        setOnCancelListener(onCancelListener);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public void setContentView(View view) {
        if (view != null) {
            COUIThemeOverlay.getInstance().applyThemeOverlays(getContext());
            setContentViewLocal(view);
            initView();
            return;
        }
        throw new IllegalArgumentException("ContentView can't be null");
    }

    public void setDragableLinearLayout(COUIPanelContentLayout cOUIPanelContentLayout, boolean z) {
        this.mDraggableConstraintLayout = cOUIPanelContentLayout;
        if (!this.mIsHandlePanel) {
            hideDragView();
        }
        boolean z2 = true;
        if (cOUIPanelContentLayout != null) {
            this.mPulledUpView = (ViewGroup) this.mDraggableConstraintLayout.getParent();
            cOUIPanelContentLayout.setLayoutAtMaxHeight(this.mIsShowInMaxHeight);
            if (this.mHandleViewHasPressAnim) {
                cOUIPanelContentLayout.setDragViewPressAnim(true);
            }
            cOUIPanelContentLayout.setDragViewDrawable(this.mPanelDragViewDrawable);
        }
        if (z) {
            refresh();
        } else if (cOUIPanelContentLayout != null) {
            WindowInsets windowInsets = this.mApplyWindowInsets;
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
            z2 = false;
            if (cOUIPanelPercentFrameLayout == null || cOUIPanelPercentFrameLayout.getRatio() != 1.0f) {
            }
            cOUIPanelContentLayout.setNavigationMargin(null, windowInsets, z2, this.mCouiPanelEdgeToEdgeEnable);
        }
        initDraggableConstraintLayoutSize();
    }

    private void cancelAnim(COUISpringAnimation cOUISpringAnimation) {
        if (cOUISpringAnimation != null && cOUISpringAnimation.isRunning()) {
            cOUISpringAnimation.cancel();
        }
    }

    public void dismiss(boolean z) {
        if (!isShowing() || !z || this.mIsExecutingDismissAnim) {
            superDismiss();
            return;
        }
        hideKeyboard();
        if (getBehavior().getState() != 5) {
            dismissWithInterruptibleAnim();
        }
    }

    private void setHideDragViewHeight() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mDraggableConstraintLayout.getDrawLayout().getLayoutParams();
        int i = this.mHideDragViewHeight;
        if (i > 0) {
            marginLayoutParams.height = i;
        } else {
            marginLayoutParams.height = getContext().getResources().getDimensionPixelSize(com.support.panel.R$dimen.coui_panel_drag_view_hide_height);
        }
        marginLayoutParams.topMargin = 0;
        this.mDraggableConstraintLayout.getDrawLayout().setLayoutParams(marginLayoutParams);
    }

    public COUIBottomSheetDialog(@NonNull Context context, @StyleRes int i, float f, float f2) {
        this(context, i);
        this.mPhysicsFrequency = f;
        this.mPhysicsDampingRatio = f2;
    }

    public COUIBottomSheetDialog(@NonNull Context context, @StyleRes int i) {
        super(context, resolveDialogTheme(context, i));
        this.mTemtRect = new Rect();
        this.mHandleViewHasPressAnim = true;
        this.mIsShowInDialogFragment = false;
        this.mCancelable = true;
        this.mCanceledOnTouchOutside = true;
        this.mCanPullUp = true;
        this.mCurrentSpringTotalOffset = 0;
        this.mCoordinatorLayoutMinInsetsTop = 0;
        this.mCoordinatorLayoutPaddingExtra = 0;
        this.mPeekHeight = 0;
        this.mSkipCollapsed = true;
        this.mFirstShowCollapsed = false;
        this.mCurrentParentViewTranslationY = 0.0f;
        this.mCurrentOutsideAlpha = 0.0f;
        this.mIsInterruptingAnim = false;
        this.mWindowInsetsListener = null;
        this.mPanelPullUpListener = null;
        this.mNavColor = Integer.MAX_VALUE;
        this.mWindowInsetsAnimEnable = false;
        this.mIsInWindowFloatingMode = false;
        this.mCanPerformHapticFeedback = false;
        this.mRegisterConfigurationChangeCallBack = true;
        this.mIsNeedShowKeyboard = false;
        this.mIsNeedOutsideViewAnim = true;
        this.mFocusChange = null;
        this.mIsDraggable = true;
        this.mTranslateHidingDuration = DEFAULT_TRANSLATE_HIDING_ANIMATOR_DURATION;
        this.mPanelBarView = null;
        this.mBottomSheetDialogAnimatorListener = null;
        this.mDisableSubExpand = false;
        this.mGlobalDrag = true;
        this.mPhysicsFrequency = Float.MIN_VALUE;
        this.mPhysicsDampingRatio = Float.MIN_VALUE;
        this.mAnchorView = null;
        this.mStatusBarHeight = 0;
        this.mSnapStartBottom = -1;
        this.mAppearStiffness = Float.MIN_VALUE;
        this.mAppearDampingRatio = Float.MIN_VALUE;
        this.mIsAppearSpringAnimStared = false;
        this.mShouldRegisterWindowInsetsListener = true;
        this.mPreferWidth = -1;
        this.mOriginWidth = -1;
        this.isLargeScreenLimitMaxSize = false;
        this.mIsHandlePanel = false;
        this.mIsGestureNavigation = true;
        this.mHideDragViewHeight = 0;
        this.mFrameRate = true;
        this.mAnimationFlag = 0;
        this.mCurrentOutSideAlphaStateHidden = 0.0f;
        this.mPullUpToDismissPanelListener = new COUIBottomSheetBehavior.PullUpToDismissPanelListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.1
            @Override // com.coui.appcompat.panel.COUIBottomSheetBehavior.PullUpToDismissPanelListener
            public void onPullUpDismiss() {
                COUIBottomSheetDialog.this.dismissWithAlphaAnim();
            }
        };
        this.mIsAnimationInFirst = false;
        this.mOnAttatchStateChangeListener = null;
        this.mComponentCallbacks = new ComponentCallbacks() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.2
            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(@NonNull Configuration configuration) {
                if (COUIBottomSheetDialog.this.mRegisterConfigurationChangeCallBack) {
                    COUIBottomSheetDialog.this.updateLayoutWhileConfigChange(configuration);
                }
            }

            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
            }
        };
        this.mOnPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.25
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                COUIBottomSheetDialog.this.removeOnPreDrawListener();
                if (COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout != null) {
                    int contentViewHeightWithMargins = COUIBottomSheetDialog.this.getContentViewHeightWithMargins();
                    if (COUIBottomSheetDialog.this.mFirstShowCollapsed) {
                        contentViewHeightWithMargins = COUIBottomSheetDialog.this.mPeekHeight;
                    }
                    COUIPanelContentLayout cOUIPanelContentLayout = COUIBottomSheetDialog.this.mDraggableConstraintLayout;
                    if ((cOUIPanelContentLayout == null || cOUIPanelContentLayout.findFocus() == null) && !COUIBottomSheetDialog.this.isFollowHand() && !COUIBottomSheetDialog.this.isFadeInCenter()) {
                        COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.setTranslationY((float) contentViewHeightWithMargins);
                    }
                    COUIBottomSheetDialog.this.mOutsideView.setAlpha(0.0f);
                    if (COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getRatio() == 2.0f) {
                        COUIBottomSheetDialog cOUIBottomSheetDialog = COUIBottomSheetDialog.this;
                        cOUIBottomSheetDialog.doParentViewTranslationShowingAnim(cOUIBottomSheetDialog.mCoordinatorLayout.getHeight() / 2, COUIBottomSheetDialog.this.getPanelShowAnimListener());
                    } else {
                        COUIBottomSheetDialog cOUIBottomSheetDialog2 = COUIBottomSheetDialog.this;
                        cOUIBottomSheetDialog2.doParentViewTranslationShowingAnim(0, cOUIBottomSheetDialog2.getPanelShowAnimListener());
                    }
                    return true;
                }
                COUIBottomSheetDialog cOUIBottomSheetDialog3 = COUIBottomSheetDialog.this;
                cOUIBottomSheetDialog3.doParentViewTranslationShowingAnim(0, cOUIBottomSheetDialog3.getPanelShowAnimListener());
                return true;
            }
        };
        initThemeResources(i);
        initValueResources();
        saveActivityContextToGetMultiWindowInfo(context);
    }

    private void setFrameRate(COUISpringAnimation cOUISpringAnimation) {
        if (this.mIsVSdk && this.mDesignBottomSheetFrameLayout != null) {
            int i = this.mADFRFeatureType;
            if (i == 2) {
                cOUISpringAnimation.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.oplus.aiunit.vision.mj2
                    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
                    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                        COUIBottomSheetDialog.this.lambda$setFrameRate$1(cOUIDynamicAnimation, f, f2);
                    }
                });
                cOUISpringAnimation.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.19
                    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
                    public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                        COUILog.d(COUIBottomSheetDialog.TAG, "COUISpringAnimation LEVEL_HIGH_PRECISION onAnimatorEnd: DynamicFrameRateManager.FRAME_RATE_END");
                        DynamicFrameRateManager.setFrameRate(COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout, (int) COUIBottomSheetDialog.ANIMATION_TYPE_ID, -2, (Bundle) null);
                    }
                });
            } else if (i == 1) {
                COUILog.d(TAG, "COUISpringAnimation LEVEL_LOW_PRECISION onAnimatorStart: DynamicFrameRateManager.LOW_PRECISION_FRAME_RATE");
                DynamicFrameRateManager.setFrameRate(this.mDesignBottomSheetFrameLayout, (int) ANIMATION_TYPE_ID, -1, (Bundle) null);
                cOUISpringAnimation.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.20
                    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
                    public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                        COUILog.d(COUIBottomSheetDialog.TAG, "COUISpringAnimation LEVEL_LOW_PRECISION onAnimatorEnd: DynamicFrameRateManager.FRAME_RATE_END");
                        DynamicFrameRateManager.setFrameRate(COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout, (int) COUIBottomSheetDialog.ANIMATION_TYPE_ID, -2, (Bundle) null);
                    }
                });
            } else if (i == 0) {
                COUILog.d(TAG, "COUISpringAnimation LEVEL_DEFAULT do nothing");
            }
        }
    }

    public void doFeedbackAnimation() {
        if (this.mDesignBottomSheetFrameLayout != null) {
            AnimatorSet animatorSet = this.mPanelViewTranslationAnimationSet;
            if (animatorSet == null || !animatorSet.isRunning()) {
                COUISpringAnimation cOUISpringAnimation = this.mTranslationAndScaleSpringAnimation;
                if (cOUISpringAnimation == null || !cOUISpringAnimation.isRunning()) {
                    doFeedbackAnimation(this.mDesignBottomSheetFrameLayout);
                }
            }
        }
    }

    private void enforceChangeScreenWidth(Configuration configuration) {
        if (this.mPreferWidth != -1) {
            try {
                Resources resources = getContext().getResources();
                this.mOriginWidth = configuration.screenWidthDp;
                configuration.screenWidthDp = this.mPreferWidth;
                resources.updateConfiguration(configuration, resources.getDisplayMetrics());
                Log.d(TAG, "enforceChangeScreenWidth : OriginWidth=" + this.mOriginWidth + " ,PreferWidth:" + this.mPreferWidth);
                COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
                if (cOUIPanelPercentFrameLayout != null) {
                    cOUIPanelPercentFrameLayout.setPreferWidth(this.mPreferWidth);
                }
            } catch (Exception unused) {
                Log.d(TAG, "enforceChangeScreenWidth : failed to updateConfiguration");
            }
        }
    }

    public void setFrameRate(boolean z) {
        this.mFrameRate = z;
    }

    /* loaded from: classes5.dex */
    public interface OnAnimationListener {
        default void onDismissAnimationEnd() {
        }

        default void onDismissAnimationStart() {
        }

        default void onShowAnimationEnd() {
        }

        default void onShowAnimationStart() {
        }
    }
}
