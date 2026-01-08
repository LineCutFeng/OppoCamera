package com.coui.appcompat.tablayout;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.aiunit.vision.f8d;
import com.support.tablayout.R$dimen;

/* loaded from: classes5.dex */
public class COUISlidingTabStrip extends LinearLayout {
    private COUITabLayout mCOUITabLayout;
    private ValueAnimator mIndicatorAnimator;
    private int mIndicatorBackgroundHeight;
    private int mIndicatorBackgroundPaddingLeft;
    private int mIndicatorBackgroundPaddingRight;
    private float mIndicatorWidthRatio;
    float mLastOffset;
    float mLastSelectionOffset;
    protected int mSelectedIndicatorHeight;
    float mSelectionOffset;
    int mSelectedPosition = -1;
    private int mLayoutDirection = -1;
    private int mIndicatorLeft = -1;
    private int mIndicatorRight = -1;
    private int mLastPosition = 0;
    private int mIndicatorAnimTime = -1;
    private final Paint mSelectedIndicatorPaint = new Paint();
    private final Paint mBottomDividerPaint = new Paint();
    private final Paint mIndicatorBackgroundPaint = new Paint();
    private int mHorizontalLargeMargin = getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_large_horizontal_margin);
    private int mHorizontalMediumMargin = getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_medium_horizontal_margin);
    private int mHorizontalSmallMargin = getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_small_horizontal_margin);
    private int mTabSmallSpacing = getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_small_tab_spacing);
    private int mTabMediumSpacing = getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_medium_tab_spacing);
    private int mContentMinWidth = getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_content_min_width);

    public COUISlidingTabStrip(Context context, @NonNull COUITabLayout cOUITabLayout) {
        super(context);
        this.mCOUITabLayout = cOUITabLayout;
        setWillNotDraw(false);
        setGravity(17);
    }

    private int getIndicatorLeft(int i) {
        int width = ((this.mCOUITabLayout.getWidth() - this.mCOUITabLayout.getPaddingLeft()) - this.mCOUITabLayout.getPaddingRight()) - getWidth();
        return (!isLayoutRTL() || width <= 0) ? i : i + width;
    }

    private int getIndicatorRight(int i) {
        int width = ((this.mCOUITabLayout.getWidth() - this.mCOUITabLayout.getPaddingLeft()) - this.mCOUITabLayout.getPaddingRight()) - getWidth();
        return (!isLayoutRTL() || width <= 0) ? i : i + width;
    }

    private boolean isLayoutRTL() {
        if (ViewCompat.getLayoutDirection(this) == 1) {
            return true;
        }
        return false;
    }

    private void measureChildWithRedDot(COUITabView cOUITabView, int i, int i2) {
        if (cOUITabView.getTextView() != null) {
            cOUITabView.getTextView().getLayoutParams().width = -2;
        }
        if (cOUITabView.getTextView() == null || cOUITabView.getHintRedDot() == null || cOUITabView.getHintRedDot().getVisibility() == 8) {
            cOUITabView.measure(i, i2);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) cOUITabView.getHintRedDot().getLayoutParams();
        layoutParams.gravity = 48;
        if (cOUITabView.getHintRedDot().getPointMode() != 0) {
            if (isLayoutRTL()) {
                layoutParams.rightMargin = this.mCOUITabLayout.mDotHorizontalOffset;
            } else {
                layoutParams.leftMargin = this.mCOUITabLayout.mDotHorizontalOffset;
            }
            if (cOUITabView.getHintRedDot().getPointMode() == 2) {
                layoutParams.topMargin = this.mCOUITabLayout.mDotVerticalOffsetFromNumberRed;
            } else {
                layoutParams.topMargin = this.mCOUITabLayout.mDotVerticalOffsetFromOnlyRed;
            }
            cOUITabView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), i2);
            if (cOUITabView.getMeasuredWidth() > this.mCOUITabLayout.mRequestedTabMaxWidth) {
                cOUITabView.getTextView().getLayoutParams().width = layoutParams.getMarginEnd() + ((this.mCOUITabLayout.mRequestedTabMaxWidth - cOUITabView.getHintRedDot().getMeasuredWidth()) - layoutParams.getMarginStart());
                cOUITabView.measure(i, i2);
                return;
            }
            return;
        }
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        cOUITabView.measure(i, i2);
    }

    private void measureShortChild(int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = ((i - i2) - (i3 * childCount)) / 2;
        int i6 = i3 / 2;
        setLayoutPadding(i5, i5);
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            setMargin(childAt, i6, i6, childAt.getMeasuredWidth());
        }
    }

    private void measureSmallChild(int i, int i2, int i3) {
        int i4;
        int i5;
        int childCount = getChildCount();
        int i6 = this.mContentMinWidth;
        if (i >= i6) {
            i4 = Math.max((i6 - i2) / (childCount + 1), i3);
            i5 = ((i - this.mContentMinWidth) + i4) / 2;
        } else {
            i4 = Math.max((i - i2) / (childCount + 1), i3);
            i5 = i4 / 2;
        }
        int i7 = i4 / 2;
        setLayoutPadding(i5, i5);
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            setMargin(childAt, i7, i7, childAt.getMeasuredWidth());
        }
    }

    private int parseMinDivider(int i) {
        if (i != -1) {
            return i;
        }
        int measuredWidth = ((COUITabLayout) getParent()).getMeasuredWidth();
        int measuredHeight = ((COUITabLayout) getParent()).getMeasuredHeight();
        if (COUIResponsiveUtils.isMediumScreen(getContext(), measuredWidth, measuredHeight) || COUIResponsiveUtils.isLargeScreen(getContext(), measuredWidth, measuredHeight)) {
            return this.mTabMediumSpacing;
        }
        return this.mTabSmallSpacing;
    }

    private int parseMinMargin(int i) {
        if (i != -1) {
            return i;
        }
        int measuredWidth = ((COUITabLayout) getParent()).getMeasuredWidth();
        if (COUIResponsiveUtils.isLargeScreen(getContext(), measuredWidth, UIUtil.getScreenHeightMetrics(getContext()))) {
            return this.mHorizontalLargeMargin;
        }
        if (COUIResponsiveUtils.isMediumScreen(getContext(), measuredWidth, UIUtil.getScreenHeightMetrics(getContext()))) {
            return this.mHorizontalMediumMargin;
        }
        return this.mHorizontalSmallMargin;
    }

    private void setLayoutPadding(int i, int i2) {
        if (getParent() != null && (getParent() instanceof COUITabLayout)) {
            ((COUITabLayout) getParent()).setPaddingLeftAndRight(i, i2);
        }
    }

    private void setMargin(View view, int i, int i2, int i3) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = i3 + i2 + i;
        view.setPaddingRelative(i, view.getPaddingTop(), i2, view.getPaddingBottom());
        view.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824), View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824));
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0035  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void animateIndicatorToPosition(final int r18, int r19) {
        /*
        // Method dump skipped, instructions count: 386
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.tablayout.COUISlidingTabStrip.animateIndicatorToPosition(int, int):void");
    }

    public boolean childrenNeedLayout() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (getChildAt(i).getWidth() <= 0) {
                return true;
            }
        }
        return false;
    }

    public int dpToPx(int i) {
        return Math.round(getResources().getDisplayMetrics().density * ((float) i));
    }

    public Paint getBottomDividerPaint() {
        return this.mBottomDividerPaint;
    }

    public int getIndicatorAnimTime() {
        return this.mIndicatorAnimTime;
    }

    public int getIndicatorBackgroundHeight() {
        return this.mIndicatorBackgroundHeight;
    }

    public int getIndicatorBackgroundPaddingLeft() {
        return this.mIndicatorBackgroundPaddingLeft;
    }

    public int getIndicatorBackgroundPaddingRight() {
        return this.mIndicatorBackgroundPaddingRight;
    }

    public Paint getIndicatorBackgroundPaint() {
        return this.mIndicatorBackgroundPaint;
    }

    public float getIndicatorPosition() {
        return ((float) this.mSelectedPosition) + this.mSelectionOffset;
    }

    public float getIndicatorWidthRatio() {
        return this.mIndicatorWidthRatio;
    }

    public Paint getSelectedIndicatorPaint() {
        return this.mSelectedIndicatorPaint;
    }

    @Override // android.widget.LinearLayout, android.view.View, android.view.ViewGroup
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.mCOUITabLayout.isUpdateindicatorposition()) {
            updateIndicatorPosition();
        }
        if (!this.mCOUITabLayout.mTabAlreadyMeasure) {
            ValueAnimator valueAnimator = this.mIndicatorAnimator;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.mIndicatorAnimator.cancel();
                animateIndicatorToPosition(this.mSelectedPosition, Math.round((1.0f - this.mIndicatorAnimator.getAnimatedFraction()) * ((float) this.mIndicatorAnimator.getDuration())));
            }
            COUITabLayout cOUITabLayout = this.mCOUITabLayout;
            cOUITabLayout.mTabAlreadyMeasure = true;
            cOUITabLayout.setScrollPosition(this.mSelectedPosition, 0.0f, true, true);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 0) {
            int size = View.MeasureSpec.getSize(i);
            int childCount = getChildCount();
            if (childCount == 0) {
                super.onMeasure(i, i2);
                return;
            }
            int parseMinMargin = parseMinMargin(this.mCOUITabLayout.getTabMinMargin());
            int parseMinDivider = parseMinDivider(this.mCOUITabLayout.getTabMinDivider());
            if (this.mCOUITabLayout.getTabMode() == 1) {
                this.mIndicatorWidthRatio = this.mCOUITabLayout.getDefaultIndicatoRatio();
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.mCOUITabLayout.mRequestedTabMaxWidth, Integer.MIN_VALUE);
                int i3 = 0;
                for (int i4 = 0; i4 < childCount; i4++) {
                    COUITabView cOUITabView = (COUITabView) getChildAt(i4);
                    setMargin(cOUITabView, 0, 0);
                    measureChildWithRedDot(cOUITabView, makeMeasureSpec, i2);
                    i3 += cOUITabView.getMeasuredWidth();
                }
                int i5 = ((childCount - 1) * parseMinDivider) + (parseMinMargin * 2) + i3;
                if (i5 <= this.mContentMinWidth) {
                    measureSmallChild(size, i3, parseMinDivider);
                } else if (i5 <= size) {
                    measureShortChild(size, i3, parseMinDivider, parseMinMargin);
                } else {
                    int i6 = parseMinDivider / 2;
                    int i7 = parseMinMargin - i6;
                    setLayoutPadding(i7, i7);
                    for (int i8 = 0; i8 < childCount; i8++) {
                        View childAt = getChildAt(i8);
                        setMargin(childAt, i6, i6, childAt.getMeasuredWidth());
                    }
                }
            } else {
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.mCOUITabLayout.mRequestedTabMaxWidth, Integer.MIN_VALUE);
                int i9 = parseMinDivider / 2;
                int i10 = parseMinMargin - i9;
                setLayoutPadding(i10, i10);
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt2 = getChildAt(i11);
                    setMargin(childAt2, 0, 0);
                    measureChildWithRedDot((COUITabView) childAt2, makeMeasureSpec2, i2);
                    setMargin(childAt2, i9, i9, childAt2.getMeasuredWidth());
                }
            }
            int i12 = 0;
            for (int i13 = 0; i13 < childCount; i13++) {
                i12 += getChildAt(i13).getMeasuredWidth();
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i2);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
    }

    public void setBottomDividerColor(int i) {
        this.mBottomDividerPaint.setColor(i);
        ViewCompat.postInvalidateOnAnimation(this.mCOUITabLayout);
    }

    public void setIndicatorAnimTime(int i) {
        this.mIndicatorAnimTime = i;
    }

    public void setIndicatorBackgroundHeight(int i) {
        this.mIndicatorBackgroundHeight = i;
    }

    public void setIndicatorBackgroundPaddingLeft(int i) {
        this.mIndicatorBackgroundPaddingLeft = i;
    }

    public void setIndicatorBackgroundPaddingRight(int i) {
        this.mIndicatorBackgroundPaddingRight = i;
    }

    public void setIndicatorLeft(int i) {
        this.mIndicatorLeft = i;
    }

    public void setIndicatorPosition(int i, int i2) {
        int i3 = (i + i2) / 2;
        int max = Math.max(i2 - i, dpToPx(32)) / 2;
        int i4 = i3 - max;
        int i5 = i3 + max;
        if (i4 != this.mIndicatorLeft || i5 != this.mIndicatorRight) {
            this.mIndicatorLeft = i4;
            this.mIndicatorRight = i5;
            ViewCompat.postInvalidateOnAnimation(this.mCOUITabLayout);
        }
    }

    public void setIndicatorPositionFromTabPosition(int i, float f) {
        ValueAnimator valueAnimator = this.mIndicatorAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mIndicatorAnimator.cancel();
        }
        this.mSelectedPosition = i;
        this.mSelectionOffset = f;
        updateIndicatorPosition();
    }

    public void setIndicatorRight(int i) {
        this.mIndicatorRight = i;
    }

    public void setIndicatorWidthRatio(float f) {
        this.mIndicatorWidthRatio = f;
    }

    public void setSelectedIndicatorColor(int i) {
        this.mSelectedIndicatorPaint.setColor(i);
        ViewCompat.postInvalidateOnAnimation(this.mCOUITabLayout);
    }

    public void setSelectedIndicatorHeight(int i) {
        if (this.mSelectedIndicatorHeight != i) {
            this.mSelectedIndicatorHeight = i;
            ViewCompat.postInvalidateOnAnimation(this.mCOUITabLayout);
        }
    }

    public void updateIndicatorPosition() {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        View childAt = getChildAt(this.mSelectedPosition);
        COUITabView cOUITabView = (COUITabView) getChildAt(this.mSelectedPosition);
        boolean z2 = false;
        if (cOUITabView == null || cOUITabView.getTextView() == null || cOUITabView.mCustomView != null) {
            z = false;
        } else {
            z = true;
        }
        if (!(cOUITabView == null || cOUITabView.mCustomView == null)) {
            z2 = true;
        }
        int i11 = -1;
        if (z) {
            TextView textView = cOUITabView.getTextView();
            if (textView.getWidth() > 0) {
                int left = (textView.getLeft() + cOUITabView.getLeft()) - this.mCOUITabLayout.getIndicatorPadding();
                int indicatorPadding = this.mCOUITabLayout.getIndicatorPadding() + textView.getRight() + cOUITabView.getLeft();
                if (this.mSelectionOffset > 0.0f && this.mSelectedPosition < getChildCount() - 1) {
                    COUITabView cOUITabView2 = (COUITabView) getChildAt(this.mSelectedPosition + 1);
                    View view = cOUITabView2.mCustomView;
                    if (view == null) {
                        view = cOUITabView2.getTextView();
                    }
                    if (view != null) {
                        i7 = (view.getLeft() + cOUITabView2.getLeft()) - this.mCOUITabLayout.getIndicatorPadding();
                        i8 = this.mCOUITabLayout.getIndicatorPadding() + view.getRight() + cOUITabView2.getLeft();
                    } else {
                        i7 = cOUITabView2.getLeft();
                        i8 = cOUITabView2.getRight();
                    }
                    int i12 = i8 - i7;
                    int i13 = indicatorPadding - left;
                    int i14 = i12 - i13;
                    int i15 = i7 - left;
                    if (this.mLastSelectionOffset == 0.0f) {
                        this.mLastSelectionOffset = this.mSelectionOffset;
                    }
                    float f = this.mSelectionOffset;
                    if (f - this.mLastSelectionOffset > 0.0f) {
                        i10 = (int) ((((float) i14) * f) + ((float) i13));
                        i9 = (int) ((((float) i15) * f) + ((float) left));
                    } else {
                        i10 = (int) f8d.a(1.0f, f, (float) i14, (float) i12);
                        i9 = (int) f8d.a(1.0f, f, (float) i15, (float) i7);
                    }
                    left = i9;
                    indicatorPadding = left + i10;
                    this.mLastSelectionOffset = f;
                }
                i11 = getIndicatorLeft(left);
                i = getIndicatorRight(indicatorPadding);
            }
            i = -1;
        } else if (z2) {
            View view2 = cOUITabView.mCustomView;
            if (view2.getWidth() > 0) {
                int left2 = (view2.getLeft() + cOUITabView.getLeft()) - this.mCOUITabLayout.getIndicatorPadding();
                int indicatorPadding2 = this.mCOUITabLayout.getIndicatorPadding() + view2.getRight() + cOUITabView.getLeft();
                if (this.mSelectionOffset > 0.0f && this.mSelectedPosition < getChildCount() - 1) {
                    COUITabView cOUITabView3 = (COUITabView) getChildAt(this.mSelectedPosition + 1);
                    View view3 = cOUITabView3.mCustomView;
                    if (view3 == null) {
                        view3 = cOUITabView3.getTextView();
                    }
                    if (view3 != null) {
                        i3 = (view3.getLeft() + cOUITabView3.getLeft()) - this.mCOUITabLayout.getIndicatorPadding();
                        i4 = this.mCOUITabLayout.getIndicatorPadding() + view3.getRight() + cOUITabView3.getLeft();
                    } else {
                        i3 = cOUITabView3.getLeft();
                        i4 = cOUITabView3.getRight();
                    }
                    int i16 = i4 - i3;
                    int i17 = indicatorPadding2 - left2;
                    int i18 = i16 - i17;
                    int i19 = i3 - left2;
                    if (this.mLastSelectionOffset == 0.0f) {
                        this.mLastSelectionOffset = this.mSelectionOffset;
                    }
                    float f2 = this.mSelectionOffset;
                    if (f2 - this.mLastSelectionOffset > 0.0f) {
                        i6 = (int) ((((float) i18) * f2) + ((float) i17));
                        i5 = (int) ((((float) i19) * f2) + ((float) left2));
                    } else {
                        i6 = (int) f8d.a(1.0f, f2, (float) i18, (float) i16);
                        i5 = (int) f8d.a(1.0f, f2, (float) i19, (float) i3);
                    }
                    left2 = i5;
                    indicatorPadding2 = left2 + i6;
                    this.mLastSelectionOffset = f2;
                }
                int indicatorLeft = getIndicatorLeft(left2);
                i11 = getIndicatorRight(indicatorPadding2);
                i2 = indicatorLeft;
            } else {
                i2 = -1;
            }
            i11 = i2;
            i = i11;
        } else {
            if (childAt != null && childAt.getWidth() > 0) {
                i11 = childAt.getLeft();
                i = childAt.getRight();
                if (this.mSelectionOffset > 0.0f && this.mSelectedPosition < getChildCount() - 1) {
                    View childAt2 = getChildAt(this.mSelectedPosition + 1);
                    float left3 = this.mSelectionOffset * ((float) childAt2.getLeft());
                    float f3 = this.mSelectionOffset;
                    i11 = (int) (((1.0f - f3) * ((float) i11)) + left3);
                    i = (int) (((1.0f - this.mSelectionOffset) * ((float) i)) + (f3 * ((float) childAt2.getRight())));
                }
            }
            i = -1;
        }
        setIndicatorPosition(i11, i);
    }

    public int getIndicatorLeft() {
        return this.mIndicatorLeft;
    }

    public int getIndicatorRight() {
        return this.mIndicatorRight;
    }

    private void setMargin(View view, int i, int i2) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        ViewCompat.setPaddingRelative(view, 0, view.getPaddingTop(), 0, view.getPaddingBottom());
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(i2);
    }
}
