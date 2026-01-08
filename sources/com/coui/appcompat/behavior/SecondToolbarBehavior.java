package com.coui.appcompat.behavior;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.support.preference.R$bool;
import com.support.preference.R$dimen;
import com.support.preference.R$id;

/* loaded from: classes5.dex */
public class SecondToolbarBehavior extends CoordinatorLayout.Behavior<AppBarLayout> implements AbsListView.OnScrollListener {
    private View mChild;
    private int mCountOffset;
    private int mCurrentOffset;
    private View mDivider;
    private int mDividerAlphaChangeEndY;
    private int mDividerAlphaChangeOffset;
    private float mDividerAlphaRange;
    public int mDividerInitWidth;
    private ViewGroup.LayoutParams mDividerParams;
    private int mDividerWidthChangeEndY;
    private int mDividerWidthChangeInitY;
    private int mDividerWidthChangeOffset;
    private float mDividerWidthRange;
    private boolean mIsImmerSiveTheme;
    private int mListFirstChildInitY;
    private int[] mLocation;
    private int mMarginLeftRight;
    private int mMaxWidth;
    private int mNewOffset;
    private Resources mResources;
    private View mScrollView;

    public SecondToolbarBehavior() {
        this.mLocation = new int[2];
    }

    private void init(Context context) {
        Resources resources = context.getResources();
        this.mResources = resources;
        this.mMarginLeftRight = resources.getDimensionPixelOffset(R$dimen.preference_divider_margin_horizontal);
        this.mDividerAlphaChangeOffset = this.mResources.getDimensionPixelOffset(R$dimen.preference_line_alpha_range_change_offset);
        this.mDividerWidthChangeOffset = this.mResources.getDimensionPixelOffset(R$dimen.preference_divider_width_change_offset);
        this.mCountOffset = this.mResources.getDimensionPixelOffset(R$dimen.preference_divider_width_start_count_offset);
        this.mIsImmerSiveTheme = this.mResources.getBoolean(R$bool.is_dialog_preference_immersive);
    }

    /* access modifiers changed from: private */
    public void onListScroll() {
        this.mChild = null;
        View view = this.mScrollView;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0) {
                int i = 0;
                while (true) {
                    if (i >= viewGroup.getChildCount()) {
                        break;
                    } else if (viewGroup.getChildAt(i).getVisibility() == 0) {
                        this.mChild = viewGroup.getChildAt(i);
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        if (this.mChild == null) {
            this.mChild = this.mScrollView;
        }
        this.mChild.getLocationOnScreen(this.mLocation);
        int i2 = this.mLocation[1];
        int[] iArr = new int[2];
        this.mScrollView.getRootView().getLocationOnScreen(iArr);
        int i3 = iArr[1];
        if (i3 != 0) {
            i2 -= i3;
        }
        this.mNewOffset = 0;
        if (i2 < this.mDividerAlphaChangeEndY) {
            this.mNewOffset = this.mDividerAlphaChangeOffset;
        } else {
            int i4 = this.mListFirstChildInitY;
            if (i2 > i4) {
                this.mNewOffset = 0;
            } else {
                this.mNewOffset = i4 - i2;
            }
        }
        int i5 = this.mNewOffset;
        this.mCurrentOffset = i5;
        if (this.mDividerAlphaRange <= 1.0f) {
            float abs = ((float) Math.abs(i5)) / ((float) this.mDividerAlphaChangeOffset);
            this.mDividerAlphaRange = abs;
            this.mDivider.setAlpha(abs);
        }
        if (i2 < this.mDividerWidthChangeEndY) {
            this.mNewOffset = this.mDividerWidthChangeOffset;
        } else {
            int i6 = this.mDividerWidthChangeInitY;
            if (i2 > i6) {
                this.mNewOffset = 0;
            } else {
                this.mNewOffset = i6 - i2;
            }
        }
        int i7 = this.mNewOffset;
        this.mCurrentOffset = i7;
        float abs2 = ((float) Math.abs(i7)) / ((float) this.mDividerWidthChangeOffset);
        this.mDividerWidthRange = abs2;
        ViewGroup.LayoutParams layoutParams = this.mDividerParams;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            int i8 = (int) ((1.0f - abs2) * ((float) this.mMarginLeftRight));
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i8;
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i8;
        }
        this.mDivider.setLayoutParams(layoutParams);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        onListScroll();
    }

    public boolean onStartNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull View view, @NonNull View view2, int i, int i2) {
        boolean z = (i & 2) != 0 && coordinatorLayout.getHeight() - view.getHeight() <= appBarLayout.getHeight();
        if (!this.mIsImmerSiveTheme && z) {
            if (this.mListFirstChildInitY <= 0) {
                this.mScrollView = view2;
                this.mDivider = appBarLayout.findViewById(R$id.divider_line);
            }
            int measuredHeight = appBarLayout.getMeasuredHeight();
            this.mListFirstChildInitY = measuredHeight;
            this.mDividerAlphaChangeEndY = measuredHeight - this.mDividerAlphaChangeOffset;
            int i3 = measuredHeight - this.mCountOffset;
            this.mDividerWidthChangeInitY = i3;
            this.mDividerWidthChangeEndY = i3 - this.mDividerWidthChangeOffset;
            this.mDividerInitWidth = this.mDivider.getWidth();
            this.mDividerParams = this.mDivider.getLayoutParams();
            this.mMaxWidth = appBarLayout.getMeasuredWidth();
            view2.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.coui.appcompat.behavior.SecondToolbarBehavior.1
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view3, int i4, int i5, int i6, int i7) {
                    SecondToolbarBehavior.this.onListScroll();
                }
            });
        }
        return false;
    }

    public SecondToolbarBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLocation = new int[2];
        init(context);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
    }
}
