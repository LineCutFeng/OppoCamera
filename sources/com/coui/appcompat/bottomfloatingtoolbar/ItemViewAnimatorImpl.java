package com.coui.appcompat.bottomfloatingtoolbar;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.bottomfloatingtoolbar.ItemViewAnimatorImpl;
import com.oplus.aiunit.vision.ll5;
import com.oplus.aiunit.vision.q93;
import com.oplus.aiunit.vision.tbb;
import com.oplus.aiunit.vision.tmb;
import com.oplus.aiunit.vision.ubb;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public class ItemViewAnimatorImpl implements IBottomFloatingToolbarItemViewAnimator {
    private static final float DEFAULT_ANIMATION_RANGE;
    private static final long DEFAULT_PENDING_ANIMATION_DURATION;
    private static final float DEFAULT_SPRING_BOUNCE;
    private static final float DEFAULT_SPRING_RESPONSE;
    private static final float GAP_ANIMATION_MULTIPLIER;
    private static final float GAP_MAXIMUM_EXTRA_SCALE_RANGE;
    static final int STATE_IDLE;
    static final int STATE_PENDING;
    static final int STATE_RUNNING;
    private static final String TAG;
    private final ValueAnimator mGapScaleAnimator;
    private COUIBottomFloatingToolbarMenuView mHost;
    private float mProgress;
    private float mTargetProgress;
    private COUISpringAnimation mTransitionAnimation;
    private final ArrayList<View> mFinalItemList = new ArrayList<>();
    private ArrayList<View> mAnimatingViews = new ArrayList<>();
    private Runnable mLayoutAnimation = null;
    private Runnable mAttachAnimation = null;
    private int mState = 0;
    private boolean mIsReverseRunning = false;
    private boolean mAnimateChanged = false;
    private HashMap<View, Integer> mAnimatingState = new HashMap<>();
    private int mItemCountIdle = 0;
    private float mGapScale = 0.0f;
    private boolean mIsGapEnlarging = false;
    private boolean mClearAnimatingViews = false;
    private View mDisappearingFirstItem = null;
    private View mAppearingFirstItem = null;
    private View mDisappearingLastItem = null;
    private View mAppearingLastItem = null;

    public ItemViewAnimatorImpl(COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, GAP_MAXIMUM_EXTRA_SCALE_RANGE);
        this.mGapScaleAnimator = ofFloat;
        this.mHost = cOUIBottomFloatingToolbarMenuView;
        AnonymousClass1 r6 = new FloatPropertyCompat<ItemViewAnimatorImpl>("progress") { // from class: com.coui.appcompat.bottomfloatingtoolbar.ItemViewAnimatorImpl.1
            public float getValue(ItemViewAnimatorImpl itemViewAnimatorImpl) {
                return ItemViewAnimatorImpl.this.mProgress;
            }

            public void setValue(ItemViewAnimatorImpl itemViewAnimatorImpl, float f) {
                ItemViewAnimatorImpl.this.setProgress(f);
            }
        };
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setResponse(0.5f);
        cOUISpringForce.setBounce(DEFAULT_SPRING_BOUNCE);
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(this, r6);
        this.mTransitionAnimation = cOUISpringAnimation;
        cOUISpringAnimation.setSpring(cOUISpringForce);
        this.mTransitionAnimation.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.oplus.aiunit.vision.sbb
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                ItemViewAnimatorImpl.this.lambda$new$0(cOUIDynamicAnimation, z, f, f2);
            }
        });
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(DEFAULT_PENDING_ANIMATION_DURATION);
        ofFloat.addUpdateListener(new tbb(this, 0));
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.bottomfloatingtoolbar.ItemViewAnimatorImpl.2
            private void executeGapScaleAnimBack() {
                ItemViewAnimatorImpl.this.mGapScaleAnimator.setFloatValues(ItemViewAnimatorImpl.GAP_MAXIMUM_EXTRA_SCALE_RANGE, 0.0f);
                ItemViewAnimatorImpl.this.mGapScaleAnimator.start();
            }

            private void gapScaleAnimBack() {
                ViewParent parent = ItemViewAnimatorImpl.this.mHost.getParent();
                if (parent instanceof COUIBottomFloatingToolbar) {
                    ((COUIBottomFloatingToolbar) parent).getAnimationCounter().setAnimIncrement(false);
                }
                executeGapScaleAnimBack();
            }

            private void setAnimDecrement() {
                ViewParent parent = ItemViewAnimatorImpl.this.mHost.getParent();
                if (parent instanceof COUIBottomFloatingToolbar) {
                    ((COUIBottomFloatingToolbar) parent).getAnimationCounter().setAnimDecrement(false);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NonNull Animator animator) {
                ItemViewAnimatorImpl.this.mGapScale = 0.0f;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NonNull Animator animator) {
                if (ItemViewAnimatorImpl.this.mGapScale == 0.75f) {
                    if (ItemViewAnimatorImpl.this.mState == 1) {
                        ItemViewAnimatorImpl.this.mState = 2;
                        ViewParent parent = ItemViewAnimatorImpl.this.mHost.getParent();
                        if (parent instanceof COUIBottomFloatingToolbar) {
                            ((COUIBottomFloatingToolbar) parent).getAnimationCounter().setPendingAnimDecrement();
                        }
                    }
                    if (!ItemViewAnimatorImpl.this.mHost.mPendingRollback) {
                        ItemViewAnimatorImpl.this.onPendingAnimationFinished();
                    }
                    gapScaleAnimBack();
                } else if (ItemViewAnimatorImpl.this.mGapScale == 0.0f) {
                    ItemViewAnimatorImpl.this.mHost.mPendingRollback = false;
                    if (!ItemViewAnimatorImpl.this.mTransitionAnimation.isRunning()) {
                        ItemViewAnimatorImpl.this.mClearAnimatingViews = true;
                        ItemViewAnimatorImpl.this.mState = 0;
                    }
                }
                ItemViewAnimatorImpl itemViewAnimatorImpl = ItemViewAnimatorImpl.this;
                itemViewAnimatorImpl.setGapScale(((Float) itemViewAnimatorImpl.mGapScaleAnimator.getAnimatedValue()).floatValue());
                setAnimDecrement();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NonNull Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NonNull Animator animator) {
            }
        });
    }

    private void addAnimatingView(int i, View view, int i2) {
        if (!this.mAnimatingViews.contains(view)) {
            this.mAnimatingViews.add(i, view);
        }
        this.mAnimatingState.put(view, Integer.valueOf(i2));
    }

    private void clearAnimatingViews() {
        this.mAnimatingState.clear();
        this.mAnimatingViews.clear();
    }

    private void executeDecreasingPendingAnimation() {
        this.mState = 1;
        this.mIsReverseRunning = false;
        this.mIsGapEnlarging = true;
        this.mGapScaleAnimator.setFloatValues(0.0f, GAP_MAXIMUM_EXTRA_SCALE_RANGE);
        this.mGapScaleAnimator.start();
    }

    private void executeIncreasingPendingAnimation() {
        this.mState = 1;
        this.mIsReverseRunning = false;
        this.mIsGapEnlarging = false;
        this.mGapScaleAnimator.setFloatValues(0.0f, GAP_MAXIMUM_EXTRA_SCALE_RANGE);
        this.mGapScaleAnimator.start();
    }

    private void handleEnd(float f) {
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = this.mHost;
        cOUIBottomFloatingToolbarMenuView.mDoItemAnimation = false;
        cOUIBottomFloatingToolbarMenuView.mDoAnimation = false;
        int i = (f > 10000.0f ? 1 : (f == 10000.0f ? 0 : -1));
        if ((i == 0 || f == 0.0f) && !this.mGapScaleAnimator.isRunning()) {
            this.mClearAnimatingViews = true;
        }
        if (i == 0) {
            onRunningAnimationFinished();
        } else if (f == 0.0f) {
            onRollBackAnimationFinished();
        }
    }

    private float handleItemState(View view, float f, float f2) {
        if (this.mState == 2) {
            Integer num = this.mAnimatingState.get(view);
            if (num != null && num.intValue() == 0) {
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setAlpha(1.0f);
            } else if (num != null) {
                if (num.intValue() == 1) {
                    f = f2;
                } else {
                    f = 1.0f - f2;
                }
                float max = Math.max(0.0f, f);
                view.setScaleX(max);
                view.setScaleY(max);
                view.setAlpha(max);
            }
        }
        return f;
    }

    private void invalidateParent() {
        if (this.mHost.getParent() instanceof View) {
            ((View) this.mHost.getParent()).invalidate();
        }
    }

    public /* synthetic */ void lambda$new$0(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        handleEnd(f);
        ViewParent parent = this.mHost.getParent();
        if (parent instanceof COUIBottomFloatingToolbar) {
            ((COUIBottomFloatingToolbar) parent).getAnimationCounter().setAnimDecrement(true);
        }
    }

    public /* synthetic */ void lambda$new$1(ValueAnimator valueAnimator) {
        setGapScale(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public /* synthetic */ void lambda$setAttachAnimation$2(Runnable runnable) {
        runnable.run();
        this.mAttachAnimation = null;
    }

    public /* synthetic */ void lambda$setAttachAnimation$3(Runnable runnable) {
        runnable.run();
        this.mAttachAnimation = null;
    }

    public void onPendingAnimationFinished() {
        ViewParent parent = this.mHost.getParent();
        this.mProgress = 0.0f;
        if (!this.mTransitionAnimation.isRunning() && (parent instanceof COUIBottomFloatingToolbar)) {
            ((COUIBottomFloatingToolbar) parent).getAnimationCounter().setAnimIncrement(true);
        }
        this.mTargetProgress = 10000.0f;
        this.mTransitionAnimation.setStartValue(this.mProgress);
        this.mTransitionAnimation.animateToFinalPosition(10000.0f);
        this.mHost.mChildList.clear();
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = this.mHost;
        cOUIBottomFloatingToolbarMenuView.mChildList.addAll(cOUIBottomFloatingToolbarMenuView.mMeasuredChild);
    }

    private void onRollBackAnimationFinished() {
        this.mState = 0;
        for (Map.Entry<View, Integer> entry : this.mAnimatingState.entrySet()) {
            if ((entry.getValue().intValue() == 1 && this.mIsReverseRunning) || (entry.getValue().intValue() == -1 && !this.mIsReverseRunning)) {
                this.mHost.endMenuItemViewTransition(entry.getKey());
            }
        }
        if (((float) this.mHost.getRight()) != this.mHost.mMenuViewAnimatorImpl.getRealBounds().right) {
            COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = this.mHost;
            cOUIBottomFloatingToolbarMenuView.setRight((int) cOUIBottomFloatingToolbarMenuView.mMenuViewAnimatorImpl.getRealBounds().right);
        }
        this.mHost.mLastChild.clear();
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView2 = this.mHost;
        cOUIBottomFloatingToolbarMenuView2.mLastChild.addAll(cOUIBottomFloatingToolbarMenuView2.mChildList);
    }

    private void onRunningAnimationFinished() {
        this.mState = 0;
        for (Map.Entry<View, Integer> entry : this.mAnimatingState.entrySet()) {
            if ((entry.getValue().intValue() == 1 && this.mIsReverseRunning) || (entry.getValue().intValue() == -1 && !this.mIsReverseRunning)) {
                this.mHost.endMenuItemViewTransition(entry.getKey());
            }
        }
        if (((float) this.mHost.getRight()) != this.mHost.mMenuViewAnimatorImpl.getRealBounds().right) {
            COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = this.mHost;
            cOUIBottomFloatingToolbarMenuView.setRight((int) cOUIBottomFloatingToolbarMenuView.mMenuViewAnimatorImpl.getRealBounds().right);
        }
        this.mHost.mLastChild.clear();
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView2 = this.mHost;
        cOUIBottomFloatingToolbarMenuView2.mLastChild.addAll(cOUIBottomFloatingToolbarMenuView2.mChildList);
    }

    private void resetItemScale() {
        int i;
        int i2;
        int i3;
        if (this.mHost.isRtl()) {
            i = this.mAnimatingViews.size() - 1;
        } else {
            i = 0;
        }
        if (this.mHost.isRtl()) {
            i2 = -1;
        } else {
            i2 = 1;
        }
        while (i >= 0 && i < this.mAnimatingViews.size()) {
            View view = this.mAnimatingViews.get(i);
            view.setPivotX(((float) view.getWidth()) / 2.0f);
            view.setPivotY(((float) view.getHeight()) / 2.0f);
            if (this.mState == 2) {
                Integer num = this.mAnimatingState.get(view);
                if (this.mHost.mChildList.contains(view) && num != null && num.intValue() == 0) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                } else if (num != null) {
                    if (num.intValue() == 1) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    float f = (float) i3;
                    view.setScaleX(f);
                    view.setScaleY(f);
                }
            }
            i += i2;
        }
    }

    private boolean rollbackCheck(ArrayList<View> arrayList) {
        if (this.mAnimatingViews.isEmpty()) {
            return false;
        }
        int i = this.mState;
        if (i == 2) {
            animationRollBack();
            this.mFinalItemList.clear();
            this.mFinalItemList.addAll(arrayList);
            this.mHost.mChildList.clear();
            COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = this.mHost;
            cOUIBottomFloatingToolbarMenuView.mChildList.addAll(cOUIBottomFloatingToolbarMenuView.mMeasuredChild);
        } else if (i == 1) {
            this.mFinalItemList.clear();
            this.mFinalItemList.addAll(arrayList);
            this.mDisappearingFirstItem = this.mHost.getChildAt(0);
            COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView2 = this.mHost;
            this.mDisappearingLastItem = cOUIBottomFloatingToolbarMenuView2.getChildAt(cOUIBottomFloatingToolbarMenuView2.getChildCount() - 1);
            this.mAppearingFirstItem = arrayList.get(0);
            View view = (View) q93.a(arrayList, 1);
            this.mAppearingLastItem = view;
            if (this.mDisappearingFirstItem == this.mAppearingFirstItem) {
                this.mDisappearingFirstItem = null;
                this.mAppearingFirstItem = null;
            }
            if (this.mDisappearingLastItem == view) {
                this.mDisappearingLastItem = null;
                this.mAppearingLastItem = null;
            }
        }
        this.mIsReverseRunning = !this.mIsReverseRunning;
        return true;
    }

    public void setGapScale(float f) {
        this.mGapScale = f / 10000.0f;
        this.mHost.invalidate();
        invalidateParent();
    }

    private void setItemData(ArrayList<View> arrayList) {
        this.mProgress = 0.0f;
        this.mItemCountIdle = this.mHost.getChildCount();
        this.mFinalItemList.clear();
        this.mFinalItemList.addAll(arrayList);
        clearAnimatingViews();
        if (this.mHost.mChildList.isEmpty()) {
            this.mDisappearingFirstItem = null;
            this.mDisappearingLastItem = null;
        } else {
            this.mDisappearingFirstItem = this.mHost.mChildList.get(0);
            this.mDisappearingLastItem = (View) tmb.a(this.mHost.mChildList, -1);
        }
        this.mAppearingFirstItem = arrayList.get(0);
        View view = (View) tmb.a(arrayList, -1);
        this.mAppearingLastItem = view;
        if (this.mDisappearingFirstItem == this.mAppearingFirstItem) {
            this.mDisappearingFirstItem = null;
            this.mAppearingFirstItem = null;
        }
        if (this.mDisappearingLastItem == view) {
            this.mDisappearingLastItem = null;
            this.mAppearingLastItem = null;
        }
    }

    public void setProgress(float f) {
        this.mProgress = f;
        this.mHost.invalidate();
        invalidateParent();
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarItemViewAnimator
    public void animationRollBack() {
        ViewParent parent = this.mHost.getParent();
        if (!this.mTransitionAnimation.isRunning() && (parent instanceof COUIBottomFloatingToolbar)) {
            ((COUIBottomFloatingToolbar) parent).getAnimationCounter().setAnimIncrement(true);
        }
        if (this.mIsReverseRunning) {
            this.mTargetProgress = 10000.0f;
            this.mTransitionAnimation.animateToFinalPosition(10000.0f);
            return;
        }
        this.mTargetProgress = 0.0f;
        this.mTransitionAnimation.animateToFinalPosition(0.0f);
    }

    public void cancelGapScaleAnim() {
        if (this.mGapScaleAnimator.isRunning()) {
            this.mGapScaleAnimator.cancel();
            setGapScale(0.0f);
        }
    }

    public void cancelItemAnim() {
        cancelGapScaleAnim();
        resetItemScale();
        cancelTransitionAnim();
    }

    public void cancelTransitionAnim() {
        if (this.mTransitionAnimation.isRunning()) {
            this.mTransitionAnimation.cancel();
            setProgress(this.mTargetProgress);
            handleEnd(this.mTargetProgress);
        }
    }

    public void executeAttachAnimRunnable() {
        Runnable runnable = this.mAttachAnimation;
        if (runnable != null) {
            runnable.run();
            this.mAttachAnimation = null;
        }
    }

    public void executeLayoutAnimRunnable() {
        Runnable runnable = this.mLayoutAnimation;
        if (runnable != null) {
            runnable.run();
            this.mLayoutAnimation = null;
        }
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarItemViewAnimator
    public List<View> getAnimatingViews() {
        return this.mAnimatingViews;
    }

    public int getCurState() {
        return this.mState;
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarItemViewAnimator
    public void handleOverflowItem(COUIBottomFloatingToolbarItemView cOUIBottomFloatingToolbarItemView, boolean z) {
        int i = !this.mHost.mChildList.contains(cOUIBottomFloatingToolbarItemView) ? 1 : 0;
        int size = this.mAnimatingViews.size();
        if (!z) {
            i = -1;
        }
        addAnimatingView(size, cOUIBottomFloatingToolbarItemView, i);
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarItemViewAnimator
    public boolean isRunningAnimation() {
        ValueAnimator valueAnimator;
        COUISpringAnimation cOUISpringAnimation = this.mTransitionAnimation;
        if ((cOUISpringAnimation == null || !cOUISpringAnimation.isRunning()) && ((valueAnimator = this.mGapScaleAnimator) == null || !valueAnimator.isRunning())) {
            return false;
        }
        return true;
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarItemViewAnimator
    public void onMenuViewWidthChanged(int i, int i2) {
        if (this.mState == 0 && this.mAnimateChanged) {
            this.mAnimateChanged = false;
            ViewParent parent = this.mHost.getParent();
            if (parent instanceof COUIBottomFloatingToolbar) {
                COUIBottomFloatingToolbar cOUIBottomFloatingToolbar = (COUIBottomFloatingToolbar) parent;
                cOUIBottomFloatingToolbar.getAnimationCounter().setAnimIncrement(false);
                cOUIBottomFloatingToolbar.getAnimationCounter().setPendingAnimIncrement();
            }
            if (i2 >= i) {
                executeIncreasingPendingAnimation();
            } else {
                executeDecreasingPendingAnimation();
            }
        }
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarItemViewAnimator
    public void setAttachAnimation(Runnable runnable) {
        int i = this.mState;
        if (i == 1) {
            if (this.mIsReverseRunning) {
                this.mAttachAnimation = new ll5(1, this, runnable);
                return;
            }
            this.mHost.removeCallbacks(this.mAttachAnimation);
            this.mAttachAnimation = null;
        } else if (i == 2) {
            runnable.run();
        } else if (i == 0) {
            this.mAttachAnimation = new ubb(0, this, runnable);
        }
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarItemViewAnimator
    public void setItemList(ArrayList<View> arrayList) {
        if (!rollbackCheck(arrayList)) {
            setItemData(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                addAnimatingView(i, arrayList.get(i), 1);
            }
            LinkedList linkedList = new LinkedList();
            final View view = null;
            for (int i2 = 0; i2 < this.mHost.mChildList.size(); i2++) {
                View view2 = this.mHost.mChildList.get(i2);
                if (!arrayList.contains(view2)) {
                    final View view3 = this.mHost.mChildList.get(i2);
                    linkedList.addLast(new Map.Entry<View, View>() { // from class: com.coui.appcompat.bottomfloatingtoolbar.ItemViewAnimatorImpl.3
                        @Override // java.util.Map.Entry
                        public View getKey() {
                            return view3;
                        }

                        @Override // java.util.Map.Entry
                        public View getValue() {
                            return view;
                        }

                        public View setValue(View view4) {
                            throw new UnsupportedOperationException("This entry is immutable");
                        }
                    });
                } else {
                    addAnimatingView(-1, view2, 0);
                    view = view2;
                }
            }
            for (int size = linkedList.size() - 1; size >= 0; size--) {
                Map.Entry entry = (Map.Entry) linkedList.get(size);
                addAnimatingView(this.mAnimatingViews.indexOf(entry.getValue()) + 1, (View) entry.getKey(), -1);
            }
            if (this.mAnimatingViews.remove(this.mHost.mOverflowItem)) {
                this.mAnimatingViews.add(this.mHost.mOverflowItem);
            }
            for (Map.Entry<View, Integer> entry2 : this.mAnimatingState.entrySet()) {
                if (entry2.getValue().intValue() == 1) {
                    entry2.getKey().setScaleX(0.0f);
                    entry2.getKey().setScaleY(0.0f);
                }
            }
            if (this.mHost.isAttachedToWindow() && !this.mAnimatingViews.isEmpty()) {
                this.mAnimateChanged = true;
            }
        }
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarItemViewAnimator
    public void setLayoutAnimation(Runnable runnable) {
        this.mLayoutAnimation = runnable;
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarItemViewAnimator
    public void skipAnimation() {
        if (this.mTransitionAnimation.canSkipToEnd()) {
            this.mTransitionAnimation.skipToEnd();
        }
        if (this.mGapScaleAnimator.isRunning()) {
            this.mGapScaleAnimator.cancel();
        }
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarItemViewAnimator
    public void updateAllAnimatingViews() {
        View view;
        View view2;
        View view3;
        View view4;
        int i;
        int i2;
        int i3;
        boolean isRtl = this.mHost.isRtl();
        if (isRtl) {
            view = this.mAppearingLastItem;
        } else {
            view = this.mAppearingFirstItem;
        }
        if (isRtl) {
            view2 = this.mDisappearingLastItem;
        } else {
            view2 = this.mDisappearingFirstItem;
        }
        if (isRtl) {
            view3 = this.mAppearingFirstItem;
        } else {
            view3 = this.mAppearingLastItem;
        }
        if (isRtl) {
            view4 = this.mDisappearingFirstItem;
        } else {
            view4 = this.mDisappearingLastItem;
        }
        int i4 = -1;
        if (this.mIsGapEnlarging) {
            i = 1;
        } else {
            i = -1;
        }
        float f = ((float) i) * this.mGapScale;
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = this.mHost;
        float f2 = (f + 1.0f) * ((float) cOUIBottomFloatingToolbarMenuView.mItemViewSpace);
        float paddingLeft = ((float) cOUIBottomFloatingToolbarMenuView.getPaddingLeft()) - (((((float) this.mHost.mItemViewSpace) * f) * ((float) (this.mItemCountIdle - 1))) / 2.0f);
        if (isRtl) {
            i2 = this.mAnimatingViews.size() - 1;
        } else {
            i2 = 0;
        }
        if (!isRtl) {
            i4 = 1;
        }
        if (isRtl) {
            i3 = 0;
        } else {
            i3 = this.mAnimatingViews.size() - 1;
        }
        int i5 = i2;
        while (i5 >= 0 && i5 < this.mAnimatingViews.size()) {
            View view5 = this.mAnimatingViews.get(i5);
            view5.setPivotX(((float) view5.getWidth()) / 2.0f);
            view5.setPivotY(((float) view5.getHeight()) / 2.0f);
            float f3 = this.mProgress / 10000.0f;
            float handleItemState = handleItemState(view5, 1.0f, f3);
            float scaleX = (view5.getScaleX() * f2) / 2.0f;
            float scaleX2 = (view5.getScaleX() * f2) / 2.0f;
            int i6 = (handleItemState > 0.0f ? 1 : (handleItemState == 0.0f ? 0 : -1));
            if (i6 < 0) {
                scaleX = GAP_ANIMATION_MULTIPLIER * handleItemState * f2;
                scaleX2 = scaleX;
            }
            float max = Math.max(0.0f, Math.min(f3, 1.0f));
            if (view5 == view) {
                scaleX *= 1.0f - max;
            } else if (view5 == view2) {
                scaleX *= max;
            } else if (view5 == view3) {
                scaleX2 *= 1.0f - max;
            } else if (view5 == view4) {
                scaleX2 *= max;
            }
            float f4 = paddingLeft + scaleX;
            if (i5 == i2) {
                f4 -= scaleX;
            }
            float scaleX3 = f4 - (((1.0f - view5.getScaleX()) * ((float) view5.getMeasuredWidth())) / 2.0f);
            view5.setX(scaleX3);
            paddingLeft = (view5.getScaleX() * ((float) view5.getMeasuredWidth())) + f4 + scaleX2;
            if (i5 == i3 && i6 < 0) {
                view5.setX(scaleX3 + scaleX2);
            }
            i5 += i4;
        }
        if (this.mClearAnimatingViews) {
            this.mAnimatingViews.clear();
            this.mClearAnimatingViews = false;
        }
    }
}
