package com.coui.appcompat.bottomnavigation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.core.content.ContextCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.coui.appcompat.material.bottomnavigation.BottomNavigationMenuView;
import com.coui.appcompat.material.navigation.NavigationBarItemView;
import com.support.bottomnavigation.R$color;
import com.support.bottomnavigation.R$dimen;
import java.util.ArrayList;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes5.dex */
public class COUINavigationMenuView extends BottomNavigationMenuView {
    protected static final long ACTIVE_ANIMATION_DURATION_MS = 100;
    public static final int MAX_ITEM_COUNT = 10;
    public static final int MAX_ITEM_COUNT_LARGE = 7;
    public static final int MAX_ITEM_COUNT_MEDIUM = 6;
    public static final int MAX_ITEM_COUNT_SMALL = 5;
    private COUINavigationItemView mCOUINavigationItemView;
    private int mItemHeight;
    private int mLayoutType;
    private int mNavigationType;
    private int mTextSize;
    private int mEnlargeIndex = -1;
    private int mDefaultPadding = getResources().getDimensionPixelSize(R$dimen.coui_tool_navigation_edge_item_padding);
    private int[] mTempChildWidths = new int[10];

    public COUINavigationMenuView(@NonNull Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
    }

    private void setLayoutPadding() {
        if (this.mLayoutType == 1) {
            this.mDefaultPadding = getResources().getDimensionPixelSize(R$dimen.coui_tool_navigation_edge_item_default_padding);
            this.mItemHeight = getResources().getDimensionPixelSize(R$dimen.coui_tool_navigation_item_default_height);
            return;
        }
        this.mDefaultPadding = getResources().getDimensionPixelSize(R$dimen.coui_tool_navigation_edge_item_padding);
        this.mItemHeight = getResources().getDimensionPixelSize(R$dimen.coui_tool_navigation_item_height);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        super.addView(view);
    }

    public void clearColorFilter() {
        for (int i = 0; i < getMenu().size(); i++) {
            NavigationBarItemView findItemView = findItemView(getMenu().getItem(i).getItemId());
            if (findItemView instanceof COUINavigationItemView) {
                ((COUINavigationItemView) findItemView).clearColorFilter();
            }
        }
    }

    @Override // com.coui.appcompat.material.bottomnavigation.BottomNavigationMenuView, com.coui.appcompat.material.navigation.NavigationBarMenuView
    @NonNull
    public NavigationBarItemView createNavigationBarItemView(@NonNull Context context) {
        COUINavigationItemView cOUINavigationItemView = new COUINavigationItemView(context);
        this.mCOUINavigationItemView = cOUINavigationItemView;
        cOUINavigationItemView.setLongClickable(isLongClickable());
        return this.mCOUINavigationItemView;
    }

    public COUINavigationItemView getCOUINavigationItemView() {
        return this.mCOUINavigationItemView;
    }

    public int getEnlargeId() {
        int i = this.mEnlargeIndex;
        if (i == -1) {
            return i;
        }
        return getMenu().getVisibleItems().get(this.mEnlargeIndex).getItemId();
    }

    public MenuItemImpl getVisibleItem(int i) {
        return getMenu().getVisibleItems().get(i);
    }

    public ArrayList<MenuItemImpl> getVisibleItems() {
        return getMenu().getVisibleItems();
    }

    public void initEnlargeParams() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.gravity = 81;
        setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setLayoutPadding();
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarMenuView, android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.mNavigationType == 0) {
            AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(null);
        }
    }

    @Override // com.coui.appcompat.material.bottomnavigation.BottomNavigationMenuView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i) - (this.mDefaultPadding * 2);
        int size2 = getMenu().getVisibleItems().size();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_tool_navigation_item_height);
        this.mItemHeight = dimensionPixelSize;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(dimensionPixelSize, 1073741824);
        if (size2 == 0) {
            i3 = 1;
        } else {
            i3 = size2;
        }
        int i4 = size / i3;
        int i5 = size - (i4 * size2);
        for (int i6 = 0; i6 < size2; i6++) {
            int[] iArr = this.mTempChildWidths;
            iArr[i6] = i4;
            if (i5 > 0) {
                iArr[i6] = i4 + 1;
                i5--;
            }
        }
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.mTempChildWidths[i8], 1073741824), makeMeasureSpec);
                childAt.getLayoutParams().width = childAt.getMeasuredWidth();
                i7 += childAt.getMeasuredWidth();
                i8++;
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(i7, View.MeasureSpec.makeMeasureSpec(i7, 1073741824), 0), View.resolveSizeAndState(this.mItemHeight, makeMeasureSpec, 0));
    }

    public void setEnlarge(boolean z, int i) {
        boolean z2;
        this.mEnlargeIndex = i;
        if (z && i >= 0) {
            for (int i2 = 0; i2 < getMenu().getVisibleItems().size(); i2++) {
                NavigationBarItemView findItemView = findItemView(getMenu().getVisibleItems().get(i2).getItemId());
                if (findItemView instanceof COUINavigationItemView) {
                    COUINavigationItemView cOUINavigationItemView = (COUINavigationItemView) findItemView;
                    if (i2 == this.mEnlargeIndex) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    cOUINavigationItemView.setEnlarge(true, z2);
                }
            }
        }
    }

    public void setItemForEnlargeColor() {
        for (int i = 0; i < getMenu().size(); i++) {
            NavigationBarItemView findItemView = findItemView(getMenu().getItem(i).getItemId());
            if (findItemView instanceof COUINavigationItemView) {
                findItemView.setTextColor(ColorStateList.valueOf(ContextCompat.getColor(getContext(), R$color.coui_navigation_enlarge_item_color)));
                ((COUINavigationItemView) findItemView).setIconTintForWhite();
            }
        }
    }

    public void setItemLayoutType(int i) {
        this.mLayoutType = i;
        setLayoutPadding();
        for (int i2 = 0; i2 < getMenu().size(); i2++) {
            NavigationBarItemView findItemView = findItemView(getMenu().getItem(i2).getItemId());
            if (findItemView instanceof COUINavigationItemView) {
                ((COUINavigationItemView) findItemView).childLayout(this.mLayoutType);
            }
        }
    }

    public void setItemNavigationType(int i) {
        if (this.mNavigationType != i) {
            this.mNavigationType = i;
            if (getMenu() != null) {
                for (int i2 = 0; i2 < getMenu().size(); i2++) {
                    NavigationBarItemView findItemView = findItemView(getMenu().getItem(i2).getItemId());
                    if (findItemView instanceof COUINavigationItemView) {
                        ((COUINavigationItemView) findItemView).setNavigationType(i);
                    }
                }
            }
        }
    }

    public void setShowPressShadow(boolean z) {
        for (int i = 0; i < getMenu().size(); i++) {
            NavigationBarItemView findItemView = findItemView(getMenu().getItem(i).getItemId());
            if (findItemView instanceof COUINavigationItemView) {
                ((COUINavigationItemView) findItemView).setShowPressShadow(z);
            }
        }
    }

    public void setTextSize(int i) {
        this.mTextSize = i;
        if (getMenu() != null) {
            for (int i2 = 0; i2 < getMenu().size(); i2++) {
                NavigationBarItemView findItemView = findItemView(getMenu().getItem(i2).getItemId());
                if (findItemView instanceof COUINavigationItemView) {
                    ((COUINavigationItemView) findItemView).setTextSize(this.mTextSize);
                }
            }
        }
    }
}
