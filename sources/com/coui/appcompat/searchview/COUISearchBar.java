package com.coui.appcompat.searchview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.CollapsibleActionView;
import android.view.ContextThemeWrapper;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.rippleutil.COUIRippleDrawableUtil;
import com.coui.appcompat.searchview.COUISearchBar;
import com.coui.appcompat.searchview.ImeInsetsAnimationCallback;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.state.COUIMaskRippleDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.state.COUIStrokeDrawable;
import com.coui.appcompat.state.DrawableStateProxy;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.textviewcompatutil.COUITextViewCompatUtil;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.aiunit.vision.fl2;
import com.oplus.aiunit.vision.hl2;
import com.oplus.aiunit.vision.il2;
import com.oplus.aiunit.vision.kk;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.ubb;
import com.oplus.aiunit.vision.zm7;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$color;
import com.support.toolbar.R$dimen;
import com.support.toolbar.R$drawable;
import com.support.toolbar.R$id;
import com.support.toolbar.R$string;
import com.support.toolbar.R$style;
import com.support.toolbar.R$styleable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes5.dex */
public class COUISearchBar extends ViewGroup implements CollapsibleActionView, ImeInsetsAnimationCallback.OnImeAnimationListener {
    private static final float CLAMP_ANIMATION_PERCENT = 0.3f;
    private static final long DEFAULT_BUTTON_ALPHA_CHANGE_DURATION = 350;
    private static final long DEFAULT_FADE_DURATION = 150;
    private static final int DEFAULT_MAX_LINES = 1;
    private static final long DEFAULT_SEARCH_VIEW_BUTTON_ALPHA_FADE_IN_DURATION = 400;
    private static final long DEFAULT_SEARCH_VIEW_BUTTON_ALPHA_FADE_OUT_DURATION = 200;
    private static final long DEFAULT_SEARCH_VIEW_BUTTON_ANIMATION_START_DELAY = 50;
    private static final long DEFAULT_SEARCH_VIEW_BUTTON_OFFSET_DURATION = 400;
    private static final long DEFAULT_SEARCH_VIEW_OFFSET_CHANGE_DURATION = 450;
    private static final long DEFAULT_SEARCH_VIEW_SCALE_CHANGE_DURATION = 450;
    private static final float FLOAT_FOUR = 4.0f;
    private static final float FLOAT_POINT_SEVEN_FIVE = 0.75f;
    private static final float FLOAT_TWO = 2.0f;
    private static final long NON_INSTANT_SEARCH_BUTTON_ALPHA_CHANGE_DURATION = 100;
    private static final int RESPONSIVE_WIDTH_TYPE_COMPAT = 0;
    private static final int RESPONSIVE_WIDTH_TYPE_EXPANDED = 2;
    private static final int RESPONSIVE_WIDTH_TYPE_MEDIUM = 1;
    public static final int STATE_EDIT = 1;
    public static final int STATE_NORMAL = 0;
    private static final String TAG = "COUISearchBar";
    public static final int TYPE_INSTANT_SEARCH = 0;
    public static final int TYPE_NON_INSTANT_SEARCH = 1;
    private static final int WAY_AT_BEHIND = 1;
    private static final int WAY_AT_FRONT = 2;
    private static final int WAY_NONE = 0;
    private int mAddToToolbarWay;
    private AnimatorHelper mAnimatorHelper;
    private AttributeSet mAttrs;
    private final Rect mBackgroundRect;
    private float mBackgroundScaleFraction;
    private int mButtonOffsetAnimationDistance;
    private COUIHintAnimationLayout mCOUIHintAnimationLayout;
    private int mClearTextDrawableResourceId;
    private int mCollapsedMinHeight;
    private float mCollapsingHeightPercent;
    private int mDividerHeight;
    private final Rect mDividerRect;
    private int mDividerWidth;
    private final COUISearchBarDrawingProxyDrawable mDrawingProxyDrawable;
    private View mDrawingProxyView;
    private int mEditFrameEndGap;
    private int mExtraHorizontalBackground;
    private int[] mFunctionButtonEndGap;
    private int mFunctionButtonMaxWidth;
    private int mFunctionButtonStartGap;
    private TextView mFunctionalButton;
    private ValueAnimator mFunctionalButtonAlphaEnterAnimator;
    private ValueAnimator mFunctionalButtonAlphaExitAnimator;
    private ValueAnimator mFunctionalButtonOffsetEnterAnimator;
    private ValueAnimator mFunctionalButtonOffsetExitAnimator;
    private int mGravityInToolBar;
    private boolean mHasAddedToToolbar;
    private boolean mHideFunctionalButton;
    private int mHorizontalDividerColor;
    private int mIconMaxHeight;
    private int mIconMaxWidth;
    private int mInitSearchBarHeight;
    private int mInnerIconSize;
    private ImageView mInnerPrimaryButton;
    private ImageView mInnerSecondaryButton;
    private boolean mInputMethodAnimationEnabled;
    private boolean mIsAtLeastR;
    private COUIMaskEffectDrawable mMaskDrawable;
    private MenuItem mMenuItem;
    private int[] mNavigationButtonStartGap;
    private int mNavigationButtonWidth;
    private ImageView mNavigationView;
    private int mNonInstantSearchInnerGap;
    private int mNormalBackgroundColor;
    private int mNormalBackgroundHeight;
    private OnAnimationListener mOnAnimationListener;
    private OnSearchBarBackgroundBoundsChangedListener mOnSearchBarBackgroundBoundsChangedListener;
    private List<OnStateChangeListener> mOnStateChangeListeners;
    private ValueAnimator mOuterButtonAlphaEnterAnimator;
    private ValueAnimator mOuterButtonAlphaExitAnimator;
    private int[] mOuterButtonEndGap;
    private int mOuterButtonGap;
    private ValueAnimator mOuterButtonOffsetEnterAnimator;
    private ValueAnimator mOuterButtonOffsetExitAnimator;
    private int mOuterButtonWidth;
    private ImageView mOuterPrimaryButton;
    private ImageView mOuterSecondaryButton;
    private boolean mPressed;
    private int mPressedBackgroundColor;
    private ImageView mQuickDeleteButton;
    private int[] mResponsiveHorizontalPadding;
    private int mResponsiveWidthSize;
    private String mSearchBarContentDesc;
    private String mSearchBarHintTitleDesc;
    private EditText mSearchEditText;
    private int mSearchIconStartGap;
    private ImageView mSearchIconView;
    private ValueAnimator mSearchViewOffsetEnterAnimator;
    private ValueAnimator mSearchViewOffsetExitAnimator;
    private ValueAnimator mSearchViewScaleEnterAnimator;
    private ValueAnimator mSearchViewScaleExitAnimator;
    private AnimatorSet mSearchViewSmoothEnterAnimatorSet;
    private AnimatorSet mSearchViewSmoothExitAnimatorSet;
    private int mSearchViewType;
    private int mShowImeAnimDuration;
    private Interpolator mShowImeInterpolator;
    private float mShrinkFraction;
    private volatile AtomicInteger mState;
    private COUIStateEffectDrawable mStateEffectBackground;
    private COUIStrokeDrawable mStrokeDrawable;
    private int mStyle;
    private COUIToolbar mToolBar;
    private boolean mToolBarAnimationRunning;
    private boolean mUseResponsivePadding;
    private static final Interpolator DEFAULT_SEARCH_VIEW_OFFSET_CHANGE_INTERPOLATOR = new COUIMoveEaseInterpolator();
    private static final Interpolator DEFAULT_SEARCH_VIEW_SCALE_CHANGE_INTERPOLATOR = new COUIMoveEaseInterpolator();
    private static final Interpolator DEFAULT_BUTTON_ALPHA_CHANGE_INTERPOLATOR = new COUIMoveEaseInterpolator();
    private static final ArgbEvaluator DEFAULT_EVALUATOR = new ArgbEvaluator();
    private static final String[] TYPE_NAME = {"TYPE_INSTANT_SEARCH", "TYPE_NON_INSTANT_SEARCH"};

    /* loaded from: classes5.dex */
    public class AnimatorHelper {
        private int mTopOffset = 0;
        private int mTopMargin = 0;
        private int mStartY = 0;
        private int mExtraY = 0;
        private volatile AtomicBoolean mAnimatingAtomic = new AtomicBoolean(false);

        public AnimatorHelper() {
            initAnimator();
        }

        /* access modifiers changed from: private */
        public void endAnimateToEditState() {
            this.mTopOffset = 0;
            if (COUISearchBar.this.mSearchViewType == 0) {
                int i = this.mStartY - this.mExtraY;
                if (((ViewGroup.MarginLayoutParams) COUISearchBar.this.getLayoutParams()) != null) {
                    ((ViewGroup.MarginLayoutParams) COUISearchBar.this.getLayoutParams()).topMargin = this.mTopMargin - i;
                }
                COUISearchBar.this.mShrinkFraction = 1.0f;
                if (COUISearchBar.this.functionalButtonShouldShow()) {
                    COUISearchBar.this.mFunctionalButton.setAlpha(1.0f);
                }
                COUISearchBar.this.setOuterButtonVisibility(8);
            } else if (COUISearchBar.this.mSearchViewType == 1) {
                COUISearchBar.this.mDrawingProxyDrawable.setDividerAlpha(1.0f);
                if (COUISearchBar.this.functionalButtonShouldShow()) {
                    COUISearchBar.this.mFunctionalButton.setAlpha(1.0f);
                }
            }
            COUISearchBar.this.requestLayout();
        }

        /* access modifiers changed from: private */
        public void endAnimateToNormalState() {
            this.mTopOffset = 0;
            if (COUISearchBar.this.mSearchViewType == 0) {
                if (((ViewGroup.MarginLayoutParams) COUISearchBar.this.getLayoutParams()) != null) {
                    ((ViewGroup.MarginLayoutParams) COUISearchBar.this.getLayoutParams()).topMargin = this.mTopMargin;
                }
                COUISearchBar.this.mShrinkFraction = 0.0f;
            } else if (COUISearchBar.this.mSearchViewType == 1) {
                COUISearchBar.this.mDrawingProxyDrawable.setDividerAlpha(0.0f);
            }
            if (COUISearchBar.this.functionalButtonShouldShow()) {
                COUISearchBar.this.mFunctionalButton.setAlpha(0.0f);
                COUISearchBar.this.mFunctionalButton.setVisibility(8);
            }
            COUISearchBar.this.requestLayout();
        }

        private void initAnimator() {
            initSearchViewEnterAnimator();
            initSearchViewExitAnimator();
            initButtonEnterAnimator();
            initButtonExitAnimator();
            initSmoothEnterAnimatorSet();
            initSmoothExitAnimatorSet();
        }

        private void initButtonEnterAnimator() {
            long j;
            COUISearchBar.this.mFunctionalButtonAlphaEnterAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
            long j2 = 100;
            if (COUISearchBar.this.mSearchViewType == 0) {
                j = COUISearchBar.DEFAULT_BUTTON_ALPHA_CHANGE_DURATION;
            } else if (COUISearchBar.this.getOuterButtonCount() == 1) {
                j = 400;
            } else {
                j = 100;
            }
            COUISearchBar.this.mFunctionalButtonAlphaEnterAnimator.setDuration(j);
            COUISearchBar.this.mFunctionalButtonAlphaEnterAnimator.setInterpolator(COUISearchBar.DEFAULT_BUTTON_ALPHA_CHANGE_INTERPOLATOR);
            if (COUISearchBar.this.mSearchViewType != 0) {
                if (COUISearchBar.this.getOuterButtonCount() == 1) {
                    j2 = COUISearchBar.DEFAULT_SEARCH_VIEW_BUTTON_ANIMATION_START_DELAY;
                } else {
                    j2 = 0;
                }
            }
            COUISearchBar.this.mFunctionalButtonAlphaEnterAnimator.setStartDelay(j2);
            COUISearchBar.this.mFunctionalButtonAlphaEnterAnimator.addUpdateListener(new i(this));
            COUISearchBar.this.mFunctionalButtonOffsetEnterAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
            COUISearchBar.this.mFunctionalButtonOffsetEnterAnimator.setDuration(400L);
            COUISearchBar.this.mFunctionalButtonOffsetEnterAnimator.setInterpolator(COUISearchBar.DEFAULT_SEARCH_VIEW_OFFSET_CHANGE_INTERPOLATOR);
            COUISearchBar.this.mFunctionalButtonOffsetEnterAnimator.addUpdateListener(new j(this));
            COUISearchBar.this.mOuterButtonAlphaEnterAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
            COUISearchBar.this.mOuterButtonAlphaEnterAnimator.setDuration(COUISearchBar.DEFAULT_SEARCH_VIEW_BUTTON_ALPHA_FADE_OUT_DURATION);
            COUISearchBar.this.mOuterButtonAlphaEnterAnimator.setInterpolator(COUISearchBar.DEFAULT_BUTTON_ALPHA_CHANGE_INTERPOLATOR);
            COUISearchBar.this.mOuterButtonAlphaEnterAnimator.addUpdateListener(new k(this));
            COUISearchBar.this.mOuterButtonOffsetEnterAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
            COUISearchBar.this.mOuterButtonOffsetEnterAnimator.setDuration(400L);
            COUISearchBar.this.mOuterButtonOffsetEnterAnimator.setInterpolator(COUISearchBar.DEFAULT_SEARCH_VIEW_OFFSET_CHANGE_INTERPOLATOR);
            COUISearchBar.this.mOuterButtonOffsetEnterAnimator.addUpdateListener(new l(this));
        }

        private void initButtonExitAnimator() {
            long j;
            COUISearchBar.this.mFunctionalButtonAlphaExitAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
            if (COUISearchBar.this.mSearchViewType == 0) {
                j = COUISearchBar.DEFAULT_BUTTON_ALPHA_CHANGE_DURATION;
            } else if (COUISearchBar.this.getOuterButtonCount() == 1) {
                j = COUISearchBar.DEFAULT_SEARCH_VIEW_BUTTON_ALPHA_FADE_OUT_DURATION;
            } else {
                j = 100;
            }
            COUISearchBar.this.mFunctionalButtonAlphaExitAnimator.setDuration(j);
            COUISearchBar.this.mFunctionalButtonAlphaExitAnimator.setInterpolator(COUISearchBar.DEFAULT_BUTTON_ALPHA_CHANGE_INTERPOLATOR);
            COUISearchBar.this.mFunctionalButtonAlphaExitAnimator.addUpdateListener(new e(this));
            COUISearchBar.this.mFunctionalButtonOffsetExitAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
            COUISearchBar.this.mFunctionalButtonOffsetExitAnimator.setDuration(400L);
            COUISearchBar.this.mFunctionalButtonOffsetExitAnimator.setInterpolator(COUISearchBar.DEFAULT_SEARCH_VIEW_OFFSET_CHANGE_INTERPOLATOR);
            COUISearchBar.this.mFunctionalButtonOffsetExitAnimator.addUpdateListener(new f(this));
            COUISearchBar.this.mOuterButtonAlphaExitAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
            COUISearchBar.this.mOuterButtonAlphaExitAnimator.setDuration(400L);
            COUISearchBar.this.mOuterButtonAlphaExitAnimator.setStartDelay(COUISearchBar.DEFAULT_SEARCH_VIEW_BUTTON_ANIMATION_START_DELAY);
            COUISearchBar.this.mOuterButtonAlphaExitAnimator.setInterpolator(COUISearchBar.DEFAULT_BUTTON_ALPHA_CHANGE_INTERPOLATOR);
            COUISearchBar.this.mOuterButtonAlphaExitAnimator.addUpdateListener(new g(this));
            COUISearchBar.this.mOuterButtonOffsetExitAnimator = ValueAnimator.ofFloat(1.0f, 0.0f);
            COUISearchBar.this.mOuterButtonOffsetExitAnimator.setDuration(400L);
            COUISearchBar.this.mOuterButtonOffsetExitAnimator.setStartDelay(COUISearchBar.DEFAULT_SEARCH_VIEW_BUTTON_ANIMATION_START_DELAY);
            COUISearchBar.this.mOuterButtonOffsetExitAnimator.setInterpolator(COUISearchBar.DEFAULT_SEARCH_VIEW_OFFSET_CHANGE_INTERPOLATOR);
            COUISearchBar.this.mOuterButtonOffsetExitAnimator.addUpdateListener(new h(this));
        }

        private void initSearchViewEnterAnimator() {
            COUISearchBar.this.mSearchViewOffsetEnterAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
            COUISearchBar.this.mSearchViewOffsetEnterAnimator.setDuration(450L);
            COUISearchBar.this.mSearchViewOffsetEnterAnimator.setInterpolator(COUISearchBar.DEFAULT_SEARCH_VIEW_OFFSET_CHANGE_INTERPOLATOR);
            COUISearchBar.this.mSearchViewOffsetEnterAnimator.addUpdateListener(new b(this));
            COUISearchBar.this.mSearchViewScaleEnterAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
            COUISearchBar.this.mSearchViewScaleEnterAnimator.setDuration(450L);
            COUISearchBar.this.mSearchViewScaleEnterAnimator.setInterpolator(COUISearchBar.DEFAULT_SEARCH_VIEW_SCALE_CHANGE_INTERPOLATOR);
            COUISearchBar.this.mSearchViewScaleEnterAnimator.addUpdateListener(new c(this));
        }

        private void initSearchViewExitAnimator() {
            COUISearchBar.this.mSearchViewOffsetExitAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
            COUISearchBar.this.mSearchViewOffsetExitAnimator.setDuration(450L);
            COUISearchBar.this.mSearchViewOffsetExitAnimator.setInterpolator(COUISearchBar.DEFAULT_SEARCH_VIEW_OFFSET_CHANGE_INTERPOLATOR);
            COUISearchBar.this.mSearchViewOffsetExitAnimator.addUpdateListener(new a(this));
            COUISearchBar.this.mSearchViewScaleExitAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
            COUISearchBar.this.mSearchViewScaleExitAnimator.setDuration(450L);
            COUISearchBar.this.mSearchViewScaleExitAnimator.setInterpolator(COUISearchBar.DEFAULT_SEARCH_VIEW_OFFSET_CHANGE_INTERPOLATOR);
            COUISearchBar.this.mSearchViewScaleExitAnimator.addUpdateListener(new d(this));
        }

        private void initSmoothEnterAnimatorSet() {
            COUISearchBar.this.mSearchViewSmoothEnterAnimatorSet = new AnimatorSet();
            COUISearchBar.this.mSearchViewSmoothEnterAnimatorSet.addListener(new DefaultAnimatorListener() { // from class: com.coui.appcompat.searchview.COUISearchBar.AnimatorHelper.1
                @Override // com.coui.appcompat.searchview.COUISearchBar.DefaultAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    AnimatorHelper.this.endAnimateToEditState();
                    AnimatorHelper.this.mAnimatingAtomic.set(false);
                    if (COUISearchBar.this.mOnAnimationListener != null) {
                        COUISearchBar.this.mOnAnimationListener.onAnimationEnd(1);
                    }
                }

                @Override // com.coui.appcompat.searchview.COUISearchBar.DefaultAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    if (COUISearchBar.this.mOnAnimationListener != null) {
                        COUISearchBar.this.mOnAnimationListener.onAnimationStart(1);
                    }
                }
            });
            COUISearchBar.this.mSearchViewSmoothEnterAnimatorSet.playTogether(COUISearchBar.this.mSearchViewOffsetEnterAnimator, COUISearchBar.this.mSearchViewScaleEnterAnimator, COUISearchBar.this.mFunctionalButtonAlphaEnterAnimator, COUISearchBar.this.mFunctionalButtonOffsetEnterAnimator, COUISearchBar.this.mOuterButtonAlphaEnterAnimator, COUISearchBar.this.mOuterButtonOffsetEnterAnimator);
        }

        private void initSmoothExitAnimatorSet() {
            COUISearchBar.this.mSearchViewSmoothExitAnimatorSet = new AnimatorSet();
            COUISearchBar.this.mSearchViewSmoothExitAnimatorSet.addListener(new DefaultAnimatorListener() { // from class: com.coui.appcompat.searchview.COUISearchBar.AnimatorHelper.2
                @Override // com.coui.appcompat.searchview.COUISearchBar.DefaultAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    AnimatorHelper.this.endAnimateToNormalState();
                    AnimatorHelper.this.mAnimatingAtomic.set(false);
                    if (COUISearchBar.this.mOnAnimationListener != null) {
                        COUISearchBar.this.mOnAnimationListener.onAnimationEnd(0);
                    }
                }

                @Override // com.coui.appcompat.searchview.COUISearchBar.DefaultAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    if (COUISearchBar.this.mOnAnimationListener != null) {
                        COUISearchBar.this.mOnAnimationListener.onAnimationStart(0);
                    }
                    if (COUISearchBar.this.mSearchViewType == 0 && COUISearchBar.this.getOuterButtonCount() == 1 && COUISearchBar.this.functionalButtonShouldShow()) {
                        COUISearchBar.this.mFunctionalButton.jumpDrawablesToCurrentState();
                    }
                }
            });
            COUISearchBar.this.mSearchViewSmoothExitAnimatorSet.playTogether(COUISearchBar.this.mSearchViewOffsetExitAnimator, COUISearchBar.this.mSearchViewScaleExitAnimator, COUISearchBar.this.mFunctionalButtonAlphaExitAnimator, COUISearchBar.this.mFunctionalButtonOffsetExitAnimator, COUISearchBar.this.mOuterButtonAlphaExitAnimator, COUISearchBar.this.mOuterButtonOffsetExitAnimator);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$initButtonEnterAnimator$2(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (COUISearchBar.this.mSearchViewType == 0) {
                if (COUISearchBar.this.functionalButtonShouldShow()) {
                    COUISearchBar.this.mFunctionalButton.setAlpha(floatValue);
                }
            } else if (COUISearchBar.this.mSearchViewType == 1) {
                COUISearchBar.this.mDrawingProxyDrawable.setDividerAlpha(floatValue);
                if (COUISearchBar.this.functionalButtonShouldShow()) {
                    COUISearchBar.this.mFunctionalButton.setAlpha(floatValue);
                }
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$initButtonEnterAnimator$3(ValueAnimator valueAnimator) {
            if (COUISearchBar.this.mSearchViewType == 0) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (COUISearchBar.this.functionalButtonShouldShow()) {
                    COUISearchBar.this.mFunctionalButton.setTranslationX((1.0f - floatValue) * ((float) COUISearchBar.this.mButtonOffsetAnimationDistance));
                }
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$initButtonEnterAnimator$4(ValueAnimator valueAnimator) {
            if (COUISearchBar.this.mSearchViewType == 0) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (COUISearchBar.this.mOuterPrimaryButton != null) {
                    COUISearchBar.this.mOuterPrimaryButton.setAlpha(1.0f - floatValue);
                }
                if (COUISearchBar.this.mOuterSecondaryButton != null) {
                    COUISearchBar.this.mOuterSecondaryButton.setAlpha(1.0f - floatValue);
                }
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$initButtonEnterAnimator$5(ValueAnimator valueAnimator) {
            if (COUISearchBar.this.mSearchViewType == 0) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (COUISearchBar.this.mOuterPrimaryButton != null) {
                    COUISearchBar.this.mOuterPrimaryButton.setTranslationX((-floatValue) * ((float) COUISearchBar.this.mButtonOffsetAnimationDistance));
                }
                if (COUISearchBar.this.mOuterSecondaryButton != null) {
                    COUISearchBar.this.mOuterSecondaryButton.setTranslationX((-floatValue) * ((float) COUISearchBar.this.mButtonOffsetAnimationDistance));
                }
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$initButtonExitAnimator$10(ValueAnimator valueAnimator) {
            if (COUISearchBar.this.mSearchViewType == 0) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (COUISearchBar.this.mOuterPrimaryButton != null) {
                    COUISearchBar.this.mOuterPrimaryButton.setAlpha(floatValue);
                }
                if (COUISearchBar.this.mOuterSecondaryButton != null) {
                    COUISearchBar.this.mOuterSecondaryButton.setAlpha(floatValue);
                }
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$initButtonExitAnimator$11(ValueAnimator valueAnimator) {
            if (COUISearchBar.this.mSearchViewType == 0) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (COUISearchBar.this.mOuterPrimaryButton != null) {
                    COUISearchBar.this.mOuterPrimaryButton.setTranslationX((-floatValue) * ((float) COUISearchBar.this.mButtonOffsetAnimationDistance));
                }
                if (COUISearchBar.this.mOuterSecondaryButton != null) {
                    COUISearchBar.this.mOuterSecondaryButton.setTranslationX((-floatValue) * ((float) COUISearchBar.this.mButtonOffsetAnimationDistance));
                }
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$initButtonExitAnimator$8(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (COUISearchBar.this.mSearchViewType == 0) {
                if (COUISearchBar.this.functionalButtonShouldShow()) {
                    COUISearchBar.this.mFunctionalButton.setAlpha(1.0f - floatValue);
                }
            } else if (COUISearchBar.this.mSearchViewType == 1) {
                float f = 1.0f - floatValue;
                COUISearchBar.this.mDrawingProxyDrawable.setDividerAlpha(f);
                if (COUISearchBar.this.functionalButtonShouldShow()) {
                    COUISearchBar.this.mFunctionalButton.setAlpha(f);
                }
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$initButtonExitAnimator$9(ValueAnimator valueAnimator) {
            if (COUISearchBar.this.mSearchViewType == 0 && COUISearchBar.this.getOuterButtonCount() == 1) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (COUISearchBar.this.functionalButtonShouldShow()) {
                    COUISearchBar.this.mFunctionalButton.setTranslationX(floatValue * ((float) COUISearchBar.this.mButtonOffsetAnimationDistance));
                }
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$initSearchViewEnterAnimator$0(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (COUISearchBar.this.mSearchViewType == 0) {
                int i = (int) (floatValue * ((float) (this.mStartY - this.mExtraY)));
                ((ViewGroup.MarginLayoutParams) COUISearchBar.this.getLayoutParams()).topMargin -= i - this.mTopOffset;
                this.mTopOffset = i;
                COUISearchBar.this.requestLayout();
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$initSearchViewEnterAnimator$1(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (COUISearchBar.this.mSearchViewType == 0) {
                COUISearchBar.this.mShrinkFraction = floatValue;
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$initSearchViewExitAnimator$6(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (COUISearchBar.this.mSearchViewType == 0) {
                int i = (int) (floatValue * ((float) (this.mStartY - this.mExtraY)));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) COUISearchBar.this.getLayoutParams();
                marginLayoutParams.topMargin = (i - this.mTopOffset) + marginLayoutParams.topMargin;
                this.mTopOffset = i;
                COUISearchBar.this.requestLayout();
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$initSearchViewExitAnimator$7(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (COUISearchBar.this.mSearchViewType == 0) {
                COUISearchBar.this.mShrinkFraction = 1.0f - floatValue;
            }
        }

        /* access modifiers changed from: private */
        public void startAnimateToEditState() {
            this.mTopOffset = 0;
            if (((ViewGroup.MarginLayoutParams) COUISearchBar.this.getLayoutParams()) != null) {
                this.mTopMargin = ((ViewGroup.MarginLayoutParams) COUISearchBar.this.getLayoutParams()).topMargin;
            }
            this.mStartY = COUISearchBar.this.getTop();
            if (COUISearchBar.this.functionalButtonShouldShow()) {
                COUISearchBar.this.mFunctionalButton.setVisibility(0);
            }
            if ((!COUISearchBar.this.mIsAtLeastR || COUISearchBar.this.mShowImeAnimDuration == 0) && COUISearchBar.this.mInputMethodAnimationEnabled) {
                COUISearchBar.this.openSoftInput(true);
            }
            COUISearchBar.this.mState.set(1);
            COUISearchBar.this.notifyOnStateChange(0, 1);
        }

        private void startAnimateToNormalState() {
            this.mTopOffset = 0;
            COUISearchBar.this.mSearchEditText.setText((CharSequence) null);
            if (COUISearchBar.this.mInputMethodAnimationEnabled) {
                COUISearchBar.this.openSoftInput(false);
            }
            if (COUISearchBar.this.mSearchViewType == 0) {
                COUISearchBar.this.setOuterButtonVisibility(0);
            }
            COUISearchBar.this.mState.set(0);
            COUISearchBar.this.notifyOnStateChange(1, 0);
        }

        public void runStateChangeAnimation(int i) {
            if (COUISearchBar.this.mState.get() == i) {
                COUILog.d(COUISearchBar.TAG, "runStateChangeAnimation: same state , return. targetState = " + i);
            } else if (i == 1) {
                startToEditAnimator();
            } else if (i == 0) {
                startToNormalAnimator();
            }
        }

        public void runStateChangeImmediately(int i) {
            if (this.mAnimatingAtomic.get()) {
                COUILog.w(COUISearchBar.TAG, "animating");
            } else if (i == 1) {
                startAnimateToEditState();
                endAnimateToEditState();
            } else if (i == 0) {
                startAnimateToNormalState();
                endAnimateToNormalState();
            }
        }

        public void startToEditAnimator() {
            if (COUISearchBar.this.mState.get() == 0 && this.mAnimatingAtomic.compareAndSet(false, true)) {
                startAnimateToEditState();
                COUISearchBar.this.mSearchViewSmoothEnterAnimatorSet.start();
            }
        }

        public void startToNormalAnimator() {
            if (COUISearchBar.this.mState.get() == 1 && this.mAnimatingAtomic.compareAndSet(false, true)) {
                startAnimateToNormalState();
                COUISearchBar.this.mSearchViewSmoothExitAnimatorSet.start();
            }
        }
    }

    /* loaded from: classes5.dex */
    public static class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new Parcelable.Creator<COUISavedState>() { // from class: com.coui.appcompat.searchview.COUISearchBar.COUISavedState.1
            @Override // android.os.Parcelable.Creator
            public COUISavedState createFromParcel(Parcel parcel) {
                return new COUISavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public COUISavedState[] newArray(int i) {
                return new COUISavedState[i];
            }
        };
        float mCollapsingHeightPercent;

        public COUISavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.os.Parcelable, android.view.AbsSavedState
        public int describeContents() {
            return 0;
        }

        public void readFromParcel(Parcel parcel) {
            this.mCollapsingHeightPercent = parcel.readFloat();
        }

        @Override // android.view.View.BaseSavedState, android.os.Parcelable, android.view.AbsSavedState
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.mCollapsingHeightPercent);
        }

        public COUISavedState(Parcel parcel) {
            super(parcel);
            this.mCollapsingHeightPercent = parcel.readFloat();
        }
    }

    /* loaded from: classes5.dex */
    public interface OnAnimationListener {
        void onAnimationEnd(int i);

        void onAnimationStart(int i);

        @Deprecated
        void onUpdate(int i, ValueAnimator valueAnimator);
    }

    /* loaded from: classes5.dex */
    public interface OnSearchBarBackgroundBoundsChangedListener {
        void onBackgroundBoundsChanged(int i, int i2, int i3, int i4);
    }

    /* loaded from: classes5.dex */
    public interface OnStateChangeListener {
        void onStateChange(int i, int i2);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface SearchViewState {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface SearchViewType {
    }

    public COUISearchBar(Context context) {
        this(context, null);
    }

    private int calculateRelativeTop(int i, int i2, int i3) {
        return kk.b(i2, i3, 2, i);
    }

    private float clampMarginValue(float f) {
        return Math.max(0.0f, Math.min(1.0f, f / 0.3f));
    }

    private float clampSearchViewHeight(float f) {
        return (f / 0.7f) - 0.42857146f;
    }

    private void configImageViewDrawable(ImageView imageView, Drawable drawable, int i) {
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
            imageView.setClickable(true);
            if (drawable != null) {
                int intrinsicWidth = (i - drawable.getIntrinsicWidth()) / 2;
                imageView.setPadding(intrinsicWidth, 0, intrinsicWidth, 0);
            }
        }
    }

    private void configResponsive() {
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            this.mResponsiveWidthSize = 0;
        } else if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), UIUtil.getScreenHeightMetrics(getContext()))) {
            this.mResponsiveWidthSize = 1;
        } else if (COUIResponsiveUtils.isLargeScreen(getContext(), getMeasuredWidth(), UIUtil.getScreenHeightMetrics(getContext()))) {
            this.mResponsiveWidthSize = 2;
        }
    }

    private Bitmap drawableToBitmap(Drawable drawable) {
        Bitmap.Config config;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (drawable.getOpacity() != -1) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.RGB_565;
        }
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, config);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return createBitmap;
    }

    private void ensureAddedToToolBar() {
        if (!this.mHasAddedToToolbar) {
            this.mHasAddedToToolbar = true;
            if (this.mToolBar != null) {
                removeLast();
                COUIToolbar.LayoutParams layoutParams = new COUIToolbar.LayoutParams(-1, this.mToolBar.getHeight() - this.mToolBar.getPaddingTop());
                layoutParams.gravity = this.mGravityInToolBar;
                this.mToolBar.setSearchView(this, layoutParams);
            }
        }
    }

    private ImageView ensureImageView(Drawable drawable, boolean z, boolean z2, int i) {
        if (drawable == null) {
            return null;
        }
        ImageView imageView = new ImageView(getContext());
        if (!z2) {
            imageView.setClickable(false);
            imageView.setFocusable(false);
        }
        if (z && z2) {
            COUIRippleDrawableUtil.setIconPressRippleDrawable(imageView, i);
        }
        addView(imageView);
        return imageView;
    }

    private void ensureNavigationView() {
        if (this.mNavigationView == null) {
            ImageView imageView = new ImageView(getContext());
            this.mNavigationView = imageView;
            COUIRippleDrawableUtil.setIconPressRippleDrawable(imageView, COUIMaskRippleDrawable.getMaskRippleRadiusByType(getContext(), 0));
            int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_action_bar_navigation_padding_start_material);
            this.mNavigationView.setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
            addView(this.mNavigationView);
        }
    }

    /* access modifiers changed from: private */
    public void ensureQuickDeleteButton() {
        Drawable drawable;
        if (this.mQuickDeleteButton == null && (drawable = ResourcesCompat.getDrawable(getResources(), this.mClearTextDrawableResourceId, getContext().getTheme())) != null) {
            ImageView ensureImageView = ensureImageView(drawable, true, true, this.mInnerIconSize / 2);
            this.mQuickDeleteButton = ensureImageView;
            ensureImageView.setContentDescription(getResources().getString(R$string.coui_search_clear_button_description));
            configImageViewDrawable(this.mQuickDeleteButton, drawable, this.mInnerIconSize);
            showButton(this.mQuickDeleteButton, false);
            this.mQuickDeleteButton.setOnClickListener(new fl2(this, 0));
        }
    }

    /* access modifiers changed from: private */
    public boolean functionalButtonShouldShow() {
        return !this.mHideFunctionalButton;
    }

    private AnimatorHelper getAnimatorHelper() {
        if (this.mAnimatorHelper == null) {
            this.mAnimatorHelper = new AnimatorHelper();
        }
        return this.mAnimatorHelper;
    }

    private int getInternalPaddingEnd() {
        if (this.mUseResponsivePadding) {
            return this.mResponsiveHorizontalPadding[this.mResponsiveWidthSize];
        }
        return getPaddingEnd();
    }

    private int getInternalPaddingStart() {
        if (this.mUseResponsivePadding) {
            return this.mResponsiveHorizontalPadding[this.mResponsiveWidthSize];
        }
        return getPaddingStart();
    }

    /* access modifiers changed from: private */
    public int getOuterButtonCount() {
        return (shouldLayoutOut(this.mOuterPrimaryButton) ? 1 : 0) + (shouldLayoutOut(this.mOuterSecondaryButton) ? 1 : 0);
    }

    private View getSearchEditOrAnimationLayout() {
        COUIHintAnimationLayout cOUIHintAnimationLayout = this.mCOUIHintAnimationLayout;
        if (cOUIHintAnimationLayout != null) {
            return cOUIHintAnimationLayout;
        }
        return this.mSearchEditText;
    }

    private void init(Context context, AttributeSet attributeSet, int i, int i2) {
        this.mIsAtLeastR = true;
        initDrawingProxyView();
        initEdittext();
        loadHideFunctionButtonAttr(context, attributeSet, i, i2);
        initFunctionButton();
        this.mAttrs = attributeSet;
        if (attributeSet != null) {
            this.mStyle = attributeSet.getStyleAttribute();
        }
        if (this.mStyle == 0) {
            this.mStyle = i;
        }
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.mCollapsedMinHeight = context.getResources().getDimensionPixelSize(R$dimen.coui_search_view_collapsed_min_height);
        this.mHorizontalDividerColor = context.getResources().getColor(R$color.coui_color_divider);
        this.mInitSearchBarHeight = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_height);
        this.mEditFrameEndGap = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_edittext_end_gap);
        this.mNonInstantSearchInnerGap = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_non_instant_search_inner_gap);
        this.mNormalBackgroundHeight = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_normal_background_height);
        this.mInnerIconSize = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_inner_search_icon_size);
        this.mSearchIconStartGap = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_inner_search_icon_start_gap);
        this.mDividerWidth = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_divider_width);
        this.mDividerHeight = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_divider_height);
        this.mOuterButtonWidth = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_outer_button_width);
        this.mNavigationButtonWidth = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_navigation_button_width);
        this.mOuterButtonGap = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_outer_button_gap_between_background);
        this.mFunctionButtonMaxWidth = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_max_width);
        this.mFunctionButtonStartGap = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_start_gap);
        this.mButtonOffsetAnimationDistance = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_offset_distance);
        Resources resources = context.getResources();
        int i3 = R$dimen.coui_search_view_icon_size;
        this.mIconMaxWidth = resources.getDimensionPixelSize(i3);
        this.mIconMaxHeight = context.getResources().getDimensionPixelSize(i3);
        this.mFunctionButtonEndGap = new int[]{context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_end_gap_compat), context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_end_gap_medium), context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_end_gap_expanded)};
        this.mNavigationButtonStartGap = new int[]{context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_navigation_button_start_gap_compat), context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_navigation_button_start_gap_medium), context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_navigation_button_start_gap_expanded)};
        this.mOuterButtonEndGap = new int[]{context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_outer_button_end_gap_compat), context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_outer_button_end_gap_medium), context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_outer_button_end_gap_expanded)};
        this.mResponsiveHorizontalPadding = new int[]{context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_responsive_horizontal_padding_compat), context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_responsive_horizontal_padding_medium), context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_responsive_horizontal_padding_expanded)};
        loadAttr(context, attributeSet, i, i2);
        this.mNormalBackgroundColor = ResourcesCompat.getColor(getContext().getResources(), com.support.toolbar.R$color.coui_search_view_selector_color_normal, getContext().getTheme());
        this.mPressedBackgroundColor = ResourcesCompat.getColor(getContext().getResources(), com.support.toolbar.R$color.coui_search_view_selector_color_pressed, getContext().getTheme());
        this.mDrawingProxyDrawable.setButtonDividerColor(COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorDivider));
        this.mDrawingProxyDrawable.setCurrentBackgroundColor(this.mNormalBackgroundColor);
        this.mSearchBarContentDesc = getResources().getString(R$string.coui_search_edit_box_description);
        this.mSearchBarHintTitleDesc = getResources().getString(R$string.support_abc_searchview_description_search);
    }

    private void initDrawingProxyView() {
        View view = new View(getContext());
        this.mDrawingProxyView = view;
        COUIDarkModeUtil.setForceDarkAllow(view, false);
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = new COUIMaskEffectDrawable(getContext(), 0);
        this.mMaskDrawable = cOUIMaskEffectDrawable;
        cOUIMaskEffectDrawable.setMaskPath(this.mDrawingProxyDrawable.getNormalBackgroundPath());
        COUIStrokeDrawable cOUIStrokeDrawable = new COUIStrokeDrawable(getContext());
        this.mStrokeDrawable = cOUIStrokeDrawable;
        cOUIStrokeDrawable.setStrokePath(this.mDrawingProxyDrawable.getNormalBackgroundPath());
        COUIStateEffectDrawable cOUIStateEffectDrawable = new COUIStateEffectDrawable(new Drawable[]{this.mDrawingProxyDrawable, this.mMaskDrawable, this.mStrokeDrawable});
        this.mStateEffectBackground = cOUIStateEffectDrawable;
        this.mDrawingProxyView.setBackground(cOUIStateEffectDrawable);
        addView(this.mDrawingProxyView, new ViewGroup.LayoutParams(-1, -1));
        setDefaultFocusHighlightEnabled(false);
        setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.oplus.aiunit.vision.gl2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                COUISearchBar.this.lambda$initDrawingProxyView$0(view2, z);
            }
        });
    }

    private void initEdittext() {
        EditText editText = new EditText(new ContextThemeWrapper(getContext(), R$style.Widget_COUI_EditText_SearchViewStyle), null);
        this.mSearchEditText = editText;
        editText.setVerticalScrollBarEnabled(false);
        this.mSearchEditText.setMaxLines(1);
        this.mSearchEditText.setInputType(1);
        this.mSearchEditText.setEllipsize(TextUtils.TruncateAt.END);
        this.mSearchEditText.setImeOptions(3);
        this.mSearchEditText.setId(R$id.search_src_text);
        this.mSearchEditText.setImportantForAccessibility(2);
        this.mSearchEditText.setImportantForAutofill(2);
        this.mSearchEditText.addTextChangedListener(new TextWatcher() { // from class: com.coui.appcompat.searchview.COUISearchBar.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (TextUtils.isEmpty(editable)) {
                    COUISearchBar cOUISearchBar = COUISearchBar.this;
                    cOUISearchBar.showButton(cOUISearchBar.mInnerPrimaryButton, true);
                    COUISearchBar cOUISearchBar2 = COUISearchBar.this;
                    cOUISearchBar2.showButton(cOUISearchBar2.mInnerSecondaryButton, true);
                    COUISearchBar cOUISearchBar3 = COUISearchBar.this;
                    cOUISearchBar3.showButton(cOUISearchBar3.mQuickDeleteButton, false);
                    return;
                }
                COUISearchBar cOUISearchBar4 = COUISearchBar.this;
                cOUISearchBar4.showButton(cOUISearchBar4.mInnerPrimaryButton, false);
                COUISearchBar cOUISearchBar5 = COUISearchBar.this;
                cOUISearchBar5.showButton(cOUISearchBar5.mInnerSecondaryButton, false);
                COUISearchBar cOUISearchBar6 = COUISearchBar.this;
                cOUISearchBar6.showButton(cOUISearchBar6.mQuickDeleteButton, true);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                COUISearchBar.this.ensureQuickDeleteButton();
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        });
        addView(this.mSearchEditText);
    }

    private void initFunctionButton() {
        if (this.mHideFunctionalButton) {
            COUILog.i(TAG, "mHideFunctionalButton is true");
            return;
        }
        TextView textView = new TextView(getContext());
        this.mFunctionalButton = textView;
        textView.setMaxLines(1);
        this.mFunctionalButton.setEllipsize(TextUtils.TruncateAt.END);
        this.mFunctionalButton.setTextAppearance(getContext(), com.support.appcompat.R$style.couiTextAppearanceButton);
        this.mFunctionalButton.setText(R$string.coui_search_view_cancel);
        this.mFunctionalButton.setTextColor(ResourcesCompat.getColor(getResources(), com.support.toolbar.R$color.coui_searchview_cancel_button_color, getContext().getTheme()));
        this.mFunctionalButton.setClickable(true);
        this.mFunctionalButton.setFocusable(true);
        this.mFunctionalButton.setAlpha(0.0f);
        this.mFunctionalButton.setVisibility(8);
        this.mFunctionalButton.setTextSize(0, COUIChangeTextUtil.getSuitableFontSize(this.mFunctionalButton.getTextSize(), getContext().getResources().getConfiguration().fontScale, 2));
        COUITextViewCompatUtil.setPressRippleDrawable(this.mFunctionalButton);
        addView(this.mFunctionalButton);
    }

    private boolean isInMultiWindowMode() {
        if (getContext() instanceof Activity) {
            return ((Activity) getContext()).isInMultiWindowMode();
        }
        return false;
    }

    private boolean isInsideBackground(float f, float f2) {
        return this.mBackgroundRect.contains((int) f, (int) f2);
    }

    private boolean isInsideFunctionButton(float f, float f2) {
        return isInsideView(this.mFunctionalButton, f, f2);
    }

    private boolean isInsideInnerButton(float f, float f2) {
        if (isInsideView(this.mInnerPrimaryButton, f, f2) || isInsideView(this.mInnerSecondaryButton, f, f2) || isInsideView(this.mQuickDeleteButton, f, f2)) {
            return true;
        }
        return false;
    }

    private boolean isInsideOuterButton(float f, float f2) {
        if (isInsideView(this.mOuterPrimaryButton, f, f2) || isInsideView(this.mOuterSecondaryButton, f, f2) || isInsideView(this.mNavigationView, f, f2)) {
            return true;
        }
        return false;
    }

    private boolean isInsideView(View view, float f, float f2) {
        if (view != null && view.getVisibility() != 8 && f >= ((float) view.getLeft()) && f <= ((float) view.getRight()) && f2 >= ((float) view.getTop()) && f2 <= ((float) view.getBottom())) {
            return true;
        }
        return false;
    }

    private boolean isRtl() {
        if (ViewCompat.getLayoutDirection(this) == 1) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureQuickDeleteButton$1(View view) {
        EditText editText = this.mSearchEditText;
        if (editText != null) {
            editText.setText((CharSequence) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$hideInToolBar$3(ValueAnimator valueAnimator) {
        setToolBarAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$initDrawingProxyView$0(View view, boolean z) {
        this.mStateEffectBackground.setFocused(z);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setImeInsetsAnimationCallback$4(ImeInsetsAnimationCallback imeInsetsAnimationCallback) {
        ViewCompat.setWindowInsetsAnimationCallback(this.mSearchEditText.getRootView(), imeInsetsAnimationCallback);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$showInToolBar$2(ValueAnimator valueAnimator) {
        setToolBarAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    private void layoutBackground() {
        int i;
        int i2;
        int i3;
        View view = this.mDrawingProxyView;
        view.layout(0, 0, view.getMeasuredWidth(), this.mDrawingProxyView.getMeasuredHeight());
        int calculateRelativeTop = calculateRelativeTop(0, getMeasuredHeight(), this.mBackgroundRect.height());
        int height = this.mBackgroundRect.height() + calculateRelativeTop;
        if (isRtl()) {
            if (shouldLayoutOut(this.mNavigationView)) {
                i2 = this.mNavigationView.getLeft();
            } else {
                i2 = getMeasuredWidth() - (getInternalPaddingStart() - this.mExtraHorizontalBackground);
            }
            i = i2 - this.mBackgroundRect.width();
        } else {
            if (shouldLayoutOut(this.mNavigationView)) {
                i3 = this.mNavigationView.getRight();
            } else {
                i3 = getInternalPaddingStart() - this.mExtraHorizontalBackground;
            }
            i = i3;
            i2 = this.mBackgroundRect.width() + i;
        }
        OnSearchBarBackgroundBoundsChangedListener onSearchBarBackgroundBoundsChangedListener = this.mOnSearchBarBackgroundBoundsChangedListener;
        if (onSearchBarBackgroundBoundsChangedListener != null) {
            Rect rect = this.mBackgroundRect;
            if (!(i == rect.left || calculateRelativeTop == rect.top || i2 == rect.right || height == rect.bottom)) {
                onSearchBarBackgroundBoundsChangedListener.onBackgroundBoundsChanged(i, calculateRelativeTop, i2, height);
            }
        }
        this.mBackgroundRect.set(i, calculateRelativeTop, i2, height);
        updateBackgroundPath();
    }

    private void layoutBackgroundArea() {
        layoutBackground();
        layoutSearchIcon();
        layoutEditFrame();
        int layoutInnerButton = layoutInnerButton();
        if (this.mSearchViewType == 1) {
            layoutFunctionalButton(layoutDivider(layoutInnerButton));
        }
    }

    private void layoutBackgroundLeft() {
        if (this.mSearchViewType == 1) {
            layoutNavigationButton();
        }
    }

    private void layoutBackgroundRight() {
        int i;
        int i2 = this.mSearchViewType;
        if (i2 == 0) {
            if (isRtl()) {
                i = this.mBackgroundRect.left - this.mFunctionButtonStartGap;
            } else {
                i = this.mBackgroundRect.right + this.mFunctionButtonStartGap;
            }
            layoutFunctionalButton(i);
            if (getOuterButtonCount() == 1) {
                layoutOuterButton();
            }
        } else if (i2 == 1) {
            layoutOuterButton();
        }
    }

    private int layoutDivider(int i) {
        int i2;
        int i3;
        Rect rect = this.mBackgroundRect;
        int calculateRelativeTop = calculateRelativeTop(rect.top, rect.height(), this.mDividerRect.height());
        int height = this.mDividerRect.height() + calculateRelativeTop;
        if (isRtl()) {
            int width = i - this.mDividerRect.width();
            i2 = i - this.mNonInstantSearchInnerGap;
            i3 = i;
            i = width;
        } else {
            i3 = this.mDividerRect.width() + i;
            i2 = this.mNonInstantSearchInnerGap + i;
        }
        int width2 = this.mDividerRect.width() + i2;
        this.mDividerRect.set(i, calculateRelativeTop, i3, height);
        this.mDrawingProxyDrawable.setDividerRect(this.mDividerRect);
        return width2;
    }

    private void layoutEditFrame() {
        int i;
        int i2;
        Rect rect = this.mBackgroundRect;
        int calculateRelativeTop = calculateRelativeTop(rect.top, rect.height(), getSearchEditOrAnimationLayout().getMeasuredHeight());
        if (isRtl()) {
            if (shouldLayoutOut(this.mSearchIconView)) {
                i2 = this.mSearchIconView.getLeft();
            } else {
                i2 = this.mBackgroundRect.right;
            }
            getSearchEditOrAnimationLayout().layout(i2 - getSearchEditOrAnimationLayout().getMeasuredWidth(), calculateRelativeTop, i2, getSearchEditOrAnimationLayout().getMeasuredHeight() + calculateRelativeTop);
            return;
        }
        if (shouldLayoutOut(this.mSearchIconView)) {
            i = this.mSearchIconView.getRight();
        } else {
            i = this.mBackgroundRect.left;
        }
        getSearchEditOrAnimationLayout().layout(i, calculateRelativeTop, getSearchEditOrAnimationLayout().getMeasuredWidth() + i, getSearchEditOrAnimationLayout().getMeasuredHeight() + calculateRelativeTop);
    }

    private void layoutFunctionalButton(int i) {
        if (shouldLayoutOut(this.mFunctionalButton)) {
            Rect rect = this.mBackgroundRect;
            int calculateRelativeTop = calculateRelativeTop(rect.top, rect.height(), this.mFunctionalButton.getMeasuredHeight());
            if (isRtl()) {
                TextView textView = this.mFunctionalButton;
                textView.layout(i - textView.getMeasuredWidth(), calculateRelativeTop, i, this.mFunctionalButton.getMeasuredHeight() + calculateRelativeTop);
                return;
            }
            TextView textView2 = this.mFunctionalButton;
            textView2.layout(i, calculateRelativeTop, textView2.getMeasuredWidth() + i, this.mFunctionalButton.getMeasuredHeight() + calculateRelativeTop);
        }
    }

    private int layoutInnerButton() {
        if (isRtl()) {
            int left = getSearchEditOrAnimationLayout().getLeft() - this.mEditFrameEndGap;
            if (shouldLayoutOut(this.mQuickDeleteButton)) {
                Rect rect = this.mBackgroundRect;
                int calculateRelativeTop = calculateRelativeTop(rect.top, rect.height(), this.mQuickDeleteButton.getMeasuredHeight());
                ImageView imageView = this.mQuickDeleteButton;
                imageView.layout(left - imageView.getMeasuredWidth(), calculateRelativeTop, left, this.mQuickDeleteButton.getMeasuredHeight() + calculateRelativeTop);
                left -= this.mQuickDeleteButton.getMeasuredWidth();
            }
            if (shouldLayoutOut(this.mInnerPrimaryButton)) {
                Rect rect2 = this.mBackgroundRect;
                int calculateRelativeTop2 = calculateRelativeTop(rect2.top, rect2.height(), this.mInnerPrimaryButton.getMeasuredHeight());
                ImageView imageView2 = this.mInnerPrimaryButton;
                imageView2.layout(left - imageView2.getMeasuredWidth(), calculateRelativeTop2, left, this.mInnerPrimaryButton.getMeasuredHeight() + calculateRelativeTop2);
                left -= this.mInnerPrimaryButton.getMeasuredWidth();
            }
            if (shouldLayoutOut(this.mInnerSecondaryButton)) {
                Rect rect3 = this.mBackgroundRect;
                int calculateRelativeTop3 = calculateRelativeTop(rect3.top, rect3.height(), this.mInnerSecondaryButton.getMeasuredHeight());
                ImageView imageView3 = this.mInnerSecondaryButton;
                imageView3.layout(left - imageView3.getMeasuredWidth(), calculateRelativeTop3, left, this.mInnerSecondaryButton.getMeasuredHeight() + calculateRelativeTop3);
                left -= this.mInnerSecondaryButton.getMeasuredWidth();
            }
            if (left != getSearchEditOrAnimationLayout().getLeft()) {
                return left - this.mNonInstantSearchInnerGap;
            }
            return left;
        }
        int right = getSearchEditOrAnimationLayout().getRight() + this.mEditFrameEndGap;
        if (shouldLayoutOut(this.mQuickDeleteButton)) {
            Rect rect4 = this.mBackgroundRect;
            int calculateRelativeTop4 = calculateRelativeTop(rect4.top, rect4.height(), this.mQuickDeleteButton.getMeasuredHeight());
            ImageView imageView4 = this.mQuickDeleteButton;
            imageView4.layout(right, calculateRelativeTop4, imageView4.getMeasuredWidth() + right, this.mQuickDeleteButton.getMeasuredHeight() + calculateRelativeTop4);
            right += this.mQuickDeleteButton.getMeasuredWidth();
        }
        if (shouldLayoutOut(this.mInnerPrimaryButton)) {
            Rect rect5 = this.mBackgroundRect;
            int calculateRelativeTop5 = calculateRelativeTop(rect5.top, rect5.height(), this.mInnerPrimaryButton.getMeasuredHeight());
            ImageView imageView5 = this.mInnerPrimaryButton;
            imageView5.layout(right, calculateRelativeTop5, imageView5.getMeasuredWidth() + right, this.mInnerPrimaryButton.getMeasuredHeight() + calculateRelativeTop5);
            right += this.mInnerPrimaryButton.getMeasuredWidth();
        }
        if (shouldLayoutOut(this.mInnerSecondaryButton)) {
            Rect rect6 = this.mBackgroundRect;
            int calculateRelativeTop6 = calculateRelativeTop(rect6.top, rect6.height(), this.mInnerSecondaryButton.getMeasuredHeight());
            ImageView imageView6 = this.mInnerSecondaryButton;
            imageView6.layout(right, calculateRelativeTop6, imageView6.getMeasuredWidth() + right, this.mInnerSecondaryButton.getMeasuredHeight() + calculateRelativeTop6);
            right = this.mInnerSecondaryButton.getMeasuredWidth() + right;
        }
        if (right != getSearchEditOrAnimationLayout().getRight()) {
            return right + this.mNonInstantSearchInnerGap;
        }
        return right;
    }

    private void layoutNavigationButton() {
        if (shouldLayoutOut(this.mNavigationView)) {
            int calculateRelativeTop = calculateRelativeTop(0, getMeasuredHeight(), this.mNavigationView.getMeasuredHeight());
            if (isRtl()) {
                int measuredWidth = getMeasuredWidth() - this.mNavigationButtonStartGap[this.mResponsiveWidthSize];
                ImageView imageView = this.mNavigationView;
                imageView.layout(measuredWidth - imageView.getMeasuredWidth(), calculateRelativeTop, measuredWidth, this.mNavigationView.getMeasuredHeight() + calculateRelativeTop);
                return;
            }
            int i = this.mNavigationButtonStartGap[this.mResponsiveWidthSize];
            ImageView imageView2 = this.mNavigationView;
            imageView2.layout(i, calculateRelativeTop, imageView2.getMeasuredWidth() + i, this.mNavigationView.getMeasuredHeight() + calculateRelativeTop);
        }
    }

    private void layoutOuterButton() {
        if (isRtl()) {
            int i = this.mBackgroundRect.left - this.mOuterButtonGap;
            if (shouldLayoutOut(this.mOuterPrimaryButton)) {
                int calculateRelativeTop = calculateRelativeTop(0, getMeasuredHeight(), this.mOuterPrimaryButton.getMeasuredHeight());
                ImageView imageView = this.mOuterPrimaryButton;
                imageView.layout(i - imageView.getMeasuredWidth(), calculateRelativeTop, i, this.mOuterPrimaryButton.getMeasuredHeight() + calculateRelativeTop);
                i -= this.mOuterPrimaryButton.getMeasuredWidth();
            }
            if (shouldLayoutOut(this.mOuterSecondaryButton)) {
                int calculateRelativeTop2 = calculateRelativeTop(0, getMeasuredHeight(), this.mOuterSecondaryButton.getMeasuredHeight());
                ImageView imageView2 = this.mOuterSecondaryButton;
                imageView2.layout(i - imageView2.getMeasuredWidth(), calculateRelativeTop2, i, this.mOuterSecondaryButton.getMeasuredHeight() + calculateRelativeTop2);
                return;
            }
            return;
        }
        int i2 = this.mBackgroundRect.right + this.mOuterButtonGap;
        if (shouldLayoutOut(this.mOuterPrimaryButton)) {
            int calculateRelativeTop3 = calculateRelativeTop(0, getMeasuredHeight(), this.mOuterPrimaryButton.getMeasuredHeight());
            ImageView imageView3 = this.mOuterPrimaryButton;
            imageView3.layout(i2, calculateRelativeTop3, imageView3.getMeasuredWidth() + i2, this.mOuterPrimaryButton.getMeasuredHeight() + calculateRelativeTop3);
            i2 += this.mOuterPrimaryButton.getMeasuredWidth();
        }
        if (shouldLayoutOut(this.mOuterSecondaryButton)) {
            int calculateRelativeTop4 = calculateRelativeTop(0, getMeasuredHeight(), this.mOuterSecondaryButton.getMeasuredHeight());
            ImageView imageView4 = this.mOuterSecondaryButton;
            imageView4.layout(i2, calculateRelativeTop4, imageView4.getMeasuredWidth() + i2, this.mOuterSecondaryButton.getMeasuredHeight() + calculateRelativeTop4);
        }
    }

    private void layoutSearchIcon() {
        if (shouldLayoutOut(this.mSearchIconView)) {
            Rect rect = this.mBackgroundRect;
            int calculateRelativeTop = calculateRelativeTop(rect.top, rect.height(), this.mSearchIconView.getMeasuredHeight());
            if (isRtl()) {
                int i = this.mBackgroundRect.right - this.mSearchIconStartGap;
                ImageView imageView = this.mSearchIconView;
                imageView.layout(i - imageView.getMeasuredWidth(), calculateRelativeTop, i, this.mSearchIconView.getMeasuredHeight() + calculateRelativeTop);
                return;
            }
            int i2 = this.mBackgroundRect.left + this.mSearchIconStartGap;
            ImageView imageView2 = this.mSearchIconView;
            imageView2.layout(i2, calculateRelativeTop, imageView2.getMeasuredWidth() + i2, this.mSearchIconView.getMeasuredHeight() + calculateRelativeTop);
        }
    }

    private void loadAttr(Context context, AttributeSet attributeSet, int i, int i2) {
        Drawable drawable;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISearchBar, i, i2);
        int i3 = R$styleable.COUISearchBar_inputTextSize;
        if (obtainStyledAttributes.hasValue(i3)) {
            this.mSearchEditText.setTextSize(obtainStyledAttributes.getDimension(i3, this.mSearchEditText.getTextSize()));
        }
        int i4 = R$styleable.COUISearchBar_inputTextColor;
        if (obtainStyledAttributes.hasValue(i4)) {
            this.mSearchEditText.setTextColor(obtainStyledAttributes.getColorStateList(i4));
        }
        int i5 = R$styleable.COUISearchBar_normalHintColor;
        if (obtainStyledAttributes.hasValue(i5)) {
            this.mSearchEditText.setHintTextColor(obtainStyledAttributes.getColorStateList(i5));
        }
        int i6 = R$styleable.COUISearchBar_functionalButtonText;
        if (obtainStyledAttributes.hasValue(i6) && functionalButtonShouldShow()) {
            this.mFunctionalButton.setText(obtainStyledAttributes.getString(i6));
        }
        int i7 = R$styleable.COUISearchBar_functionalButtonTextColor;
        if (obtainStyledAttributes.hasValue(i7) && functionalButtonShouldShow()) {
            this.mFunctionalButton.setTextColor(obtainStyledAttributes.getColorStateList(i7));
        }
        int i8 = R$styleable.COUISearchBar_couiSearchIcon;
        if (obtainStyledAttributes.hasValue(i8)) {
            drawable = obtainStyledAttributes.getDrawable(i8);
        } else {
            drawable = ResourcesCompat.getDrawable(getContext().getResources(), R$drawable.coui_search_view_icon, getContext().getTheme());
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int i9 = this.mIconMaxWidth;
        if (intrinsicWidth > i9) {
            drawable = zoomDrawable(drawable, (int) (((float) i9) * getResources().getDisplayMetrics().density), (int) (((float) this.mIconMaxHeight) * getResources().getDisplayMetrics().density));
        }
        if (this.mSearchIconView == null) {
            ImageView ensureImageView = ensureImageView(drawable, false, false, 0);
            this.mSearchIconView = ensureImageView;
            ensureImageView.setId(R$id.animated_search_icon);
            this.mSearchIconView.setImportantForAccessibility(2);
        }
        configImageViewDrawable(this.mSearchIconView, drawable, this.mInnerIconSize);
        int i10 = R$styleable.COUISearchBar_searchHint;
        if (obtainStyledAttributes.hasValue(i10)) {
            this.mSearchEditText.setHint(obtainStyledAttributes.getString(i10));
        }
        this.mClearTextDrawableResourceId = obtainStyledAttributes.getResourceId(R$styleable.COUISearchBar_couiSearchClearSelector, R$drawable.ic_edit_text_delete_search_view);
        obtainStyledAttributes.recycle();
    }

    private void loadHideFunctionButtonAttr(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISearchBar, i, i2);
        this.mHideFunctionalButton = obtainStyledAttributes.getBoolean(R$styleable.COUISearchBar_couiHideFunctionalButton, false);
        obtainStyledAttributes.recycle();
    }

    private int measureBackground(int i) {
        int i2;
        measureFunctionalButton();
        measureView(this.mDrawingProxyView, View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        int i3 = this.mSearchViewType;
        if (i3 == 0) {
            if (!functionalButtonShouldShow()) {
                i2 = getInternalPaddingEnd();
            } else {
                i2 = this.mFunctionalButton.getMeasuredWidth() + this.mFunctionButtonStartGap + this.mFunctionButtonEndGap[this.mResponsiveWidthSize];
            }
            int measuredWidth = (getMeasuredWidth() - getInternalPaddingStart()) - i2;
            float f = this.mShrinkFraction;
            int a2 = (int) kw5.a(1.0f, f, (float) (i - measuredWidth), (float) measuredWidth);
            measureRect(this.mBackgroundRect, (this.mExtraHorizontalBackground * 2) + a2, (int) Float.max((float) this.mCollapsedMinHeight, ((float) this.mNormalBackgroundHeight) * this.mBackgroundScaleFraction));
            return a2;
        } else if (i3 != 1) {
            return i;
        } else {
            measureRect(this.mBackgroundRect, i, (int) Float.max((float) this.mCollapsedMinHeight, ((float) this.mNormalBackgroundHeight) * this.mBackgroundScaleFraction));
            return i;
        }
    }

    private int measureDivider(int i) {
        if (this.mSearchViewType != 1) {
            return i;
        }
        measureRect(this.mDividerRect, this.mDividerWidth, this.mDividerHeight);
        return (i - this.mNonInstantSearchInnerGap) - this.mDividerWidth;
    }

    private void measureEditFrame(int i) {
        measureView(getSearchEditOrAnimationLayout(), View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mNormalBackgroundHeight, Integer.MIN_VALUE));
    }

    private void measureFunctionalButton() {
        if (shouldLayoutOut(this.mFunctionalButton)) {
            measureView(this.mFunctionalButton, View.MeasureSpec.makeMeasureSpec(this.mFunctionButtonMaxWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
        }
    }

    private int measureInnerButton(int i) {
        int i2;
        if (shouldLayoutOut(this.mInnerPrimaryButton)) {
            i2 = i - measureView(this.mInnerPrimaryButton, View.MeasureSpec.makeMeasureSpec(this.mInnerIconSize, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mInnerIconSize, 1073741824));
        } else {
            i2 = i;
        }
        if (shouldLayoutOut(this.mInnerSecondaryButton)) {
            i2 -= measureView(this.mInnerSecondaryButton, View.MeasureSpec.makeMeasureSpec(this.mInnerIconSize, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mInnerIconSize, 1073741824));
        }
        if (shouldLayoutOut(this.mQuickDeleteButton)) {
            i2 -= measureView(this.mQuickDeleteButton, View.MeasureSpec.makeMeasureSpec(this.mInnerIconSize, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mInnerIconSize, 1073741824));
        }
        if (i2 != i) {
            return i2 - this.mNonInstantSearchInnerGap;
        }
        return i2;
    }

    private void measureInsideBackground(int i) {
        int measureSearchIcon = measureSearchIcon(i);
        int i2 = this.mSearchViewType;
        if (i2 == 0) {
            measureSearchIcon = measureInnerButton(measureSearchIcon);
        } else if (i2 == 1) {
            if (shouldLayoutOut(this.mFunctionalButton)) {
                measureSearchIcon = measureDivider(measureSearchIcon - (this.mFunctionalButton.getMeasuredWidth() + this.mNonInstantSearchInnerGap));
            }
            measureSearchIcon = measureInnerButton(measureSearchIcon);
        }
        measureEditFrame(measureSearchIcon - this.mEditFrameEndGap);
    }

    private int measureNavigationButton(int i) {
        if (!shouldLayoutOut(this.mNavigationView) || this.mSearchViewType != 1) {
            return i;
        }
        int measureView = i - measureView(this.mNavigationView, View.MeasureSpec.makeMeasureSpec(this.mNavigationButtonWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        if (measureView == i || !this.mUseResponsivePadding) {
            return measureView;
        }
        return (measureView + getInternalPaddingStart()) - this.mNavigationButtonStartGap[this.mResponsiveWidthSize];
    }

    private int measureOuterButton(int i) {
        int i2;
        if (this.mSearchViewType != 1 && getOuterButtonCount() != 1) {
            return i;
        }
        if (shouldLayoutOut(this.mOuterPrimaryButton)) {
            i2 = i - measureView(this.mOuterPrimaryButton, View.MeasureSpec.makeMeasureSpec(this.mOuterButtonWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        } else {
            i2 = i;
        }
        if (shouldLayoutOut(this.mOuterSecondaryButton)) {
            i2 -= measureView(this.mOuterSecondaryButton, View.MeasureSpec.makeMeasureSpec(this.mOuterButtonWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        }
        if (i2 == i) {
            return i2;
        }
        if (this.mUseResponsivePadding) {
            i2 = (i2 + getInternalPaddingEnd()) - this.mOuterButtonEndGap[this.mResponsiveWidthSize];
        }
        return i2 - this.mOuterButtonGap;
    }

    private int measureOutsideBackground() {
        return measureOuterButton(measureNavigationButton((getMeasuredWidth() - getInternalPaddingStart()) - getInternalPaddingEnd()));
    }

    private void measureRect(Rect rect, int i, int i2) {
        if (rect != null) {
            rect.set(0, 0, i, i2);
        }
    }

    private int measureSearchIcon(int i) {
        if (!shouldLayoutOut(this.mSearchIconView)) {
            return i;
        }
        int measureView = i - measureView(this.mSearchIconView, View.MeasureSpec.makeMeasureSpec(this.mInnerIconSize, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mInnerIconSize, 1073741824));
        if (measureView != i) {
            return measureView - this.mSearchIconStartGap;
        }
        return measureView;
    }

    private int measureView(View view, int i, int i2) {
        view.measure(i, i2);
        return view.getMeasuredWidth();
    }

    /* access modifiers changed from: private */
    public void notifyOnStateChange(int i, int i2) {
        List<OnStateChangeListener> list = this.mOnStateChangeListeners;
        if (list != null) {
            for (OnStateChangeListener onStateChangeListener : list) {
                if (onStateChangeListener != null) {
                    onStateChangeListener.onStateChange(i, i2);
                }
            }
        }
    }

    private void removeLast() {
        int childCount = this.mToolBar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (getClass().isInstance(this.mToolBar.getChildAt(i))) {
                this.mToolBar.removeViewAt(i);
                return;
            }
        }
    }

    private void setMenuItem(MenuItem menuItem) {
        this.mMenuItem = menuItem;
        if (menuItem != null && menuItem.getActionView() == this) {
            this.mMenuItem.setActionView((View) null);
        }
    }

    /* access modifiers changed from: private */
    public void setOuterButtonVisibility(int i) {
        if (i == 0 || i == 4 || i == 8) {
            ImageView imageView = this.mOuterPrimaryButton;
            if (imageView != null) {
                imageView.setVisibility(i);
            }
            ImageView imageView2 = this.mOuterSecondaryButton;
            if (imageView2 != null) {
                imageView2.setVisibility(i);
            }
        }
    }

    private void setToolBarAlpha(float f) {
        COUIToolbar cOUIToolbar = this.mToolBar;
        if (cOUIToolbar != null) {
            int childCount = cOUIToolbar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.mToolBar.getChildAt(i);
                if (childAt != this) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void setToolBarChildVisibility(int i) {
        COUIToolbar cOUIToolbar = this.mToolBar;
        if (cOUIToolbar != null) {
            int childCount = cOUIToolbar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.mToolBar.getChildAt(i2);
                if (childAt != this) {
                    childAt.setVisibility(i);
                }
            }
        }
    }

    private boolean shouldLayoutOut(View view) {
        if (view == null) {
            return false;
        }
        if (view instanceof ImageView) {
            if (((ImageView) view).getDrawable() == null || view.getVisibility() == 8) {
                return false;
            }
            return true;
        } else if (view.getVisibility() != 8) {
            return true;
        } else {
            return false;
        }
    }

    /* access modifiers changed from: private */
    public void showButton(View view, boolean z) {
        int i;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    private void showSoftInput() {
        CustomWindowInsetsAnimationControlListener customWindowInsetsAnimationControlListener = new CustomWindowInsetsAnimationControlListener(true, this.mShowImeAnimDuration, this.mShowImeInterpolator);
        if (this.mSearchEditText.getWindowInsetsController() != null) {
            this.mSearchEditText.getWindowInsetsController().controlWindowInsetsAnimation(WindowInsets.Type.ime(), (long) this.mShowImeAnimDuration, this.mShowImeInterpolator, null, customWindowInsetsAnimationControlListener);
        }
    }

    private void updateAccessibilityImportance(int i) {
        if (i == 1) {
            this.mSearchEditText.setImportantForAccessibility(1);
        } else if (i == 0) {
            this.mSearchEditText.setImportantForAccessibility(2);
        }
    }

    private void updateBackgroundPath() {
        this.mDrawingProxyDrawable.setBackgroundRect(this.mBackgroundRect);
    }

    private Drawable zoomDrawable(Drawable drawable, int i, int i2) {
        return new BitmapDrawable(Bitmap.createScaledBitmap(drawableToBitmap(drawable), i, i2, true));
    }

    public void addOnStateChangeListener(OnStateChangeListener onStateChangeListener) {
        if (this.mOnStateChangeListeners == null) {
            this.mOnStateChangeListeners = new ArrayList();
        }
        this.mOnStateChangeListeners.add(onStateChangeListener);
    }

    public void changeState(int i, boolean z) {
        if (z) {
            changeStateWithAnimation(i);
        } else {
            changeStateImmediately(i);
        }
    }

    public void changeStateImmediately(int i) {
        if (this.mState.get() == i) {
            COUILog.d(TAG, "changeStateImmediately: same state , return. targetState = " + i);
            return;
        }
        updateAccessibilityImportance(i);
        if (this.mState.get() == 1) {
            getAnimatorHelper().runStateChangeImmediately(0);
        } else if (this.mState.get() == 0) {
            getAnimatorHelper().runStateChangeImmediately(1);
        }
    }

    public void changeStateWithAnimation(int i) {
        if (this.mState.get() == i) {
            COUILog.d(TAG, "changeStateWithAnimation: same state , return. targetState = " + i);
            return;
        }
        updateAccessibilityImportance(i);
        if (this.mState.get() == 1) {
            getAnimatorHelper().runStateChangeAnimation(0);
        } else if (this.mState.get() == 0) {
            getAnimatorHelper().runStateChangeAnimation(1);
        }
    }

    public void controlImeShowAnim(int i, Interpolator interpolator) {
        this.mShowImeAnimDuration = i;
        this.mShowImeInterpolator = interpolator;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float f = this.mCollapsingHeightPercent;
        if (f >= 1.0f || f < 0.75f) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        canvas.clipRect(0, this.mBackgroundRect.top, getWidth(), this.mBackgroundRect.bottom);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (isEnabled() && (motionEvent.getActionMasked() == 9 || motionEvent.getActionMasked() == 7)) {
            this.mStateEffectBackground.setHovered(isInsideBackground(motionEvent.getX(), motionEvent.getY()));
        }
        if (motionEvent.getActionMasked() == 10) {
            this.mStateEffectBackground.setHovered(false);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                if (isInsideBackground(motionEvent.getX(), motionEvent.getY()) || this.mPressed) {
                    this.mPressed = false;
                    this.mStateEffectBackground.setTouched(false);
                }
            } else if (!isInsideBackground(motionEvent.getX(), motionEvent.getY()) && this.mPressed) {
                this.mPressed = false;
                this.mStateEffectBackground.setTouched(false);
            }
        } else if (motionEvent.getY() < ((float) this.mBackgroundRect.top) || motionEvent.getY() > ((float) this.mBackgroundRect.bottom)) {
            return false;
        } else {
            if (isInsideBackground(motionEvent.getX(), motionEvent.getY()) && !isInsideInnerButton(motionEvent.getX(), motionEvent.getY()) && !isInsideFunctionButton(motionEvent.getX(), motionEvent.getY())) {
                this.mPressed = true;
                this.mStateEffectBackground.setTouched(true);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public TextView getFunctionalButton() {
        return this.mFunctionalButton;
    }

    public COUIHintAnimationLayout getHintAnimationLayout() {
        if (this.mCOUIHintAnimationLayout == null) {
            this.mCOUIHintAnimationLayout = new COUIHintAnimationLayout(getContext());
            removeView(this.mSearchEditText);
            this.mCOUIHintAnimationLayout.setSearchEditText(this.mSearchEditText);
            addView(this.mCOUIHintAnimationLayout);
        }
        return this.mCOUIHintAnimationLayout;
    }

    @Nullable
    public View getInnerPrimaryButton() {
        return this.mInnerPrimaryButton;
    }

    @Nullable
    public View getInnerSecondaryButton() {
        return this.mInnerSecondaryButton;
    }

    public boolean getInputMethodAnimationEnabled() {
        return this.mInputMethodAnimationEnabled;
    }

    @Nullable
    public View getNavigationView() {
        return this.mNavigationView;
    }

    @Nullable
    public View getOuterPrimaryButton() {
        return this.mOuterPrimaryButton;
    }

    @Nullable
    public View getOuterSecondaryButton() {
        return this.mOuterSecondaryButton;
    }

    public View getQuickDeleteButton() {
        return this.mQuickDeleteButton;
    }

    public EditText getSearchEditText() {
        return this.mSearchEditText;
    }

    public int getSearchState() {
        return this.mState.get();
    }

    public float getSearchViewAnimateHeightPercent() {
        return this.mCollapsingHeightPercent;
    }

    public void hideInToolBar() {
        if (this.mToolBar != null && !this.mToolBarAnimationRunning) {
            this.mToolBarAnimationRunning = true;
            ensureAddedToToolBar();
            if (this.mAddToToolbarWay == 1) {
                animate().alpha(0.0f).setDuration(150).setListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.searchview.COUISearchBar.3
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        COUISearchBar.this.setVisibility(8);
                    }
                }).start();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.setDuration(150L);
            ofFloat.addUpdateListener(new hl2(this, 0));
            ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.searchview.COUISearchBar.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    COUISearchBar.this.mToolBarAnimationRunning = false;
                    COUISearchBar.this.setToolBarChildVisibility(0);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    if (COUISearchBar.this.mInputMethodAnimationEnabled) {
                        COUISearchBar.this.openSoftInput(false);
                    }
                }
            });
            ofFloat.start();
        }
    }

    @Override // com.coui.appcompat.searchview.ImeInsetsAnimationCallback.OnImeAnimationListener
    public void onImeAnimStart() {
        if (this.mSearchEditText.getRootWindowInsets() != null && this.mSearchEditText.getRootWindowInsets().isVisible(WindowInsets.Type.ime())) {
            getAnimatorHelper().startAnimateToEditState();
            this.mSearchViewSmoothEnterAnimatorSet.start();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.mSearchEditText.getImportantForAccessibility() != 1) {
            String str = "";
            if (!TextUtils.isEmpty(this.mSearchBarContentDesc)) {
                str = str + this.mSearchBarContentDesc;
            }
            COUIHintAnimationLayout cOUIHintAnimationLayout = this.mCOUIHintAnimationLayout;
            if (!(cOUIHintAnimationLayout == null || cOUIHintAnimationLayout.getCurrentHintTextView() == null)) {
                StringBuilder b = zm7.b(str, ",");
                b.append(this.mSearchBarHintTitleDesc);
                b.append((Object) this.mCOUIHintAnimationLayout.getCurrentHintTextView().getText());
                str = b.toString();
            }
            accessibilityNodeInfo.setContentDescription(str);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (isInsideInnerButton(motionEvent.getX(), motionEvent.getY()) || isInsideOuterButton(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        if (this.mState.get() == 0) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        layoutBackgroundLeft();
        layoutBackgroundArea();
        layoutBackgroundRight();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        configResponsive();
        measureInsideBackground(measureBackground(measureOutsideBackground()));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof COUISavedState) {
            setSearchViewAnimateHeightPercent(((COUISavedState) parcelable).mCollapsingHeightPercent);
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        COUISavedState cOUISavedState = new COUISavedState(super.onSaveInstanceState());
        cOUISavedState.mCollapsingHeightPercent = this.mCollapsingHeightPercent;
        return cOUISavedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 && !isInsideBackground(motionEvent.getX(), motionEvent.getY())) {
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setAction(3);
            super.onTouchEvent(obtain);
            obtain.recycle();
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void openSoftInput(boolean z) {
        if (this.mSearchEditText != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            COUILog.d(TAG, "openSoftInput: " + z);
            if (z) {
                this.mSearchEditText.requestFocus();
                if (inputMethodManager == null) {
                    return;
                }
                if (!this.mIsAtLeastR || this.mShowImeAnimDuration == 0 || isInMultiWindowMode()) {
                    WindowInsetsController windowInsetsController = this.mSearchEditText.getWindowInsetsController();
                    if (windowInsetsController != null) {
                        windowInsetsController.show(WindowInsets.Type.ime());
                        return;
                    }
                    return;
                }
                showSoftInput();
                return;
            }
            this.mSearchEditText.clearFocus();
            if (inputMethodManager != null && inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(this.mSearchEditText.getWindowToken(), 0);
            }
        }
    }

    public void refresh() {
        int i;
        Context context = getContext();
        AttributeSet attributeSet = this.mAttrs;
        int i2 = this.mStyle;
        if (COUIContextUtil.isCOUIDarkTheme(getContext())) {
            i = R$style.Widget_COUI_COUISearchBar_Dark;
        } else {
            i = R$style.Widget_COUI_COUISearchBar;
        }
        loadAttr(context, attributeSet, i2, i);
        ImageView imageView = this.mQuickDeleteButton;
        if (imageView != null) {
            imageView.setImageDrawable(ResourcesCompat.getDrawable(getContext().getResources(), this.mClearTextDrawableResourceId, getContext().getTheme()));
        }
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable != null) {
            cOUIStateEffectDrawable.refresh(getContext());
        }
    }

    public void removeOnStateChangeListener(OnStateChangeListener onStateChangeListener) {
        List<OnStateChangeListener> list = this.mOnStateChangeListeners;
        if (list != null) {
            list.remove(onStateChangeListener);
        }
    }

    public void setAtBehindToolBar(COUIToolbar cOUIToolbar, int i, MenuItem menuItem) {
        this.mToolBar = cOUIToolbar;
        this.mGravityInToolBar = i;
        this.mAddToToolbarWay = 1;
        setMenuItem(menuItem);
        setVisibility(8);
    }

    public void setAtFrontToolBar(COUIToolbar cOUIToolbar, int i, MenuItem menuItem) {
        this.mToolBar = cOUIToolbar;
        this.mGravityInToolBar = i;
        this.mAddToToolbarWay = 2;
        setMenuItem(menuItem);
        ensureAddedToToolBar();
        menuItem.setVisible(false);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (functionalButtonShouldShow()) {
            this.mFunctionalButton.setEnabled(z);
        }
        this.mDrawingProxyView.setEnabled(z);
        ImageView imageView = this.mSearchIconView;
        if (imageView != null) {
            imageView.setEnabled(z);
        }
        ImageView imageView2 = this.mNavigationView;
        if (imageView2 != null) {
            imageView2.setEnabled(z);
        }
        ImageView imageView3 = this.mQuickDeleteButton;
        if (imageView3 != null) {
            imageView3.setEnabled(z);
        }
        ImageView imageView4 = this.mInnerPrimaryButton;
        if (imageView4 != null) {
            imageView4.setEnabled(z);
        }
        ImageView imageView5 = this.mInnerSecondaryButton;
        if (imageView5 != null) {
            imageView5.setEnabled(z);
        }
        ImageView imageView6 = this.mOuterPrimaryButton;
        if (imageView6 != null) {
            imageView6.setEnabled(z);
        }
        ImageView imageView7 = this.mOuterSecondaryButton;
        if (imageView7 != null) {
            imageView7.setEnabled(z);
        }
    }

    public void setExtraActivateMarginTop(int i) {
        getAnimatorHelper().mExtraY = i;
    }

    public void setFunctionalButtonText(String str) {
        if (functionalButtonShouldShow()) {
            this.mFunctionalButton.setText(str);
        }
    }

    public void setHideFunctionalButton(boolean z) {
        if (this.mHideFunctionalButton != z) {
            this.mHideFunctionalButton = z;
            if (!z) {
                if (this.mFunctionalButton == null) {
                    initFunctionButton();
                }
                this.mFunctionalButton.setVisibility(0);
            } else {
                this.mFunctionalButton.setVisibility(8);
            }
            requestLayout();
        }
    }

    public void setImeInsetsAnimationCallback() {
        if (this.mIsAtLeastR) {
            this.mShowImeAnimDuration = 450;
            this.mShowImeInterpolator = DEFAULT_SEARCH_VIEW_OFFSET_CHANGE_INTERPOLATOR;
            ImeInsetsAnimationCallback imeInsetsAnimationCallback = new ImeInsetsAnimationCallback();
            imeInsetsAnimationCallback.setImeAnimationListener(this);
            this.mSearchEditText.post(new ubb(1, this, imeInsetsAnimationCallback));
        }
    }

    public void setInnerPrimaryButton(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int i = this.mIconMaxWidth;
        if (intrinsicWidth > i) {
            drawable = zoomDrawable(drawable, (int) (((float) i) * getResources().getDisplayMetrics().density), (int) (((float) this.mIconMaxHeight) * getResources().getDisplayMetrics().density));
        }
        if (this.mInnerPrimaryButton == null) {
            this.mInnerPrimaryButton = ensureImageView(drawable, true, true, this.mInnerIconSize / 2);
        }
        ImageView imageView = this.mInnerPrimaryButton;
        if (imageView != null) {
            configImageViewDrawable(imageView, drawable, this.mInnerIconSize);
        }
    }

    public void setInnerSecondaryButton(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int i = this.mIconMaxWidth;
        if (intrinsicWidth > i) {
            drawable = zoomDrawable(drawable, (int) (((float) i) * getResources().getDisplayMetrics().density), (int) (((float) this.mIconMaxHeight) * getResources().getDisplayMetrics().density));
        }
        if (this.mInnerSecondaryButton == null) {
            this.mInnerSecondaryButton = ensureImageView(drawable, true, true, this.mInnerIconSize / 2);
        }
        ImageView imageView = this.mInnerSecondaryButton;
        if (imageView != null) {
            configImageViewDrawable(imageView, drawable, this.mInnerIconSize);
        }
    }

    public void setInputMethodAnimationEnabled(boolean z) {
        this.mInputMethodAnimationEnabled = z;
    }

    public void setNavigationViewDrawable(Drawable drawable) {
        ensureNavigationView();
        this.mNavigationView.setImageDrawable(drawable);
        this.mNavigationView.setClickable(true);
    }

    public void setOnAnimationListener(OnAnimationListener onAnimationListener) {
        this.mOnAnimationListener = onAnimationListener;
    }

    public void setOnSearchBarBackgroundBoundsChangedListener(OnSearchBarBackgroundBoundsChangedListener onSearchBarBackgroundBoundsChangedListener) {
        this.mOnSearchBarBackgroundBoundsChangedListener = onSearchBarBackgroundBoundsChangedListener;
    }

    public void setOuterPrimaryButton(Drawable drawable) {
        if (drawable != null) {
            if (this.mOuterPrimaryButton == null) {
                this.mOuterPrimaryButton = ensureImageView(drawable, true, true, this.mOuterButtonWidth / 2);
            }
            ImageView imageView = this.mOuterPrimaryButton;
            if (imageView != null) {
                configImageViewDrawable(imageView, drawable, this.mOuterButtonWidth);
                return;
            }
            return;
        }
        ImageView imageView2 = this.mOuterPrimaryButton;
        if (imageView2 != null) {
            removeView(imageView2);
            this.mOuterPrimaryButton = null;
        }
    }

    public void setOuterSecondaryButton(Drawable drawable) {
        if (drawable != null) {
            if (this.mOuterSecondaryButton == null) {
                this.mOuterSecondaryButton = ensureImageView(drawable, true, true, this.mOuterButtonWidth / 2);
            }
            ImageView imageView = this.mOuterSecondaryButton;
            if (imageView != null) {
                configImageViewDrawable(imageView, drawable, this.mOuterButtonWidth);
                return;
            }
            return;
        }
        ImageView imageView2 = this.mOuterSecondaryButton;
        if (imageView2 != null) {
            removeView(imageView2);
            this.mOuterSecondaryButton = null;
        }
    }

    public void setSearchAnimateType(int i) {
        if (this.mState.get() == 1) {
            COUILog.d(TAG, "setSearchAnimateType to " + TYPE_NAME[i] + " is not allowed in STATE_EDIT");
            return;
        }
        this.mSearchViewType = i;
        requestLayout();
    }

    public void setSearchBackgroundColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            int i = this.mNormalBackgroundColor;
            int defaultColor = colorStateList.getDefaultColor();
            this.mNormalBackgroundColor = defaultColor;
            this.mPressedBackgroundColor = colorStateList.getColorForState(new int[]{DrawableStateProxy.STATE_PRESSED}, defaultColor);
            if (this.mDrawingProxyDrawable.getCurrentBackgroundColor() == i) {
                this.mDrawingProxyDrawable.setCurrentBackgroundColor(this.mNormalBackgroundColor);
            }
            invalidate();
        }
    }

    public void setSearchViewAnimateHeightPercent(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.mCollapsingHeightPercent = f;
        this.mBackgroundScaleFraction = clampSearchViewHeight(f);
        this.mExtraHorizontalBackground = (int) ((1.0f - clampMarginValue(f)) * ((float) getInternalPaddingEnd()));
        setTranslationY(Math.max(0.0f, ((1.0f - f) * (((float) this.mInitSearchBarHeight) / 2.0f)) - 1.0f));
        float f2 = (f - 0.75f) * 4.0f;
        ImageView imageView = this.mSearchIconView;
        if (imageView != null) {
            imageView.setAlpha(f2);
        }
        ImageView imageView2 = this.mInnerPrimaryButton;
        if (imageView2 != null) {
            imageView2.setAlpha(f2);
        }
        ImageView imageView3 = this.mInnerSecondaryButton;
        if (imageView3 != null) {
            imageView3.setAlpha(f2);
        }
        ImageView imageView4 = this.mOuterPrimaryButton;
        if (imageView4 != null) {
            imageView4.setAlpha(f2);
        }
        ImageView imageView5 = this.mOuterSecondaryButton;
        if (imageView5 != null) {
            imageView5.setAlpha(f2);
        }
        this.mDrawingProxyDrawable.setCurrentBackgroundColor(((Integer) DEFAULT_EVALUATOR.evaluate(clampMarginValue(f), Integer.valueOf(this.mHorizontalDividerColor), Integer.valueOf(this.mNormalBackgroundColor))).intValue());
        COUIHintAnimationLayout cOUIHintAnimationLayout = this.mCOUIHintAnimationLayout;
        if (cOUIHintAnimationLayout != null) {
            cOUIHintAnimationLayout.setAlpha(f2);
        } else {
            this.mSearchEditText.setAlpha(f2);
        }
        COUIHintAnimationLayout cOUIHintAnimationLayout2 = this.mCOUIHintAnimationLayout;
        if (cOUIHintAnimationLayout2 != null) {
            if (f < 1.0f) {
                cOUIHintAnimationLayout2.pauseHintsAnimation();
            } else {
                cOUIHintAnimationLayout2.resumeHintsAnimation();
            }
        }
        if (isInLayout()) {
            configResponsive();
            measureInsideBackground(measureBackground(measureOutsideBackground()));
            layoutBackgroundLeft();
            layoutBackgroundArea();
            layoutBackgroundRight();
            return;
        }
        requestLayout();
    }

    public void setSearchViewIcon(Drawable drawable) {
        configImageViewDrawable(this.mSearchIconView, drawable, this.mInnerIconSize);
    }

    public void setUseResponsivePadding(boolean z) {
        this.mUseResponsivePadding = z;
        requestLayout();
    }

    public void showInToolBar() {
        if (this.mToolBar != null && !this.mToolBarAnimationRunning) {
            this.mToolBarAnimationRunning = true;
            ensureAddedToToolBar();
            if (this.mAddToToolbarWay == 1) {
                setVisibility(0);
                setAlpha(0.0f);
                changeStateImmediately(1);
                animate().alpha(1.0f).setDuration(150).setListener(null).start();
            }
            setToolBarChildVisibility(8);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat.setDuration(150L);
            ofFloat.addUpdateListener(new il2(this, 0));
            ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.searchview.COUISearchBar.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    COUISearchBar.this.mToolBarAnimationRunning = false;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    if (COUISearchBar.this.mInputMethodAnimationEnabled) {
                        COUISearchBar.this.openSoftInput(true);
                    }
                }
            });
            ofFloat.start();
        }
    }

    public COUISearchBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.support.toolbar.R$attr.couiSearchBarStyle);
    }

    public COUISearchBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, COUIContextUtil.isCOUIDarkTheme(context) ? R$style.Widget_COUI_COUISearchBar_Dark : R$style.Widget_COUI_COUISearchBar);
    }

    public COUISearchBar(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mDrawingProxyDrawable = new COUISearchBarDrawingProxyDrawable();
        this.mBackgroundRect = new Rect();
        this.mDividerRect = new Rect();
        this.mBackgroundScaleFraction = 1.0f;
        this.mResponsiveWidthSize = 0;
        this.mAddToToolbarWay = 0;
        this.mGravityInToolBar = 48;
        this.mPressed = false;
        this.mUseResponsivePadding = true;
        this.mButtonOffsetAnimationDistance = 0;
        this.mStyle = 0;
        this.mClearTextDrawableResourceId = -1;
        this.mCollapsingHeightPercent = 1.0f;
        this.mShrinkFraction = 0.0f;
        this.mAttrs = null;
        this.mInputMethodAnimationEnabled = true;
        this.mShowImeAnimDuration = 0;
        this.mShowImeInterpolator = null;
        this.mState = new AtomicInteger(0);
        this.mSearchViewType = 0;
        this.mHideFunctionalButton = false;
        init(context, attributeSet, i, i2);
    }

    /* loaded from: classes5.dex */
    public static class DefaultAnimatorListener implements Animator.AnimatorListener {
        private DefaultAnimatorListener() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    @Override // android.view.CollapsibleActionView
    public void onActionViewCollapsed() {
    }

    @Override // android.view.CollapsibleActionView
    public void onActionViewExpanded() {
    }
}
