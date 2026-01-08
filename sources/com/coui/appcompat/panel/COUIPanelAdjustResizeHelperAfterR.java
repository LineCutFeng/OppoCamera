package com.coui.appcompat.panel;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import androidx.annotation.RequiresApi;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.coui.appcompat.uiutil.UIUtil;
import com.support.panel.R$id;

/* loaded from: classes5.dex */
public class COUIPanelAdjustResizeHelperAfterR extends COUIAbsPanelAdjustResizeHelper {
    private static final float DISMISS_HEIGHT_ANIM_DURATION_COEFFICIENT = 133.0f;
    private static final float DISMISS_HEIGHT_ANIM_DURATION_COEFFICIENT_IN_LARGE = 117.0f;
    private static final float DISMISS_HEIGHT_ANIM_DURATION_INITIAL_VALUE = 200.0f;
    private static final long PANEL_ALPHA_ANIM_DURATION = 250;
    private static final float SHOW_HEIGHT_ANIM_DURATION_COEFFICIENT = 132.0f;
    private static final float SHOW_HEIGHT_ANIM_DURATION_COEFFICIENT_IN_LARGE = 150.0f;
    private static final float SHOW_HEIGHT_ANIM_DURATION_INITIAL_VALUE = 300.0f;
    private static final String TAG = "AdjustResizeAfterR";
    private boolean mIsPanelAlphaRun;
    private ValueAnimator mMarginBottomAnim;
    private static final Interpolator SHOW_HEIGHT_ANIM_INTERPOLATOR = new COUIInEaseInterpolator();
    private static final Interpolator DISMISS_HEIGHT_ANIM_INTERPOLATOR = new COUIOutEaseInterpolator();
    private static final Interpolator SHOW_HEIGHT_ANIM_INTERPOLATOR_IN_LARGE = new COUIInEaseInterpolator();
    private static final Interpolator DISMISS_HEIGHT_ANIM_INTERPOLATOR_IN_LARGE = new COUIOutEaseInterpolator();
    private int mWindowType = 2;
    private int mCurrentKeyboardHeight = 0;

    private ValueAnimator createPanelAlphaAnimation(final View view) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.COUIPanelAdjustResizeHelperAfterR.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (view != null) {
                    view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    if (!COUIPanelAdjustResizeHelperAfterR.this.mIsPanelAlphaRun) {
                        COUIPanelAdjustResizeHelperAfterR.this.mIsPanelAlphaRun = true;
                    }
                }
            }
        });
        return ofFloat;
    }

    private void doMarginBottomAnim(final View view, final int i, boolean z, final int i2, View view2, int i3) {
        float f;
        final View findViewById = view.findViewById(R$id.coui_panel_content_layout);
        final ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int max = Math.max(0, i2 + i3);
        int max2 = Math.max(0, i3);
        int screenHeightRealSize = UIUtil.getScreenHeightRealSize(view.getContext());
        this.mMarginBottomAnim = ValueAnimator.ofInt(max2, max);
        if (COUIPanelMultiWindowUtils.isLargeHeightScreen(view.getContext(), null)) {
            if (z) {
                f = Math.abs((((float) i) * 150.0f) / ((float) screenHeightRealSize)) + SHOW_HEIGHT_ANIM_DURATION_INITIAL_VALUE;
                this.mMarginBottomAnim.setInterpolator(SHOW_HEIGHT_ANIM_INTERPOLATOR_IN_LARGE);
            } else {
                f = Math.abs((((float) i) * DISMISS_HEIGHT_ANIM_DURATION_COEFFICIENT_IN_LARGE) / ((float) screenHeightRealSize)) + 200.0f;
                this.mMarginBottomAnim.setInterpolator(DISMISS_HEIGHT_ANIM_INTERPOLATOR_IN_LARGE);
            }
        } else if (z) {
            f = Math.abs((((float) i) * SHOW_HEIGHT_ANIM_DURATION_COEFFICIENT) / ((float) screenHeightRealSize)) + SHOW_HEIGHT_ANIM_DURATION_INITIAL_VALUE;
            this.mMarginBottomAnim.setInterpolator(SHOW_HEIGHT_ANIM_INTERPOLATOR);
        } else {
            f = Math.abs((((float) i) * DISMISS_HEIGHT_ANIM_DURATION_COEFFICIENT) / ((float) screenHeightRealSize)) + 200.0f;
            this.mMarginBottomAnim.setInterpolator(DISMISS_HEIGHT_ANIM_INTERPOLATOR);
        }
        this.mMarginBottomAnim.setDuration((long) f);
        int i4 = com.support.appcompat.R$id.design_bottom_sheet;
        ValueAnimator createPanelAlphaAnimation = createPanelAlphaAnimation(view2.findViewById(i4));
        createPanelAlphaAnimation.setDuration(PANEL_ALPHA_ANIM_DURATION);
        createPanelAlphaAnimation.setInterpolator(this.mMarginBottomAnim.getInterpolator());
        this.mMarginBottomAnim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.COUIPanelAdjustResizeHelperAfterR.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i5;
                View view3;
                if (view.isAttachedToWindow()) {
                    int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    if (i2 > 0 && intValue >= (i5 = i) && (view3 = findViewById) != null) {
                        view3.setPadding(0, 0, 0, Math.max(intValue - i5, 0));
                        intValue = i5;
                    }
                    ViewGroup.LayoutParams layoutParams2 = layoutParams;
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = intValue;
                        view.setLayoutParams(layoutParams2);
                    }
                }
            }
        });
        this.mMarginBottomAnim.start();
        if (!z) {
            this.mIsPanelAlphaRun = false;
        }
        if (z && !this.mIsPanelAlphaRun && view2.findViewById(i4).getAlpha() == 0.0f) {
            createPanelAlphaAnimation.start();
        }
    }

    @RequiresApi(api = 30)
    private void setMarginBottomTo(View view, int i, WindowInsets windowInsets, View view2) {
        boolean z;
        int i2;
        boolean z2;
        int i3;
        if (view != null) {
            View findViewById = view2.findViewById(R$id.coui_panel_content_layout);
            int measuredHeight = view2.getMeasuredHeight();
            int measuredHeight2 = view.getMeasuredHeight();
            if (((float) i) > ((float) measuredHeight) * 0.9f) {
                Log.e(TAG, "KeyboardHeight > availableHeight * 0.9f, so not elevated");
                return;
            }
            Context context = view.getContext();
            View findViewById2 = view2.findViewById(com.support.appcompat.R$id.design_bottom_sheet);
            if (findViewById2 instanceof COUIPanelPercentFrameLayout) {
                z = ((COUIPanelPercentFrameLayout) findViewById2).isIsHandlePanel();
            } else {
                z = false;
            }
            int panelMarginBottom = COUIPanelMultiWindowUtils.getPanelMarginBottom(context, context.getResources().getConfiguration(), windowInsets, z, isCouiPanelEdgeToEdgeEnable());
            if (measuredHeight <= 0 || measuredHeight2 <= 0 || (i3 = measuredHeight2 + i) <= measuredHeight) {
                i2 = i;
            } else {
                i2 = i - (i3 - measuredHeight);
            }
            int i4 = i - panelMarginBottom;
            ValueAnimator valueAnimator = this.mMarginBottomAnim;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.mMarginBottomAnim.cancel();
            }
            if (i == 0) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = panelMarginBottom;
                    view.setLayoutParams(layoutParams);
                }
                if (findViewById != null) {
                    findViewById.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
            }
            if (windowInsets.getInsets(WindowInsets.Type.ime()).bottom != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            doMarginBottomAnim(view, i2, z2, i4, view2, panelMarginBottom);
        }
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    @RequiresApi(api = 30)
    public void adjustResize(Context context, ViewGroup viewGroup, WindowInsets windowInsets, View view, boolean z) {
        if (z) {
            int max = Math.max(0, windowInsets.getInsets(WindowInsets.Type.ime()).bottom - windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom);
            if (max == this.mCurrentKeyboardHeight) {
                Log.w(TAG, "keyboardHeight is the same size, keyboardHeight");
                return;
            }
            this.mCurrentKeyboardHeight = max;
            setMarginBottomTo(viewGroup, max, windowInsets, view);
        }
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public int getMarginBottomValue() {
        return -1;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public int getPaddingBottomOffset() {
        return -1;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public float getTranslateOffset() {
        return -1.0f;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public int getWindowType() {
        return this.mWindowType;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public void recoveryScrollingParentViewPaddingBottom(COUIPanelContentLayout cOUIPanelContentLayout) {
        if (cOUIPanelContentLayout != null) {
            cOUIPanelContentLayout.setPadding(0, 0, 0, 0);
        }
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public boolean releaseData() {
        return true;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public void setWindowType(int i) {
        this.mWindowType = i;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public void resetInnerStatus() {
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public void setIgnoreHideKeyboardAnim(boolean z) {
    }
}
