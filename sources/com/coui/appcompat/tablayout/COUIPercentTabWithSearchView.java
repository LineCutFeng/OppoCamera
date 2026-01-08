package com.coui.appcompat.tablayout;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.searchview.COUISearchBar;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.support.tablayout.R$dimen;

/* loaded from: classes5.dex */
public class COUIPercentTabWithSearchView extends FrameLayout {
    private static final int MAX_CHILD_COUNT = 2;
    private static final int RESPONSIVE_WIDTH_TYPE_COMPAT = 0;
    private static final int RESPONSIVE_WIDTH_TYPE_EXPANDED = 2;
    private static final int RESPONSIVE_WIDTH_TYPE_MEDIUM = 1;
    private int mHorizontalPaddingInLargerScreen;
    private ResponsiveUIModel mResponsiveUIModel;
    private int mResponsiveWidthSize;
    private final int[] mSearchBarPaddingEnd;
    private final int[] mSearchBarPaddingStart;

    public COUIPercentTabWithSearchView(@NonNull Context context) {
        this(context, null);
    }

    private void init(Context context) {
        initAttr();
        this.mResponsiveUIModel = new ResponsiveUIModel(context, 0, 0);
    }

    private void initAttr() {
        if (getContext() != null) {
            this.mHorizontalPaddingInLargerScreen = getContext().getResources().getDimensionPixelSize(R$dimen.coui_tab_search_horizontal_padding);
        }
    }

    private void layoutSearchBarAndTabLayout(@Nullable View view, @Nullable View view2) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z = true;
        if (ViewCompat.getLayoutDirection(this) != 1) {
            z = false;
        }
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            if (view != null) {
                i5 = view.getHeight() + 0;
                view.layout(0, 0, view.getWidth(), i5);
            } else {
                i5 = 0;
            }
            if (view2 != null) {
                view2.layout(0, i5, view2.getWidth(), view2.getHeight() + i5);
            }
        } else if (z) {
            if (view2 != null) {
                if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), UIUtil.getScreenHeightMetrics(getContext()))) {
                    view2.layout(getMeasuredWidth() - view2.getWidth(), (getMeasuredHeight() - view2.getHeight()) / 2, getMeasuredWidth(), ((getMeasuredHeight() - view2.getHeight()) / 2) + view2.getHeight());
                } else {
                    view2.layout((getMeasuredWidth() - view2.getWidth()) - this.mHorizontalPaddingInLargerScreen, (getMeasuredHeight() - view2.getHeight()) / 2, getMeasuredWidth() - this.mHorizontalPaddingInLargerScreen, ((getMeasuredHeight() - view2.getHeight()) / 2) + view2.getHeight());
                }
            }
            if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), UIUtil.getScreenHeightMetrics(getContext()))) {
                i4 = this.mResponsiveUIModel.margin() + ((int) COUIResponsiveUtils.calculateWidth((float) getMeasuredWidth(), 4, 0, 0, getContext()));
                i3 = this.mResponsiveUIModel.gutter();
            } else {
                i4 = this.mResponsiveUIModel.margin() + ((int) COUIResponsiveUtils.calculateWidth((float) getMeasuredWidth(), 8, 0, 0, getContext()));
                i3 = this.mResponsiveUIModel.gutter();
            }
            int measuredWidth = getMeasuredWidth() - (i3 + i4);
            if (view != null) {
                view.layout(measuredWidth - view.getWidth(), 0, measuredWidth, view.getHeight());
            }
        } else {
            if (view2 != null) {
                if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), UIUtil.getScreenHeightMetrics(getContext()))) {
                    view2.layout(0, (getMeasuredHeight() - view2.getHeight()) / 2, view2.getWidth(), ((getMeasuredHeight() - view2.getHeight()) / 2) + view2.getHeight());
                } else {
                    view2.layout(this.mHorizontalPaddingInLargerScreen, (getMeasuredHeight() - view2.getHeight()) / 2, view2.getWidth() + this.mHorizontalPaddingInLargerScreen, ((getMeasuredHeight() - view2.getHeight()) / 2) + view2.getHeight());
                }
            }
            if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), UIUtil.getScreenHeightMetrics(getContext()))) {
                i2 = this.mResponsiveUIModel.margin() + ((int) COUIResponsiveUtils.calculateWidth((float) getMeasuredWidth(), 4, 0, 0, getContext()));
                i = this.mResponsiveUIModel.gutter();
            } else {
                i2 = this.mResponsiveUIModel.margin() + ((int) COUIResponsiveUtils.calculateWidth((float) getMeasuredWidth(), 8, 0, 0, getContext()));
                i = this.mResponsiveUIModel.gutter();
            }
            int i6 = i + i2;
            if (view != null) {
                view.layout(i6, 0, view.getWidth() + i6, view.getHeight());
            }
        }
    }

    private void layoutToolbarAndTabLayout(@Nullable View view, @Nullable View view2) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z = true;
        if (ViewCompat.getLayoutDirection(this) != 1) {
            z = false;
        }
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            if (view != null) {
                i5 = view.getHeight() + 0;
                if (z) {
                    view.layout(0, 0, view.getWidth(), i5);
                } else {
                    view.layout(this.mResponsiveUIModel.margin(), 0, view.getWidth() + this.mResponsiveUIModel.margin(), i5);
                }
            } else {
                i5 = 0;
            }
            if (view2 != null) {
                view2.layout(0, i5, view2.getWidth(), view2.getHeight() + i5);
            }
        } else if (z) {
            if (view2 != null) {
                if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), UIUtil.getScreenHeightMetrics(getContext()))) {
                    view2.layout(getMeasuredWidth() - view2.getWidth(), (getMeasuredHeight() - view2.getHeight()) / 2, getMeasuredWidth(), ((getMeasuredHeight() - view2.getHeight()) / 2) + view2.getHeight());
                } else {
                    view2.layout((getMeasuredWidth() - view2.getWidth()) - this.mHorizontalPaddingInLargerScreen, (getMeasuredHeight() - view2.getHeight()) / 2, getMeasuredWidth() - this.mHorizontalPaddingInLargerScreen, ((getMeasuredHeight() - view2.getHeight()) / 2) + view2.getHeight());
                }
            }
            if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), UIUtil.getScreenHeightMetrics(getContext()))) {
                i4 = this.mResponsiveUIModel.margin() + ((int) COUIResponsiveUtils.calculateWidth((float) getMeasuredWidth(), 4, 0, 0, getContext()));
                i3 = this.mResponsiveUIModel.gutter();
            } else {
                i4 = this.mResponsiveUIModel.margin() + ((int) COUIResponsiveUtils.calculateWidth((float) getMeasuredWidth(), 8, 0, 0, getContext()));
                i3 = this.mResponsiveUIModel.gutter();
            }
            int measuredWidth = getMeasuredWidth() - (i3 + i4);
            if (view != null) {
                view.layout(measuredWidth - view.getWidth(), 0, measuredWidth, view.getHeight());
            }
        } else {
            if (view2 != null) {
                if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), UIUtil.getScreenHeightMetrics(getContext()))) {
                    view2.layout(0, (getMeasuredHeight() - view2.getHeight()) / 2, view2.getWidth(), ((getMeasuredHeight() - view2.getHeight()) / 2) + view2.getHeight());
                } else {
                    view2.layout(this.mHorizontalPaddingInLargerScreen, (getMeasuredHeight() - view2.getHeight()) / 2, view2.getWidth() + this.mHorizontalPaddingInLargerScreen, ((getMeasuredHeight() - view2.getHeight()) / 2) + view2.getHeight());
                }
            }
            if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), UIUtil.getScreenHeightMetrics(getContext()))) {
                i2 = this.mResponsiveUIModel.margin() + ((int) COUIResponsiveUtils.calculateWidth((float) getMeasuredWidth(), 4, 0, 0, getContext()));
                i = this.mResponsiveUIModel.gutter();
            } else {
                i2 = this.mResponsiveUIModel.margin() + ((int) COUIResponsiveUtils.calculateWidth((float) getMeasuredWidth(), 8, 0, 0, getContext()));
                i = this.mResponsiveUIModel.gutter();
            }
            int i6 = i + i2;
            if (view != null) {
                view.layout(i6, 0, view.getWidth() + i6, view.getHeight());
            }
        }
    }

    private void measureSearchBar(int i, int i2, View view) {
        int i3;
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            i3 = getMeasuredWidth();
        } else {
            i3 = ((int) COUIResponsiveUtils.calculateWidth((float) getMeasuredWidth(), 4, 0, 0, getContext())) + this.mResponsiveUIModel.margin();
        }
        int[] iArr = this.mSearchBarPaddingStart;
        int i4 = this.mResponsiveWidthSize;
        view.setPaddingRelative(iArr[i4], 0, this.mSearchBarPaddingEnd[i4], 0);
        measureChild(view, ViewGroup.getChildMeasureSpec(i, 0, Math.min(getMeasuredWidth(), i3)), ViewGroup.getChildMeasureSpec(i2, 0, getMeasuredHeight()));
    }

    private void measureTabLayout(int i, int i2, View view) {
        int i3;
        int i4;
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            i3 = (int) COUIResponsiveUtils.calculateWidth((float) getMeasuredWidth(), 4, 1, 0, getContext());
        } else {
            if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), UIUtil.getScreenHeightMetrics(getContext()))) {
                i4 = (int) COUIResponsiveUtils.calculateWidth((float) getMeasuredWidth(), 4, 0, 0, getContext());
            } else if (COUIResponsiveUtils.isLargeScreen(getContext(), getMeasuredWidth(), UIUtil.getScreenHeightMetrics(getContext()))) {
                i4 = ((int) COUIResponsiveUtils.calculateWidth((float) getMeasuredWidth(), 8, 0, 0, getContext())) - this.mHorizontalPaddingInLargerScreen;
            } else {
                i4 = 0;
            }
            i3 = i4 + this.mResponsiveUIModel.margin();
        }
        measureChild(view, ViewGroup.getChildMeasureSpec(i, 0, Math.min(getMeasuredWidth(), i3)), ViewGroup.getChildMeasureSpec(i2, 0, getMeasuredHeight()));
    }

    private void measureToolbar(int i, int i2, View view) {
        int i3;
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            i3 = this.mResponsiveUIModel.margin() + ((int) COUIResponsiveUtils.calculateWidth((float) getMeasuredWidth(), 4, 0, 0, getContext()));
        } else {
            i3 = (int) COUIResponsiveUtils.calculateWidth((float) getMeasuredWidth(), 4, 0, 0, getContext());
            if (COUIResponsiveUtils.isLargeScreen(getContext(), getMeasuredWidth(), UIUtil.getScreenHeightMetrics(getContext()))) {
                i3 -= this.mHorizontalPaddingInLargerScreen;
            }
        }
        measureChild(view, ViewGroup.getChildMeasureSpec(i, 0, Math.min(getMeasuredWidth(), this.mResponsiveUIModel.margin() + i3)), ViewGroup.getChildMeasureSpec(i2, 0, getMeasuredHeight()));
    }

    private void updateResponsiveUI() {
        int measuredWidth = getMeasuredWidth();
        this.mResponsiveUIModel.rebuild(measuredWidth, getMeasuredHeight()).chooseMargin(MarginType.MARGIN_SMALL);
        if (COUIResponsiveUtils.isSmallScreen(getContext(), measuredWidth)) {
            this.mResponsiveWidthSize = 0;
        } else if (COUIResponsiveUtils.isMediumScreen(getContext(), measuredWidth, UIUtil.getScreenHeightMetrics(getContext()))) {
            this.mResponsiveWidthSize = 1;
        } else if (COUIResponsiveUtils.isLargeScreen(getContext(), measuredWidth, UIUtil.getScreenHeightMetrics(getContext()))) {
            this.mResponsiveWidthSize = 2;
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mResponsiveUIModel.onConfigurationChanged(configuration);
        this.mResponsiveUIModel.chooseMargin(MarginType.MARGIN_SMALL);
    }

    @Override // android.widget.FrameLayout, android.view.View, android.view.ViewGroup
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int childCount = getChildCount();
        View view = null;
        View view2 = null;
        int i5 = 0;
        View view3 = null;
        while (i5 < childCount && i5 < 2) {
            View childAt = getChildAt(i5);
            if (childAt instanceof COUIToolbar) {
                view = childAt;
            } else if (childAt instanceof COUITabLayout) {
                view3 = childAt;
            } else if (childAt instanceof COUISearchBar) {
                view2 = childAt;
            }
            i5++;
        }
        if (view2 == null) {
            layoutToolbarAndTabLayout(view, view3);
        } else {
            layoutSearchBarAndTabLayout(view2, view3);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        updateResponsiveUI();
        int childCount = getChildCount();
        int i3 = 0;
        int i4 = 0;
        boolean z = false;
        int i5 = 0;
        int i6 = 0;
        while (i3 < childCount && i3 < 2) {
            View childAt = getChildAt(i3);
            if (childAt instanceof COUIToolbar) {
                measureToolbar(i, i2, childAt);
                i5 = childAt.getMeasuredHeight();
            } else if (childAt instanceof COUITabLayout) {
                measureTabLayout(i, i2, childAt);
                i4 = childAt.getMeasuredHeight();
            } else if (childAt instanceof COUISearchBar) {
                ((COUISearchBar) childAt).setUseResponsivePadding(false);
                measureSearchBar(i, i2, childAt);
                i6 = childAt.getMeasuredHeight();
                z = true;
            }
            i3++;
        }
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            int resolveSizeAndState = View.resolveSizeAndState(View.MeasureSpec.getSize(i), i, 0);
            if (z) {
                i5 = i6;
            }
            setMeasuredDimension(resolveSizeAndState, i5 + i4);
            return;
        }
        int resolveSizeAndState2 = View.resolveSizeAndState(View.MeasureSpec.getSize(i), i, 0);
        if (z) {
            i5 = i6;
        }
        setMeasuredDimension(resolveSizeAndState2, Math.max(i4, i5));
    }

    public COUIPercentTabWithSearchView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIPercentTabWithSearchView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mResponsiveWidthSize = 0;
        this.mSearchBarPaddingStart = new int[]{getContext().getResources().getDimensionPixelOffset(R$dimen.coui_tab_search_bar_padding_start_compat), getContext().getResources().getDimensionPixelOffset(R$dimen.coui_tab_search_bar_padding_start_medium), getContext().getResources().getDimensionPixelOffset(R$dimen.coui_tab_search_bar_padding_start_expanded)};
        this.mSearchBarPaddingEnd = new int[]{getContext().getResources().getDimensionPixelOffset(R$dimen.coui_tab_search_bar_padding_end_compat), getContext().getResources().getDimensionPixelOffset(R$dimen.coui_tab_search_bar_padding_end_medium), getContext().getResources().getDimensionPixelOffset(R$dimen.coui_tab_search_bar_padding_end_expanded)};
        init(context);
    }
}
