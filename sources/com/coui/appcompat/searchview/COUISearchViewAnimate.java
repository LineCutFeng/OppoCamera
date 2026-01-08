package com.coui.appcompat.searchview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.coui.appcompat.searchview.ImeInsetsAnimationCallback;
import com.coui.appcompat.state.DrawableStateProxy;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.textviewcompatutil.COUITextViewCompatUtil;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.resources.MaterialResources;
import com.oplus.aiunit.vision.jl2;
import com.oplus.aiunit.vision.kl2;
import com.oplus.aiunit.vision.uri;
import com.oplus.aiunit.vision.zr2;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.support.toolbar.R$attr;
import com.support.toolbar.R$color;
import com.support.toolbar.R$dimen;
import com.support.toolbar.R$id;
import com.support.toolbar.R$layout;
import com.support.toolbar.R$string;
import com.support.toolbar.R$style;
import com.support.toolbar.R$styleable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes5.dex */
public class COUISearchViewAnimate extends LinearLayout implements CollapsibleActionView, ImeInsetsAnimationCallback.OnImeAnimationListener {
    private static final float CLAMP_ANIMATION_PERCENT;
    private static final boolean DEBUG;
    private static final long DEFAULT_BUTTON_ALPHA_CHANGE_DURATION;
    private static final long DEFAULT_BUTTON_MOVE_DURATION;
    private static final long DEFAULT_FADE_DURATION;
    private static final long DEFAULT_PRESS_FEEDBACK_DURATION;
    private static final long DEFAULT_SEARCH_VIEW_OFFSET_CHANGE_DURATION;
    private static final long DEFAULT_SEARCH_VIEW_SCALE_CHANGE_DURATION;
    private static final float FLOAT_POINT_FIVE;
    private static final float FLOAT_TWO;
    private static final long NON_INSTANT_SEARCH_BUTTON_ALPHA_CHANGE_DURATION;
    public static final int STATE_EDIT;
    public static final int STATE_NORMAL;
    private static final String TAG;
    public static final int TYPE_INSTANT_SEARCH;
    public static final int TYPE_NON_INSTANT_SEARCH;
    private static final int WAY_AT_BEHIND;
    private static final int WAY_AT_FRONT;
    private static final int WAY_NONE;
    private int mAddToToolbarWay;
    private volatile AnimatorHelper mAnimatorHelper;
    private OnStateChangeListener mAtToolbarFrontStateChangeListener;
    private int mBackgroundEndGap;
    private int mBackgroundStartGap;
    private ValueAnimator mButtonAlphaEnterAnimator;
    private ValueAnimator mButtonAlphaExitAnimator;
    private ImageView mButtonDivider;
    private final RectF mButtonHitRect;
    private final int[] mButtonLocation;
    private int mCancelButtonLargeStartMargin;
    private int mCancelButtonSmallStartMargin;
    private ImageView mCloseBtn;
    private int mCollapsedMinHeight;
    private float mCollapsingHeightPercent;
    private Context mContext;
    private int mCurrentBackgroundColor;
    private boolean mDivideBackground;
    private final ArgbEvaluator mEvaluator;
    private int mExtraY;
    private SearchFunctionalButton mFunctionalButton;
    private int mGravity;
    private int mGravityInToolBar;
    private boolean mHasAddedToToolbar;
    private int mHorizontalDividerColor;
    private int mInitSearchViewAnimateHeight;
    private int mInitSearchViewWrapperHeight;
    private boolean mInputMethodAnimationEnabled;
    private boolean mIsAtLeastR;
    private final int[] mLocation;
    private ImageView mMainIcon;
    private Rect mMainIconRect;
    private MenuItem mMenuItem;
    private boolean mNeedUpdateNormalRectPath;
    private boolean mNeedUpdatePressFeedbackRectPath;
    private int mNormalBackgroundColor;
    private final Path mNormalBackgroundPath;
    private RectF mNormalBackgroundRect;
    private final Paint mNormalPaint;
    private OnAnimationListener mOnAnimationListener;
    private List<OnCancelButtonClickListener> mOnCancelButtonClickListeners;
    private OnDispatchKeyEventPreImeListener mOnDispatchKeyEventPreImeListener;
    private List<OnStateChangeListener> mOnStateChangeListeners;
    private ObjectAnimator mPressFeedbackAnimator;
    private final Path mPressFeedbackBackgroundPath;
    private RectF mPressFeedbackBackgroundRect;
    private final Paint mPressFeedbackPaint;
    private boolean mPressed;
    private int mPressedBackgroundColor;
    private Rect mRect;
    private ImageView mSearchIcon;
    private boolean mSearchIconCanAnimate;
    private COUISearchView mSearchView;
    private ValueAnimator mSearchViewOffsetEnterAnimator;
    private ValueAnimator mSearchViewOffsetExitAnimator;
    private ValueAnimator mSearchViewScaleEnterAnimator;
    private ValueAnimator mSearchViewScaleExitAnimator;
    private int mSearchViewShrinkWidth;
    private AnimatorSet mSearchViewSmoothEnterAnimatorSet;
    private AnimatorSet mSearchViewSmoothExitAnimatorSet;
    private int mSearchViewType;
    private ConstraintLayout mSearchViewWrapper;
    private boolean mShouldClearFocus;
    private int mShowImeAnimDuration;
    private Interpolator mShowImeInterpolator;
    private int mStartY;
    public AtomicInteger mState;
    private int mStyle;
    private ImageView mSubIcon;
    private Rect mSubIconRect;
    private COUIToolbar mToolBar;
    private boolean mToolBarAnimationRunning;
    private int mTopOffset;
    private final Rect mWrapperBounds;
    private static final String[] TYPE_NAME = {"TYPE_INSTANT_SEARCH", "TYPE_NON_INSTANT_SEARCH"};
    private static final Interpolator DEFAULT_SEARCH_VIEW_OFFSET_CHANGE_INTERPOLATOR = new COUIMoveEaseInterpolator();
    private static final Interpolator DEFAULT_SEARCH_VIEW_SCALE_CHANGE_INTERPOLATOR = new COUIMoveEaseInterpolator();
    private static final Interpolator DEFAULT_BUTTON_ALPHA_CHANGE_INTERPOLATOR = new COUIMoveEaseInterpolator();
    private static final Interpolator DEFAULT_PRESS_FEEDBACK_INTERPOLATOR = new COUIEaseInterpolator();
    private static final ArgbEvaluator DEFAULT_PRESS_FEEDBACK_EVALUATOR = new ArgbEvaluator();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface AddToolBarWay {
    }

    /* loaded from: classes5.dex */
    public class AnimatorHelper {
        private int mIconTranslation;
        private volatile AtomicBoolean mAnimatingAtomic = new AtomicBoolean(false);
        private Runnable mToEditStartRunnable = new Runnable() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.AnimatorHelper.1
            @Override // java.lang.Runnable
            public void run() {
                if (COUISearchViewAnimate.this.mShouldClearFocus) {
                    COUISearchViewAnimate.this.setSearchAutoCompleteUnFocus();
                    COUISearchViewAnimate.this.openSoftInput(true);
                }
                COUISearchViewAnimate.this.mShouldClearFocus = true;
                if (COUISearchViewAnimate.this.mOnAnimationListener != null) {
                    COUISearchViewAnimate.this.mOnAnimationListener.onAnimationStart(1);
                }
                COUISearchViewAnimate.this.notifyOnStateChange(0, 1);
            }
        };
        private Runnable mToEditEndRunnable = new Runnable() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.AnimatorHelper.2
            @Override // java.lang.Runnable
            public void run() {
                COUISearchViewAnimate.this.setSearchAutoCompleteFocus();
                AnimatorHelper.this.mAnimatingAtomic.set(false);
                if (COUISearchViewAnimate.this.mOnAnimationListener != null) {
                    COUISearchViewAnimate.this.mOnAnimationListener.onAnimationEnd(1);
                }
            }
        };
        private Runnable mToNormalStartRunnable = new Runnable() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.AnimatorHelper.3
            @Override // java.lang.Runnable
            public void run() {
                COUISearchViewAnimate.this.setSearchAutoCompleteFocus();
                COUISearchViewAnimate.this.openSoftInput(false);
                if (COUISearchViewAnimate.this.mOnAnimationListener != null) {
                    COUISearchViewAnimate.this.mOnAnimationListener.onAnimationStart(0);
                }
                COUISearchViewAnimate.this.notifyOnStateChange(1, 0);
            }
        };
        private Runnable mToNormalEndRunnable = new Runnable() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.AnimatorHelper.4
            @Override // java.lang.Runnable
            public void run() {
                COUISearchViewAnimate.this.setSearchAutoCompleteUnFocus();
                AnimatorHelper.this.mAnimatingAtomic.set(false);
                COUISearchViewAnimate.this.mSearchView.setQuery("", false);
                if (COUISearchViewAnimate.this.mOnAnimationListener != null) {
                    COUISearchViewAnimate.this.mOnAnimationListener.onAnimationEnd(0);
                }
            }
        };

        public AnimatorHelper() {
            COUISearchViewAnimate.this = r2;
        }

        private void startCancelButtonEnterValueAnimator() {
            COUISearchViewAnimate.this.mFunctionalButton.setAlpha(0.0f);
            COUISearchViewAnimate.this.mFunctionalButton.setVisibility(0);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.setDuration(450L);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.AnimatorHelper.11
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    if (COUISearchViewAnimate.this.mSearchViewType == 0) {
                        COUISearchViewAnimate.this.mFunctionalButton.setAlpha(floatValue);
                        COUISearchViewAnimate cOUISearchViewAnimate = COUISearchViewAnimate.this;
                        cOUISearchViewAnimate.mSearchViewShrinkWidth = (int) (floatValue * ((float) (cOUISearchViewAnimate.getOriginWidth() - COUISearchViewAnimate.this.getShrinkWidth())));
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) COUISearchViewAnimate.this.mSearchView.getLayoutParams();
                        marginLayoutParams.setMarginEnd(COUISearchViewAnimate.this.mSearchViewShrinkWidth);
                        COUISearchViewAnimate.this.mSearchView.setLayoutParams(marginLayoutParams);
                    } else if (COUISearchViewAnimate.this.mSearchViewType == 1) {
                        COUISearchViewAnimate.this.mButtonDivider.setAlpha(floatValue);
                        COUISearchViewAnimate.this.mFunctionalButton.setAlpha(floatValue);
                    }
                    if (COUISearchViewAnimate.this.mOnAnimationListener != null) {
                        COUISearchViewAnimate.this.mOnAnimationListener.onUpdate(1, valueAnimator);
                    }
                }
            });
            ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.AnimatorHelper.12
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    AnimatorHelper.this.mToEditEndRunnable.run();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    AnimatorHelper.this.mToEditStartRunnable.run();
                }
            });
            ofFloat.start();
        }

        private void startCancelButtonExitValueAnimator() {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.setDuration(450L);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.AnimatorHelper.9
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    if (COUISearchViewAnimate.this.mSearchViewType == 0) {
                        float f = 1.0f - floatValue;
                        COUISearchViewAnimate.this.mFunctionalButton.setAlpha(f);
                        COUISearchViewAnimate cOUISearchViewAnimate = COUISearchViewAnimate.this;
                        cOUISearchViewAnimate.mSearchViewShrinkWidth = (int) (f * ((float) (cOUISearchViewAnimate.getOriginWidth() - COUISearchViewAnimate.this.getShrinkWidth())));
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) COUISearchViewAnimate.this.mSearchView.getLayoutParams();
                        marginLayoutParams.setMarginEnd(COUISearchViewAnimate.this.mSearchViewShrinkWidth);
                        COUISearchViewAnimate.this.mSearchView.setLayoutParams(marginLayoutParams);
                    } else if (COUISearchViewAnimate.this.mSearchViewType == 1) {
                        float f2 = 1.0f - floatValue;
                        COUISearchViewAnimate.this.mButtonDivider.setAlpha(f2);
                        COUISearchViewAnimate.this.mFunctionalButton.setAlpha(f2);
                    }
                    if (COUISearchViewAnimate.this.mOnAnimationListener != null) {
                        COUISearchViewAnimate.this.mOnAnimationListener.onUpdate(0, valueAnimator);
                    }
                }
            });
            ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.AnimatorHelper.10
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    if (COUISearchViewAnimate.this.mSearchViewType == 1) {
                        COUISearchViewAnimate.this.mButtonDivider.setVisibility(8);
                        COUISearchViewAnimate.this.mFunctionalButton.setVisibility(8);
                    } else if (COUISearchViewAnimate.this.mSearchViewType == 0) {
                        COUISearchViewAnimate.this.mFunctionalButton.setVisibility(4);
                    }
                    AnimatorHelper.this.mToNormalEndRunnable.run();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    AnimatorHelper.this.mToNormalStartRunnable.run();
                }
            });
            ofFloat.start();
        }

        private void startSearchIconFadeInAnimator() {
            if (COUISearchViewAnimate.this.mSearchIcon != null) {
                COUISearchViewAnimate.this.mSearchIcon.setPivotX(0.0f);
                COUISearchViewAnimate.this.mSearchIcon.setRotationY(0.0f);
                COUISearchViewAnimate.this.mSearchIcon.setVisibility(0);
                COUISearchViewAnimate.this.mSearchIcon.animate().setDuration(150).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.AnimatorHelper.6
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        COUISearchViewAnimate.this.mSearchIcon.setVisibility(0);
                    }
                }).start();
            }
        }

        private void startSearchIconFadeOutAnimator() {
            if (COUISearchViewAnimate.this.mSearchIcon != null) {
                COUISearchViewAnimate.this.mSearchIcon.setPivotX(0.0f);
                COUISearchViewAnimate.this.mSearchIcon.setRotationY(0.0f);
                COUISearchViewAnimate.this.mSearchIcon.animate().setDuration(150).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.AnimatorHelper.5
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        COUISearchViewAnimate.this.mSearchIcon.setVisibility(4);
                    }
                }).start();
            }
        }

        public void runStateChangeAnimation(int i) {
            if (COUISearchViewAnimate.this.mState.get() == i) {
                zr2.c("runStateChangeAnimation: same state , return. targetState = ", i, COUISearchViewAnimate.TAG);
            } else if (i == 1) {
                startToEditAnimator();
            } else if (i == 0) {
                startToNormalAnimator();
            }
        }

        public void startCancelButtonEnterAnimator() {
            if (COUISearchViewAnimate.this.mFunctionalButton != null) {
                COUISearchViewAnimate.this.mFunctionalButton.setAlpha(0.0f);
                if (COUISearchViewAnimate.this.mSearchViewType == 1) {
                    COUISearchViewAnimate.this.mButtonDivider.setAlpha(0.0f);
                    COUISearchViewAnimate.this.mButtonDivider.setVisibility(0);
                }
                COUISearchViewAnimate.this.mFunctionalButton.setVisibility(0);
                startCancelButtonEnterValueAnimator();
            }
        }

        public void startCancelButtonExitAnimator() {
            if (COUISearchViewAnimate.this.mFunctionalButton != null) {
                COUISearchViewAnimate.this.mFunctionalButton.setAlpha(1.0f);
                if (COUISearchViewAnimate.this.mSearchViewType == 1) {
                    COUISearchViewAnimate.this.mButtonDivider.setAlpha(1.0f);
                }
                if (!COUISearchViewAnimate.this.mFunctionalButton.isPerformClicked()) {
                    COUISearchViewAnimate.this.mFunctionalButton.setVisibility(0);
                    if (COUISearchViewAnimate.this.mSearchViewType == 1) {
                        COUISearchViewAnimate.this.mButtonDivider.setVisibility(0);
                    }
                } else {
                    COUISearchViewAnimate.this.mFunctionalButton.setPerformClicked(false);
                }
                startCancelButtonExitValueAnimator();
            }
        }

        public void startSearchIconEnterAnimator() {
            if (COUISearchViewAnimate.this.mSearchIcon != null) {
                if (this.mIconTranslation == 0) {
                    if (!COUISearchViewAnimate.this.isRtl()) {
                        this.mIconTranslation = -COUISearchViewAnimate.this.mSearchIcon.getLeft();
                    } else {
                        this.mIconTranslation = COUISearchViewAnimate.this.mSearchIcon.getWidth() + (COUISearchViewAnimate.this.getWidth() - COUISearchViewAnimate.this.mSearchIcon.getRight());
                    }
                }
                COUISearchViewAnimate.this.mSearchIcon.setVisibility(0);
                COUISearchViewAnimate.this.mSearchIcon.setPivotX((float) this.mIconTranslation);
                COUISearchViewAnimate.this.mSearchIcon.setRotationY(80.0f);
                COUISearchViewAnimate.this.mSearchIcon.animate().setDuration(150).rotationY(0.0f).setListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.AnimatorHelper.8
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        COUISearchViewAnimate.this.mSearchIcon.setRotationY(0.0f);
                    }
                }).start();
            }
        }

        public void startSearchIconExitAnimator() {
            if (COUISearchViewAnimate.this.mSearchIcon != null) {
                if (this.mIconTranslation == 0) {
                    if (!COUISearchViewAnimate.this.isRtl()) {
                        this.mIconTranslation = -COUISearchViewAnimate.this.mSearchIcon.getLeft();
                    } else {
                        this.mIconTranslation = COUISearchViewAnimate.this.mSearchIcon.getWidth() + (COUISearchViewAnimate.this.getWidth() - COUISearchViewAnimate.this.mSearchIcon.getRight());
                    }
                }
                COUISearchViewAnimate.this.mSearchIcon.setPivotX((float) this.mIconTranslation);
                COUISearchViewAnimate.this.mSearchIcon.animate().setDuration(150).rotationY(80.0f).setListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.AnimatorHelper.7
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        COUISearchViewAnimate.this.mSearchIcon.setVisibility(8);
                    }
                }).start();
            }
        }

        public void startToEditAnimator() {
            synchronized (this) {
                if (this.mAnimatingAtomic.compareAndSet(false, true)) {
                    if (!COUISearchViewAnimate.this.mIsAtLeastR || COUISearchViewAnimate.this.mShowImeAnimDuration == 0 || COUISearchViewAnimate.this.isInMultiWindowMode()) {
                        COUISearchViewAnimate.this.mState.set(1);
                        COUISearchViewAnimate.this.mSearchViewSmoothEnterAnimatorSet.start();
                        return;
                    }
                    COUISearchViewAnimate.this.setSearchAutoCompleteUnFocus();
                    COUISearchViewAnimate.this.openSoftInput(true);
                }
            }
        }

        public void startToNormalAnimator() {
            synchronized (this) {
                if (this.mAnimatingAtomic.compareAndSet(false, true)) {
                    COUISearchViewAnimate.this.mSearchViewSmoothExitAnimatorSet.start();
                }
            }
        }
    }

    /* loaded from: classes5.dex */
    public static class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new Parcelable.Creator<COUISavedState>() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.COUISavedState.1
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

        void onUpdate(int i, ValueAnimator valueAnimator);
    }

    /* loaded from: classes5.dex */
    public interface OnCancelButtonClickListener {
        boolean onClickCancel();
    }

    /* loaded from: classes5.dex */
    public interface OnDispatchKeyEventPreImeListener {
        void onDispatchKeyEventPreIme(KeyEvent keyEvent);
    }

    /* loaded from: classes5.dex */
    public interface OnStateChangeListener {
        void onStateChange(int i, int i2);
    }

    /* loaded from: classes5.dex */
    public static class SearchFunctionalButton extends AppCompatButton {
        private static final int DEFAULT_MAX_LINES;
        volatile boolean mIsPerformClicked;
        PerformClickCallback mPerformClickCallback;

        /* loaded from: classes5.dex */
        public interface PerformClickCallback {
            void performClick();
        }

        public SearchFunctionalButton(Context context) {
            this(context, null);
        }

        public boolean isPerformClicked() {
            return this.mIsPerformClicked;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (this.mPerformClickCallback != null) {
                this.mIsPerformClicked = true;
                this.mPerformClickCallback.performClick();
            }
            return super.performClick();
        }

        public void setPerformClickCallback(PerformClickCallback performClickCallback) {
            this.mPerformClickCallback = performClickCallback;
        }

        public void setPerformClicked(boolean z) {
            this.mIsPerformClicked = z;
        }

        public SearchFunctionalButton(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0);
        }

        public SearchFunctionalButton(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            this.mPerformClickCallback = null;
            this.mIsPerformClicked = false;
            setMaxLines(1);
            setMaxWidth(context.getResources().getDimensionPixelOffset(R$dimen.coui_search_function_button_max_width));
            setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface SearchViewState {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface SearchViewType {
    }

    public COUISearchViewAnimate(Context context) {
        this(context, null);
    }

    public void changeStateWithOutAnimation(int i) {
        if (this.mState.get() == i) {
            zr2.c("changeStateWithOutAnimation: same state , return. targetState = ", i, TAG);
            return;
        }
        this.mState.set(i);
        Log.d(TAG, "changeStateWithOutAnimation: " + i);
        if (i == 1) {
            this.mSearchView.setAlpha(1.0f);
            this.mFunctionalButton.setAlpha(1.0f);
            this.mSearchView.setVisibility(0);
            this.mFunctionalButton.setVisibility(0);
            this.mSearchIcon.setVisibility(0);
            int i2 = this.mSearchViewType;
            if (i2 == 1) {
                this.mButtonDivider.setAlpha(1.0f);
            } else if (i2 == 0) {
                int originWidth = getOriginWidth() - getShrinkWidth();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mSearchView.getLayoutParams();
                marginLayoutParams.setMarginEnd(originWidth);
                this.mSearchView.setLayoutParams(marginLayoutParams);
            }
            getAnimatorHelper().mToEditStartRunnable.run();
            getAnimatorHelper().mToEditEndRunnable.run();
        } else {
            this.mSearchIcon.setAlpha(1.0f);
            this.mSearchIcon.setRotationY(0.0f);
            this.mSearchView.setQuery("", false);
            int i3 = this.mSearchViewType;
            if (i3 == 1) {
                this.mButtonDivider.setAlpha(0.0f);
                this.mFunctionalButton.setVisibility(8);
            } else if (i3 == 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mSearchView.getLayoutParams();
                marginLayoutParams2.setMarginEnd(0);
                this.mSearchView.setLayoutParams(marginLayoutParams2);
                this.mFunctionalButton.setVisibility(4);
            }
            this.mSearchIcon.setVisibility(0);
            getAnimatorHelper().mToNormalStartRunnable.run();
            getAnimatorHelper().mToNormalEndRunnable.run();
        }
        requestLayout();
    }

    private float clampMarginValue(float f) {
        return Math.max(0.0f, Math.min(1.0f, f / 0.3f));
    }

    private float clampProgress(float f, float f2, float f3) {
        return Float.max(0.0f, Float.min((f / (f - f2)) + (f3 / (f2 - f)), 1.0f));
    }

    private float clampSearchViewHeight(float f) {
        return (f / 0.7f) - 0.42857146f;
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

    private List ensureList(List list) {
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public AnimatorHelper getAnimatorHelper() {
        if (this.mAnimatorHelper == null) {
            synchronized (this) {
                if (this.mAnimatorHelper == null) {
                    this.mAnimatorHelper = new AnimatorHelper();
                }
            }
        }
        return this.mAnimatorHelper;
    }

    public int getOriginWidth() {
        return (((getMeasuredWidth() - getPaddingStart()) - getPaddingEnd()) - this.mBackgroundStartGap) - this.mBackgroundEndGap;
    }

    public int getShrinkWidth() {
        int i = this.mSearchViewType;
        if (i == 0) {
            return this.mFunctionalButton.getPaddingEnd() + ((getOriginWidth() - this.mCancelButtonLargeStartMargin) - this.mFunctionalButton.getMeasuredWidth());
        } else if (i == 1) {
            return (((getOriginWidth() - this.mCancelButtonSmallStartMargin) - this.mBackgroundEndGap) - this.mFunctionalButton.getMeasuredWidth()) - this.mButtonDivider.getMeasuredWidth();
        } else {
            return getOriginWidth();
        }
    }

    private void inflateView(Context context, AttributeSet attributeSet) {
        View.inflate(context, R$layout.coui_search_view_animate_layout, this);
        this.mSearchIcon = (ImageView) findViewById(R$id.animated_search_icon);
        this.mSearchView = (COUISearchView) findViewById(R$id.animated_search_view);
        this.mFunctionalButton = (SearchFunctionalButton) findViewById(R$id.animated_cancel_button);
        this.mButtonDivider = (ImageView) findViewById(R$id.button_divider);
        this.mSearchViewWrapper = (ConstraintLayout) findViewById(R$id.coui_search_view_wrapper);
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
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mButtonAlphaEnterAnimator = ofFloat;
        long j2 = 100;
        if (this.mSearchViewType == 0) {
            j = DEFAULT_BUTTON_ALPHA_CHANGE_DURATION;
        } else {
            j = 100;
        }
        ofFloat.setDuration(j);
        this.mButtonAlphaEnterAnimator.setInterpolator(DEFAULT_BUTTON_ALPHA_CHANGE_INTERPOLATOR);
        ValueAnimator valueAnimator = this.mButtonAlphaEnterAnimator;
        if (this.mSearchViewType != 0) {
            j2 = 0;
        }
        valueAnimator.setStartDelay(j2);
        this.mButtonAlphaEnterAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.13
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                if (COUISearchViewAnimate.this.mSearchViewType == 0) {
                    COUISearchViewAnimate.this.mFunctionalButton.setAlpha(floatValue);
                } else if (COUISearchViewAnimate.this.mSearchViewType == 1) {
                    COUISearchViewAnimate.this.mButtonDivider.setAlpha(floatValue);
                    COUISearchViewAnimate.this.mFunctionalButton.setAlpha(floatValue);
                }
            }
        });
        this.mButtonAlphaEnterAnimator.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.14
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (COUISearchViewAnimate.this.mSearchViewType == 1) {
                    COUISearchViewAnimate.this.mDivideBackground = true;
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (COUISearchViewAnimate.this.mSearchViewType == 1) {
                    COUISearchViewAnimate.this.mButtonDivider.setVisibility(0);
                }
                COUISearchViewAnimate.this.mFunctionalButton.setVisibility(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
    }

    private void initButtonExitAnimator() {
        long j;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mButtonAlphaExitAnimator = ofFloat;
        if (this.mSearchViewType == 0) {
            j = DEFAULT_BUTTON_ALPHA_CHANGE_DURATION;
        } else {
            j = 100;
        }
        ofFloat.setDuration(j);
        this.mButtonAlphaExitAnimator.setInterpolator(DEFAULT_BUTTON_ALPHA_CHANGE_INTERPOLATOR);
        this.mButtonAlphaExitAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.18
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (COUISearchViewAnimate.this.mSearchViewType == 0) {
                    COUISearchViewAnimate.this.mFunctionalButton.setAlpha(1.0f - floatValue);
                } else if (COUISearchViewAnimate.this.mSearchViewType == 1) {
                    float f = 1.0f - floatValue;
                    COUISearchViewAnimate.this.mButtonDivider.setAlpha(f);
                    COUISearchViewAnimate.this.mFunctionalButton.setAlpha(f);
                }
            }
        });
    }

    private void initSearchViewEnterAnimator() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mSearchViewOffsetEnterAnimator = ofFloat;
        ofFloat.setDuration(450L);
        this.mSearchViewOffsetEnterAnimator.setInterpolator(DEFAULT_SEARCH_VIEW_OFFSET_CHANGE_INTERPOLATOR);
        this.mSearchViewOffsetEnterAnimator.addUpdateListener(new jl2(this, 0));
        this.mSearchViewOffsetEnterAnimator.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.11
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUISearchViewAnimate.this.mTopOffset = 0;
                COUISearchViewAnimate cOUISearchViewAnimate = COUISearchViewAnimate.this;
                cOUISearchViewAnimate.mStartY = cOUISearchViewAnimate.getTop();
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
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mSearchViewScaleEnterAnimator = ofFloat2;
        ofFloat2.setDuration(450L);
        this.mSearchViewScaleEnterAnimator.setInterpolator(DEFAULT_SEARCH_VIEW_SCALE_CHANGE_INTERPOLATOR);
        this.mSearchViewScaleEnterAnimator.addUpdateListener(new kl2(this, 0));
        this.mSearchViewScaleEnterAnimator.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.12
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                COUISearchViewAnimate.this.updateBackgroundRect();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUISearchViewAnimate.this.updateBackgroundRect();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
    }

    private void initSearchViewExitAnimator() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mSearchViewOffsetExitAnimator = ofFloat;
        ofFloat.setDuration(450L);
        ValueAnimator valueAnimator = this.mSearchViewOffsetExitAnimator;
        Interpolator interpolator = DEFAULT_SEARCH_VIEW_OFFSET_CHANGE_INTERPOLATOR;
        valueAnimator.setInterpolator(interpolator);
        this.mSearchViewOffsetExitAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.16
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                if (COUISearchViewAnimate.this.mSearchViewType == 0) {
                    int i = (int) (floatValue * ((float) (COUISearchViewAnimate.this.mStartY - COUISearchViewAnimate.this.mExtraY)));
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) COUISearchViewAnimate.this.getLayoutParams();
                    marginLayoutParams.topMargin = (i - COUISearchViewAnimate.this.mTopOffset) + marginLayoutParams.topMargin;
                    COUISearchViewAnimate.this.requestLayout();
                    COUISearchViewAnimate.this.mTopOffset = i;
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mSearchViewScaleExitAnimator = ofFloat2;
        ofFloat2.setDuration(450L);
        this.mSearchViewScaleExitAnimator.setInterpolator(interpolator);
        this.mSearchViewScaleExitAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.17
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                if (COUISearchViewAnimate.this.mSearchViewType == 0) {
                    COUISearchViewAnimate cOUISearchViewAnimate = COUISearchViewAnimate.this;
                    cOUISearchViewAnimate.mSearchViewShrinkWidth = (int) ((1.0f - floatValue) * ((float) (cOUISearchViewAnimate.getOriginWidth() - COUISearchViewAnimate.this.getShrinkWidth())));
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) COUISearchViewAnimate.this.mSearchView.getLayoutParams();
                    marginLayoutParams.setMarginEnd(COUISearchViewAnimate.this.mSearchViewShrinkWidth);
                    COUISearchViewAnimate.this.mSearchView.setLayoutParams(marginLayoutParams);
                }
            }
        });
    }

    private void initSmoothEnterAnimatorSet() {
        AnimatorSet animatorSet = new AnimatorSet();
        this.mSearchViewSmoothEnterAnimatorSet = animatorSet;
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.15
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                COUISearchViewAnimate.this.updateBackgroundRect();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUISearchViewAnimate.this.mTopOffset = 0;
                if (COUISearchViewAnimate.this.mSearchViewType == 1) {
                    COUISearchViewAnimate.this.mDivideBackground = true;
                }
                COUISearchViewAnimate.this.updateBackgroundRect();
                COUISearchViewAnimate.this.setSearchAutoCompleteFocus();
                COUISearchViewAnimate.this.getAnimatorHelper().mAnimatingAtomic.set(false);
                if (COUISearchViewAnimate.this.mOnAnimationListener != null) {
                    COUISearchViewAnimate.this.mOnAnimationListener.onAnimationEnd(1);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUISearchViewAnimate.this.mTopOffset = 0;
                if (COUISearchViewAnimate.this.mSearchViewType == 1) {
                    COUISearchViewAnimate.this.mButtonDivider.setVisibility(0);
                }
                COUISearchViewAnimate.this.mFunctionalButton.setVisibility(0);
                COUISearchViewAnimate.this.mState.set(1);
                if (!COUISearchViewAnimate.this.mIsAtLeastR || COUISearchViewAnimate.this.mShowImeAnimDuration == 0 || COUISearchViewAnimate.this.isInMultiWindowMode()) {
                    COUISearchViewAnimate.this.setSearchAutoCompleteUnFocus();
                    COUISearchViewAnimate.this.openSoftInput(true);
                }
                COUISearchViewAnimate.this.notifyOnStateChange(0, 1);
                COUISearchViewAnimate cOUISearchViewAnimate = COUISearchViewAnimate.this;
                cOUISearchViewAnimate.mStartY = cOUISearchViewAnimate.getTop();
                if (COUISearchViewAnimate.this.mOnAnimationListener != null) {
                    COUISearchViewAnimate.this.mOnAnimationListener.onAnimationStart(1);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
        this.mSearchViewSmoothEnterAnimatorSet.playTogether(this.mSearchViewOffsetEnterAnimator, this.mSearchViewScaleEnterAnimator, this.mButtonAlphaEnterAnimator);
    }

    private void initSmoothExitAnimatorSet() {
        AnimatorSet animatorSet = new AnimatorSet();
        this.mSearchViewSmoothExitAnimatorSet = animatorSet;
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.19
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                COUISearchViewAnimate.this.updateBackgroundRect();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUISearchViewAnimate.this.mTopOffset = 0;
                if (COUISearchViewAnimate.this.mSearchViewType == 1) {
                    COUISearchViewAnimate.this.mDivideBackground = false;
                    COUISearchViewAnimate.this.mButtonDivider.setVisibility(8);
                    COUISearchViewAnimate.this.mFunctionalButton.setVisibility(8);
                } else if (COUISearchViewAnimate.this.mSearchViewType == 0) {
                    COUISearchViewAnimate.this.mFunctionalButton.setVisibility(4);
                }
                COUISearchViewAnimate.this.updateBackgroundRect();
                COUISearchViewAnimate.this.setSearchAutoCompleteUnFocus();
                COUISearchViewAnimate.this.getAnimatorHelper().mAnimatingAtomic.set(false);
                COUISearchViewAnimate.this.mSearchView.setQuery("", false);
                if (COUISearchViewAnimate.this.mOnAnimationListener != null) {
                    COUISearchViewAnimate.this.mOnAnimationListener.onAnimationEnd(0);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUISearchViewAnimate.this.mTopOffset = 0;
                COUISearchViewAnimate.this.mSearchView.getSearchAutoComplete().setText((CharSequence) null);
                COUISearchViewAnimate.this.mSearchView.getSearchAutoComplete().clearFocus();
                COUISearchViewAnimate.this.openSoftInput(false);
                COUISearchViewAnimate.this.mState.set(0);
                COUISearchViewAnimate.this.notifyOnStateChange(1, 0);
                if (COUISearchViewAnimate.this.mOnAnimationListener != null) {
                    COUISearchViewAnimate.this.mOnAnimationListener.onAnimationStart(0);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
        this.mSearchViewSmoothExitAnimatorSet.playTogether(this.mSearchViewOffsetExitAnimator, this.mSearchViewScaleExitAnimator, this.mButtonAlphaExitAnimator);
    }

    private boolean isInButton(float f, float f2) {
        return this.mButtonHitRect.contains(f, f2);
    }

    private boolean isInIcon(float f, float f2) {
        getGlobalVisibleRect(this.mRect);
        this.mMainIcon.getGlobalVisibleRect(this.mMainIconRect);
        this.mSubIcon.getGlobalVisibleRect(this.mSubIconRect);
        this.mMainIconRect.offset(0, -this.mRect.top);
        this.mSubIconRect.offset(0, -this.mRect.top);
        int i = (int) f;
        int i2 = (int) f2;
        if (this.mMainIconRect.contains(i, i2) || this.mSubIconRect.contains(i, i2)) {
            return true;
        }
        return false;
    }

    public boolean isInMultiWindowMode() {
        Context context = this.mContext;
        if (context instanceof Activity) {
            return ((Activity) context).isInMultiWindowMode();
        }
        return false;
    }

    private boolean isInView(float f, float f2) {
        float f3 = (float) ((int) f);
        float f4 = (float) ((int) f2);
        if (this.mPressFeedbackBackgroundRect.contains(f3, f4) || this.mNormalBackgroundRect.contains(f3, f4)) {
            return true;
        }
        return false;
    }

    public boolean isRtl() {
        if (getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    public /* synthetic */ void lambda$initSearchViewEnterAnimator$0(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (this.mSearchViewType == 0) {
            int i = (int) (floatValue * ((float) (this.mStartY - this.mExtraY)));
            ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin -= i - this.mTopOffset;
            requestLayout();
            this.mTopOffset = i;
        }
    }

    public /* synthetic */ void lambda$initSearchViewEnterAnimator$1(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (this.mSearchViewType == 0) {
            this.mSearchViewShrinkWidth = (int) (floatValue * ((float) (getOriginWidth() - getShrinkWidth())));
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mSearchView.getLayoutParams();
            marginLayoutParams.setMarginEnd(this.mSearchViewShrinkWidth);
            this.mSearchView.setLayoutParams(marginLayoutParams);
        }
    }

    public /* synthetic */ void lambda$setImeInsetsAnimationCallback$2(ImeInsetsAnimationCallback imeInsetsAnimationCallback) {
        ViewCompat.setWindowInsetsAnimationCallback(this.mSearchView.getRootView(), imeInsetsAnimationCallback);
    }

    private void loadAttr(Context context, AttributeSet attributeSet, int i, int i2) {
        Drawable drawable;
        if (attributeSet != null) {
            int styleAttribute = attributeSet.getStyleAttribute();
            this.mStyle = styleAttribute;
            if (styleAttribute == 0) {
                this.mStyle = i;
            }
        } else {
            this.mStyle = i;
        }
        this.mBackgroundEndGap = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_background_end_gap);
        this.mBackgroundStartGap = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_background_start_gap);
        this.mCancelButtonSmallStartMargin = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_cancel_margin_small);
        this.mCancelButtonLargeStartMargin = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_cancel_margin_large);
        this.mCollapsedMinHeight = context.getResources().getDimensionPixelSize(R$dimen.coui_search_view_collapsed_min_height);
        this.mInitSearchViewWrapperHeight = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_wrapper_height);
        this.mInitSearchViewAnimateHeight = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_animate_height);
        if (this.mPressFeedbackBackgroundRect == null) {
            this.mPressFeedbackBackgroundRect = new RectF();
        }
        if (this.mNormalBackgroundRect == null) {
            this.mNormalBackgroundRect = new RectF();
        }
        if (this.mRect == null) {
            this.mRect = new Rect();
        }
        if (this.mMainIconRect == null) {
            this.mMainIconRect = new Rect();
        }
        if (this.mSubIconRect == null) {
            this.mSubIconRect = new Rect();
        }
        this.mNormalBackgroundColor = context.getResources().getColor(R$color.coui_search_view_selector_color_normal);
        this.mPressedBackgroundColor = context.getResources().getColor(R$color.coui_search_view_selector_color_pressed);
        this.mCurrentBackgroundColor = this.mNormalBackgroundColor;
        this.mHorizontalDividerColor = context.getResources().getColor(com.support.appcompat.R$color.coui_color_divider);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISearchViewAnimate, i, i2);
        float f = context.getResources().getConfiguration().fontScale;
        this.mSearchView.getSearchAutoComplete().setTextSize(0, (float) obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISearchViewAnimate_inputTextSize, getResources().getDimensionPixelSize(R$dimen.coui_search_view_input_text_size)));
        SearchView.SearchAutoComplete searchAutoComplete = this.mSearchView.getSearchAutoComplete();
        searchAutoComplete.setPaddingRelative(0, 0, getResources().getDimensionPixelSize(R$dimen.coui_search_view_auto_complete_padding_end), 0);
        searchAutoComplete.setTextColor(obtainStyledAttributes.getColor(R$styleable.COUISearchViewAnimate_inputTextColor, 0));
        this.mSearchIcon.setImageDrawable(MaterialResources.getDrawable(context, obtainStyledAttributes, R$styleable.COUISearchViewAnimate_couiSearchIcon));
        this.mSearchView.getSearchAutoComplete().setHintTextColor(obtainStyledAttributes.getColorStateList(R$styleable.COUISearchViewAnimate_normalHintColor));
        this.mSearchViewType = obtainStyledAttributes.getInt(R$styleable.COUISearchViewAnimate_couiSearchViewAnimateType, 0);
        int i3 = R$styleable.COUISearchViewAnimate_searchHint;
        if (obtainStyledAttributes.hasValue(i3)) {
            setQueryHint(obtainStyledAttributes.getString(i3));
        }
        int i4 = R$styleable.COUISearchViewAnimate_functionalButtonTextColor;
        if (obtainStyledAttributes.hasValue(i4)) {
            this.mFunctionalButton.setTextColor(obtainStyledAttributes.getColor(i4, 0));
        }
        int i5 = R$styleable.COUISearchViewAnimate_functionalButtonText;
        if (obtainStyledAttributes.hasValue(i5)) {
            this.mFunctionalButton.setText(obtainStyledAttributes.getString(i5));
        } else {
            this.mFunctionalButton.setText(R$string.coui_search_view_cancel);
        }
        this.mFunctionalButton.setTextSize(0, COUIChangeTextUtil.getSuitableFontSize(this.mFunctionalButton.getTextSize(), f, 2));
        COUITextViewCompatUtil.setPressRippleDrawable(this.mFunctionalButton);
        int i6 = R$styleable.COUISearchViewAnimate_buttonDivider;
        if (obtainStyledAttributes.hasValue(i6) && (drawable = obtainStyledAttributes.getDrawable(i6)) != null) {
            this.mButtonDivider.setImageDrawable(drawable);
        }
        this.mSearchView.setBackgroundColor(obtainStyledAttributes.getColor(R$styleable.COUISearchViewAnimate_searchBackground, 0));
        this.mMainIcon = (ImageView) this.mSearchView.findViewById(R$id.search_main_icon_btn);
        this.mSubIcon = (ImageView) this.mSearchView.findViewById(R$id.search_sub_icon_btn);
        this.mMainIcon.setImageDrawable(MaterialResources.getDrawable(context, obtainStyledAttributes, R$styleable.COUISearchViewAnimate_couiSearchViewMainIcon));
        this.mSubIcon.setImageDrawable(MaterialResources.getDrawable(context, obtainStyledAttributes, R$styleable.COUISearchViewAnimate_couiSearchViewSubIcon));
        this.mCloseBtn = (ImageView) this.mSearchView.findViewById(R$id.search_close_btn);
        int resourceId = obtainStyledAttributes.getResourceId(R$styleable.COUISearchViewAnimate_couiSearchClearSelector, 0);
        ImageView imageView = this.mCloseBtn;
        if (imageView != null) {
            imageView.setImageResource(resourceId);
        }
        int i7 = obtainStyledAttributes.getInt(R$styleable.COUISearchViewAnimate_android_gravity, 16);
        Log.i(TAG, "gravity " + i7);
        setGravity(i7);
        obtainStyledAttributes.recycle();
    }

    private boolean notifyCancelButton() {
        List<OnCancelButtonClickListener> list = this.mOnCancelButtonClickListeners;
        boolean z = false;
        if (list != null) {
            for (OnCancelButtonClickListener onCancelButtonClickListener : list) {
                if (onCancelButtonClickListener != null) {
                    z |= onCancelButtonClickListener.onClickCancel();
                }
            }
        }
        return z;
    }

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

    private void onClickStateEdit() {
        getAnimatorHelper().runStateChangeAnimation(0);
    }

    private void onClickStateNormal() {
        getAnimatorHelper().runStateChangeAnimation(1);
    }

    private void playPressAnimation() {
        ObjectAnimator objectAnimator = this.mPressFeedbackAnimator;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.mPressFeedbackAnimator.cancel();
        }
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "currentBackgroundColor", this.mCurrentBackgroundColor, this.mPressedBackgroundColor);
        this.mPressFeedbackAnimator = ofInt;
        ofInt.setDuration(150L);
        this.mPressFeedbackAnimator.setInterpolator(DEFAULT_PRESS_FEEDBACK_INTERPOLATOR);
        this.mPressFeedbackAnimator.setEvaluator(DEFAULT_PRESS_FEEDBACK_EVALUATOR);
        this.mPressFeedbackAnimator.start();
    }

    private void playReleaseAnimation() {
        ObjectAnimator objectAnimator = this.mPressFeedbackAnimator;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.mPressFeedbackAnimator.cancel();
        }
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "currentBackgroundColor", this.mCurrentBackgroundColor, this.mNormalBackgroundColor);
        this.mPressFeedbackAnimator = ofInt;
        ofInt.setDuration(150L);
        this.mPressFeedbackAnimator.setInterpolator(DEFAULT_PRESS_FEEDBACK_INTERPOLATOR);
        this.mPressFeedbackAnimator.setEvaluator(DEFAULT_PRESS_FEEDBACK_EVALUATOR);
        this.mPressFeedbackAnimator.start();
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

    private void setCurrentBackgroundColor(int i) {
        this.mCurrentBackgroundColor = i;
        invalidate();
    }

    private void setMenuItem(MenuItem menuItem) {
        this.mMenuItem = menuItem;
        if (menuItem != null && menuItem.getActionView() == this) {
            this.mMenuItem.setActionView((View) null);
        }
    }

    private void setRelativeVerticalGravity(View view, int i) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null && (layoutParams = view.getLayoutParams()) != null && (layoutParams instanceof RelativeLayout.LayoutParams)) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            Arrays.fill(layoutParams2.getRules(), 0);
            layoutParams2.alignWithParent = true;
            int i2 = i & 112;
            int i3 = 15;
            if (i2 != 16) {
                if (i2 == 48) {
                    i3 = 10;
                } else if (i2 == 80) {
                    i3 = 12;
                }
            }
            layoutParams2.addRule(i3);
            view.requestLayout();
        }
    }

    public void setSearchAutoCompleteFocus() {
        SearchView.SearchAutoComplete searchAutoComplete;
        COUISearchView cOUISearchView = this.mSearchView;
        if (cOUISearchView != null && (searchAutoComplete = cOUISearchView.getSearchAutoComplete()) != null) {
            searchAutoComplete.setFocusable(true);
            searchAutoComplete.setFocusableInTouchMode(true);
            searchAutoComplete.requestFocus();
        }
    }

    public void setSearchAutoCompleteUnFocus() {
        COUISearchView cOUISearchView = this.mSearchView;
        if (cOUISearchView != null) {
            cOUISearchView.clearFocus();
            this.mSearchView.setFocusable(false);
            this.mSearchView.onWindowFocusChanged(false);
            SearchView.SearchAutoComplete searchAutoComplete = this.mSearchView.getSearchAutoComplete();
            if (searchAutoComplete != null) {
                searchAutoComplete.setFocusable(false);
            }
        }
    }

    public void setToolBarAlpha(float f) {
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

    private void showSoftInput() {
        CustomWindowInsetsAnimationControlListener customWindowInsetsAnimationControlListener = new CustomWindowInsetsAnimationControlListener(true, this.mShowImeAnimDuration, this.mShowImeInterpolator);
        COUISearchView cOUISearchView = this.mSearchView;
        if (cOUISearchView != null && cOUISearchView.getWindowInsetsController() != null) {
            this.mSearchView.getWindowInsetsController().controlWindowInsetsAnimation(WindowInsets.Type.ime(), (long) this.mShowImeAnimDuration, this.mShowImeInterpolator, null, customWindowInsetsAnimationControlListener);
        }
    }

    private static String state2String(int i) {
        if (i == 0) {
            return "state normal";
        }
        if (i != 1) {
            return String.valueOf(i);
        }
        return "state edit";
    }

    public void updateBackgroundRect() {
        if (this.mDivideBackground) {
            if (isRtl()) {
                this.mPressFeedbackBackgroundRect.right = (float) this.mSearchViewWrapper.getRight();
                this.mPressFeedbackBackgroundRect.left = (float) (this.mSearchViewWrapper.getLeft() + this.mButtonDivider.getRight());
            } else {
                this.mPressFeedbackBackgroundRect.left = (float) this.mSearchViewWrapper.getLeft();
                this.mPressFeedbackBackgroundRect.right = ((float) this.mButtonDivider.getLeft()) + this.mPressFeedbackBackgroundRect.left;
            }
            this.mPressFeedbackBackgroundRect.top = (float) this.mSearchViewWrapper.getTop();
            this.mPressFeedbackBackgroundRect.bottom = (float) this.mSearchViewWrapper.getBottom();
            this.mNeedUpdatePressFeedbackRectPath = true;
            if (isRtl()) {
                RectF rectF = this.mNormalBackgroundRect;
                rectF.right = this.mPressFeedbackBackgroundRect.left;
                rectF.left = (float) this.mSearchViewWrapper.getLeft();
            } else {
                RectF rectF2 = this.mNormalBackgroundRect;
                rectF2.left = this.mPressFeedbackBackgroundRect.right;
                rectF2.right = (float) this.mSearchViewWrapper.getRight();
            }
            RectF rectF3 = this.mNormalBackgroundRect;
            RectF rectF4 = this.mPressFeedbackBackgroundRect;
            rectF3.top = rectF4.top;
            rectF3.bottom = rectF4.bottom;
            this.mNeedUpdateNormalRectPath = true;
            return;
        }
        if (isRtl()) {
            this.mPressFeedbackBackgroundRect.right = (float) this.mSearchViewWrapper.getRight();
            int i = this.mSearchViewType;
            if (i == 0) {
                this.mPressFeedbackBackgroundRect.left = (float) (getPaddingEnd() + this.mSearchView.getLeft());
            } else if (i == 1) {
                this.mPressFeedbackBackgroundRect.left = (float) this.mSearchViewWrapper.getLeft();
            }
        } else {
            this.mPressFeedbackBackgroundRect.left = (float) this.mSearchViewWrapper.getLeft();
            int i2 = this.mSearchViewType;
            if (i2 == 0) {
                this.mPressFeedbackBackgroundRect.right = (float) (getPaddingStart() + this.mSearchView.getRight());
            } else if (i2 == 1) {
                this.mPressFeedbackBackgroundRect.right = (float) this.mSearchViewWrapper.getRight();
            }
        }
        this.mPressFeedbackBackgroundRect.top = (float) this.mSearchViewWrapper.getTop();
        this.mPressFeedbackBackgroundRect.bottom = (float) this.mSearchViewWrapper.getBottom();
        this.mNeedUpdatePressFeedbackRectPath = true;
    }

    private void updateBounds() {
        this.mFunctionalButton.getLocationOnScreen(this.mButtonLocation);
        getLocationOnScreen(this.mLocation);
        RectF rectF = this.mButtonHitRect;
        int[] iArr = this.mButtonLocation;
        int i = iArr[0];
        rectF.set((float) i, (float) (iArr[1] - this.mLocation[1]), (float) (this.mFunctionalButton.getWidth() + i), (float) (this.mFunctionalButton.getHeight() + (this.mButtonLocation[1] - this.mLocation[1])));
        this.mFunctionalButton.post(new Runnable() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.3
            @Override // java.lang.Runnable
            public void run() {
                COUISearchViewAnimate.this.mFunctionalButton.getHitRect(COUISearchViewAnimate.this.mWrapperBounds);
                Rect rect = COUISearchViewAnimate.this.mWrapperBounds;
                rect.right = COUISearchViewAnimate.this.getPaddingStart() + rect.right;
                Rect rect2 = COUISearchViewAnimate.this.mWrapperBounds;
                rect2.left = COUISearchViewAnimate.this.getPaddingStart() + rect2.left;
                Rect rect3 = COUISearchViewAnimate.this.mWrapperBounds;
                rect3.top = COUISearchViewAnimate.this.mSearchViewWrapper.getTop() + rect3.top;
                Rect rect4 = COUISearchViewAnimate.this.mWrapperBounds;
                rect4.bottom = COUISearchViewAnimate.this.mSearchViewWrapper.getTop() + rect4.bottom;
                float max = Float.max(0.0f, (float) (COUISearchViewAnimate.this.mSearchViewWrapper.getMeasuredHeight() - COUISearchViewAnimate.this.mWrapperBounds.height()));
                Rect rect5 = COUISearchViewAnimate.this.mWrapperBounds;
                float f = max / 2.0f;
                rect5.top = (int) (((float) rect5.top) - f);
                Rect rect6 = COUISearchViewAnimate.this.mWrapperBounds;
                rect6.bottom = (int) (((float) rect6.bottom) + f);
            }
        });
    }

    private void updatePath() {
        RectF rectF = this.mPressFeedbackBackgroundRect;
        float f = (rectF.bottom - rectF.top) / 2.0f;
        boolean isRtl = isRtl();
        if (this.mNeedUpdateNormalRectPath) {
            COUIShapePath.getRoundRectPath(this.mNormalBackgroundPath, this.mNormalBackgroundRect, f, isRtl, !isRtl, isRtl, !isRtl);
            this.mNeedUpdateNormalRectPath = false;
        }
        if (this.mNeedUpdatePressFeedbackRectPath) {
            if (this.mDivideBackground) {
                COUIShapePath.getRoundRectPath(this.mPressFeedbackBackgroundPath, this.mPressFeedbackBackgroundRect, f, !isRtl, isRtl, !isRtl, isRtl);
            } else {
                COUIShapePath.getRoundRectPath(this.mPressFeedbackBackgroundPath, this.mPressFeedbackBackgroundRect, f, true, true, true, true);
            }
            this.mNeedUpdatePressFeedbackRectPath = false;
        }
    }

    @Deprecated
    public void addOnCancelButtonClickListener(OnCancelButtonClickListener onCancelButtonClickListener) {
        List<OnCancelButtonClickListener> ensureList = ensureList(this.mOnCancelButtonClickListeners);
        this.mOnCancelButtonClickListeners = ensureList;
        ensureList.add(onCancelButtonClickListener);
    }

    public void addOnStateChangeListener(OnStateChangeListener onStateChangeListener) {
        List<OnStateChangeListener> ensureList = ensureList(this.mOnStateChangeListeners);
        this.mOnStateChangeListeners = ensureList;
        ensureList.add(onStateChangeListener);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        super.addView(view);
    }

    public void changeStateImmediately(final int i) {
        Log.d(TAG, "changeStateImmediately: " + state2String(i));
        post(new Runnable() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.4
            @Override // java.lang.Runnable
            public void run() {
                COUISearchViewAnimate.this.changeStateWithOutAnimation(i);
            }
        });
    }

    public void changeStateWithAnimation(int i) {
        if (this.mState.get() == i) {
            zr2.c("changeStateWithAnimation: same state , return. targetState = ", i, TAG);
        } else if (this.mState.get() == 1) {
            onClickStateEdit();
        } else if (this.mState.get() == 0) {
            onClickStateNormal();
        }
    }

    public void controlImeShowAnim(int i, Interpolator interpolator) {
        this.mShowImeAnimDuration = i;
        this.mShowImeInterpolator = interpolator;
    }

    @Override // android.view.View, android.view.ViewGroup
    public boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        OnDispatchKeyEventPreImeListener onDispatchKeyEventPreImeListener = this.mOnDispatchKeyEventPreImeListener;
        if (onDispatchKeyEventPreImeListener != null) {
            onDispatchKeyEventPreImeListener.onDispatchKeyEventPreIme(keyEvent);
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.View, android.view.ViewGroup
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                if (isInView(motionEvent.getX(), motionEvent.getY()) || this.mPressed) {
                    this.mPressed = false;
                    playReleaseAnimation();
                }
            } else if (!isInView(motionEvent.getX(), motionEvent.getY()) && this.mPressed) {
                this.mPressed = false;
                playReleaseAnimation();
            }
        } else if (motionEvent.getY() < ((float) this.mSearchViewWrapper.getTop()) || motionEvent.getY() > ((float) this.mSearchViewWrapper.getBottom())) {
            return false;
        } else {
            if (isInView(motionEvent.getX(), motionEvent.getY()) && !isInButton(motionEvent.getX(), motionEvent.getY())) {
                this.mPressed = true;
                playPressAnimation();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public long getAnimatorDuration() {
        return 150;
    }

    public boolean getCancelIconAnimating() {
        return this.mToolBarAnimationRunning;
    }

    public SearchFunctionalButton getFunctionalButton() {
        return this.mFunctionalButton;
    }

    @Override // android.widget.LinearLayout
    public int getGravity() {
        return this.mGravity;
    }

    public boolean getInputMethodAnimationEnabled() {
        return this.mInputMethodAnimationEnabled;
    }

    public ImageView getMainIconView() {
        return this.mMainIcon;
    }

    public int getSearchState() {
        return this.mState.get();
    }

    public COUISearchView getSearchView() {
        return this.mSearchView;
    }

    public float getSearchViewAnimateHeightPercent() {
        return this.mCollapsingHeightPercent;
    }

    public ImageView getSubIconView() {
        return this.mSubIcon;
    }

    public void hideInToolBar() {
        if (!this.mToolBarAnimationRunning) {
            this.mToolBarAnimationRunning = true;
            ensureAddedToToolBar();
            if (this.mAddToToolbarWay == 1) {
                animate().alpha(0.0f).setDuration(150).setListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.8
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        COUISearchViewAnimate.this.setVisibility(8);
                    }
                }).start();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.setDuration(150L);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.9
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    COUISearchViewAnimate.this.setToolBarAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.10
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    COUISearchViewAnimate.this.mToolBarAnimationRunning = false;
                    COUISearchViewAnimate.this.setToolBarChildVisibility(0);
                    COUISearchViewAnimate.this.setSearchAutoCompleteUnFocus();
                    COUISearchViewAnimate.this.mFunctionalButton.setVisibility(4);
                    COUISearchViewAnimate.this.mButtonDivider.setVisibility(4);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                }
            });
            ofFloat.start();
            if (this.mInputMethodAnimationEnabled) {
                openSoftInput(false);
            }
        }
    }

    @Deprecated
    public boolean isIconCanAnimate() {
        return this.mSearchIconCanAnimate;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.mNeedUpdateNormalRectPath || this.mNeedUpdatePressFeedbackRectPath) {
            updatePath();
        }
        this.mPressFeedbackPaint.setStyle(Paint.Style.FILL);
        this.mNormalPaint.setStyle(Paint.Style.FILL);
        int save = canvas.save();
        if (this.mDivideBackground) {
            this.mNormalPaint.setColor(this.mCurrentBackgroundColor);
            canvas.drawPath(this.mNormalBackgroundPath, this.mNormalPaint);
        }
        this.mPressFeedbackPaint.setColor(this.mCurrentBackgroundColor);
        canvas.drawPath(this.mPressFeedbackBackgroundPath, this.mPressFeedbackPaint);
        canvas.restoreToCount(save);
        super.onDraw(canvas);
    }

    @Override // com.coui.appcompat.searchview.ImeInsetsAnimationCallback.OnImeAnimationListener
    public void onImeAnimStart() {
        if (this.mSearchView.getRootWindowInsets() != null && this.mSearchView.getRootWindowInsets().isVisible(WindowInsets.Type.ime()) && this.mState.get() == 0) {
            this.mState.set(1);
            this.mSearchViewSmoothEnterAnimatorSet.start();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (isInIcon(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        if (this.mState.get() != 0 || isInButton(motionEvent.getX(), motionEvent.getY())) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.View, android.view.ViewGroup
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        updateBackgroundRect();
        updateBounds();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.mSearchViewType == 1) {
            int measuredWidth = this.mButtonDivider.getMeasuredWidth() + this.mFunctionalButton.getMeasuredWidth() + (this.mBackgroundEndGap * 2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mSearchView.getLayoutParams();
            if (marginLayoutParams.getMarginEnd() != measuredWidth) {
                marginLayoutParams.setMarginEnd(measuredWidth);
                this.mSearchView.setLayoutParams(marginLayoutParams);
            }
        }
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
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (this.mPressFeedbackBackgroundRect.contains(motionEvent.getX(), motionEvent.getY())) {
            return true;
        }
        return onTouchEvent;
    }

    public void openSoftInput(boolean z) {
        COUISearchView cOUISearchView = this.mSearchView;
        if (cOUISearchView != null && cOUISearchView.getSearchAutoComplete() != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            Log.d(TAG, "openSoftInput: " + z);
            if (z) {
                setSearchAutoCompleteFocus();
                if (inputMethodManager == null) {
                    return;
                }
                if (!this.mIsAtLeastR || this.mShowImeAnimDuration == 0) {
                    inputMethodManager.showSoftInput(this.mSearchView.getSearchAutoComplete(), 0);
                } else {
                    showSoftInput();
                }
            } else if (inputMethodManager != null && inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(this.mSearchView.getSearchAutoComplete().getWindowToken(), 0);
            }
        }
    }

    public void refresh() {
        String str;
        TypedArray typedArray = null;
        if (this.mStyle != 0) {
            str = getResources().getResourceTypeName(this.mStyle);
        } else {
            str = null;
        }
        if ("attr".equals(str)) {
            typedArray = getContext().getTheme().obtainStyledAttributes(null, R$styleable.COUISearchViewAnimate, this.mStyle, 0);
        } else if (TtmlNode.TAG_STYLE.equals(str)) {
            typedArray = getContext().getTheme().obtainStyledAttributes(null, R$styleable.COUISearchViewAnimate, 0, this.mStyle);
        }
        if (typedArray != null) {
            this.mNormalBackgroundColor = getContext().getResources().getColor(R$color.coui_search_view_selector_color_normal);
            this.mPressedBackgroundColor = getContext().getResources().getColor(R$color.coui_search_view_selector_color_pressed);
            this.mCurrentBackgroundColor = this.mNormalBackgroundColor;
            this.mSearchView.getSearchAutoComplete().setTextColor(typedArray.getColor(R$styleable.COUISearchViewAnimate_inputTextColor, 0));
            int i = R$styleable.COUISearchViewAnimate_couiSearchIcon;
            Drawable drawable = typedArray.getDrawable(i);
            if (typedArray.hasValue(i)) {
                this.mSearchIcon.setImageDrawable(drawable);
            } else {
                this.mSearchIcon.setImageDrawable(drawable);
            }
            this.mSearchView.getSearchAutoComplete().setHintTextColor(typedArray.getColorStateList(R$styleable.COUISearchViewAnimate_normalHintColor));
            this.mSearchView.setBackgroundColor(typedArray.getColor(R$styleable.COUISearchViewAnimate_searchBackground, 0));
            this.mCloseBtn = (ImageView) this.mSearchView.findViewById(R$id.search_close_btn);
            Drawable drawable2 = typedArray.getDrawable(R$styleable.COUISearchViewAnimate_couiSearchClearSelector);
            ImageView imageView = this.mCloseBtn;
            if (imageView != null) {
                imageView.setImageDrawable(drawable2);
            }
            Drawable drawable3 = typedArray.getDrawable(R$styleable.COUISearchViewAnimate_buttonDivider);
            if (drawable3 != null) {
                this.mButtonDivider.setImageDrawable(drawable3);
            }
            COUITextViewCompatUtil.setPressRippleDrawable(this.mFunctionalButton);
            typedArray.recycle();
        }
        if (this.mSearchViewShrinkWidth != 0) {
            this.mSearchViewShrinkWidth = getOriginWidth() - getShrinkWidth();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mSearchView.getLayoutParams();
            marginLayoutParams.setMarginEnd(this.mSearchViewShrinkWidth);
            this.mSearchView.setLayoutParams(marginLayoutParams);
        }
    }

    public void setAtBehindToolBar(COUIToolbar cOUIToolbar, int i, MenuItem menuItem) {
        this.mToolBar = cOUIToolbar;
        this.mGravityInToolBar = i;
        this.mAddToToolbarWay = 1;
        setMenuItem(menuItem);
        this.mShouldClearFocus = false;
        changeStateImmediately(1);
        setVisibility(8);
    }

    public void setAtFrontToolBar(COUIToolbar cOUIToolbar, int i, MenuItem menuItem) {
        this.mToolBar = cOUIToolbar;
        this.mGravityInToolBar = i;
        this.mAddToToolbarWay = 2;
        setMenuItem(menuItem);
        ensureAddedToToolBar();
        menuItem.setVisible(false);
        addOnStateChangeListener(this.mAtToolbarFrontStateChangeListener);
    }

    public void setCancelButtonBackground(Drawable drawable) {
        this.mFunctionalButton.setBackground(drawable);
    }

    public void setCancelDividerImageDrawable(Drawable drawable) {
        this.mButtonDivider.setImageDrawable(drawable);
    }

    public void setCloseBtnBackground(Drawable drawable) {
        this.mCloseBtn.setBackground(drawable);
    }

    public void setCloseBtnImageDrawable(Drawable drawable) {
        this.mCloseBtn.setImageDrawable(drawable);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        ImageView imageView = this.mSearchIcon;
        if (imageView != null) {
            imageView.setEnabled(z);
        }
        COUISearchView cOUISearchView = this.mSearchView;
        if (cOUISearchView != null) {
            cOUISearchView.setEnabled(z);
        }
        SearchFunctionalButton searchFunctionalButton = this.mFunctionalButton;
        if (searchFunctionalButton != null) {
            searchFunctionalButton.setEnabled(z);
        }
    }

    public void setExtraActivateMarginTop(int i) {
        this.mExtraY = i;
    }

    public void setFunctionalButtonText(String str) {
        this.mFunctionalButton.setText(str);
    }

    @Override // android.widget.LinearLayout
    public void setGravity(int i) {
        if (this.mGravity != i) {
            if ((8388615 & i) == 0) {
                i |= GravityCompat.START;
            }
            if ((i & 112) == 0) {
                i |= 16;
            }
            this.mGravity = i;
        }
    }

    @Deprecated
    public void setIconCanAnimate(boolean z) {
        this.mSearchIconCanAnimate = z;
    }

    public void setImeInsetsAnimationCallback() {
        if (this.mIsAtLeastR) {
            this.mShowImeAnimDuration = 450;
            this.mShowImeInterpolator = DEFAULT_SEARCH_VIEW_OFFSET_CHANGE_INTERPOLATOR;
            ImeInsetsAnimationCallback imeInsetsAnimationCallback = new ImeInsetsAnimationCallback();
            imeInsetsAnimationCallback.setImeAnimationListener(this);
            this.mSearchView.post(new uri(2, this, imeInsetsAnimationCallback));
        }
    }

    public void setInputHintTextColor(int i) {
        this.mSearchView.getSearchAutoComplete().setHintTextColor(i);
    }

    public void setInputMethodAnimationEnabled(boolean z) {
        this.mInputMethodAnimationEnabled = z;
    }

    public void setInputTextColor(int i) {
        this.mSearchView.getSearchAutoComplete().setTextColor(i);
    }

    public void setMainIconDrawable(Drawable drawable) {
        this.mMainIcon.setImageDrawable(drawable);
    }

    public void setOnAnimationListener(OnAnimationListener onAnimationListener) {
        this.mOnAnimationListener = onAnimationListener;
    }

    public void setOnDispatchKeyEventPreImeListener(OnDispatchKeyEventPreImeListener onDispatchKeyEventPreImeListener) {
        this.mOnDispatchKeyEventPreImeListener = onDispatchKeyEventPreImeListener;
    }

    public void setQueryHint(CharSequence charSequence) {
        COUISearchView cOUISearchView = this.mSearchView;
        if (cOUISearchView != null) {
            cOUISearchView.setQueryHint(charSequence);
        }
    }

    public void setSearchAnimateType(int i) {
        if (this.mState.get() == 1) {
            Log.d(TAG, "setSearchAnimateType to " + TYPE_NAME[i] + " is not allowed in STATE_EDIT");
            return;
        }
        this.mSearchViewType = i;
        if (i == 0) {
            this.mButtonDivider.setVisibility(8);
            this.mFunctionalButton.setVisibility(4);
            this.mFunctionalButton.setAlpha(0.0f);
            ((ViewGroup.MarginLayoutParams) this.mFunctionalButton.getLayoutParams()).setMarginStart(this.mCancelButtonLargeStartMargin);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mSearchView.getLayoutParams();
            marginLayoutParams.setMarginEnd(0);
            this.mSearchView.setLayoutParams(marginLayoutParams);
        } else if (i == 1) {
            this.mButtonDivider.setVisibility(8);
            this.mFunctionalButton.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) this.mFunctionalButton.getLayoutParams()).setMarginStart(this.mCancelButtonSmallStartMargin);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mSearchView.getLayoutParams();
            marginLayoutParams2.setMarginEnd(getOriginWidth() - getShrinkWidth());
            this.mSearchView.setLayoutParams(marginLayoutParams2);
        }
    }

    public void setSearchBackgroundColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            int i = this.mNormalBackgroundColor;
            int defaultColor = colorStateList.getDefaultColor();
            this.mNormalBackgroundColor = defaultColor;
            this.mPressedBackgroundColor = colorStateList.getColorForState(new int[]{DrawableStateProxy.STATE_PRESSED}, defaultColor);
            if (this.mCurrentBackgroundColor == i) {
                this.mCurrentBackgroundColor = this.mNormalBackgroundColor;
            }
            invalidate();
        }
    }

    public void setSearchViewAnimateHeightPercent(float f) {
        this.mCollapsingHeightPercent = f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getChildAt(0).getLayoutParams();
        marginLayoutParams.height = (int) Float.max((float) this.mCollapsedMinHeight, ((float) this.mInitSearchViewWrapperHeight) * clampSearchViewHeight(f));
        marginLayoutParams.setMarginStart((int) ((1.0f - clampMarginValue(f)) * ((float) getPaddingStart()) * -1.0f));
        marginLayoutParams.setMarginEnd((int) ((1.0f - clampMarginValue(f)) * ((float) getPaddingEnd()) * -1.0f));
        getChildAt(0).setLayoutParams(marginLayoutParams);
        setTranslationY((1.0f - f) * (((float) this.mInitSearchViewAnimateHeight) / 2.0f));
        float f2 = (f - 0.5f) * 2.0f;
        this.mSearchView.setAlpha(f2);
        this.mSearchIcon.setAlpha(f2);
        this.mCurrentBackgroundColor = ((Integer) this.mEvaluator.evaluate(clampMarginValue(f), Integer.valueOf(this.mHorizontalDividerColor), Integer.valueOf(this.mNormalBackgroundColor))).intValue();
    }

    public void setSearchViewBackgroundColor(int i) {
        this.mSearchView.setBackgroundColor(i);
    }

    public void setSearchViewIcon(Drawable drawable) {
        this.mSearchIcon.setImageDrawable(drawable);
    }

    public void setSubIconDrawable(Drawable drawable) {
        this.mSubIcon.setImageDrawable(drawable);
    }

    public void showInToolBar() {
        if (!this.mToolBarAnimationRunning) {
            this.mToolBarAnimationRunning = true;
            ensureAddedToToolBar();
            if (this.mAddToToolbarWay == 1) {
                setVisibility(0);
                setAlpha(0.0f);
                int i = this.mSearchViewType;
                if (i == 0) {
                    this.mFunctionalButton.setVisibility(0);
                    this.mButtonDivider.setVisibility(8);
                } else if (i == 1) {
                    this.mFunctionalButton.setVisibility(0);
                    this.mButtonDivider.setVisibility(0);
                }
                post(new Runnable() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.5
                    @Override // java.lang.Runnable
                    public void run() {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) COUISearchViewAnimate.this.mSearchView.getLayoutParams();
                        marginLayoutParams.setMarginEnd(COUISearchViewAnimate.this.getOriginWidth() - COUISearchViewAnimate.this.getShrinkWidth());
                        COUISearchViewAnimate.this.mSearchView.setLayoutParams(marginLayoutParams);
                    }
                });
                animate().alpha(1.0f).setDuration(150).setListener(null).start();
            }
            setToolBarChildVisibility(8);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat.setDuration(150L);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.6
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    COUISearchViewAnimate.this.setToolBarAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.7
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    COUISearchViewAnimate.this.mToolBarAnimationRunning = false;
                    COUISearchViewAnimate.this.setSearchAutoCompleteFocus();
                }
            });
            ofFloat.start();
            setSearchAutoCompleteUnFocus();
            if (this.mInputMethodAnimationEnabled) {
                openSoftInput(true);
            }
        }
    }

    public COUISearchViewAnimate(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiSearchViewAnimateStyle);
    }

    public COUISearchViewAnimate(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, COUIContextUtil.isCOUIDarkTheme(context) ? R$style.Widget_COUI_COUISearchViewAnimate_Dark : R$style.Widget_COUI_COUISearchViewAnimate);
    }

    public COUISearchViewAnimate(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mPressFeedbackBackgroundPath = new Path();
        this.mNormalBackgroundPath = new Path();
        this.mPressFeedbackPaint = new Paint(1);
        this.mNormalPaint = new Paint(1);
        this.mButtonLocation = new int[2];
        this.mLocation = new int[2];
        this.mEvaluator = new ArgbEvaluator();
        this.mButtonHitRect = new RectF();
        Rect rect = new Rect();
        this.mWrapperBounds = rect;
        this.mState = new AtomicInteger(0);
        this.mGravityInToolBar = 48;
        this.mAddToToolbarWay = 0;
        this.mSearchIconCanAnimate = true;
        this.mShouldClearFocus = true;
        this.mInputMethodAnimationEnabled = true;
        this.mTopOffset = 0;
        this.mExtraY = 0;
        this.mSearchViewType = 1;
        this.mCollapsingHeightPercent = 1.0f;
        this.mDivideBackground = false;
        this.mNeedUpdatePressFeedbackRectPath = true;
        this.mNeedUpdateNormalRectPath = true;
        this.mShowImeAnimDuration = 0;
        this.mShowImeInterpolator = null;
        this.mPressed = false;
        this.mAtToolbarFrontStateChangeListener = new OnStateChangeListener() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.1
            @Override // com.coui.appcompat.searchview.COUISearchViewAnimate.OnStateChangeListener
            public void onStateChange(int i3, int i4) {
                if (i4 == 1) {
                    COUISearchViewAnimate.this.showInToolBar();
                } else if (i4 == 0) {
                    COUISearchViewAnimate.this.hideInToolBar();
                }
            }
        };
        this.mGravity = 16;
        this.mContext = context;
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        this.mIsAtLeastR = true;
        inflateView(context, attributeSet);
        loadAttr(context, attributeSet, i, i2);
        setClipToPadding(false);
        setClipChildren(false);
        setWillNotDraw(false);
        initAnimator();
        setLayoutDirection(3);
        setSearchAnimateType(this.mSearchViewType);
        setTouchDelegate(new TouchDelegate(rect, this.mFunctionalButton));
        this.mSearchView.getSearchAutoComplete().addTextChangedListener(new TextWatcher() { // from class: com.coui.appcompat.searchview.COUISearchViewAnimate.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if ("".contentEquals(editable)) {
                    COUISearchViewAnimate.this.mMainIcon.setVisibility(0);
                    COUISearchViewAnimate.this.mSubIcon.setVisibility(0);
                    return;
                }
                COUISearchViewAnimate.this.mMainIcon.setVisibility(8);
                COUISearchViewAnimate.this.mSubIcon.setVisibility(8);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
            }
        });
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    public void onActionViewCollapsed() {
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    public void onActionViewExpanded() {
    }

    @Deprecated
    public void removeHintViewLayoutOnClickListener() {
    }

    @Deprecated
    public void setHintTextViewHintTextColor(int i) {
    }

    @Deprecated
    public void setHintTextViewTextColor(int i) {
    }

    @Deprecated
    public void setHintViewBackground(Drawable drawable) {
    }

    @Deprecated
    public void setHintViewLayoutOnClickListener(View.OnClickListener onClickListener) {
    }
}
