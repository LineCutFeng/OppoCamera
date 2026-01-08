package com.coui.appcompat.bottomnavigation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DimenRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.coui.appcompat.accessibilityutil.COUIAccessibilityUtil;
import com.coui.appcompat.material.bottomnavigation.BottomNavigationItemView;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.uiutil.UIUtil;
import com.google.android.material.R;
import com.support.bottomnavigation.R$bool;
import com.support.bottomnavigation.R$dimen;
import com.support.bottomnavigation.R$id;
import com.support.bottomnavigation.R$layout;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes5.dex */
public class COUINavigationItemView extends BottomNavigationItemView {
    public static final int TIPS_CIRCLE = 1;
    public static final int TIPS_HIDE = 3;
    public static final int TIPS_OVAL = 2;
    private AccessibilityManager mAccessibilityManager;
    private int mDefRedDotTextOffsetHorizontal;
    private int mLayoutType;
    private COUIMaskEffectDrawable mMaskEffectDrawable;
    private int mNavigationType;
    private Rect mRedDotRect;
    private COUIStateEffectDrawable mStateEffectBackground;
    private int mTextSize;
    private final RectF mItemRect = new RectF();
    private int smallOffsetHorizontal = -2;
    private int bigOffsetHorizontal = 1;
    private int mEnlargeIconSize = getResources().getDimensionPixelSize(R$dimen.coui_navigation_enlarge_icon_size);
    private int mNormalIconSize = getResources().getDimensionPixelSize(R$dimen.coui_navigation_normal_icon_size);
    private int mEnlargeItemHeight = getResources().getDimensionPixelSize(R$dimen.coui_navigation_enlarge_item_height);
    private int mNormalItemHeight = getResources().getDimensionPixelSize(R$dimen.coui_navigation_normal_item_height);
    private int mIconMarginTop = getResources().getDimensionPixelSize(R$dimen.coui_navigation_enlarge_icon_margin_top);
    private int mDefRedDotTextOffsetVertical = getResources().getDimensionPixelSize(R$dimen.coui_navigation_red_dot_with_number_vertical_offset);
    private int mDefRedDotOffset = getResources().getDimensionPixelSize(R$dimen.coui_navigation_red_dot_offset);
    private int[] offset = new int[2];
    private boolean mIsEnlarge = false;
    private boolean mIsEnlargeView = false;
    private boolean mIsShowPressShadow = false;
    private boolean mIsHorizontalView = false;
    private TextView mSmallLabel = (TextView) findViewById(R.id.navigation_bar_item_small_label_view);
    private TextView mLargeLabel = (TextView) findViewById(R.id.navigation_bar_item_large_label_view);
    private ImageView mIcon = (ImageView) findViewById(R.id.navigation_bar_item_icon_view);
    private FrameLayout mIconContainer = (FrameLayout) findViewById(R.id.navigation_bar_item_icon_container);
    private FrameLayout mFlRoot = (FrameLayout) findViewById(R$id.fl_root);
    private COUIHintRedDot mCOUIHintRedDot = (COUIHintRedDot) findViewById(R$id.red_dot);

    public COUINavigationItemView(@NonNull Context context) {
        super(context);
        this.mDefRedDotTextOffsetHorizontal = 0;
        this.mAccessibilityManager = null;
        setTextSize(context.getResources().getDimensionPixelSize(R$dimen.coui_navigation_item_text_size));
        setClipChildren(false);
        setClipToPadding(false);
        setHapticFeedbackEnabled(false);
        this.mDefRedDotTextOffsetHorizontal = context.getResources().getDimensionPixelSize(R$dimen.coui_navigation_red_dot_with_number_horizontal_offset);
        configStateEffectBackground();
        this.mAccessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
    }

    private void configStateEffectBackground() {
        Drawable drawable;
        setDefaultFocusHighlightEnabled(false);
        float dimension = getContext().getResources().getDimension(R$dimen.coui_navigation_item_background_radius);
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = new COUIMaskEffectDrawable(getContext(), 1);
        this.mMaskEffectDrawable = cOUIMaskEffectDrawable;
        cOUIMaskEffectDrawable.setMaskRect(this.mItemRect, dimension, dimension);
        this.mMaskEffectDrawable.enableSelectedState(false);
        this.mMaskEffectDrawable.setMinProgressForTouchEnterAnimation(0.0f);
        Drawable[] drawableArr = new Drawable[2];
        if (getBackground() == null) {
            drawable = new ColorDrawable(0);
        } else {
            drawable = getBackground();
        }
        drawableArr[0] = drawable;
        drawableArr[1] = this.mMaskEffectDrawable;
        COUIStateEffectDrawable cOUIStateEffectDrawable = new COUIStateEffectDrawable(drawableArr);
        this.mStateEffectBackground = cOUIStateEffectDrawable;
        super.setBackground(cOUIStateEffectDrawable);
    }

    public static int dp2px(Context context, int i) {
        return Double.valueOf(((double) (context.getResources().getDisplayMetrics().density * ((float) i))) + 0.5d).intValue();
    }

    private void enlargeSelectView(boolean z) {
        int i;
        int i2;
        int i3;
        if (this.mIsEnlargeView) {
            if (z) {
                i = this.mEnlargeIconSize;
            } else {
                i = this.mNormalIconSize;
            }
            setIconSize(i);
            TextView textView = this.mSmallLabel;
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            textView.setVisibility(i2);
            if (!this.mIsHorizontalView) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mIconContainer.getLayoutParams();
                if (z) {
                    i3 = 0;
                } else {
                    i3 = this.mIconMarginTop;
                }
                layoutParams.setMargins(0, i3, 0, 0);
                this.mIconContainer.setLayoutParams(layoutParams);
            }
        }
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

    private boolean isRtlMode() {
        if (getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    private void layoutRedDot() {
        if (this.mCOUIHintRedDot.getVisibility() != 8) {
            if (this.mRedDotRect == null) {
                this.mRedDotRect = new Rect();
            }
            getOffset(this.offset);
            if (ViewCompat.getLayoutDirection(this) == 1) {
                this.mRedDotRect.set(this.mIconContainer.getLeft(), this.mIconContainer.getTop(), this.mCOUIHintRedDot.getMeasuredWidth() + this.mIconContainer.getLeft(), this.mCOUIHintRedDot.getMeasuredHeight() + this.mIconContainer.getTop());
                Rect rect = this.mRedDotRect;
                int[] iArr = this.offset;
                rect.offset(-iArr[0], -iArr[1]);
            } else {
                this.mRedDotRect.set(this.mIconContainer.getRight() - this.mCOUIHintRedDot.getMeasuredWidth(), this.mIconContainer.getTop(), this.mIconContainer.getRight(), this.mCOUIHintRedDot.getMeasuredHeight() + this.mIconContainer.getTop());
                Rect rect2 = this.mRedDotRect;
                int[] iArr2 = this.offset;
                rect2.offset(iArr2[0], -iArr2[1]);
            }
            COUIHintRedDot cOUIHintRedDot = this.mCOUIHintRedDot;
            Rect rect3 = this.mRedDotRect;
            cOUIHintRedDot.layout(rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
    }

    private void leftToRight() {
        int i;
        int i2;
        int i3 = 0;
        View childAt = this.mFlRoot.getChildAt(0);
        View childAt2 = this.mFlRoot.getChildAt(1);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_navigation_enlarge_icon_horizontal_margin);
        int measuredWidth = ((this.mFlRoot.getMeasuredWidth() - childAt.getMeasuredWidth()) - childAt2.getMeasuredWidth()) - dimensionPixelSize;
        if (measuredWidth > 0) {
            i3 = measuredWidth / 2;
        }
        if (this.mIsEnlargeView) {
            i2 = (this.mFlRoot.getMeasuredWidth() / 2) - (childAt.getMeasuredWidth() / 2);
            i = (childAt.getMeasuredWidth() / 2) + (this.mFlRoot.getMeasuredWidth() / 2);
        } else {
            i = childAt.getMeasuredWidth() + i3;
            i2 = i3;
        }
        childAt.layout(i2, (this.mFlRoot.getMeasuredHeight() / 2) - (childAt.getMeasuredHeight() / 2), i, (childAt.getMeasuredHeight() / 2) + (this.mFlRoot.getMeasuredHeight() / 2));
        int right = childAt.getRight() + dimensionPixelSize;
        int measuredWidth2 = this.mFlRoot.getMeasuredWidth() - i3;
        int measuredHeight = (this.mFlRoot.getMeasuredHeight() / 2) - (childAt2.getMeasuredHeight() / 2);
        int measuredHeight2 = (childAt2.getMeasuredHeight() / 2) + (this.mFlRoot.getMeasuredHeight() / 2);
        childAt2.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2 - right, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824));
        childAt2.layout(right, measuredHeight, measuredWidth2, measuredHeight2);
        if (this.mIsEnlargeView) {
            childAt2.setVisibility(8);
        }
        this.mIsHorizontalView = true;
    }

    private void rightToLeft() {
        int i = 0;
        View childAt = this.mFlRoot.getChildAt(0);
        View childAt2 = this.mFlRoot.getChildAt(1);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_navigation_enlarge_icon_horizontal_margin);
        int measuredWidth = ((this.mFlRoot.getMeasuredWidth() - childAt.getMeasuredWidth()) - childAt2.getMeasuredWidth()) - dimensionPixelSize;
        if (measuredWidth > 0) {
            i = measuredWidth / 2;
        }
        if (this.mIsEnlargeView) {
            childAt.layout((this.mFlRoot.getMeasuredWidth() / 2) - (childAt.getMeasuredWidth() / 2), (this.mFlRoot.getMeasuredHeight() / 2) - (childAt.getMeasuredHeight() / 2), (childAt.getMeasuredWidth() / 2) + (this.mFlRoot.getMeasuredWidth() / 2), (childAt.getMeasuredHeight() / 2) + (this.mFlRoot.getMeasuredHeight() / 2));
        } else {
            int measuredWidth2 = this.mFlRoot.getMeasuredWidth() - i;
            childAt.layout(measuredWidth2 - childAt.getMeasuredWidth(), (this.mFlRoot.getMeasuredHeight() / 2) - (childAt.getMeasuredHeight() / 2), measuredWidth2, (childAt.getMeasuredHeight() / 2) + (this.mFlRoot.getMeasuredHeight() / 2));
        }
        int left = childAt.getLeft() - dimensionPixelSize;
        int measuredHeight = (this.mFlRoot.getMeasuredHeight() / 2) - (childAt2.getMeasuredHeight() / 2);
        int measuredHeight2 = (childAt2.getMeasuredHeight() / 2) + (this.mFlRoot.getMeasuredHeight() / 2);
        childAt2.measure(View.MeasureSpec.makeMeasureSpec(left - i, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824));
        childAt2.layout(i, measuredHeight, left, measuredHeight2);
        if (this.mIsEnlargeView) {
            childAt2.setVisibility(8);
        }
        this.mIsHorizontalView = true;
    }

    public void childLayout(int i) {
        this.mLayoutType = i;
        requestLayout();
    }

    public void clearColorFilter() {
        this.mIcon.clearColorFilter();
    }

    @Override // android.view.View, android.view.ViewGroup
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.mIsShowPressShadow) {
            if (motionEvent.getActionMasked() == 0) {
                this.mStateEffectBackground.setTouched(true);
            }
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                this.mStateEffectBackground.setTouched(false);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public COUIHintRedDot getCOUIHintRedDot() {
        return this.mCOUIHintRedDot;
    }

    @Override // com.coui.appcompat.material.bottomnavigation.BottomNavigationItemView, com.coui.appcompat.material.navigation.NavigationBarItemView
    @DimenRes
    public int getItemDefaultMarginResId() {
        return R$dimen.coui_navigation_enlarge_default_margin;
    }

    @Override // com.coui.appcompat.material.bottomnavigation.BottomNavigationItemView, com.coui.appcompat.material.navigation.NavigationBarItemView
    @LayoutRes
    public int getItemLayoutResId() {
        return R$layout.coui_navigation_item_layout;
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarItemView, androidx.appcompat.view.menu.MenuView.ItemView
    public void initialize(@NonNull MenuItemImpl menuItemImpl, int i) {
        super.initialize(menuItemImpl, i);
        TooltipCompat.setTooltipText(this, "");
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mIsEnlarge) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mFlRoot.getLayoutParams();
            layoutParams.gravity = 80;
            if (this.mIsEnlargeView) {
                layoutParams.height = this.mEnlargeItemHeight;
                setIconSize(this.mNormalIconSize);
                setIconTintList(null);
            } else {
                layoutParams.height = this.mNormalItemHeight;
            }
            this.mFlRoot.setLayoutParams(layoutParams);
            enlargeSelectView(isSelected());
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mCOUIHintRedDot.setPointMode(0);
        this.mCOUIHintRedDot.setPointText("");
        this.mCOUIHintRedDot.setVisibility(4);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (this.mAccessibilityManager.isTouchExplorationEnabled()) {
            return true;
        }
        return onHoverEvent;
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarItemView, android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.mNavigationType == 0) {
            AccessibilityNodeInfoCompat wrap = AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo);
            wrap.setCollectionItemInfo(null);
            wrap.setRoleDescription(null);
            accessibilityNodeInfo.setClassName(COUIAccessibilityUtil.BUTTON_CLASS_NAME);
            accessibilityNodeInfo.setSelected(false);
            wrap.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View, android.view.ViewGroup
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = getContext().getResources().getBoolean(R$bool.is_big_layout);
        if (this.mLayoutType == 1 || !z2) {
            topToBottom();
        } else if (isRtlMode()) {
            rightToLeft();
        } else {
            leftToRight();
        }
        layoutRedDot();
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarItemView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mItemRect.set(0.0f, 0.0f, (float) i, (float) i2);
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

    @Override // com.coui.appcompat.material.navigation.NavigationBarItemView, androidx.appcompat.view.menu.MenuView.ItemView
    public void setChecked(boolean z) {
        enlargeSelectView(z);
        setSelected(z);
    }

    public void setEnlarge(boolean z, boolean z2) {
        this.mIsEnlarge = z;
        this.mIsEnlargeView = z2;
    }

    public void setIconTintForWhite() {
        if (!this.mIsEnlargeView) {
            this.mIcon.setColorFilter(-1);
        }
    }

    public void setNavigationType(int i) {
        if (this.mNavigationType != i) {
            this.mNavigationType = i;
        }
    }

    public void setShowPressShadow(boolean z) {
        this.mIsShowPressShadow = z;
    }

    public void setTextSize(int i) {
        this.mTextSize = i;
        this.mSmallLabel.setTextSize(0, (float) i);
        this.mLargeLabel.setTextSize(0, (float) this.mTextSize);
        requestLayout();
    }

    public void topToBottom() {
        int i;
        View childAt = this.mFlRoot.getChildAt(0);
        View childAt2 = this.mFlRoot.getChildAt(1);
        if (!this.mIsEnlargeView || !isSelected()) {
            i = getResources().getDimensionPixelSize(R$dimen.coui_navigation_icon_margin_top);
        } else {
            i = 0;
        }
        childAt.layout((this.mFlRoot.getMeasuredWidth() / 2) - (childAt.getMeasuredWidth() / 2), i, (childAt.getMeasuredWidth() / 2) + (this.mFlRoot.getMeasuredWidth() / 2), childAt.getMeasuredHeight() + i);
        int measuredWidth = (this.mFlRoot.getMeasuredWidth() / 2) - (childAt2.getMeasuredWidth() / 2);
        int measuredWidth2 = (childAt2.getMeasuredWidth() / 2) + (this.mFlRoot.getMeasuredWidth() / 2);
        int measuredHeight = this.mFlRoot.getMeasuredHeight() - childAt2.getMeasuredHeight();
        Resources resources = getResources();
        int i2 = R$dimen.coui_navigation_icon_margin_top;
        int dimensionPixelSize = measuredHeight - resources.getDimensionPixelSize(i2);
        Resources resources2 = getResources();
        int i3 = R$dimen.coui_navigation_text_margin_top;
        childAt2.layout(measuredWidth, resources2.getDimensionPixelSize(i3) + dimensionPixelSize, measuredWidth2, getResources().getDimensionPixelSize(i3) + (this.mFlRoot.getMeasuredHeight() - getResources().getDimensionPixelSize(i2)));
        if (this.mIsEnlargeView) {
            childAt2.setVisibility(0);
        }
        this.mIsHorizontalView = false;
    }
}
