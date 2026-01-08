package com.coui.appcompat.poplist;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.AbsListView;
import androidx.annotation.NonNull;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.list.COUIForegroundListView;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.scrollbar.COUIScrollBar;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.support.poplist.R$dimen;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public class COUITouchListView extends COUIForegroundListView implements COUIScrollBar.COUIScrollable {
    public static final int ACTION_IS_FROM_TOUCH_LISTVIEW = -1;
    private static final int CAN_SCROLL_DOWN = 1;
    private static final int CAN_SCROLL_UP = -1;
    private static final boolean COUI_DEBUG;
    private static final String TAG = "COUITouchListView";
    private boolean mAllowDispatchEvent;
    private boolean mAllowScroll;
    private COUIScrollBar mCOUIScrollBar;
    private Rect mChildRectTemp;
    private DividerAnimationController mDividerAnimationController;
    private View mDownView;
    private int mDownY;
    private boolean mInTalkbackMode;
    private boolean mIsDynamicSelection;
    private boolean mIsNeedVibrate;
    private List<Integer> mItemHeightMap;
    private int mLastMotion;
    private int mLastTouchTarget;
    private Rect mParentRectTemp;
    private int mScrollY;
    private int mScrollbarVerticalPadding;
    private int mTotalHeight;

    /* loaded from: classes5.dex */
    public class DividerAnimationController {
        private static final float DIVIDER_ANIMATION_RATIO = 0.0f;
        private static final float DIVIDER_ANIMATION_RESPONSE = 0.25f;
        private static final float DIVIDER_DEFAULT_ALPHA = 1.0f;
        private static final int MOVE_FLAG_DOWN = 2;
        private static final int MOVE_FLAG_OUT = 0;
        private static final int MOVE_FLAG_UP = -2;
        private Map<View, COUISpringAnimation> mDividerAnimations;
        private boolean mNoNeedDoDividerAnimation;
        private int mScrollState;

        private DividerAnimationController() {
            this.mScrollState = 0;
            this.mDividerAnimations = new HashMap();
            this.mNoNeedDoDividerAnimation = false;
        }

        /* access modifiers changed from: private */
        public void dividerAnim(boolean z, int i) {
            float f;
            if (COUITouchListView.this.mLastTouchTarget != -1) {
                COUITouchListView cOUITouchListView = COUITouchListView.this;
                if (COUITouchListView.this.canSelect(cOUITouchListView.getChildAt(cOUITouchListView.mLastTouchTarget - COUITouchListView.this.getFirstVisiblePosition()))) {
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    if (COUITouchListView.this.mLastTouchTarget > 0 && (!z || i != -2)) {
                        startDividerAnimation((COUITouchListView.this.mLastTouchTarget - 1) - COUITouchListView.this.getFirstVisiblePosition(), f);
                    }
                    if (COUITouchListView.this.mLastTouchTarget >= COUITouchListView.this.getCount() - 1) {
                        return;
                    }
                    if (!z || i != 2) {
                        startDividerAnimation((COUITouchListView.this.mLastTouchTarget + 1) - COUITouchListView.this.getFirstVisiblePosition(), f);
                    }
                }
            }
        }

        /* access modifiers changed from: private */
        public void dividerAnimOut() {
            dividerAnim(false, 0);
        }

        private COUISpringAnimation getOrCreateDividerAnimation(final View view) {
            COUISpringAnimation cOUISpringAnimation = this.mDividerAnimations.get(view);
            if (cOUISpringAnimation != null) {
                return cOUISpringAnimation;
            }
            COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(new FloatValueHolder());
            COUISpringForce cOUISpringForce = new COUISpringForce();
            cOUISpringForce.setBounce(0.0f);
            cOUISpringForce.setResponse(0.25f);
            cOUISpringAnimation2.setSpring(cOUISpringForce);
            cOUISpringAnimation2.setMinimumVisibleChange(0.002f);
            cOUISpringAnimation2.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.coui.appcompat.poplist.COUITouchListView.DividerAnimationController.1
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
                public void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                    view.setAlpha(f);
                }
            });
            cOUISpringAnimation2.setStartValue(1.0f);
            this.mDividerAnimations.put(view, cOUISpringAnimation2);
            return cOUISpringAnimation2;
        }

        /* access modifiers changed from: private */
        public void onScrollStateChanged(int i) {
            if (this.mScrollState != i) {
                if ((i == 1 || i == 2) && !COUITouchListView.this.mIsDynamicSelection) {
                    resetDividerAnimation();
                    this.mNoNeedDoDividerAnimation = true;
                } else {
                    this.mNoNeedDoDividerAnimation = false;
                }
                this.mScrollState = i;
            }
        }

        /* access modifiers changed from: private */
        public void release() {
            Iterator<Map.Entry<View, COUISpringAnimation>> it = this.mDividerAnimations.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().cancel();
                it.remove();
            }
        }

        private void resetDividerAnimation() {
            for (Map.Entry<View, COUISpringAnimation> entry : this.mDividerAnimations.entrySet()) {
                COUISpringAnimation value = entry.getValue();
                if (value.isRunning()) {
                    value.cancelComplete();
                    entry.getKey().setAlpha(1.0f);
                }
            }
        }

        private void startDividerAnimation(int i, float f) {
            View childAt = COUITouchListView.this.getChildAt(i);
            if (childAt != null && !this.mNoNeedDoDividerAnimation && childAt.getAlpha() != f && COUITouchListView.this.getAdapter().getItemViewType(COUITouchListView.this.getFirstVisiblePosition() + i) != 2) {
                getOrCreateDividerAnimation(childAt).animateToFinalPosition(f);
            }
        }
    }

    static {
        boolean z;
        if (COUILog.LOG_DEBUG || COUILog.isLoggable(TAG, 3)) {
            z = true;
        } else {
            z = false;
        }
        COUI_DEBUG = z;
    }

    public COUITouchListView(Context context) {
        this(context, null);
    }

    /* access modifiers changed from: private */
    public boolean canSelect(View view) {
        if (view == null || !(view.getBackground() instanceof COUIMaskEffectDrawable) || !view.isEnabled()) {
            return false;
        }
        return true;
    }

    private boolean cancelLastItemSelect(MotionEvent motionEvent, int i) {
        View childAt = getChildAt(this.mLastTouchTarget - getFirstVisiblePosition());
        if (canSelect(childAt)) {
            dispatchTargetEvent(childAt, motionEvent, 3);
            ((COUIMaskEffectDrawable) childAt.getBackground()).setTouchSelectExited();
            this.mDividerAnimationController.dividerAnim(true, i);
        }
        this.mLastTouchTarget = -1;
        return true;
    }

    private void createCOUIScrollDelegate() {
        this.mCOUIScrollBar = new COUIScrollBar.Builder(this).marginTop(this.mScrollbarVerticalPadding).marginBottom(this.mScrollbarVerticalPadding).build();
    }

    private void dispatchTargetEvent(View view, MotionEvent motionEvent, int i) {
        this.mChildRectTemp = new Rect();
        this.mParentRectTemp = new Rect();
        getChildVisibleRect(view, this.mChildRectTemp, null);
        getLocalVisibleRect(this.mParentRectTemp);
        Rect rect = this.mChildRectTemp;
        int i2 = rect.left;
        Rect rect2 = this.mParentRectTemp;
        int i3 = i2 - rect2.left;
        int i4 = rect.top - rect2.top;
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setSource(-1);
        obtain.setLocation((float) (((int) motionEvent.getX()) - i3), (float) (((int) motionEvent.getY()) - i4));
        obtain.setAction(i);
        view.dispatchTouchEvent(obtain);
    }

    private void performHapticFeedback() {
        if (this.mIsNeedVibrate) {
            performHapticFeedback(302);
        }
    }

    public void allowDispatchEvent(boolean z) {
        this.mAllowDispatchEvent = z;
    }

    public void allowScroll(boolean z) {
        this.mAllowScroll = z;
    }

    @Override // android.view.View
    public boolean awakenScrollBars() {
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null) {
            return cOUIScrollBar.awakenScrollBars(2000);
        }
        return super.awakenScrollBars();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null) {
            cOUIScrollBar.dispatchDrawOver(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (!this.mAllowDispatchEvent) {
            return false;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View childAt;
        int i;
        if (!this.mAllowDispatchEvent) {
            return false;
        }
        if (!this.mAllowScroll && motionEvent.getActionMasked() == 2) {
            return true;
        }
        if (canScrollVertically(1) || canScrollVertically(-1)) {
            this.mIsDynamicSelection = false;
        } else {
            this.mIsDynamicSelection = true;
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (COUI_DEBUG) {
            Log.d(TAG, "dispatchTouchEvent actionMasked:" + MotionEvent.actionToString(actionMasked) + ",actionIndex:" + actionIndex + ",getPointerCount:" + motionEvent.getPointerCount());
        }
        if (actionMasked == 0) {
            this.mDownY = y;
            this.mInTalkbackMode = COUIAccessibilityUtil.isTalkbackEnabled(getContext());
            int pointToPosition = pointToPosition(x, y);
            this.mLastTouchTarget = pointToPosition;
            View childAt2 = getChildAt(pointToPosition - getFirstVisiblePosition());
            this.mDownView = childAt2;
            if (canSelect(childAt2)) {
                this.mDividerAnimationController.dividerAnimOut();
                ((COUIMaskEffectDrawable) this.mDownView.getBackground()).setTouchEntered();
            }
        } else if (actionMasked == 1) {
            int i2 = this.mLastTouchTarget;
            if ((i2 == -1 || this.mInTalkbackMode) && this.mLastMotion != 0) {
                this.mDividerAnimationController.dividerAnim(true, 0);
                this.mLastTouchTarget = -1;
            } else {
                View childAt3 = getChildAt(i2 - getFirstVisiblePosition());
                if (childAt3 != null) {
                    COUILog.d(TAG, "target = " + childAt3 + " lastTouchTarget = " + this.mLastTouchTarget + " item id at position = " + this.mLastTouchTarget);
                    int i3 = this.mLastTouchTarget;
                    performItemClick(childAt3, i3, getItemIdAtPosition(i3));
                    dispatchTargetEvent(childAt3, motionEvent, 1);
                }
                this.mDividerAnimationController.dividerAnim(true, 0);
                this.mLastTouchTarget = -1;
                this.mLastMotion = actionMasked;
                return false;
            }
        } else if (actionMasked == 2) {
            if (this.mLastTouchTarget != -1 && !this.mIsDynamicSelection && Math.abs(y - this.mDownY) > ViewConfiguration.get(getContext()).getScaledTouchSlop() && canSelect(this.mDownView)) {
                ((COUIMaskEffectDrawable) this.mDownView.getBackground()).setTouchExited();
                this.mDividerAnimationController.dividerAnim(true, 0);
                this.mLastTouchTarget = -1;
            }
            int pointToPosition2 = pointToPosition(x, y);
            if (pointToPosition2 == -1 || motionEvent.getPointerCount() > 1 || this.mInTalkbackMode) {
                this.mLastMotion = actionMasked;
                return cancelLastItemSelect(motionEvent, 0);
            } else if (pointToPosition2 != this.mLastTouchTarget && DefaultAdapter.isDataIndex(pointToPosition2) && this.mIsDynamicSelection && (childAt = getChildAt(pointToPosition2 - getFirstVisiblePosition())) != null) {
                if (canSelect(childAt)) {
                    i = pointToPosition2 - this.mLastTouchTarget;
                } else {
                    i = 0;
                }
                cancelLastItemSelect(motionEvent, i);
                if (canSelect(childAt)) {
                    dispatchTargetEvent(childAt, motionEvent, 0);
                    ((COUIMaskEffectDrawable) childAt.getBackground()).setTouchSelectEntered();
                    performHapticFeedback();
                    this.mLastTouchTarget = pointToPosition2;
                    this.mDividerAnimationController.dividerAnimOut();
                }
            }
        } else if (actionMasked == 3) {
            cancelLastItemSelect(motionEvent, 0);
        } else if (actionMasked == 5) {
            this.mLastMotion = actionMasked;
            return cancelLastItemSelect(motionEvent, 0);
        }
        this.mLastMotion = actionMasked;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public COUIScrollBar getCOUIScrollDelegate() {
        return this.mCOUIScrollBar;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null) {
            cOUIScrollBar.onAttachedToWindow();
        } else {
            createCOUIScrollDelegate();
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View, android.widget.AdapterView
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null) {
            cOUIScrollBar.release();
            this.mCOUIScrollBar = null;
        }
        this.mDividerAnimationController.release();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null && cOUIScrollBar.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        if (this.mIsDynamicSelection) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar == null || !cOUIScrollBar.onTouchEvent(motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null) {
            cOUIScrollBar.onVisibilityChanged(view, i);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        COUIScrollBar cOUIScrollBar = this.mCOUIScrollBar;
        if (cOUIScrollBar != null) {
            cOUIScrollBar.onWindowVisibilityChanged(i);
        }
    }

    public void setIsNeedVibrate(boolean z) {
        this.mIsNeedVibrate = z;
    }

    public void setItemHeightMap(List<Integer> list, int i) {
        this.mItemHeightMap = list;
        this.mTotalHeight = i;
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public void setNewCOUIScrollDelegate(COUIScrollBar cOUIScrollBar) {
        if (cOUIScrollBar != null) {
            this.mCOUIScrollBar = cOUIScrollBar;
            cOUIScrollBar.onAttachedToWindow();
            return;
        }
        throw new IllegalArgumentException("setNewFastScrollDelegate must NOT be NULL.");
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public int superComputeVerticalScrollExtent() {
        return getHeight();
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public int superComputeVerticalScrollOffset() {
        return this.mScrollY;
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public int superComputeVerticalScrollRange() {
        return this.mTotalHeight;
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public void superOnTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
    }

    public COUITouchListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUITouchListView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public COUITouchListView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mAllowDispatchEvent = true;
        this.mAllowScroll = true;
        this.mIsNeedVibrate = true;
        this.mIsDynamicSelection = true;
        this.mTotalHeight = 0;
        this.mScrollY = 0;
        this.mLastMotion = -1;
        setVerticalFadingEdgeEnabled(true);
        setFadingEdgeLength(context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_fade_edge_length));
        this.mScrollbarVerticalPadding = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_scrollbar_vertical_padding);
        this.mDividerAnimationController = new DividerAnimationController();
        setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.coui.appcompat.poplist.COUITouchListView.1
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i3, int i4, int i5) {
                if (COUITouchListView.this.mItemHeightMap != null) {
                    int intValue = ((Integer) COUITouchListView.this.mItemHeightMap.get(i3)).intValue();
                    View childAt = absListView.getChildAt(0);
                    if (childAt != null) {
                        intValue = (intValue - childAt.getHeight()) - childAt.getTop();
                    }
                    COUITouchListView.this.mScrollY = intValue;
                }
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i3) {
                COUITouchListView.this.mDividerAnimationController.onScrollStateChanged(i3);
            }
        });
        createCOUIScrollDelegate();
        setDefaultFocusHighlightEnabled(false);
    }

    @Override // com.coui.appcompat.scrollbar.COUIScrollBar.COUIScrollable
    public View getCOUIScrollableView() {
        return this;
    }
}
