package com.coui.appcompat.grid;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.support.grid.R$styleable;

/* loaded from: classes5.dex */
public class COUIGridLayout extends GridLayout {
    public static final int GRID_MODE = 0;
    private static final int LARGE_MARGIN = 0;
    private static final int SMALL_MARGIN = 1;
    public static final int SPECIFIC_GAP_MODE = 1;
    public static final int SPECIFIC_SIZE_MODE = 2;
    private int[] mBottomMargin;
    private int mChildGridNumber;
    private float mChildHeight;
    private float mChildMinHeight;
    private float mChildMinWidth;
    private float mChildWidth;
    private int mColumn;
    private int[] mEndMargin;
    private int mGridMargin;
    private int mGridMarginType;
    private float[] mGridModeColumnWidth;
    private float mHorizontalGap;
    private boolean mIsIgnoreChildMargin;
    private int[] mMaxHorizontalMargin;
    private int[] mMaxVerticalMargin;
    private float mMinHorizontalGap;
    private ResponsiveUIModel mResponsiveUIModel;
    private int[] mStartMargin;
    private int[] mTopMargin;
    private int mType;
    private float mVerticalGap;

    public COUIGridLayout(Context context) {
        this(context, null);
    }

    private int adjustHorizontalMargin() {
        int[] iArr;
        int i;
        int[] iArr2;
        int i2;
        if (this.mIsIgnoreChildMargin) {
            return 0;
        }
        this.mMaxHorizontalMargin = new int[this.mColumn + 1];
        int i3 = 0;
        for (int i4 = 0; i4 <= this.mColumn; i4++) {
            int i5 = i4;
            while (true) {
                int[] iArr3 = this.mStartMargin;
                if (i5 < iArr3.length) {
                    int i6 = this.mColumn;
                    if (i4 < i6 && (iArr2 = this.mMaxHorizontalMargin)[i4] < (i2 = iArr3[i5])) {
                        iArr2[i4] = i2;
                    }
                    if (i4 > 0 && i5 > 0) {
                        int[] iArr4 = this.mEndMargin;
                        if (i5 <= iArr4.length && (iArr = this.mMaxHorizontalMargin)[i4] < (i = iArr4[i5 - 1])) {
                            iArr[i4] = i;
                        }
                    }
                    i5 += i6;
                }
            }
            i3 += this.mMaxHorizontalMargin[i4];
        }
        return i3;
    }

    private float calculateChildHeight() {
        float f = this.mChildHeight;
        if (f != 0.0f) {
            return f;
        }
        float f2 = this.mChildMinHeight;
        if (f2 == 0.0f) {
            return 0.0f;
        }
        return (f2 / this.mChildMinWidth) * this.mChildWidth;
    }

    private int calculateHorizontalMargin() {
        int i;
        int i2;
        if (this.mIsIgnoreChildMargin) {
            return 0;
        }
        int i3 = 0;
        for (int i4 = 0; i4 <= this.mColumn; i4++) {
            int i5 = i4;
            int i6 = 0;
            while (true) {
                int[] iArr = this.mStartMargin;
                if (i5 < iArr.length) {
                    int i7 = this.mColumn;
                    if (i4 < i7 && i6 < (i2 = iArr[i5])) {
                        i6 = i2;
                    }
                    if (i4 > 0 && i5 > 0) {
                        int[] iArr2 = this.mEndMargin;
                        if (i5 <= iArr2.length && i6 < (i = iArr2[i5 - 1])) {
                            i6 = i;
                        }
                    }
                    i5 += i7;
                }
            }
            i3 += i6;
        }
        return i3;
    }

    private void calculateInGridMode() {
        MarginType marginType;
        if (getContext() != null) {
            if (this.mGridMarginType == 1) {
                marginType = MarginType.MARGIN_SMALL;
            } else {
                marginType = MarginType.MARGIN_LARGE;
            }
            this.mResponsiveUIModel.rebuild(getMeasuredWidth(), UIUtil.getScreenHeightMetrics(getContext())).chooseMargin(marginType);
            this.mGridMargin = this.mResponsiveUIModel.margin();
            this.mHorizontalGap = (float) this.mResponsiveUIModel.gutter();
            int columnCount = this.mResponsiveUIModel.columnCount();
            int i = this.mChildGridNumber;
            this.mColumn = columnCount / i;
            int i2 = 0;
            this.mChildWidth = (float) this.mResponsiveUIModel.width(0, i - 1);
            this.mGridModeColumnWidth = new float[this.mChildGridNumber];
            while (true) {
                int i3 = this.mColumn;
                if (i2 < i3) {
                    float[] fArr = this.mGridModeColumnWidth;
                    ResponsiveUIModel responsiveUIModel = this.mResponsiveUIModel;
                    int i4 = this.mChildGridNumber;
                    int i5 = i2 + 1;
                    fArr[i2] = (float) responsiveUIModel.width(i2 * i4, (i4 * i5) - 1);
                    i2 = i5;
                } else {
                    this.mMaxHorizontalMargin = new int[i3 + 1];
                    return;
                }
            }
        }
    }

    private void calculateInSpecificGapMode() {
        float f = this.mHorizontalGap;
        this.mColumn = Math.max(1, (int) ((((float) getWidthWithoutPadding()) + f) / (f + this.mChildMinWidth)));
        float widthWithoutPadding = (float) (getWidthWithoutPadding() - calculateHorizontalMargin());
        float f2 = this.mHorizontalGap;
        this.mColumn = Math.max(1, (int) ((widthWithoutPadding + f2) / (f2 + this.mChildMinWidth)));
        float widthWithoutPadding2 = (float) (getWidthWithoutPadding() - adjustHorizontalMargin());
        float f3 = this.mHorizontalGap;
        int i = this.mColumn;
        this.mChildWidth = Math.max(0.0f, (widthWithoutPadding2 - (f3 * ((float) (i - 1)))) / ((float) i));
        this.mChildHeight = calculateChildHeight();
    }

    private void calculateInSpecificSizeMode() {
        float f = this.mMinHorizontalGap;
        this.mColumn = Math.max(1, (int) ((((float) getWidthWithoutPadding()) + f) / (f + this.mChildWidth)));
        float widthWithoutPadding = (float) (getWidthWithoutPadding() - calculateHorizontalMargin());
        float f2 = this.mMinHorizontalGap;
        this.mColumn = Math.max(1, (int) ((widthWithoutPadding + f2) / (f2 + this.mChildWidth)));
        float widthWithoutPadding2 = (float) (getWidthWithoutPadding() - adjustHorizontalMargin());
        float f3 = this.mChildWidth;
        int i = this.mColumn;
        this.mHorizontalGap = Math.max(0.0f, (widthWithoutPadding2 - (f3 * ((float) i))) / ((float) (i - 1)));
    }

    private void calculateMargins() {
        int childCount = getChildCount();
        this.mTopMargin = new int[childCount];
        this.mBottomMargin = new int[childCount];
        this.mStartMargin = new int[childCount];
        this.mEndMargin = new int[childCount];
        if (!this.mIsIgnoreChildMargin) {
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                if (childAt.getVisibility() != 8) {
                    this.mTopMargin[i] = marginLayoutParams.topMargin;
                    this.mBottomMargin[i] = marginLayoutParams.bottomMargin;
                    this.mStartMargin[i] = marginLayoutParams.getMarginStart();
                    this.mEndMargin[i] = marginLayoutParams.getMarginEnd();
                    i++;
                }
            }
        }
    }

    private int calculateVerticalMargin(int i) {
        int i2;
        int[] iArr;
        int i3;
        int i4 = 0;
        if (this.mIsIgnoreChildMargin) {
            return 0;
        }
        this.mMaxVerticalMargin = new int[i + 1];
        int i5 = 0;
        while (i4 <= i) {
            int i6 = this.mColumn * i4;
            while (true) {
                i2 = i4 + 1;
                int i7 = this.mColumn;
                if (i6 < i2 * i7) {
                    int[] iArr2 = this.mTopMargin;
                    if (i6 < iArr2.length && (iArr = this.mMaxVerticalMargin)[i4] < (i3 = iArr2[i6])) {
                        iArr[i4] = i3;
                    }
                    if (i4 > 0 && i6 > 0) {
                        int i8 = i6 - i7;
                        int[] iArr3 = this.mBottomMargin;
                        if (i8 < iArr3.length) {
                            int[] iArr4 = this.mMaxVerticalMargin;
                            if (iArr4[i4] < iArr3[i6 - i7]) {
                                iArr4[i4] = iArr3[i6 - i7];
                            }
                        }
                    }
                    i6++;
                }
            }
            i5 += this.mMaxVerticalMargin[i4];
            i4 = i2;
        }
        return i5;
    }

    private int getVisibleChildCount() {
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2).getVisibility() != 8) {
                i++;
            }
        }
        return i;
    }

    private int getWidthWithoutPadding() {
        return (getMeasuredWidth() - getPaddingStart()) - getPaddingEnd();
    }

    private void initAttr(AttributeSet attributeSet) {
        if (getContext() != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIGridLayout);
            this.mHorizontalGap = obtainStyledAttributes.getDimension(R$styleable.COUIGridLayout_couiHorizontalGap, 0.0f);
            this.mMinHorizontalGap = obtainStyledAttributes.getDimension(R$styleable.COUIGridLayout_minHorizontalGap, 0.0f);
            this.mVerticalGap = obtainStyledAttributes.getDimension(R$styleable.COUIGridLayout_couiVerticalGap, 0.0f);
            this.mChildMinWidth = obtainStyledAttributes.getDimension(R$styleable.COUIGridLayout_childMinWidth, 0.0f);
            this.mChildMinHeight = obtainStyledAttributes.getDimension(R$styleable.COUIGridLayout_childMinHeight, 0.0f);
            this.mChildHeight = obtainStyledAttributes.getDimension(R$styleable.COUIGridLayout_childHeight, 0.0f);
            this.mChildWidth = obtainStyledAttributes.getDimension(R$styleable.COUIGridLayout_childWidth, 0.0f);
            this.mChildGridNumber = obtainStyledAttributes.getInteger(R$styleable.COUIGridLayout_childGridNumber, 0);
            this.mGridMarginType = obtainStyledAttributes.getInteger(R$styleable.COUIGridLayout_gridMarginType, 1);
            this.mType = obtainStyledAttributes.getInteger(R$styleable.COUIGridLayout_specificType, 0);
            obtainStyledAttributes.recycle();
        }
    }

    private void initUIManager() {
        if (getContext() != null) {
            this.mResponsiveUIModel = new ResponsiveUIModel(getContext(), 0, 0);
        }
    }

    private boolean isLayoutRTL() {
        if (getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    private int measureHeight(int i, double d) {
        int calculateVerticalMargin = calculateVerticalMargin((int) d);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            return Math.min(size, (int) (((d - 1.0d) * ((double) this.mVerticalGap)) + (((double) this.mChildHeight) * d) + ((double) calculateVerticalMargin)));
        } else if (mode == 0) {
            return (int) (((d - 1.0d) * ((double) this.mVerticalGap)) + (((double) this.mChildHeight) * d) + ((double) calculateVerticalMargin));
        } else if (mode != 1073741824) {
            return 0;
        } else {
            return size;
        }
    }

    @Override // android.widget.GridLayout, android.view.View, android.view.ViewGroup
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int i5;
        int i6;
        int i7;
        int i8;
        super.onLayout(z, i, i2, i3, i4);
        int paddingStart = getPaddingStart() + this.mGridMargin;
        int paddingTop = getPaddingTop();
        int i9 = 0;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (this.mType == 0) {
                f = this.mGridModeColumnWidth[i10 % this.mColumn];
            } else {
                f = this.mChildWidth;
            }
            if (this.mIsIgnoreChildMargin) {
                i5 = 0;
            } else {
                i5 = Math.max(0, this.mMaxHorizontalMargin[i9 % this.mColumn]);
            }
            if (this.mIsIgnoreChildMargin) {
                i6 = 0;
            } else {
                i6 = Math.max(0, this.mMaxVerticalMargin[i9 / this.mColumn]);
            }
            if (childAt.getVisibility() != 8) {
                if (isLayoutRTL()) {
                    i8 = (getWidth() - paddingStart) - i5;
                    i7 = (int) (((float) i8) - f);
                } else {
                    i7 = paddingStart + i5;
                    i8 = (int) (((float) i7) + f);
                }
                int i11 = paddingTop + i6;
                childAt.layout(i7, i11, i8, (int) (((float) i11) + this.mChildHeight));
                i9++;
                if (i9 % this.mColumn == 0) {
                    paddingStart = getPaddingStart() + this.mGridMargin;
                    paddingTop = (int) (((float) paddingTop) + this.mChildHeight + this.mVerticalGap + ((float) i6));
                } else {
                    paddingStart = (int) (((float) paddingStart) + this.mHorizontalGap + f + ((float) i5));
                }
            }
        }
    }

    @Override // android.widget.GridLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        calculateMargins();
        int i3 = this.mType;
        if (i3 == 0) {
            calculateInGridMode();
        } else if (i3 == 1) {
            calculateInSpecificGapMode();
        } else if (i3 == 2) {
            calculateInSpecificSizeMode();
        }
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (this.mChildHeight == 0.0f) {
                this.mChildHeight = (float) childAt.getMeasuredHeight();
            }
            measureChild(childAt, ViewGroup.getChildMeasureSpec(i, 0, (int) this.mChildWidth), ViewGroup.getChildMeasureSpec(i2, 0, (int) this.mChildHeight));
        }
        setMeasuredDimension(View.resolveSizeAndState(View.MeasureSpec.getSize(i), i, 0), measureHeight(i2, Math.ceil((double) (((float) getVisibleChildCount()) / ((float) this.mColumn)))));
    }

    public void setChildGridNumber(int i) {
        this.mChildGridNumber = i;
        requestLayout();
    }

    public void setChildHeight(float f) {
        this.mChildHeight = f;
        requestLayout();
    }

    public void setChildMinHeight(float f) {
        this.mChildMinHeight = f;
        requestLayout();
    }

    public void setChildMinWidth(float f) {
        this.mChildMinWidth = f;
        requestLayout();
    }

    public void setChildWidth(float f) {
        this.mChildWidth = f;
        requestLayout();
    }

    public void setGridMarginType(int i) {
        this.mGridMarginType = i;
        requestLayout();
    }

    public void setHorizontalGap(float f) {
        this.mHorizontalGap = f;
        requestLayout();
    }

    public void setIsIgnoreChildMargin(boolean z) {
        this.mIsIgnoreChildMargin = z;
    }

    public void setMinHorizontalGap(float f) {
        this.mMinHorizontalGap = f;
        requestLayout();
    }

    public void setType(int i) {
        this.mType = i;
        requestLayout();
    }

    public void setVerticalGap(float f) {
        this.mVerticalGap = f;
        requestLayout();
    }

    public COUIGridLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIGridLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public COUIGridLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mIsIgnoreChildMargin = true;
        initUIManager();
        initAttr(attributeSet);
    }
}
