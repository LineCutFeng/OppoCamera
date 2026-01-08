package com.coui.appcompat.panel;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.support.panel.R$styleable;

/* loaded from: classes5.dex */
public class IgnoreWindowInsetsFrameLayout extends FrameLayout {
    private boolean mCouiPanelEdgeToEdgeEnable;
    private int mWindowInsetsBottomOffset;
    private int mWindowInsetsLeftOffset;
    private int mWindowInsetsRightOffset;
    private int mWindowInsetsTopOffset;
    private boolean mIsIgnoreWindowInsetsLeft = true;
    private boolean mIsIgnoreWindowInsetsTop = true;
    private boolean mIsIgnoreWindowInsetsRight = true;
    private boolean mIsIgnoreWindowInsetsBottom = true;

    public IgnoreWindowInsetsFrameLayout(@NonNull Context context) {
        super(context);
    }

    private void initAttr(AttributeSet attributeSet) {
        if (getContext() != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.IgnoreWindowInsetsFrameLayout);
            this.mIsIgnoreWindowInsetsLeft = obtainStyledAttributes.getBoolean(R$styleable.IgnoreWindowInsetsFrameLayout_ignoreWindowInsetsLeft, true);
            this.mIsIgnoreWindowInsetsTop = obtainStyledAttributes.getBoolean(R$styleable.IgnoreWindowInsetsFrameLayout_ignoreWindowInsetsTop, true);
            this.mIsIgnoreWindowInsetsRight = obtainStyledAttributes.getBoolean(R$styleable.IgnoreWindowInsetsFrameLayout_ignoreWindowInsetsRight, true);
            this.mIsIgnoreWindowInsetsBottom = obtainStyledAttributes.getBoolean(R$styleable.IgnoreWindowInsetsFrameLayout_ignoreWindowInsetsBottom, true);
            obtainStyledAttributes.recycle();
            if (!COUINavigationBarUtil.isGestureNavigation(getContext())) {
                this.mIsIgnoreWindowInsetsBottom = false;
                setFitsSystemWindows(false);
                setClipToPadding(true);
            }
        }
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom;
        if (this.mIsIgnoreWindowInsetsLeft) {
            i = 0;
        } else {
            i = Math.max(0, windowInsets.getSystemWindowInsetLeft() + this.mWindowInsetsLeftOffset);
        }
        if (this.mIsIgnoreWindowInsetsTop) {
            i2 = 0;
        } else {
            i2 = Math.max(0, windowInsets.getSystemWindowInsetTop() + this.mWindowInsetsTopOffset);
        }
        if (this.mIsIgnoreWindowInsetsRight) {
            i3 = 0;
        } else {
            i3 = Math.max(0, windowInsets.getSystemWindowInsetRight() + this.mWindowInsetsRightOffset);
        }
        if (this.mIsIgnoreWindowInsetsBottom) {
            i4 = 0;
        } else {
            if (this.mCouiPanelEdgeToEdgeEnable) {
                i5 = 0;
            }
            i4 = Math.max(0, i5 + this.mWindowInsetsBottomOffset);
        }
        setPadding(i, i2, i3, i4);
        this.mWindowInsetsLeftOffset = 0;
        this.mWindowInsetsTopOffset = 0;
        this.mWindowInsetsRightOffset = 0;
        this.mWindowInsetsBottomOffset = 0;
        return windowInsets.consumeSystemWindowInsets();
    }

    public void setCouiPanelEdgeToEdgeEnable(boolean z) {
        this.mCouiPanelEdgeToEdgeEnable = z;
    }

    public void setIgnoreWindowInsetsBottom(boolean z) {
        this.mIsIgnoreWindowInsetsBottom = z;
    }

    public void setIgnoreWindowInsetsLeft(boolean z) {
        this.mIsIgnoreWindowInsetsLeft = z;
    }

    public void setIgnoreWindowInsetsRight(boolean z) {
        this.mIsIgnoreWindowInsetsRight = z;
    }

    public void setIgnoreWindowInsetsTop(boolean z) {
        this.mIsIgnoreWindowInsetsTop = z;
    }

    public void setWindowInsetsBottomOffset(int i) {
        this.mWindowInsetsBottomOffset = i;
    }

    public void setWindowInsetsLeftOffset(int i) {
        this.mWindowInsetsLeftOffset = i;
    }

    public void setWindowInsetsRightOffset(int i) {
        this.mWindowInsetsRightOffset = i;
    }

    public void setWindowInsetsTopOffset(int i) {
        this.mWindowInsetsTopOffset = i;
    }

    public IgnoreWindowInsetsFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initAttr(attributeSet);
    }

    public IgnoreWindowInsetsFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initAttr(attributeSet);
    }
}
