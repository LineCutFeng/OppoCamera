package com.coui.appcompat.navigationrail;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DimenRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.material.navigation.NavigationBarItemView;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.uiutil.UIUtil;
import com.google.android.material.R;
import com.support.sidenavigationbar.R$dimen;
import com.support.sidenavigationbar.R$id;
import com.support.sidenavigationbar.R$layout;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes5.dex */
public class COUINavigationRailItemView extends NavigationBarItemView {
    private Rect mRedDotRect;
    private ViewGroup.MarginLayoutParams mRootLayoutParams;
    private COUIStateEffectDrawable mStateEffectBackground;
    private int mTextSize;
    private final RectF mItemRect = new RectF();
    private int smallOffsetHorizontal = -2;
    private int bigOffsetHorizontal = 1;
    private int mDefRedDotTextOffsetVertical = getResources().getDimensionPixelSize(R$dimen.coui_side_navigation_red_dot_with_number_vertical_offset);
    private int mDefRedDotTextOffsetHorizontal = getResources().getDimensionPixelSize(R$dimen.coui_side_navigation_red_dot_with_number_horizontal_offset);
    private int mDefRedDotOffset = getResources().getDimensionPixelSize(R$dimen.coui_side_navigation_red_dot_offset);
    private int[] offset = new int[2];
    private final TextView smallLabel = (TextView) findViewById(R.id.navigation_bar_item_small_label_view);
    private final TextView largeLabel = (TextView) findViewById(R.id.navigation_bar_item_large_label_view);
    private COUIHintRedDot mCOUIHintRedDot = (COUIHintRedDot) findViewById(R$id.red_dot);
    private ImageView mNavigationBarItemIconView = (ImageView) findViewById(R.id.navigation_bar_item_icon_view);
    private FrameLayout mNavigationBarItemIconContainer = (FrameLayout) findViewById(R.id.navigation_bar_item_icon_container);
    private FrameLayout mNavigationBarItemLabelsGroup = (FrameLayout) findViewById(R$id.navigation_bar_item_labels_group_self);
    private FrameLayout mRootView = (FrameLayout) findViewById(R$id.fl_root_rail);
    private int mMarginVertical = getResources().getDimensionPixelSize(R$dimen.coui_navigation_margin_vertical);
    private int mTextMarginTop = getResources().getDimensionPixelSize(R$dimen.coui_navigation_rail_text_margin_top);

    public COUINavigationRailItemView(@NonNull Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        setTextSize(context.getResources().getDimensionPixelSize(R$dimen.coui_side_navigation_rail_item_text_size));
        configStateEffectBackground();
    }

    private void configStateEffectBackground() {
        Drawable drawable;
        setDefaultFocusHighlightEnabled(false);
        float dimension = getContext().getResources().getDimension(R$dimen.coui_side_navigation_item_background_radius);
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = new COUIMaskEffectDrawable(getContext(), 1);
        cOUIMaskEffectDrawable.setMaskRect(this.mItemRect, dimension, dimension);
        cOUIMaskEffectDrawable.enableSelectedState(false);
        cOUIMaskEffectDrawable.setMinProgressForTouchEnterAnimation(0.0f);
        Drawable[] drawableArr = new Drawable[2];
        if (getBackground() == null) {
            drawable = new ColorDrawable(0);
        } else {
            drawable = getBackground();
        }
        drawableArr[0] = drawable;
        drawableArr[1] = cOUIMaskEffectDrawable;
        this.mStateEffectBackground = new COUIStateEffectDrawable(drawableArr);
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        super.setBackground(this.mStateEffectBackground);
    }

    private void getOffset(int[] iArr) {
        if (this.mCOUIHintRedDot.getPointMode() == 1) {
            int i = this.mDefRedDotOffset;
            iArr[1] = i;
            iArr[0] = i;
            return;
        }
        iArr[1] = this.mDefRedDotTextOffsetVertical;
        iArr[0] = this.mDefRedDotTextOffsetHorizontal;
        if (this.mCOUIHintRedDot.getPointNumber() >= 100 && this.mCOUIHintRedDot.getPointNumber() < 1000) {
            iArr[0] = UIUtil.dip2px(getContext(), (float) this.bigOffsetHorizontal) + iArr[0];
        } else if (this.mCOUIHintRedDot.getPointNumber() > 0 && this.mCOUIHintRedDot.getPointNumber() < 10) {
            iArr[0] = UIUtil.dip2px(getContext(), (float) this.smallOffsetHorizontal) + iArr[0];
        }
    }

    private void layoutRedDot() {
        if (this.mCOUIHintRedDot.getVisibility() != 8) {
            if (this.mRedDotRect == null) {
                this.mRedDotRect = new Rect();
            }
            getOffset(this.offset);
            if (ViewCompat.getLayoutDirection(this) == 1) {
                this.mRedDotRect.set(this.mNavigationBarItemIconContainer.getLeft(), this.mNavigationBarItemIconContainer.getTop(), this.mCOUIHintRedDot.getMeasuredWidth() + this.mNavigationBarItemIconContainer.getLeft(), this.mCOUIHintRedDot.getMeasuredHeight() + this.mNavigationBarItemIconContainer.getTop());
                Rect rect = this.mRedDotRect;
                int[] iArr = this.offset;
                rect.offset(-iArr[0], -iArr[1]);
            } else {
                this.mRedDotRect.set(this.mNavigationBarItemIconContainer.getRight() - this.mCOUIHintRedDot.getMeasuredWidth(), this.mNavigationBarItemIconContainer.getTop(), this.mNavigationBarItemIconContainer.getRight(), this.mCOUIHintRedDot.getMeasuredHeight() + this.mNavigationBarItemIconContainer.getTop());
                Rect rect2 = this.mRedDotRect;
                int[] iArr2 = this.offset;
                rect2.offset(iArr2[0], -iArr2[1]);
            }
            COUIHintRedDot cOUIHintRedDot = this.mCOUIHintRedDot;
            Rect rect3 = this.mRedDotRect;
            cOUIHintRedDot.layout(rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
    }

    private void topToBottom() {
        int measuredWidth = (this.mRootView.getMeasuredWidth() / 2) - (this.mNavigationBarItemIconContainer.getMeasuredWidth() / 2);
        int paddingTop = getPaddingTop() + this.mMarginVertical;
        this.mNavigationBarItemIconContainer.layout(measuredWidth, paddingTop, this.mNavigationBarItemIconContainer.getMeasuredWidth() + measuredWidth, this.mNavigationBarItemIconContainer.getMeasuredHeight() + paddingTop);
        int measuredWidth2 = (this.mRootView.getMeasuredWidth() / 2) - (this.mNavigationBarItemLabelsGroup.getMeasuredWidth() / 2);
        int bottom = this.mNavigationBarItemIconContainer.getBottom() + this.mTextMarginTop;
        this.mNavigationBarItemLabelsGroup.layout(measuredWidth2, bottom, this.mNavigationBarItemLabelsGroup.getMeasuredWidth() + measuredWidth2, this.mNavigationBarItemLabelsGroup.getMeasuredHeight() + bottom);
    }

    public COUIHintRedDot getCOUIHintRedDot() {
        return this.mCOUIHintRedDot;
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarItemView
    @DimenRes
    public int getItemDefaultMarginResId() {
        return R$dimen.coui_navigation_rail_item_icon_margin;
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarItemView
    @LayoutRes
    public int getItemLayoutResId() {
        return R$layout.coui_navigation_rail_item_layout;
    }

    public int getRootViewHeight() {
        return this.mNavigationBarItemLabelsGroup.getMeasuredHeight() + this.mNavigationBarItemIconContainer.getMeasuredHeight() + this.mMarginVertical + this.mMarginVertical + this.mTextMarginTop;
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarItemView, androidx.appcompat.view.menu.MenuView.ItemView
    public void initialize(@NonNull MenuItemImpl menuItemImpl, int i) {
        super.initialize(menuItemImpl, i);
        TooltipCompat.setTooltipText(this, "");
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mCOUIHintRedDot.setPointMode(0);
        this.mCOUIHintRedDot.setPointText("");
        this.mCOUIHintRedDot.setVisibility(4);
    }

    @Override // android.widget.FrameLayout, android.view.View, android.view.ViewGroup
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        topToBottom();
        layoutRedDot();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int rootViewHeight = getRootViewHeight();
        if (this.mRootView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mRootView.getLayoutParams();
            this.mRootLayoutParams = marginLayoutParams;
            marginLayoutParams.height = rootViewHeight;
            this.mRootView.setLayoutParams(marginLayoutParams);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = this.mRootLayoutParams;
            rootViewHeight += marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), rootViewHeight);
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarItemView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        RectF rectF = this.mItemRect;
        ViewGroup.MarginLayoutParams marginLayoutParams = this.mRootLayoutParams;
        rectF.set((float) marginLayoutParams.leftMargin, (float) marginLayoutParams.topMargin, (float) (i - marginLayoutParams.rightMargin), (float) (i2 - marginLayoutParams.bottomMargin));
    }

    @Override // android.view.View
    public boolean performLongClick() {
        return false;
    }

    public void refresh() {
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable != null) {
            cOUIStateEffectDrawable.refresh(getContext());
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            cOUIStateEffectDrawable.setViewBackground(new ColorDrawable(0));
        } else {
            cOUIStateEffectDrawable.setViewBackground(drawable);
        }
    }

    public void setTextSize(int i) {
        this.mTextSize = i;
        this.smallLabel.setTextSize(0, (float) i);
        this.largeLabel.setTextSize(0, (float) this.mTextSize);
    }
}
