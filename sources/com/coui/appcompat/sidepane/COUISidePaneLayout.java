package com.coui.appcompat.sidepane;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.PathInterpolator;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.aiunit.vision.f8d;
import com.oplus.aiunit.vision.kw5;
import com.support.appcompat.R$color;
import com.support.sidenavigationbar.R$dimen;
import com.support.sidenavigationbar.R$layout;
import com.support.sidenavigationbar.R$styleable;

/* loaded from: classes5.dex */
public class COUISidePaneLayout extends RelativeLayout {
    public static final int CLOSE_STATE = 1;
    public static final int CONTENT_INDEX = 1;
    private static final int DEFAULT_CHILD_SIZE = 2;
    private static final int DEFAULT_OVERHANG_SIZE = 32;
    private static final int DURATION_OF_SLIDING_ANIMATOR = 483;
    private static final int MIN_FLING_VELOCITY = 400;
    public static final int OPEN_STATE = 0;
    public static final int SIDE_ICON_INDEX = 2;
    public static final int SIDE_PANE_INDEX = 0;
    private static final PathInterpolator SLIDING_ANIMATOR_INTERPOLATOR = new COUIMoveEaseInterpolator();
    private static final String TAG = "COUISidePaneLayout";
    private boolean mAlwaysShow;
    private boolean mCanSlide;
    private boolean mCreateIcon;
    private boolean mDefaultShow;
    final ViewDragHelper mDragHelper;
    private boolean mFirstAttach;
    private boolean mFirstLayout;
    private float mFirstViewWidth;
    private ImageButton mIconButton;
    private boolean mIsCover;
    private boolean mIsSliding;
    private boolean mIsTouchEnabled;
    boolean mIsUnableToDrag;
    private PanelSlideListener mLifeCycleObserverListener;
    private final int mOverhangSize;
    private PanelMaskListener mPanelMaskListener;
    private PanelSlideListener mPanelSlideListener;
    boolean mPreservedOpenState;
    private final Paint mScrimPaint;
    private ValueAnimator mSlideAnimator;
    private float mSlideDistance;
    float mSlideOffset;
    int mSlideRange;
    private final float mSlideViewWidth;
    View mSlideableView;
    private int mState;
    private ValueAnimator mTranlateAnimator;

    /* loaded from: classes5.dex */
    public class AccessibilityDelegate extends AccessibilityDelegateCompat {
        private final Rect mTmpRect = new Rect();

        public AccessibilityDelegate() {
        }

        private void copyNodeInfoNoChildren(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat2) {
            Rect rect = this.mTmpRect;
            accessibilityNodeInfoCompat2.getBoundsInParent(rect);
            accessibilityNodeInfoCompat.setBoundsInParent(rect);
            accessibilityNodeInfoCompat2.getBoundsInScreen(rect);
            accessibilityNodeInfoCompat.setBoundsInScreen(rect);
            accessibilityNodeInfoCompat.setVisibleToUser(accessibilityNodeInfoCompat2.isVisibleToUser());
            accessibilityNodeInfoCompat.setPackageName(accessibilityNodeInfoCompat2.getPackageName());
            accessibilityNodeInfoCompat.setClassName(accessibilityNodeInfoCompat2.getClassName());
            accessibilityNodeInfoCompat.setContentDescription(accessibilityNodeInfoCompat2.getContentDescription());
            accessibilityNodeInfoCompat.setEnabled(accessibilityNodeInfoCompat2.isEnabled());
            accessibilityNodeInfoCompat.setClickable(accessibilityNodeInfoCompat2.isClickable());
            accessibilityNodeInfoCompat.setFocusable(accessibilityNodeInfoCompat2.isFocusable());
            accessibilityNodeInfoCompat.setFocused(accessibilityNodeInfoCompat2.isFocused());
            accessibilityNodeInfoCompat.setAccessibilityFocused(accessibilityNodeInfoCompat2.isAccessibilityFocused());
            accessibilityNodeInfoCompat.setSelected(accessibilityNodeInfoCompat2.isSelected());
            accessibilityNodeInfoCompat.setLongClickable(accessibilityNodeInfoCompat2.isLongClickable());
            accessibilityNodeInfoCompat.addAction(accessibilityNodeInfoCompat2.getActions());
            accessibilityNodeInfoCompat.setMovementGranularities(accessibilityNodeInfoCompat2.getMovementGranularities());
        }

        public boolean filter(View view) {
            return COUISidePaneLayout.this.isDimmed(view);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(COUISidePaneLayout.class.getName());
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            AccessibilityNodeInfoCompat obtain = AccessibilityNodeInfoCompat.obtain(accessibilityNodeInfoCompat);
            super.onInitializeAccessibilityNodeInfo(view, obtain);
            copyNodeInfoNoChildren(accessibilityNodeInfoCompat, obtain);
            obtain.recycle();
            accessibilityNodeInfoCompat.setClassName(COUISidePaneLayout.class.getName());
            accessibilityNodeInfoCompat.setSource(view);
            ViewParent parentForAccessibility = ViewCompat.getParentForAccessibility(view);
            if (parentForAccessibility instanceof View) {
                accessibilityNodeInfoCompat.setParent((View) parentForAccessibility);
            }
            int childCount = COUISidePaneLayout.this.getChildCount();
            for (int i = 1; i < childCount; i++) {
                View childAt = COUISidePaneLayout.this.getChildAt(i);
                if (!filter(childAt) && childAt.getVisibility() == 0) {
                    ViewCompat.setImportantForAccessibility(childAt, 1);
                    accessibilityNodeInfoCompat.addChild(childAt);
                }
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (!filter(view)) {
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    /* loaded from: classes5.dex */
    public class DragHelperCallback extends ViewDragHelper.Callback {
        public DragHelperCallback() {
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View view, int i, int i2) {
            LayoutParams layoutParams = (LayoutParams) COUISidePaneLayout.this.mSlideableView.getLayoutParams();
            if (COUISidePaneLayout.this.isLayoutRtlSupport()) {
                int width = COUISidePaneLayout.this.getWidth() - (COUISidePaneLayout.this.mSlideableView.getWidth() + (COUISidePaneLayout.this.getPaddingRight() + ((RelativeLayout.LayoutParams) layoutParams).rightMargin));
                return Math.max(Math.min(i, width), width - COUISidePaneLayout.this.mSlideRange);
            }
            int paddingLeft = COUISidePaneLayout.this.getPaddingLeft() + ((RelativeLayout.LayoutParams) layoutParams).leftMargin;
            return Math.min(Math.max(i, paddingLeft), COUISidePaneLayout.this.mSlideRange + paddingLeft);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View view) {
            return COUISidePaneLayout.this.mSlideRange;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onEdgeDragStarted(int i, int i2) {
            COUISidePaneLayout cOUISidePaneLayout = COUISidePaneLayout.this;
            cOUISidePaneLayout.mDragHelper.captureChildView(cOUISidePaneLayout.mSlideableView, i2);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewCaptured(View view, int i) {
            COUISidePaneLayout.this.setAllChildrenVisible();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewDragStateChanged(int i) {
            if (COUISidePaneLayout.this.mDragHelper.getViewDragState() == 0) {
                COUISidePaneLayout cOUISidePaneLayout = COUISidePaneLayout.this;
                if (cOUISidePaneLayout.mSlideOffset == 0.0f) {
                    cOUISidePaneLayout.updateObscuredViewsVisibility(cOUISidePaneLayout.mSlideableView);
                    COUISidePaneLayout cOUISidePaneLayout2 = COUISidePaneLayout.this;
                    cOUISidePaneLayout2.dispatchOnPanelClosed(cOUISidePaneLayout2.mSlideableView);
                    COUISidePaneLayout.this.mPreservedOpenState = false;
                    return;
                }
                cOUISidePaneLayout.dispatchOnPanelOpened(cOUISidePaneLayout.mSlideableView);
                COUISidePaneLayout.this.mPreservedOpenState = true;
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
            COUISidePaneLayout cOUISidePaneLayout = COUISidePaneLayout.this;
            if (cOUISidePaneLayout.mSlideableView == null) {
                cOUISidePaneLayout.mSlideOffset = 0.0f;
                return;
            }
            if (cOUISidePaneLayout.isLayoutRtlSupport()) {
                i = (COUISidePaneLayout.this.getWidth() - i) - COUISidePaneLayout.this.mSlideableView.getWidth();
            }
            COUISidePaneLayout.this.onPanelSlide(i);
            COUISidePaneLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewReleased(View view, float f, float f2) {
            int i;
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (COUISidePaneLayout.this.isLayoutRtlSupport()) {
                int paddingRight = COUISidePaneLayout.this.getPaddingRight() + ((RelativeLayout.LayoutParams) layoutParams).rightMargin;
                if (f < 0.0f || (f == 0.0f && COUISidePaneLayout.this.mSlideOffset > 0.5f)) {
                    paddingRight += COUISidePaneLayout.this.mSlideRange;
                }
                i = (COUISidePaneLayout.this.getWidth() - paddingRight) - COUISidePaneLayout.this.mSlideableView.getWidth();
            } else {
                i = ((RelativeLayout.LayoutParams) layoutParams).leftMargin + COUISidePaneLayout.this.getPaddingLeft();
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i2 > 0 || (i2 == 0 && COUISidePaneLayout.this.mSlideOffset > 0.5f)) {
                    i += COUISidePaneLayout.this.mSlideRange;
                }
            }
            COUISidePaneLayout.this.mDragHelper.settleCapturedViewAt(i, view.getTop());
            COUISidePaneLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View view, int i) {
            if (COUISidePaneLayout.this.mIsUnableToDrag) {
                return false;
            }
            return ((LayoutParams) view.getLayoutParams()).slideable;
        }
    }

    /* loaded from: classes5.dex */
    public interface PanelMaskListener {
        void clickMask();
    }

    /* loaded from: classes5.dex */
    public interface PanelSlideListener {
        void onPanelAnimCancel(int i);

        void onPanelAnimEnd(int i);

        void onPanelAnimStart(int i);

        void onPanelSlide(View view, float f);
    }

    /* loaded from: classes5.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.coui.appcompat.sidepane.COUISidePaneLayout.SavedState.1
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        };
        boolean isDefalutOpen;
        boolean isOpen;
        int state;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.isOpen ? 1 : 0);
            parcel.writeInt(this.isDefalutOpen ? 1 : 0);
            parcel.writeInt(this.state);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            boolean z = true;
            this.isOpen = parcel.readInt() != 0;
            this.isDefalutOpen = parcel.readInt() == 0 ? false : z;
            this.state = parcel.readInt();
        }
    }

    public COUISidePaneLayout(@NonNull Context context) {
        this(context, null);
    }

    private boolean closePane(View view, int i) {
        if (!this.mFirstLayout && !smoothSlideTo(0.0f, i)) {
            return false;
        }
        this.mPreservedOpenState = false;
        return true;
    }

    private void createIconView() {
        this.mIconButton = (ImageButton) LayoutInflater.from(getContext()).inflate(R$layout.coui_sliding_icon_layout, (ViewGroup) null);
        LayoutParams layoutParams = new LayoutParams(-2, -2);
        ((RelativeLayout.LayoutParams) layoutParams).topMargin = getResources().getDimensionPixelOffset(R$dimen.coui_side_pane_layout_icon_margin_top);
        layoutParams.setMarginStart(getResources().getDimensionPixelOffset(R$dimen.coui_side_pane_layout_icon_margin_start));
        this.mIconButton.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.sidepane.COUISidePaneLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (COUISidePaneLayout.this.isOpen()) {
                    COUISidePaneLayout.this.closePane();
                } else {
                    COUISidePaneLayout.this.openPane();
                }
            }
        });
        addViewInLayout(this.mIconButton, 2, layoutParams);
    }

    private void initAnimator() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mTranlateAnimator = ofFloat;
        ofFloat.setDuration(483L);
        ValueAnimator valueAnimator = this.mTranlateAnimator;
        PathInterpolator pathInterpolator = SLIDING_ANIMATOR_INTERPOLATOR;
        valueAnimator.setInterpolator(pathInterpolator);
        this.mTranlateAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.sidepane.COUISidePaneLayout.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                if (COUISidePaneLayout.this.getChildAt(0) == null) {
                    return;
                }
                if (COUISidePaneLayout.this.mState == 1) {
                    View childAt = COUISidePaneLayout.this.getChildAt(0);
                    boolean isLayoutRtlSupport = COUISidePaneLayout.this.isLayoutRtlSupport();
                    float f = COUISidePaneLayout.this.mSlideDistance;
                    if (!isLayoutRtlSupport) {
                        f = -f;
                    }
                    childAt.setTranslationX(((Float) valueAnimator2.getAnimatedValue()).floatValue() * f);
                } else if (COUISidePaneLayout.this.mState == 0) {
                    View childAt2 = COUISidePaneLayout.this.getChildAt(0);
                    boolean isLayoutRtlSupport2 = COUISidePaneLayout.this.isLayoutRtlSupport();
                    float f2 = COUISidePaneLayout.this.mSlideDistance;
                    if (!isLayoutRtlSupport2) {
                        f2 = -f2;
                    }
                    childAt2.setTranslationX((1.0f - ((Float) valueAnimator2.getAnimatedValue()).floatValue()) * f2);
                }
            }
        });
        this.mTranlateAnimator.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.sidepane.COUISidePaneLayout.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                COUISidePaneLayout.this.mIsSliding = false;
                if (COUISidePaneLayout.this.mPanelSlideListener != null) {
                    if (COUISidePaneLayout.this.mState == 1) {
                        COUISidePaneLayout.this.mPanelSlideListener.onPanelAnimCancel(1);
                    } else if (COUISidePaneLayout.this.mState == 0) {
                        COUISidePaneLayout.this.mPanelSlideListener.onPanelAnimCancel(0);
                    }
                }
                if (COUISidePaneLayout.this.mLifeCycleObserverListener == null) {
                    return;
                }
                if (COUISidePaneLayout.this.mState == 1) {
                    COUISidePaneLayout.this.mLifeCycleObserverListener.onPanelAnimCancel(1);
                } else if (COUISidePaneLayout.this.mState == 0) {
                    COUISidePaneLayout.this.mLifeCycleObserverListener.onPanelAnimCancel(0);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (COUISidePaneLayout.this.mPanelSlideListener != null) {
                    if (COUISidePaneLayout.this.mState == 1) {
                        COUISidePaneLayout.this.mPanelSlideListener.onPanelAnimEnd(1);
                    } else if (COUISidePaneLayout.this.mState == 0) {
                        COUISidePaneLayout.this.mPanelSlideListener.onPanelAnimEnd(0);
                    }
                    COUISidePaneLayout.this.mIsSliding = false;
                }
                if (COUISidePaneLayout.this.mLifeCycleObserverListener == null) {
                    return;
                }
                if (COUISidePaneLayout.this.mState == 1) {
                    COUISidePaneLayout.this.mLifeCycleObserverListener.onPanelAnimEnd(1);
                } else if (COUISidePaneLayout.this.mState == 0) {
                    COUISidePaneLayout.this.mLifeCycleObserverListener.onPanelAnimEnd(0);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUISidePaneLayout.this.mIsSliding = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
        ValueAnimator valueAnimator2 = new ValueAnimator();
        this.mSlideAnimator = valueAnimator2;
        valueAnimator2.setFloatValues(0.0f, 1.0f);
        this.mSlideAnimator.setDuration(483L);
        this.mSlideAnimator.setInterpolator(pathInterpolator);
    }

    private boolean openPane(View view, int i) {
        if (!this.mFirstLayout && !smoothSlideTo(1.0f, i)) {
            return false;
        }
        this.mPreservedOpenState = true;
        return true;
    }

    private void updateChildSize() {
        this.mFirstLayout = true;
        int i = this.mState;
        if (i == 0) {
            this.mFirstAttach = true;
        }
        if (this.mDefaultShow && i == 0) {
            openPane(this.mSlideableView, 0);
        }
    }

    private static boolean viewIsOpaque(View view) {
        if (view.isOpaque()) {
            return true;
        }
        return false;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof LayoutParams) || !super.checkLayoutParams(layoutParams)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.mDragHelper.continueSettling(true)) {
            return;
        }
        if (!this.mCanSlide) {
            this.mDragHelper.abort();
        } else {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    public void dispatchOnPanelClosed(View view) {
        sendAccessibilityEvent(32);
    }

    public void dispatchOnPanelOpened(View view) {
        sendAccessibilityEvent(32);
    }

    public void dispatchOnPanelSlide(View view) {
        reMeasureContentView();
    }

    @Override // android.view.View, android.view.ViewGroup
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int adjustmentPointerIndex = UIUtil.getAdjustmentPointerIndex(motionEvent, motionEvent.getActionIndex());
        boolean z = false;
        if (!isLayoutRtlSupport() ? ((float) getChildAt(0).getRight()) <= motionEvent.getX(adjustmentPointerIndex) : ((float) getChildAt(0).getLeft()) > motionEvent.getX(adjustmentPointerIndex)) {
            z = true;
        }
        if (!isOpen() || !z || !this.mAlwaysShow || (motionEvent.getAction() & 15) != 5) {
            return super.dispatchTouchEvent(motionEvent);
        }
        PanelMaskListener panelMaskListener = this.mPanelMaskListener;
        if (panelMaskListener != null) {
            panelMaskListener.clickMask();
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.mIsCover || this.mAlwaysShow) {
            boolean isContentView = isContentView(view);
            int right = getChildAt(1).getRight();
            int right2 = (int) (((float) getChildAt(0).getRight()) * this.mSlideOffset);
            int width = getWidth();
            int color = getContext().getResources().getColor(R$color.coui_color_mask);
            float f = this.mSlideOffset;
            int a2 = (int) kw5.a(1.0f, f, (float) (width - right), (float) right);
            if (f > 0.0f && isContentView) {
                this.mScrimPaint.setColor((((int) (((float) ((-16777216 & color) >>> 24)) * f)) << 24) | (color & 16777215));
                if (isLayoutRtlSupport()) {
                    canvas.drawRect((float) getPaddingEnd(), 0.0f, (float) a2, (float) getHeight(), this.mScrimPaint);
                } else {
                    canvas.drawRect((float) right2, 0.0f, (float) width, (float) getHeight(), this.mScrimPaint);
                }
            }
        }
        return drawChild;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        if (i < 3 || i2 >= 2 || !this.mIsCover) {
            return super.getChildDrawingOrder(i, i2);
        }
        return (i - i2) - 2;
    }

    public ImageButton getIconView() {
        return this.mIconButton;
    }

    @Override // android.view.ViewGroup
    public boolean isChildrenDrawingOrderEnabled() {
        if (this.mIsCover || super.isChildrenDrawingOrderEnabled()) {
            return true;
        }
        return false;
    }

    public boolean isContentView(View view) {
        if (view == getChildAt(1)) {
            return true;
        }
        return false;
    }

    public boolean isCoverStyle() {
        return this.mIsCover;
    }

    public boolean isDimmed(View view) {
        if (view == null) {
            return false;
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (!this.mCanSlide || !layoutParams.dimWhenOffset || this.mSlideOffset <= 0.0f) {
            return false;
        }
        return true;
    }

    public boolean isLayoutRtlSupport() {
        if (ViewCompat.getLayoutDirection(this) == 1) {
            return true;
        }
        return false;
    }

    public boolean isOpen() {
        if (this.mState == 0) {
            return true;
        }
        return false;
    }

    public boolean isSlideable() {
        return this.mCanSlide;
    }

    public boolean isSliding() {
        return this.mIsSliding;
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = true;
        if (!this.mDefaultShow || this.mState != 0) {
            closePane();
        } else {
            this.mFirstAttach = true;
            openPane(this.mSlideableView, 0);
        }
        if (this.mCreateIcon && this.mIconButton == null) {
            createIconView();
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mFirstLayout = true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (getChildAt(0) == null || (!this.mAlwaysShow && !this.mIsCover)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (!isLayoutRtlSupport() ? ((float) getChildAt(0).getRight()) <= motionEvent.getX() : ((float) getChildAt(0).getLeft()) > motionEvent.getX()) {
            z = true;
        }
        if (isOpen() && z && this.mAlwaysShow && motionEvent.getAction() == 0) {
            PanelMaskListener panelMaskListener = this.mPanelMaskListener;
            if (panelMaskListener != null) {
                panelMaskListener.clickMask();
            }
            return true;
        } else if (!z || !isOpen() || !this.mIsTouchEnabled || !this.mIsCover) {
            return super.onInterceptTouchEvent(motionEvent);
        } else {
            closePane();
            return true;
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewGroup
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        float f;
        boolean isLayoutRtlSupport = isLayoutRtlSupport();
        int i13 = 1;
        if (isLayoutRtlSupport) {
            this.mDragHelper.setEdgeTrackingEnabled(2);
        } else {
            this.mDragHelper.setEdgeTrackingEnabled(1);
        }
        int i14 = i3 - i;
        if (isLayoutRtlSupport) {
            i5 = getPaddingRight();
        } else {
            i5 = getPaddingLeft();
        }
        if (isLayoutRtlSupport) {
            i6 = getPaddingLeft();
        } else {
            i6 = getPaddingRight();
        }
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.mFirstLayout) {
            if (this.mPreservedOpenState) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.mSlideOffset = f;
        }
        float f2 = 0.0f;
        float f3 = 1.0f;
        int i15 = 0;
        int i16 = 0;
        int i17 = i5;
        while (i15 < childCount) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (i15 == i13) {
                    if (this.mIsCover) {
                        measuredWidth = Math.min(getWidth(), childAt.getMeasuredWidth());
                    } else {
                        float f4 = this.mSlideOffset;
                        if (f4 == f2) {
                            float f5 = this.mFirstViewWidth;
                            Resources resources = getResources();
                            int i18 = R$dimen.coui_sliding_pane_width;
                            if (f5 == ((float) resources.getDimensionPixelOffset(i18))) {
                                measuredWidth = Math.max(getWidth(), childAt.getMeasuredWidth());
                            } else {
                                measuredWidth = (int) Math.max((((float) getWidth()) - this.mFirstViewWidth) + ((float) getResources().getDimensionPixelOffset(i18)), (float) childAt.getMeasuredWidth());
                            }
                        } else if (f4 == f3) {
                            measuredWidth = Math.max(getWidth() - getChildAt(i16).getMeasuredWidth(), childAt.getMeasuredWidth());
                        }
                    }
                    measuredWidth = Math.min(getWidth(), measuredWidth);
                }
                if (layoutParams.slideable) {
                    int i19 = i14 - i6;
                    int min = (Math.min(i17, i19 - this.mOverhangSize) - i5) - (((RelativeLayout.LayoutParams) layoutParams).leftMargin + ((RelativeLayout.LayoutParams) layoutParams).rightMargin);
                    this.mSlideRange = min;
                    if (isLayoutRtlSupport) {
                        i12 = ((RelativeLayout.LayoutParams) layoutParams).rightMargin;
                    } else {
                        i12 = ((RelativeLayout.LayoutParams) layoutParams).leftMargin;
                    }
                    if ((measuredWidth / 2) + i5 + i12 + min > i19) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    layoutParams.dimWhenOffset = z2;
                    int i20 = (int) (((float) min) * this.mSlideOffset);
                    i7 = i12 + i20 + i5;
                    this.mSlideOffset = ((float) i20) / ((float) min);
                } else {
                    i7 = i17;
                }
                if (isLayoutRtlSupport) {
                    if (!layoutParams.slideable) {
                        i9 = i14 - i7;
                    } else if (!this.mIsCover || i15 != 1) {
                        i9 = i14 - ((int) kw5.a(1.0f, this.mSlideOffset, this.mFirstViewWidth - this.mSlideDistance, (float) i7));
                    } else {
                        i9 = i14;
                    }
                    i8 = i9 - measuredWidth;
                } else {
                    if (!layoutParams.slideable) {
                        i9 = i7 + measuredWidth;
                        i11 = 1;
                        i8 = i7;
                    } else if (!this.mIsCover || i15 != 1) {
                        int a2 = (int) kw5.a(1.0f, this.mSlideOffset, this.mFirstViewWidth - this.mSlideDistance, (float) i7);
                        i11 = 1;
                        i8 = a2;
                        i9 = a2 + measuredWidth;
                    } else {
                        i9 = (int) ((((float) (i7 + measuredWidth)) + this.mFirstViewWidth) - this.mSlideDistance);
                        i8 = 0;
                        i11 = 1;
                    }
                    if (i15 == i11 && !COUISidePaneUtils.isMediumScreenStyle((Activity) getContext())) {
                        i9 = i14;
                    }
                }
                int measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                if (i15 == 2) {
                    if (isLayoutRtlSupport) {
                        childAt.layout((i14 - layoutParams.getMarginStart()) - measuredWidth, ((RelativeLayout.LayoutParams) layoutParams).topMargin, i14 - layoutParams.getMarginStart(), ((RelativeLayout.LayoutParams) layoutParams).topMargin + measuredWidth);
                    } else {
                        childAt.layout(layoutParams.getMarginStart(), ((RelativeLayout.LayoutParams) layoutParams).topMargin, layoutParams.getMarginStart() + measuredWidth, ((RelativeLayout.LayoutParams) layoutParams).topMargin + measuredWidth);
                    }
                    i10 = 1;
                } else {
                    if (i15 != 1 || !isLayoutRtlSupport) {
                        childAt.layout(i8, paddingTop, i9, measuredHeight);
                    } else {
                        childAt.layout(0, paddingTop, i9, measuredHeight);
                    }
                    i10 = 1;
                }
                if (i15 < 2) {
                    i17 = childAt.getWidth() + i17;
                }
                i5 = i7;
                i13 = i10;
            }
            i15++;
            i16 = 0;
            f2 = 0.0f;
            f3 = 1.0f;
        }
        if (this.mFirstLayout) {
            updateObscuredViewsVisibility(this.mSlideableView);
        }
        this.mFirstLayout = false;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        boolean z;
        int i6;
        int i7;
        int i8;
        int i9;
        float f;
        float f2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z2;
        int i18;
        float f3;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalStateException("Width must have an exact value or MATCH_PARENT");
            } else if (mode != Integer.MIN_VALUE && mode == 0) {
                size = 300;
            }
        } else if (mode2 == 0) {
            if (!isInEditMode()) {
                throw new IllegalStateException("Height must not be UNSPECIFIED");
            } else if (mode2 == 0) {
                size2 = 300;
                mode2 = Integer.MIN_VALUE;
            }
        }
        boolean z3 = false;
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 != 1073741824) {
                i4 = 0;
            } else {
                i4 = (size2 - getPaddingTop()) - getPaddingBottom();
            }
            i3 = i4;
        } else {
            i3 = (size2 - getPaddingTop()) - getPaddingBottom();
            i4 = 0;
        }
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int childCount = getChildCount();
        if (childCount > 3) {
            Log.e(TAG, "onMeasure: More than two child views are not supported.");
        }
        this.mSlideableView = null;
        int i19 = 0;
        boolean z4 = false;
        int i20 = paddingLeft;
        float f4 = 0.0f;
        while (i19 < childCount) {
            View childAt = getChildAt(i19);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (childAt.getVisibility() == 8) {
                layoutParams.dimWhenOffset = z3;
            } else {
                float f5 = layoutParams.weight;
                if (f5 > 0.0f) {
                    f4 += f5;
                    if (((RelativeLayout.LayoutParams) layoutParams).width == 0) {
                    }
                }
                int i21 = ((RelativeLayout.LayoutParams) layoutParams).leftMargin + ((RelativeLayout.LayoutParams) layoutParams).rightMargin;
                int i22 = ((RelativeLayout.LayoutParams) layoutParams).width;
                if (i22 == -2 || i22 == -1) {
                    i22 = paddingLeft - i21;
                }
                if (i19 != 1 || !this.mFirstAttach || this.mIsCover) {
                    f = 0.0f;
                } else {
                    i22 = (int) (((float) i22) - this.mFirstViewWidth);
                    f = this.mSlideDistance;
                }
                if (i19 == 1) {
                    if (this.mIsCover) {
                        i22 = paddingLeft;
                        f2 = f4;
                    } else {
                        float f6 = this.mSlideOffset;
                        if (f6 == 0.0f) {
                            float f7 = this.mFirstViewWidth;
                            Resources resources = getResources();
                            f2 = f4;
                            int i23 = R$dimen.coui_sliding_pane_width;
                            if (f7 == ((float) resources.getDimensionPixelOffset(i23))) {
                                f3 = Math.max(((float) paddingLeft) - (this.mFirstViewWidth - this.mSlideDistance), (float) childAt.getMeasuredWidth());
                            } else {
                                f3 = Math.max((((float) paddingLeft) - this.mSlideDistance) + ((float) getResources().getDimensionPixelOffset(i23)), (float) childAt.getMeasuredWidth());
                            }
                            i22 = (int) f3;
                        } else {
                            f2 = f4;
                            if (f6 == 1.0f) {
                                i22 = Math.max(paddingLeft - getChildAt(0).getMeasuredWidth(), i22);
                            }
                        }
                    }
                    if (!this.mIsCover) {
                        i22 = Math.min(paddingLeft, i22);
                    }
                    if (!COUISidePaneUtils.isMediumScreenStyle((Activity) getContext())) {
                        i11 = paddingLeft;
                    } else {
                        i11 = i22;
                    }
                    i10 = 1;
                } else {
                    f2 = f4;
                    i10 = 1;
                    i11 = i22;
                }
                if (i19 == i10 && i11 <= 0) {
                    if (this.mState == 0) {
                        i18 = getChildAt(0).getMeasuredWidth();
                    } else {
                        i18 = 0;
                    }
                    i11 = Math.max(paddingLeft - i18, ((RelativeLayout.LayoutParams) layoutParams).width);
                }
                int i24 = ((RelativeLayout.LayoutParams) layoutParams).width;
                if (i24 == -2) {
                    i12 = View.MeasureSpec.makeMeasureSpec(i11, Integer.MIN_VALUE);
                } else if (i24 == -1) {
                    i12 = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
                } else {
                    i12 = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
                }
                int i25 = ((RelativeLayout.LayoutParams) layoutParams).height;
                if (i25 == -2) {
                    i14 = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
                    i13 = i12;
                    i16 = 3;
                    i15 = 1073741824;
                } else {
                    if (i25 == -1) {
                        i15 = 1073741824;
                        i14 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                    } else {
                        i15 = 1073741824;
                        i14 = View.MeasureSpec.makeMeasureSpec(i25, 1073741824);
                    }
                    i13 = i12;
                    i16 = 3;
                }
                if (i19 == i16) {
                    i17 = View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(R$dimen.coui_side_pane_layout_icon_size), i15);
                    i14 = View.MeasureSpec.makeMeasureSpec(i3, i15);
                } else {
                    i17 = i13;
                }
                childAt.measure(i17, i14);
                if (i19 < 2) {
                    int measuredWidth = (int) (((float) childAt.getMeasuredWidth()) + f);
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (mode2 == Integer.MIN_VALUE && measuredHeight > i4) {
                        i4 = Math.min(measuredHeight, i3);
                    }
                    i20 -= measuredWidth;
                    if (i20 <= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    layoutParams.slideable = z2;
                    z4 |= z2;
                    if (z2) {
                        this.mSlideableView = childAt;
                    }
                }
                f4 = f2;
            }
            i19++;
            z3 = false;
        }
        int i26 = 8;
        if (z4 || f4 > 0.0f) {
            int i27 = paddingLeft - this.mOverhangSize;
            int i28 = 0;
            while (i28 < childCount) {
                View childAt2 = getChildAt(i28);
                if (childAt2.getVisibility() != i26) {
                    LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                    if (childAt2.getVisibility() != i26) {
                        if (((RelativeLayout.LayoutParams) layoutParams2).width != 0 || layoutParams2.weight <= 0.0f) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            i6 = 0;
                        } else {
                            i6 = childAt2.getMeasuredWidth();
                        }
                        if (!z4 || childAt2 == this.mSlideableView) {
                            if (layoutParams2.weight > 0.0f) {
                                if (((RelativeLayout.LayoutParams) layoutParams2).width == 0) {
                                    int i29 = ((RelativeLayout.LayoutParams) layoutParams2).height;
                                    if (i29 == -2) {
                                        i7 = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
                                    } else if (i29 == -1) {
                                        i7 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                                    } else {
                                        i7 = View.MeasureSpec.makeMeasureSpec(i29, 1073741824);
                                    }
                                } else {
                                    i7 = View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824);
                                }
                                if (z4) {
                                    int i30 = paddingLeft - (((RelativeLayout.LayoutParams) layoutParams2).leftMargin + ((RelativeLayout.LayoutParams) layoutParams2).rightMargin);
                                    i5 = i27;
                                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i30, 1073741824);
                                    if (i6 != i30) {
                                        childAt2.measure(makeMeasureSpec, i7);
                                    }
                                    i28++;
                                    i27 = i5;
                                    i26 = 8;
                                } else {
                                    i5 = i27;
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i6 + ((int) ((layoutParams2.weight * ((float) Math.max(0, i20))) / f4)), 1073741824), i7);
                                    i28++;
                                    i27 = i5;
                                    i26 = 8;
                                }
                            }
                        } else if (((RelativeLayout.LayoutParams) layoutParams2).width < 0 && (i6 > i27 || layoutParams2.weight > 0.0f)) {
                            if (z) {
                                int i31 = ((RelativeLayout.LayoutParams) layoutParams2).height;
                                if (i31 == -2) {
                                    i9 = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
                                    i8 = 1073741824;
                                } else if (i31 == -1) {
                                    i8 = 1073741824;
                                    i9 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                                } else {
                                    i8 = 1073741824;
                                    i9 = View.MeasureSpec.makeMeasureSpec(i31, 1073741824);
                                }
                            } else {
                                i8 = 1073741824;
                                i9 = View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824);
                            }
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i27, i8), i9);
                        }
                    }
                }
                i5 = i27;
                i28++;
                i27 = i5;
                i26 = 8;
            }
        }
        setMeasuredDimension(size, getPaddingBottom() + getPaddingTop() + i4);
        this.mCanSlide = z4;
        if (this.mDragHelper.getViewDragState() != 0 && !z4) {
            this.mDragHelper.abort();
        }
    }

    public void onPanelSlide(int i) {
        int i2;
        int i3;
        boolean isLayoutRtlSupport = isLayoutRtlSupport();
        View view = this.mSlideableView;
        if (view != null) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (isLayoutRtlSupport) {
                i2 = getPaddingRight();
            } else {
                i2 = getPaddingLeft();
            }
            if (isLayoutRtlSupport) {
                i3 = ((RelativeLayout.LayoutParams) layoutParams).rightMargin;
            } else {
                i3 = ((RelativeLayout.LayoutParams) layoutParams).leftMargin;
            }
            this.mSlideOffset = ((float) (i - (i2 + i3))) / ((float) this.mSlideRange);
            dispatchOnPanelSlide(this.mSlideableView);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        boolean z = this.mDefaultShow;
        boolean z2 = savedState.isDefalutOpen;
        if (z == z2) {
            if (savedState.isOpen) {
                this.mFirstAttach = true;
                openPane();
            } else {
                closePane();
            }
            this.mPreservedOpenState = savedState.isOpen;
            this.mState = savedState.state;
        } else if (!z2) {
            this.mFirstAttach = true;
            openPane();
            this.mPreservedOpenState = true;
            this.mState = 0;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        boolean z;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (isSlideable()) {
            z = isOpen();
        } else {
            z = this.mPreservedOpenState;
        }
        savedState.isOpen = z;
        savedState.isDefalutOpen = this.mDefaultShow;
        savedState.state = this.mState;
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            this.mFirstLayout = true;
        }
    }

    public void reMeasureContentView() {
        if (getChildAt(1) != null) {
            ViewGroup.LayoutParams layoutParams = getChildAt(1).getLayoutParams();
            if (this.mIsCover) {
                layoutParams.width = getWidth();
            } else {
                float width = ((float) getWidth()) - this.mFirstViewWidth;
                layoutParams.width = (int) f8d.a(this.mSlideOffset, 1.0f, this.mSlideDistance, width);
            }
            getChildAt(1).setLayoutParams(layoutParams);
            getChildAt(1).requestLayout();
        }
    }

    @Override // android.view.ViewParent, android.view.ViewGroup
    public void requestChildFocus(View view, View view2) {
        boolean z;
        super.requestChildFocus(view, view2);
        if (!isInTouchMode() && !this.mCanSlide) {
            if (view == this.mSlideableView) {
                z = true;
            } else {
                z = false;
            }
            this.mPreservedOpenState = z;
        }
    }

    public void setAllChildrenVisible() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    public void setAlwaysShowMask(boolean z) {
        this.mAlwaysShow = z;
        invalidate();
    }

    public void setCoverStyle(boolean z) {
        this.mIsCover = z;
    }

    public void setCreateIcon(boolean z) {
        this.mCreateIcon = z;
    }

    public void setDefaultShowPane(Boolean bool) {
        this.mDefaultShow = bool.booleanValue();
        if (!bool.booleanValue()) {
            if (getChildCount() > 0) {
                getChildAt(0).setVisibility(8);
                ViewGroup.LayoutParams layoutParams = getChildAt(1).getLayoutParams();
                if (this.mIsCover) {
                    layoutParams.width = getWidth();
                } else {
                    float width = ((float) getWidth()) - this.mFirstViewWidth;
                    layoutParams.width = (int) f8d.a(this.mSlideOffset, 1.0f, this.mSlideDistance, width);
                }
            }
            setIconViewVisible(8);
        } else if (getChildCount() > 0) {
            getChildAt(0).setVisibility(0);
            ViewGroup.LayoutParams layoutParams2 = getChildAt(1).getLayoutParams();
            if (this.mIsCover) {
                layoutParams2.width = getWidth();
            } else {
                float width2 = ((float) getWidth()) - this.mFirstViewWidth;
                layoutParams2.width = (int) f8d.a(this.mSlideOffset, 1.0f, this.mSlideDistance, width2);
            }
            if (this.mIconButton == null) {
                createIconView();
            } else {
                setIconViewVisible(0);
            }
        }
    }

    public void setFirstViewWidth(int i) {
        this.mFirstViewWidth = (float) i;
    }

    public void setIconViewVisible(int i) {
        ImageButton imageButton = this.mIconButton;
        if (imageButton != null) {
            imageButton.setVisibility(i);
        }
    }

    public void setLifeCycleObserverListener(@Nullable PanelSlideListener panelSlideListener) {
        this.mLifeCycleObserverListener = panelSlideListener;
    }

    public void setOnMaskClickListener(PanelMaskListener panelMaskListener) {
        this.mPanelMaskListener = panelMaskListener;
    }

    public void setPanelSlideListener(@Nullable PanelSlideListener panelSlideListener) {
        this.mPanelSlideListener = panelSlideListener;
    }

    public void setSlideDistance(float f) {
        this.mSlideDistance = f;
    }

    public void setTouchContentEnable(boolean z) {
        this.mIsTouchEnabled = z;
    }

    @SuppressLint({"Recycle"})
    public boolean smoothSlideTo(final float f, int i) {
        if (!this.mCanSlide) {
            return false;
        }
        this.mSlideAnimator.cancel();
        this.mSlideAnimator.removeAllUpdateListeners();
        if (f == 0.0f) {
            this.mSlideAnimator.setCurrentFraction(1.0f - this.mSlideOffset);
        } else {
            this.mSlideAnimator.setCurrentFraction(this.mSlideOffset);
        }
        this.mSlideAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.sidepane.COUISidePaneLayout.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i2;
                float f2;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (f == 1.0f) {
                    i2 = (int) (COUISidePaneLayout.this.mFirstViewWidth * animatedFraction);
                } else {
                    i2 = (int) ((1.0f - animatedFraction) * COUISidePaneLayout.this.mFirstViewWidth);
                }
                if (COUISidePaneLayout.this.mState == 1) {
                    f2 = 1.0f - valueAnimator.getAnimatedFraction();
                } else {
                    f2 = valueAnimator.getAnimatedFraction();
                }
                COUISidePaneLayout cOUISidePaneLayout = COUISidePaneLayout.this;
                if (cOUISidePaneLayout.mSlideableView != null) {
                    if (cOUISidePaneLayout.mPanelSlideListener != null) {
                        COUISidePaneLayout.this.mPanelSlideListener.onPanelSlide(COUISidePaneLayout.this.mSlideableView, f2);
                    }
                    if (COUISidePaneLayout.this.mLifeCycleObserverListener != null) {
                        COUISidePaneLayout.this.mLifeCycleObserverListener.onPanelSlide(COUISidePaneLayout.this.mSlideableView, f2);
                    }
                }
                COUISidePaneLayout.this.onPanelSlide(i2);
            }
        });
        this.mSlideAnimator.start();
        setAllChildrenVisible();
        ViewCompat.postInvalidateOnAnimation(this);
        return true;
    }

    public void updateLayoutParams() {
        updateChildSize();
    }

    public void updateObscuredViewsVisibility(View view) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        int i8;
        int i9;
        View view2 = view;
        boolean isLayoutRtlSupport = isLayoutRtlSupport();
        if (isLayoutRtlSupport) {
            i = getWidth() - getPaddingRight();
        } else {
            i = getPaddingLeft();
        }
        if (isLayoutRtlSupport) {
            i2 = getPaddingLeft();
        } else {
            i2 = getWidth() - getPaddingRight();
        }
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !viewIsOpaque(view)) {
            i6 = 0;
            i5 = 0;
            i4 = 0;
            i3 = 0;
        } else {
            i6 = view.getLeft();
            i5 = view.getRight();
            i4 = view.getTop();
            i3 = view.getBottom();
        }
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt != view2) {
                if (childAt.getVisibility() == 8) {
                    z = isLayoutRtlSupport;
                } else {
                    if (isLayoutRtlSupport) {
                        i7 = i2;
                    } else {
                        i7 = i;
                    }
                    int max = Math.max(i7, childAt.getLeft());
                    int max2 = Math.max(paddingTop, childAt.getTop());
                    z = isLayoutRtlSupport;
                    if (isLayoutRtlSupport) {
                        i8 = i;
                    } else {
                        i8 = i2;
                    }
                    int min = Math.min(i8, childAt.getRight());
                    int min2 = Math.min(height, childAt.getBottom());
                    if (max < i6 || max2 < i4 || min > i5 || min2 > i3) {
                        i9 = 0;
                    } else {
                        i9 = 4;
                    }
                    childAt.setVisibility(i9);
                }
                i10++;
                view2 = view;
                isLayoutRtlSupport = z;
            } else {
                return;
            }
        }
    }

    /* loaded from: classes5.dex */
    public static class LayoutParams extends RelativeLayout.LayoutParams {
        private static final int[] ATTRS = {16843137};
        Paint dimPaint;
        boolean dimWhenOffset;
        boolean slideable;
        public float weight;

        public LayoutParams() {
            super(-1, -1);
            this.weight = 0.0f;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.weight = 0.0f;
        }

        public LayoutParams(@NonNull ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.weight = 0.0f;
        }

        public LayoutParams(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.weight = 0.0f;
        }

        public LayoutParams(@NonNull LayoutParams layoutParams) {
            super((RelativeLayout.LayoutParams) layoutParams);
            this.weight = 0.0f;
            this.weight = layoutParams.weight;
        }

        public LayoutParams(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            this.weight = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ATTRS);
            this.weight = obtainStyledAttributes.getFloat(0, 0.0f);
            obtainStyledAttributes.recycle();
        }
    }

    public COUISidePaneLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    public COUISidePaneLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mDefaultShow = true;
        this.mCreateIcon = true;
        this.mFirstLayout = true;
        this.mFirstAttach = false;
        this.mAlwaysShow = false;
        this.mIsTouchEnabled = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISidePaneLayout, i, 0);
        float f = context.getResources().getDisplayMetrics().density;
        this.mOverhangSize = (int) ((32.0f * f) + 0.5f);
        int i2 = R$styleable.COUISidePaneLayout_firstPaneWidth;
        Resources resources = getResources();
        int i3 = R$dimen.coui_sliding_pane_width;
        this.mFirstViewWidth = obtainStyledAttributes.getDimension(i2, (float) resources.getDimensionPixelOffset(i3));
        float dimension = obtainStyledAttributes.getDimension(R$styleable.COUISidePaneLayout_expandPaneWidth, (float) getResources().getDimensionPixelOffset(i3));
        this.mSlideViewWidth = dimension;
        this.mIsCover = obtainStyledAttributes.getBoolean(R$styleable.COUISidePaneLayout_coverStyle, false);
        this.mSlideDistance = dimension;
        this.mScrimPaint = new Paint();
        this.mState = 0;
        setWillNotDraw(false);
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegate());
        ViewCompat.setImportantForAccessibility(this, 1);
        ViewDragHelper create = ViewDragHelper.create(this, 0.5f, new DragHelperCallback());
        this.mDragHelper = create;
        create.setMinVelocity(f * 400.0f);
        initAnimator();
        obtainStyledAttributes.recycle();
    }

    public boolean closePane() {
        this.mTranlateAnimator.cancel();
        this.mState = 1;
        this.mFirstAttach = false;
        this.mTranlateAnimator.setCurrentFraction(1.0f - this.mSlideOffset);
        this.mTranlateAnimator.start();
        PanelSlideListener panelSlideListener = this.mPanelSlideListener;
        if (panelSlideListener != null) {
            panelSlideListener.onPanelAnimStart(1);
        }
        PanelSlideListener panelSlideListener2 = this.mLifeCycleObserverListener;
        if (panelSlideListener2 != null) {
            panelSlideListener2.onPanelAnimStart(1);
        }
        return closePane(this.mSlideableView, 0);
    }

    public boolean openPane() {
        this.mTranlateAnimator.cancel();
        this.mState = 0;
        this.mTranlateAnimator.setCurrentFraction(this.mSlideOffset);
        this.mTranlateAnimator.start();
        PanelSlideListener panelSlideListener = this.mPanelSlideListener;
        if (panelSlideListener != null) {
            panelSlideListener.onPanelAnimStart(0);
        }
        PanelSlideListener panelSlideListener2 = this.mLifeCycleObserverListener;
        if (panelSlideListener2 != null) {
            panelSlideListener2.onPanelAnimStart(0);
        }
        return openPane(this.mSlideableView, 0);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public RelativeLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }
}
