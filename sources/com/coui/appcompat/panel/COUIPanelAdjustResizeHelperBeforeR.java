package com.coui.appcompat.panel;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.core.view.ScrollingView;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.buttonBar.COUIButtonBarLayout;
import com.coui.appcompat.uiutil.UIUtil;
import com.support.appcompat.R$id;
import com.support.panel.R$bool;
import java.lang.ref.WeakReference;

/* loaded from: classes5.dex */
public class COUIPanelAdjustResizeHelperBeforeR extends COUIAbsPanelAdjustResizeHelper {
    private static final float DISMISS_HEIGHT_ANIM_DURATION_COEFFICIENT = 50.0f;
    private static final float DISMISS_HEIGHT_ANIM_DURATION_INITIAL_VALUE = 200.0f;
    private static final int IME_ADJUST = 1;
    private static final int IME_HIDE = 2;
    private static final int IME_SHOW = 0;
    private static final float SHOW_HEIGHT_ANIM_DURATION_COEFFICIENT = 120.0f;
    private static final float SHOW_HEIGHT_ANIM_DURATION_INITIAL_VALUE = 300.0f;
    private ValueAnimator mBottomButtonBarAnim;
    private int mMarginBottomValue;
    private ValueAnimator mPaddingBottomAnim;
    private WeakReference<View> mPaddingBottomAnimView;
    private int mPaddingBottomOffset;
    private float mTranslateOffset;
    private static final Interpolator SHOW_HEIGHT_ANIM_INTERPOLATOR = new COUIInEaseInterpolator();
    private static final Interpolator DISMISS_HEIGHT_ANIM_INTERPOLATOR = new LinearInterpolator();
    private int mWindowType = 2;
    private int mAdjustResizeType = 2;
    private int mAdjustKeyboardStartHeight = 0;
    private int mAdjustKeyboardHeight = 0;
    private int mAdjustKeyboardOffset = 0;
    private int mFocusViewRawY = 0;
    private boolean mIsIgnoreHideKeyboardAnim = true;
    private boolean mIsKeyboardShow = false;
    private boolean mIsFocusViewDisplayInVerticalScrolledView = false;
    private View mFocusVerticalScrolledView = null;

    private void adjustResizeBeforeR(ViewGroup viewGroup, boolean z, int i) {
        updateAdjustKeyboardType(z);
        updateAdjustKeyboardData(viewGroup, i);
        updateAdjustKeyboardOffset(viewGroup, Boolean.valueOf(z));
        doAdjustKeyboardAnim(viewGroup, z);
        this.mIsIgnoreHideKeyboardAnim = false;
    }

    private void doAdjustKeyboardAnim(ViewGroup viewGroup, boolean z) {
        float f;
        float f2;
        if (viewGroup != null && this.mPaddingBottomAnimView != null) {
            if (viewGroup instanceof COUIPanelContentLayout) {
                COUIPanelContentLayout cOUIPanelContentLayout = (COUIPanelContentLayout) viewGroup;
                int maxHeight = cOUIPanelContentLayout.getMaxHeight();
                if (z) {
                    f2 = Math.abs((((float) this.mAdjustKeyboardOffset) * 120.0f) / ((float) maxHeight)) + SHOW_HEIGHT_ANIM_DURATION_INITIAL_VALUE;
                } else {
                    f2 = Math.abs((((float) this.mAdjustKeyboardOffset) * 50.0f) / ((float) maxHeight)) + 200.0f;
                }
                long j = (long) f2;
                doPaddingBottomAnim(this.mPaddingBottomAnimView.get(), this.mPaddingBottomOffset, j);
                doBottomButtonTranslateAnim(cOUIPanelContentLayout, this.mTranslateOffset, j);
                return;
            }
            int screenHeightRealSize = UIUtil.getScreenHeightRealSize(viewGroup.getContext());
            if (z) {
                f = Math.abs((((float) this.mAdjustKeyboardOffset) * 120.0f) / ((float) screenHeightRealSize)) + SHOW_HEIGHT_ANIM_DURATION_INITIAL_VALUE;
            } else {
                f = Math.abs((((float) this.mAdjustKeyboardOffset) * 50.0f) / ((float) screenHeightRealSize)) + 200.0f;
            }
            doMarginBottomAnim(viewGroup, this.mMarginBottomValue, (long) f);
        }
    }

    private void doBottomButtonTranslateAnim(final COUIPanelContentLayout cOUIPanelContentLayout, float f, long j) {
        if (f != 0.0f && cOUIPanelContentLayout != null && cOUIPanelContentLayout.getBtnBarLayout() != null) {
            float translationY = cOUIPanelContentLayout.getBtnBarLayout().getTranslationY();
            final float min = Math.min(0.0f, f + translationY);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, min);
            this.mBottomButtonBarAnim = ofFloat;
            ofFloat.setDuration(j);
            if (translationY < min) {
                this.mBottomButtonBarAnim.setInterpolator(SHOW_HEIGHT_ANIM_INTERPOLATOR);
            } else {
                this.mBottomButtonBarAnim.setInterpolator(DISMISS_HEIGHT_ANIM_INTERPOLATOR);
            }
            this.mBottomButtonBarAnim.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIPanelAdjustResizeHelperBeforeR.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    cOUIPanelContentLayout.getBtnBarLayout().setTranslationY(min);
                    cOUIPanelContentLayout.getDivider().setTranslationY(min);
                }
            });
            this.mBottomButtonBarAnim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.COUIPanelAdjustResizeHelperBeforeR.4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (cOUIPanelContentLayout.isAttachedToWindow()) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        cOUIPanelContentLayout.getBtnBarLayout().setTranslationY(floatValue);
                        cOUIPanelContentLayout.getDivider().setTranslationY(floatValue);
                    }
                }
            });
            this.mBottomButtonBarAnim.start();
        }
    }

    private void doMarginBottomAnim(final View view, int i, long j) {
        if (i != 0 && view != null) {
            int max = Math.max(0, COUIViewMarginUtil.getMargin(view, 3));
            final int max2 = Math.max(0, i + max);
            ValueAnimator ofInt = ValueAnimator.ofInt(max, max2);
            ofInt.setDuration(j);
            if (max < max2) {
                ofInt.setInterpolator(SHOW_HEIGHT_ANIM_INTERPOLATOR);
            } else {
                ofInt.setInterpolator(DISMISS_HEIGHT_ANIM_INTERPOLATOR);
            }
            ofInt.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIPanelAdjustResizeHelperBeforeR.5
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    COUIViewMarginUtil.setMargin(view, max2, 3);
                }
            });
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.COUIPanelAdjustResizeHelperBeforeR.6
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (view.isAttachedToWindow()) {
                        COUIViewMarginUtil.setMargin(view, ((Integer) valueAnimator.getAnimatedValue()).intValue(), 3);
                    }
                }
            });
            ofInt.start();
        }
    }

    private void doPaddingBottomAnim(final View view, int i, long j) {
        if (i != 0 && view != null) {
            final int paddingLeft = view.getPaddingLeft();
            final int paddingRight = view.getPaddingRight();
            final int paddingTop = view.getPaddingTop();
            int max = Math.max(0, view.getPaddingBottom());
            final int max2 = Math.max(0, i + max);
            ValueAnimator ofInt = ValueAnimator.ofInt(max, max2);
            this.mPaddingBottomAnim = ofInt;
            ofInt.setDuration(j);
            if (max < max2) {
                this.mPaddingBottomAnim.setInterpolator(SHOW_HEIGHT_ANIM_INTERPOLATOR);
            } else {
                this.mPaddingBottomAnim.setInterpolator(DISMISS_HEIGHT_ANIM_INTERPOLATOR);
            }
            this.mPaddingBottomAnim.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIPanelAdjustResizeHelperBeforeR.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    view.setPadding(paddingLeft, paddingTop, paddingRight, max2);
                }
            });
            this.mPaddingBottomAnim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.COUIPanelAdjustResizeHelperBeforeR.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (view.isAttachedToWindow()) {
                        view.setPadding(paddingLeft, paddingTop, paddingRight, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                    }
                }
            });
            this.mPaddingBottomAnim.start();
        }
    }

    private void findFocusView(ViewGroup viewGroup) {
        View findFocus;
        if (viewGroup != null && (findFocus = viewGroup.findFocus()) != null) {
            this.mFocusViewRawY = 0;
            this.mIsFocusViewDisplayInVerticalScrolledView = false;
            this.mFocusVerticalScrolledView = null;
            if (isScrollable(findFocus)) {
                this.mIsFocusViewDisplayInVerticalScrolledView = true;
                this.mFocusVerticalScrolledView = findFocus;
            }
            this.mFocusViewRawY = COUIViewMarginUtil.getMargin(findFocus, 3) + findFocus.getTop() + getMeasureHeight(findFocus);
            View view = (View) findFocus.getParent();
            while (view != null && view != viewGroup.getParent()) {
                if (isScrollable(view)) {
                    this.mIsFocusViewDisplayInVerticalScrolledView = true;
                    this.mFocusVerticalScrolledView = view;
                }
                this.mFocusViewRawY = view.getTop() + this.mFocusViewRawY;
                view = (View) view.getParent();
            }
        }
    }

    private int getKeyboardHeightBeforeR(int i, int i2) {
        if (this.mWindowType == 2038) {
            return i;
        }
        return i - i2;
    }

    private int getMeasureHeight(View view) {
        if (view == null || view.getVisibility() == 8) {
            return 0;
        }
        int measuredHeight = view.getMeasuredHeight();
        if (measuredHeight != 0) {
            return measuredHeight;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredHeight();
    }

    private boolean isScrollable(@NonNull View view) {
        if ((view instanceof ScrollView) || (view instanceof AbsListView) || (view instanceof ScrollingView)) {
            return true;
        }
        return false;
    }

    private boolean updateAdjustKeyboardData(ViewGroup viewGroup, int i) {
        int i2;
        if (viewGroup == null) {
            return false;
        }
        releaseData();
        if (viewGroup instanceof COUIPanelContentLayout) {
            COUIPanelContentLayout cOUIPanelContentLayout = (COUIPanelContentLayout) viewGroup;
            int maxHeight = cOUIPanelContentLayout.getMaxHeight();
            if (cOUIPanelContentLayout.getLayoutAtMaxHeight()) {
                i2 = 1073741824;
            } else {
                i2 = Integer.MIN_VALUE;
            }
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(viewGroup.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(maxHeight, i2));
            findFocusView(viewGroup);
        }
        int measuredHeight = viewGroup.getMeasuredHeight();
        this.mAdjustKeyboardStartHeight = measuredHeight;
        int i3 = this.mAdjustResizeType;
        if (i3 == 0) {
            this.mAdjustKeyboardHeight = i;
            this.mAdjustKeyboardOffset = i;
        } else if (i3 == 1) {
            this.mAdjustKeyboardStartHeight = measuredHeight - i;
            this.mAdjustKeyboardOffset = i - this.mAdjustKeyboardHeight;
            this.mAdjustKeyboardHeight = i;
        } else if (i3 == 2 && !this.mIsIgnoreHideKeyboardAnim) {
            this.mAdjustKeyboardHeight = i;
            this.mAdjustKeyboardOffset = i;
        }
        return true;
    }

    private void updateAdjustKeyboardOffset(ViewGroup viewGroup, Boolean bool) {
        this.mPaddingBottomAnimView = null;
        this.mPaddingBottomOffset = 0;
        this.mTranslateOffset = 0.0f;
        this.mMarginBottomValue = 0;
        if (viewGroup != null && this.mAdjustKeyboardOffset != 0) {
            if (viewGroup instanceof COUIPanelContentLayout) {
                updateOffsetInConstraintLayout((COUIPanelContentLayout) viewGroup, bool);
            } else {
                updateOffsetInNormalLayout(viewGroup, bool);
            }
        }
    }

    private void updateAdjustKeyboardType(boolean z) {
        this.mAdjustResizeType = 2;
        boolean z2 = this.mIsKeyboardShow;
        if (!z2 && z) {
            this.mAdjustResizeType = 0;
        } else if (z2 && z) {
            this.mAdjustResizeType = 1;
        }
        this.mIsKeyboardShow = z;
    }

    private void updateOffsetInConstraintLayout(COUIPanelContentLayout cOUIPanelContentLayout, Boolean bool) {
        int i;
        float f;
        int i2;
        int i3;
        float f2;
        if (this.mAdjustResizeType == 2) {
            i = -1;
        } else {
            i = 1;
        }
        int maxHeight = cOUIPanelContentLayout.getMaxHeight();
        int i4 = this.mAdjustKeyboardOffset * i;
        if (cOUIPanelContentLayout.getBtnBarLayout() != null) {
            f = cOUIPanelContentLayout.getBtnBarLayout().getTranslationY();
        } else {
            f = 0.0f;
        }
        this.mPaddingBottomAnimView = new WeakReference<>(cOUIPanelContentLayout);
        if ((!this.mIsFocusViewDisplayInVerticalScrolledView || maxHeight == 0) && (COUIPanelMultiWindowUtils.isPortrait(cOUIPanelContentLayout.getContext()) || f != 0.0f)) {
            int i5 = this.mAdjustKeyboardStartHeight - this.mFocusViewRawY;
            int paddingBottom = cOUIPanelContentLayout.getPaddingBottom();
            if (cOUIPanelContentLayout.getBtnBarLayout() != null) {
                i2 = cOUIPanelContentLayout.getBtnBarLayout().getHeight();
            } else {
                i2 = 0;
            }
            if (cOUIPanelContentLayout.getDivider() != null) {
                i3 = cOUIPanelContentLayout.getDivider().getHeight();
            } else {
                i3 = 0;
            }
            int i6 = this.mAdjustResizeType;
            if (i6 == 1) {
                i5 += this.mAdjustKeyboardHeight;
            } else if (i6 == 2) {
                i5 -= this.mAdjustKeyboardHeight;
            }
            int i7 = this.mAdjustKeyboardHeight;
            if (i5 < i7 + i2 + i3 || paddingBottom != 0) {
                int i8 = ((i7 + i2) + i3) - i5;
                int i9 = i * i8;
                this.mPaddingBottomOffset = Math.max(-paddingBottom, i9);
                if (this.mAdjustResizeType == 1) {
                    int max = Math.max(0, paddingBottom + i9);
                    int i10 = this.mAdjustKeyboardHeight;
                    this.mTranslateOffset = ((float) (-Math.min(i10, Math.max(-i10, i10 - max)))) - f;
                    return;
                }
                if (bool.booleanValue()) {
                    f2 = (float) (-(i4 - i8));
                } else {
                    f2 = -f;
                }
                this.mTranslateOffset = f2;
                return;
            }
            this.mTranslateOffset = (float) (-i4);
            return;
        }
        View view = this.mFocusVerticalScrolledView;
        if (view != null) {
            View view2 = (View) view.getParent();
            if (view2 != null) {
                this.mPaddingBottomAnimView = new WeakReference<>(view2);
            }
            this.mTranslateOffset = (float) (-i4);
        }
        this.mPaddingBottomOffset = i4;
    }

    private void updateOffsetInNormalLayout(ViewGroup viewGroup, Boolean bool) {
        int i;
        if (this.mAdjustResizeType == 2) {
            i = -1;
        } else {
            i = 1;
        }
        int i2 = i * this.mAdjustKeyboardOffset;
        this.mPaddingBottomAnimView = new WeakReference<>(viewGroup);
        this.mMarginBottomValue = i2;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public void adjustResize(Context context, ViewGroup viewGroup, WindowInsets windowInsets, View view, boolean z) {
        boolean z2;
        int i;
        if (viewGroup != null && z) {
            boolean z3 = context.getResources().getBoolean(R$bool.is_ignore_nav_height_in_panel_ime_adjust);
            boolean z4 = false;
            if (!COUINavigationBarUtil.isNavigationBarShow(context) || z3) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                i = COUINavigationBarUtil.getNavigationBarHeight(context);
            } else {
                i = 0;
            }
            int keyboardHeightBeforeR = getKeyboardHeightBeforeR(windowInsets.getSystemWindowInsetBottom(), i);
            if (keyboardHeightBeforeR > 0) {
                adjustResizeBeforeR(viewGroup, true, keyboardHeightBeforeR);
                return;
            }
            if (this.mAdjustResizeType != 2) {
                adjustResizeBeforeR(viewGroup, false, this.mAdjustKeyboardHeight);
            }
            View findViewById = view.findViewById(R$id.design_bottom_sheet);
            if (findViewById instanceof COUIPanelPercentFrameLayout) {
                z4 = ((COUIPanelPercentFrameLayout) findViewById).isIsHandlePanel();
            }
            int panelMarginBottom = COUIPanelMultiWindowUtils.getPanelMarginBottom(viewGroup.getContext(), viewGroup.getContext().getResources().getConfiguration(), windowInsets, z4, isCouiPanelEdgeToEdgeEnable());
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = panelMarginBottom;
                viewGroup.setLayoutParams(layoutParams);
            }
        }
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public int getMarginBottomValue() {
        return this.mMarginBottomValue;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public int getPaddingBottomOffset() {
        return this.mPaddingBottomOffset;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public float getTranslateOffset() {
        return this.mTranslateOffset;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public int getWindowType() {
        return this.mWindowType;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public void recoveryScrollingParentViewPaddingBottom(COUIPanelContentLayout cOUIPanelContentLayout) {
        if (cOUIPanelContentLayout != null) {
            COUIButtonBarLayout btnBarLayout = cOUIPanelContentLayout.getBtnBarLayout();
            View divider = cOUIPanelContentLayout.getDivider();
            if (btnBarLayout != null) {
                btnBarLayout.setTranslationY(0.0f);
            }
            if (divider != null) {
                divider.setTranslationY(0.0f);
            }
            cOUIPanelContentLayout.setPadding(0, 0, 0, 0);
        }
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public boolean releaseData() {
        ValueAnimator valueAnimator = this.mPaddingBottomAnim;
        boolean z = false;
        if (valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                this.mPaddingBottomAnim.cancel();
                z = true;
            }
            this.mPaddingBottomAnim = null;
        }
        ValueAnimator valueAnimator2 = this.mBottomButtonBarAnim;
        if (valueAnimator2 != null) {
            if (valueAnimator2.isRunning()) {
                this.mBottomButtonBarAnim.cancel();
            }
            this.mBottomButtonBarAnim = null;
        }
        return z;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public void resetInnerStatus() {
        this.mAdjustKeyboardHeight = 0;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public void setIgnoreHideKeyboardAnim(boolean z) {
        this.mIsIgnoreHideKeyboardAnim = z;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public void setWindowType(int i) {
        this.mWindowType = i;
    }
}
