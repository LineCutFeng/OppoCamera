package com.coui.appcompat.list;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.coui.appcompat.animation.COUILinearInterpolator;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;

/* loaded from: classes5.dex */
public class COUIBackgroundAnimationUtil {
    public static final int ACTION_IS_FROM_TOUCH_LISTVIEW = -1;
    public static final int APPEAR_DURATION = 150;
    public static final int DISAPPEAR_DURATION = 367;
    public static final int STATE_BACKGROUND_APPEAR = 1;
    public static final int STATE_BACKGROUND_DISAPPEAR = 2;
    private static final String TAG = "COUIAnimationHelper";
    private ValueAnimator mBackgroundAppearAnimator;
    private ValueAnimator mBackgroundDisappearAnimator;
    private int mDefaultColor;
    private boolean mIsSelected;
    private int mPressColor;
    private View mTargetView;
    private int mDisappearDuration = DISAPPEAR_DURATION;
    private int mAppearDuration = 150;
    public int mState = 2;
    public Interpolator mDisappearInterpolator = new PathInterpolator(0.17f, 0.17f, 0.67f, 1.0f);
    public Interpolator mAppearInterpolator = new COUILinearInterpolator();
    private boolean mNeedAutoStartDisAppear = false;
    private boolean mIfDisappearWhenGetCancelEvent = true;
    private boolean mIsNeedVibrate = false;
    private boolean mActionIsFromTouchListView = false;
    private View.OnTouchListener mOnTouchListener = new View.OnTouchListener() { // from class: com.coui.appcompat.list.COUIBackgroundAnimationUtil.1
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (view.isEnabled() && view.isClickable()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    if (motionEvent.getSource() == -1) {
                        COUIBackgroundAnimationUtil.this.mActionIsFromTouchListView = true;
                    }
                    COUIBackgroundAnimationUtil.this.startAppearAnimation();
                } else if (action == 1) {
                    COUIBackgroundAnimationUtil.this.startDisAppearAnimationOrNot();
                    COUIBackgroundAnimationUtil.this.mActionIsFromTouchListView = false;
                } else if (action == 3) {
                    if (COUIBackgroundAnimationUtil.this.mIfDisappearWhenGetCancelEvent) {
                        COUIBackgroundAnimationUtil.this.startDisAppearAnimationOrNot();
                    }
                    COUIBackgroundAnimationUtil.this.mActionIsFromTouchListView = false;
                }
            }
            return false;
        }
    };

    private void cancelAnimation() {
        ValueAnimator valueAnimator = this.mBackgroundDisappearAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mBackgroundDisappearAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.mBackgroundAppearAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.mBackgroundAppearAnimator.cancel();
        }
    }

    private void performHapticFeedback() {
        View view;
        if (this.mIsNeedVibrate && (view = this.mTargetView) != null && this.mActionIsFromTouchListView) {
            view.performHapticFeedback(302);
        }
    }

    public void init(View view, int i, int i2) {
        init(view, i, i2, false);
    }

    public View.OnTouchListener operateTouchListener(boolean z) {
        View view = this.mTargetView;
        if (view == null) {
            throw new IllegalArgumentException("Must be called after the init method");
        } else if (z) {
            return this.mOnTouchListener;
        } else {
            view.setOnTouchListener(this.mOnTouchListener);
            return null;
        }
    }

    public void refreshCardBg(int i) {
        View view = this.mTargetView;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setAppearDuration(int i) {
        this.mAppearDuration = i;
    }

    public void setDisappearDuration(int i) {
        this.mDisappearDuration = i;
    }

    public void setIfDisappearWhenGetCancelEvent(boolean z) {
        this.mIfDisappearWhenGetCancelEvent = z;
    }

    public void setIsSelected(boolean z) {
        setIsSelected(z, false);
    }

    public void startAppearAnimation() {
        if (!this.mIsSelected) {
            if (this.mBackgroundDisappearAnimator.isRunning()) {
                this.mBackgroundDisappearAnimator.cancel();
            }
            if (this.mBackgroundAppearAnimator.isRunning()) {
                this.mBackgroundAppearAnimator.cancel();
            }
            this.mBackgroundAppearAnimator.start();
            performHapticFeedback();
        }
    }

    public void startDisAppearAnimationOrNot() {
        if (this.mBackgroundAppearAnimator.isRunning()) {
            this.mNeedAutoStartDisAppear = true;
        } else if (!this.mBackgroundDisappearAnimator.isRunning() && this.mState == 1 && !this.mIsSelected) {
            this.mBackgroundDisappearAnimator.start();
        }
    }

    @SuppressLint({"ObjectAnimatorBinding"})
    public void init(View view, int i, int i2, boolean z) {
        this.mIsNeedVibrate = z;
        this.mTargetView = view;
        this.mPressColor = i2;
        this.mDefaultColor = i;
        ValueAnimator valueAnimator = this.mBackgroundAppearAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mBackgroundAppearAnimator.end();
            this.mBackgroundAppearAnimator = null;
        }
        ValueAnimator valueAnimator2 = this.mBackgroundDisappearAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.mBackgroundDisappearAnimator.end();
            this.mBackgroundDisappearAnimator = null;
        }
        this.mBackgroundAppearAnimator = ObjectAnimator.ofInt(view, TtmlNode.ATTR_TTS_BACKGROUND_COLOR, i, i2);
        this.mBackgroundDisappearAnimator = ObjectAnimator.ofInt(view, TtmlNode.ATTR_TTS_BACKGROUND_COLOR, i2, i);
        this.mBackgroundAppearAnimator.setDuration((long) this.mAppearDuration);
        this.mBackgroundAppearAnimator.setInterpolator(this.mAppearInterpolator);
        this.mBackgroundAppearAnimator.setEvaluator(new ArgbEvaluator());
        this.mBackgroundAppearAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.list.COUIBackgroundAnimationUtil.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUIBackgroundAnimationUtil cOUIBackgroundAnimationUtil = COUIBackgroundAnimationUtil.this;
                cOUIBackgroundAnimationUtil.mState = 1;
                if (cOUIBackgroundAnimationUtil.mNeedAutoStartDisAppear) {
                    COUIBackgroundAnimationUtil.this.mNeedAutoStartDisAppear = false;
                    if (!COUIBackgroundAnimationUtil.this.mIsSelected) {
                        COUIBackgroundAnimationUtil.this.mBackgroundDisappearAnimator.start();
                    }
                }
            }
        });
        this.mBackgroundDisappearAnimator.setDuration((long) this.mDisappearDuration);
        this.mBackgroundDisappearAnimator.setInterpolator(this.mDisappearInterpolator);
        this.mBackgroundDisappearAnimator.setEvaluator(new ArgbEvaluator());
        this.mBackgroundDisappearAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.list.COUIBackgroundAnimationUtil.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator3) {
                if (COUIBackgroundAnimationUtil.this.mIsSelected) {
                    COUIBackgroundAnimationUtil.this.mBackgroundDisappearAnimator.cancel();
                }
            }
        });
        this.mBackgroundDisappearAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.list.COUIBackgroundAnimationUtil.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUIBackgroundAnimationUtil.this.mState = 2;
            }
        });
    }

    public void setIsSelected(boolean z, boolean z2) {
        if (this.mIsSelected != z) {
            this.mIsSelected = z;
            cancelAnimation();
            if (!z) {
                if (!z2) {
                    refreshCardBg(this.mDefaultColor);
                    return;
                }
                ValueAnimator valueAnimator = this.mBackgroundDisappearAnimator;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
            } else if (!z2) {
                refreshCardBg(this.mPressColor);
            } else {
                ValueAnimator valueAnimator2 = this.mBackgroundAppearAnimator;
                if (valueAnimator2 != null) {
                    valueAnimator2.start();
                }
            }
        }
    }
}
