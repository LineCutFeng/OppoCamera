package com.coui.appcompat.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.support.appcompat.R$styleable;
import com.support.button.R$dimen;

/* loaded from: classes5.dex */
public class COUIButtonLayout extends LinearLayout {
    private int mHorizontalLayoutPadding;
    private int mLimitMaxWidth;
    private int mMaxHeight;
    private int mMaxWidth;
    private int mOrientation;
    private int mVerticalLayoutPadding;
    private boolean isLimitHeight = false;
    private boolean isForceSmallScreenWidth = false;

    public COUIButtonLayout(Context context) {
        super(context);
    }

    private void initResource() {
        this.mOrientation = getOrientation();
        this.mHorizontalLayoutPadding = getResources().getDimensionPixelSize(R$dimen.coui_horizontal_btn_margin);
        this.mVerticalLayoutPadding = getResources().getDimensionPixelSize(R$dimen.coui_horizontal_single_btn_margin);
    }

    private void setPaddingHorizontal(int i) {
        if (i == 0) {
            if (getOrientation() == 0) {
                i = this.mHorizontalLayoutPadding;
            } else {
                i = this.mVerticalLayoutPadding;
            }
        }
        setPaddingRelative(i, getPaddingTop(), i, getPaddingBottom());
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public boolean isForceSmallScreenWidth() {
        return this.isForceSmallScreenWidth;
    }

    public boolean isLimitHeight() {
        return this.isLimitHeight;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int i3 = this.mLimitMaxWidth;
        if (i3 <= 0 || !(mode == Integer.MIN_VALUE || mode == 1073741824)) {
            this.mMaxWidth = View.MeasureSpec.getSize(i);
        } else {
            int min = Math.min(i3, View.MeasureSpec.getSize(i));
            this.mMaxWidth = min;
            i = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        }
        this.mMaxHeight = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }

    public boolean setForceSmallScreenWidth(boolean z) {
        this.isForceSmallScreenWidth = z;
        return z;
    }

    public void setHorizontalLayoutPadding(int i) {
        this.mHorizontalLayoutPadding = i;
        if (getOrientation() == 0) {
            setPaddingHorizontal(this.mHorizontalLayoutPadding);
        }
    }

    public void setLimitHeight(boolean z) {
        this.isLimitHeight = z;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        super.setOrientation(i);
        if (this.mOrientation != i) {
            setPaddingHorizontal(0);
            this.mOrientation = i;
        }
    }

    public void setVerticalLayoutPadding(int i) {
        this.mVerticalLayoutPadding = i;
        if (getOrientation() == 1) {
            setPaddingHorizontal(this.mVerticalLayoutPadding);
        }
    }

    public COUIButtonLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initResource();
        if (getContext() != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIButtonLayout);
            this.mHorizontalLayoutPadding = (int) obtainStyledAttributes.getDimension(R$styleable.COUIButtonLayout_horizontalLayoutPadding, (float) this.mHorizontalLayoutPadding);
            this.mVerticalLayoutPadding = (int) obtainStyledAttributes.getDimension(R$styleable.COUIButtonLayout_verticalLayoutPadding, (float) this.mVerticalLayoutPadding);
            this.mLimitMaxWidth = (int) obtainStyledAttributes.getDimension(R$styleable.COUIButtonLayout_couiLimitMaxWidth, (float) this.mLimitMaxWidth);
            obtainStyledAttributes.recycle();
        }
        setPaddingHorizontal(0);
    }
}
