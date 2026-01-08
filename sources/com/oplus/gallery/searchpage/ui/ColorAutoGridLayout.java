package com.oplus.gallery.searchpage.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.u61;
import com.oplus.gallery.searchpage.R$styleable;

/* loaded from: classes10.dex */
public class ColorAutoGridLayout extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    public final int f15378a;
    public final int b;
    public final int c;

    public ColorAutoGridLayout(Context context) {
        this(context, null, 0);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                if (getPaddingRight() + paddingLeft + measuredWidth > i5) {
                    paddingLeft = getPaddingLeft();
                    paddingTop += i6 + this.b;
                    i7++;
                    i6 = 0;
                    i8 = 0;
                }
                int i10 = marginLayoutParams.leftMargin;
                int i11 = paddingLeft + i10;
                int i12 = marginLayoutParams.topMargin + paddingTop;
                int measuredWidth2 = childAt.getMeasuredWidth() + i10 + paddingLeft;
                int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + paddingTop;
                if (getLayoutDirection() == 0) {
                    childAt.layout(i11, i12, measuredWidth2, measuredHeight);
                } else {
                    childAt.layout(i5 - measuredWidth2, i12, i5 - i11, measuredHeight);
                }
                paddingLeft += measuredWidth;
                int measuredHeight2 = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                if (i8 != childCount - 1) {
                    paddingLeft += this.f15378a;
                }
                i6 = Math.max(i6, measuredHeight2);
                i8++;
                int i13 = this.c;
                if (i7 >= i13) {
                    StringBuilder a2 = bl2.a("onLayout, count = ", childCount, ", mRowCount = ", i13, ", i = ");
                    u61.b(a2, i9, ", viewWidth = ", i5, ", leftOffset = ");
                    u61.b(a2, paddingLeft, ", index = ", i8, ", topOffset = ");
                    a2.append(paddingTop);
                    a2.append(", oneRawHeight = ");
                    a2.append(i6);
                    kg8.d("ColorAutoGridLayout", a2.toString());
                    return;
                }
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int childCount = getChildCount();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                int i11 = i6 + measuredWidth;
                int i12 = this.f15378a;
                if (i7 > 0) {
                    i3 = i12;
                } else {
                    i3 = 0;
                }
                if (i3 + i11 > (size - getPaddingLeft()) - getPaddingRight()) {
                    i10 = Math.max(i10, i6);
                    i8 = i4 + this.b + i8;
                    i9++;
                    i7 = 0;
                } else {
                    if (i7 > 0) {
                        i11 += i12;
                    }
                    measuredWidth = i11;
                    measuredHeight = Math.max(i4, measuredHeight);
                }
                int i13 = childCount - 1;
                int i14 = this.c;
                if (i5 == i13) {
                    int max = Math.max(measuredWidth, i10);
                    i8 += measuredHeight;
                    if (i9 == i14) {
                        i8 -= measuredHeight;
                    }
                    i10 = max;
                }
                int i15 = i7 + 1;
                if (i9 >= i14) {
                    StringBuilder a2 = bl2.a("onMeasure, count = ", childCount, ", mRowCount = ", i14, ", i = ");
                    u61.b(a2, i5, ", width = ", i10, ", height = ");
                    u61.b(a2, i8, ", index = ", i15, ", rawWidth = ");
                    a2.append(measuredWidth);
                    a2.append(", rawHeight = ");
                    a2.append(measuredHeight);
                    kg8.d("ColorAutoGridLayout", a2.toString());
                    i8 = i8;
                    break;
                }
                i9 = i9;
                i6 = measuredWidth;
                i4 = measuredHeight;
                i8 = i8;
                i7 = i15;
            } else if (i5 == childCount - 1) {
                i8 += i4;
                i10 = Math.max(i10, i6);
                i9++;
            }
            i5++;
        }
        if (mode != 1073741824) {
            size = getPaddingRight() + getPaddingLeft() + i10;
        }
        if (mode2 != 1073741824) {
            size2 = getPaddingBottom() + getPaddingTop() + i8;
        }
        setMeasuredDimension(size, size2);
    }

    public ColorAutoGridLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    public ColorAutoGridLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f15378a = 0;
        this.b = 0;
        this.c = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ColorAutoGridLayout);
        this.c = obtainStyledAttributes.getInteger(R$styleable.ColorAutoGridLayout_maxRowCount, 0);
        this.b = obtainStyledAttributes.getDimensionPixelSize(R$styleable.ColorAutoGridLayout_verticalSpace, 0);
        this.f15378a = obtainStyledAttributes.getDimensionPixelSize(R$styleable.ColorAutoGridLayout_horizontalSpace, 0);
        obtainStyledAttributes.recycle();
    }
}
