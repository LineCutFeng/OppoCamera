package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.oplus.aiunit.vision.kk;
import com.support.preference.R$dimen;
import com.support.preference.R$styleable;

/* loaded from: classes5.dex */
public class COUICustomLinearLayoutForPreference extends LinearLayout {
    private String TAG;
    private boolean mAHavePriority;
    private boolean mBStickToC;
    private int mDefaultMarginEnd;
    private int mMessageLayoutMarginEndInRight;
    private int mReddotMarginEndInRightHasAssignment;
    private int mReddotMarginEndInRightNoAssignment;
    private boolean mSetMessageLayoutMarginEnd;
    private int mViewLowPriorityMinWidth;
    private View viewA;
    private View viewB;
    private View viewC;

    public COUICustomLinearLayoutForPreference(Context context) {
        this(context, null);
    }

    private void customMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight(), View.MeasureSpec.getMode(i));
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom(), View.MeasureSpec.getMode(i2));
        if (this.viewA.getVisibility() != 8) {
            measureChildWithMargins(this.viewA, makeMeasureSpec, 0, makeMeasureSpec2, 0);
            i3 = Math.max(this.viewA.getMeasuredHeight(), 0);
        } else {
            measureChild(this.viewA, View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
            i3 = 0;
        }
        if (this.viewB.getVisibility() != 8) {
            measureChildWithMargins(this.viewB, makeMeasureSpec, 0, makeMeasureSpec2, 0);
            i3 = Math.max(this.viewB.getMeasuredHeight(), i3);
        } else {
            measureChild(this.viewB, View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
        }
        if (this.viewC.getVisibility() != 8) {
            measureChildWithMargins(this.viewC, makeMeasureSpec, 0, makeMeasureSpec2, 0);
            i3 = Math.max(this.viewC.getMeasuredHeight(), i3);
        } else {
            measureChild(this.viewC, View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
        }
        int paddingLeft = getPaddingLeft();
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int i8 = measuredWidth - paddingLeft;
        if (getRealWidthWithMargin(this.viewA) + getRealWidthWithMargin(this.viewB) + getRealWidthWithMargin(this.viewC) > i8) {
            if (this.mAHavePriority) {
                i5 = getRealWidthWithMargin(this.viewC);
                i4 = getMarginWidth(this.viewC);
            } else {
                i5 = getRealWidthWithMargin(this.viewA);
                i4 = getMarginWidth(this.viewA);
            }
            int i9 = i5 - i4;
            int i10 = this.mViewLowPriorityMinWidth;
            if (i9 >= i10) {
                i9 = i10;
            }
            if (this.mAHavePriority) {
                i6 = Math.min(getRealWidthWithMargin(this.viewA), (i8 - (i9 + getMarginWidth(this.viewC))) - getRealWidthWithMargin(this.viewB));
                i7 = measuredWidth - Math.max(measuredWidth - getRealWidthWithMargin(this.viewC), (paddingLeft + i6) + getRealWidthWithMargin(this.viewB));
            } else {
                i7 = Math.min(getRealWidthWithMargin(this.viewC), (i8 - (i9 + getMarginWidth(this.viewA))) - getRealWidthWithMargin(this.viewB));
                i6 = Math.min(getRealWidthWithMargin(this.viewA), (i8 - i7) - getRealWidthWithMargin(this.viewB));
            }
            int realWidthWithMargin = getRealWidthWithMargin(this.viewB);
            if (this.viewA.getVisibility() != 8) {
                View view = this.viewA;
                setChildSize(view, i6 - getMarginWidth(view));
                i3 = Math.max(this.viewA.getMeasuredHeight(), i3);
            }
            if (this.viewB.getVisibility() != 8) {
                View view2 = this.viewB;
                setChildSize(view2, realWidthWithMargin - getMarginWidth(view2));
                i3 = Math.max(this.viewB.getMeasuredHeight(), i3);
            }
            if (this.viewC.getVisibility() != 8) {
                View view3 = this.viewC;
                setChildSize(view3, i7 - getMarginWidth(view3));
                i3 = Math.max(this.viewC.getMeasuredHeight(), i3);
            }
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + i3, View.MeasureSpec.getMode(i2)));
        }
    }

    private int getMarginHeight(View view) {
        if (view.getVisibility() != 8) {
            return ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        }
        return 0;
    }

    private int getMarginLeft(View view) {
        if (view.getVisibility() != 8) {
            return ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin;
        }
        return 0;
    }

    private int getMarginTop(View view) {
        if (view.getVisibility() != 8) {
            return ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin;
        }
        return 0;
    }

    private int getMarginWidth(View view) {
        if (view.getVisibility() != 8) {
            return ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin;
        }
        return 0;
    }

    private int getRealHeight(View view) {
        if (view.getVisibility() != 8) {
            return view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        }
        return 0;
    }

    private int getRealWidthWithMargin(View view) {
        if (view.getVisibility() != 8) {
            return view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin;
        }
        return 0;
    }

    private void init(Context context, AttributeSet attributeSet, int i) {
        setOrientation(0);
        this.mReddotMarginEndInRightNoAssignment = getContext().getResources().getDimensionPixelSize(R$dimen.support_preference_reddot_margin_end_in_right_noassignment);
        this.mReddotMarginEndInRightHasAssignment = getContext().getResources().getDimensionPixelSize(R$dimen.support_preference_reddot_margin_end_in_right_hasassignment);
        this.mMessageLayoutMarginEndInRight = getContext().getResources().getDimensionPixelSize(R$dimen.support_preference_title_margin_end_in_right);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICustomLinearLayoutForPreference, i, 0);
        this.mDefaultMarginEnd = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUICustomLinearLayoutForPreference_couiMessageLayoutMarginEnd, 0);
        this.mBStickToC = obtainStyledAttributes.getBoolean(R$styleable.COUICustomLinearLayoutForPreference_couiBStickToC, this.mBStickToC);
        this.mAHavePriority = obtainStyledAttributes.getBoolean(R$styleable.COUICustomLinearLayoutForPreference_couiAHavePriority, this.mAHavePriority);
        this.mSetMessageLayoutMarginEnd = obtainStyledAttributes.getBoolean(R$styleable.COUICustomLinearLayoutForPreference_couiMarginEndOfA, this.mSetMessageLayoutMarginEnd);
        obtainStyledAttributes.recycle();
        this.mViewLowPriorityMinWidth = context.getResources().getDimensionPixelSize(R$dimen.assignment_in_right_low_priority_min_width);
    }

    private boolean isRtlMode() {
        if (getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    private void setChildSize(View view, int i) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x008e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean setReddotAndMessageLayoutMarginEnd() {
        /*
            r5 = this;
            android.view.View r0 = r5.viewB
            r1 = 1
            if (r0 == 0) goto L_0x0041
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x0041
            android.view.View r0 = r5.viewB
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r0 = (android.widget.LinearLayout.LayoutParams) r0
            android.view.View r2 = r5.viewC
            if (r2 == 0) goto L_0x002f
            int r2 = r2.getVisibility()
            if (r2 == 0) goto L_0x001e
            goto L_0x002f
        L_0x001e:
            int r2 = r0.getMarginEnd()
            int r3 = r5.mReddotMarginEndInRightHasAssignment
            if (r2 == r3) goto L_0x0041
            r0.setMarginEnd(r3)
            android.view.View r2 = r5.viewB
            r2.setLayoutParams(r0)
            goto L_0x003f
        L_0x002f:
            int r2 = r0.getMarginEnd()
            int r3 = r5.mReddotMarginEndInRightNoAssignment
            if (r2 == r3) goto L_0x0041
            r0.setMarginEnd(r3)
            android.view.View r2 = r5.viewB
            r2.setLayoutParams(r0)
        L_0x003f:
            r0 = r1
            goto L_0x0042
        L_0x0041:
            r0 = 0
        L_0x0042:
            boolean r2 = r5.mSetMessageLayoutMarginEnd
            if (r2 == 0) goto L_0x0097
            android.view.View r2 = r5.viewA
            if (r2 == 0) goto L_0x0097
            int r2 = r2.getVisibility()
            if (r2 != 0) goto L_0x0097
            android.view.View r2 = r5.viewB
            if (r2 == 0) goto L_0x005a
            int r2 = r2.getVisibility()
            if (r2 == 0) goto L_0x0065
        L_0x005a:
            android.view.View r2 = r5.viewC
            if (r2 == 0) goto L_0x007e
            int r2 = r2.getVisibility()
            if (r2 == 0) goto L_0x0065
            goto L_0x007e
        L_0x0065:
            android.view.View r2 = r5.viewA
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r2 = (android.widget.LinearLayout.LayoutParams) r2
            int r3 = r2.getMarginEnd()
            int r4 = r5.mMessageLayoutMarginEndInRight
            if (r3 == r4) goto L_0x0097
            r2.setMarginEnd(r4)
            android.view.View r5 = r5.viewA
            r5.setLayoutParams(r2)
            goto L_0x0098
        L_0x007e:
            android.view.View r2 = r5.viewA
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r2 = (android.widget.LinearLayout.LayoutParams) r2
            int r3 = r2.getMarginEnd()
            int r4 = r5.mDefaultMarginEnd
            if (r3 == r4) goto L_0x0097
            r2.setMarginEnd(r4)
            android.view.View r5 = r5.viewA
            r5.setLayoutParams(r2)
            goto L_0x0098
        L_0x0097:
            r1 = r0
        L_0x0098:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.preference.COUICustomLinearLayoutForPreference.setReddotAndMessageLayoutMarginEnd():boolean");
    }

    @Override // android.widget.LinearLayout, android.view.View, android.view.ViewGroup
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int paddingLeft = getPaddingLeft();
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int measuredHeight = (getMeasuredHeight() - getPaddingBottom()) - paddingTop;
        int b = kk.b(measuredHeight, getRealHeight(this.viewA), 2, paddingTop);
        int b2 = kk.b(measuredHeight, getRealHeight(this.viewC), 2, paddingTop);
        int b3 = kk.b(measuredHeight, getRealHeight(this.viewB), 2, paddingTop);
        if (!isRtlMode()) {
            i6 = measuredWidth - getRealWidthWithMargin(this.viewC);
            if (this.mBStickToC) {
                i5 = i6 - getRealWidthWithMargin(this.viewB);
            } else {
                i5 = getRealWidthWithMargin(this.viewA) + paddingLeft;
            }
        } else {
            int realWidthWithMargin = measuredWidth - getRealWidthWithMargin(this.viewA);
            if (this.mBStickToC) {
                i5 = getRealWidthWithMargin(this.viewC) + paddingLeft;
            } else {
                i5 = realWidthWithMargin - getRealWidthWithMargin(this.viewB);
            }
            i6 = paddingLeft;
            paddingLeft = realWidthWithMargin;
        }
        View view = this.viewA;
        view.layout(getMarginLeft(view) + paddingLeft, getMarginTop(this.viewA) + b, ((paddingLeft + getMarginLeft(this.viewA)) + getRealWidthWithMargin(this.viewA)) - getMarginWidth(this.viewA), ((b + getMarginTop(this.viewA)) + getRealHeight(this.viewA)) - getMarginHeight(this.viewA));
        View view2 = this.viewC;
        view2.layout(getMarginLeft(view2) + i6, getMarginTop(this.viewC) + b2, ((i6 + getMarginLeft(this.viewC)) + getRealWidthWithMargin(this.viewC)) - getMarginWidth(this.viewC), ((b2 + getMarginTop(this.viewC)) + getRealHeight(this.viewC)) - getMarginHeight(this.viewC));
        View view3 = this.viewB;
        view3.layout(getMarginLeft(view3) + i5, getMarginTop(this.viewB) + b3, ((i5 + getMarginLeft(this.viewB)) + getRealWidthWithMargin(this.viewB)) - getMarginWidth(this.viewB), ((b3 + getMarginTop(this.viewB)) + getRealHeight(this.viewB)) - getMarginHeight(this.viewB));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.viewA = getChildAt(0);
        this.viewB = getChildAt(1);
        this.viewC = getChildAt(2);
        if (setReddotAndMessageLayoutMarginEnd()) {
            super.onMeasure(i, i2);
        }
        customMeasure(i, i2);
    }

    public COUICustomLinearLayoutForPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUICustomLinearLayoutForPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.TAG = "COUICustomLinearLayout";
        this.mBStickToC = true;
        this.mAHavePriority = true;
        this.mSetMessageLayoutMarginEnd = true;
        init(context, attributeSet, i);
    }
}
