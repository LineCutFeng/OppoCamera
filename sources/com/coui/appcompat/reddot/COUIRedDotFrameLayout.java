package com.coui.appcompat.reddot;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.cl2;
import com.oplus.aiunit.vision.to4;
import com.support.reddot.R$dimen;
import com.support.reddot.R$styleable;

/* loaded from: classes5.dex */
public class COUIRedDotFrameLayout extends FrameLayout {
    public static final int CIRCLE_TYPE;
    public static final int RECTANGLE_TYPE;
    String TAG;
    private View mAnchorView;
    private int mAnchorViewShapeType;
    private int mAnchorViewSize;
    private int mCouiDotDiameter;
    private int mCouiDotViewHeight;
    private int mMarginTopAndLeftOfAnchorView;
    private int mMarginTopAndLeftOfReddot;
    private int mRedDotMode;
    private String mRedDotText;
    private COUIHintRedDot mRedDotView;
    private final Runnable mRequestLayoutRunnable;

    public COUIRedDotFrameLayout(@NonNull Context context) {
        this(context, null);
    }

    private void addRedDot() {
        if (this.mRedDotMode != 0) {
            COUIHintRedDot cOUIHintRedDot = new COUIHintRedDot(getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            cOUIHintRedDot.setLayoutParams(layoutParams);
            layoutParams.gravity = 8388661;
            cOUIHintRedDot.setPointMode(this.mRedDotMode);
            int i = this.mRedDotMode;
            if (i == 2 || i == 5) {
                cOUIHintRedDot.setViewHeight(this.mCouiDotViewHeight);
                cOUIHintRedDot.setPointText(this.mRedDotText);
            } else {
                cOUIHintRedDot.setDotDiameter(this.mCouiDotDiameter);
            }
            post(new cl2(0, this, cOUIHintRedDot));
            refresh();
        }
    }

    private void init(AttributeSet attributeSet, int i) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_medium_icon_size);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_large_icon_size);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIRedDotFrameLayout, i, 0);
            this.mRedDotMode = obtainStyledAttributes.getInt(R$styleable.COUIRedDotFrameLayout_couiHintRedPointMode, 0);
            this.mRedDotText = obtainStyledAttributes.getString(R$styleable.COUIRedDotFrameLayout_couiHintRedPointText);
            this.mAnchorViewShapeType = obtainStyledAttributes.getInt(R$styleable.COUIRedDotFrameLayout_anchorViewShapeType, 0);
            this.mAnchorViewSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIRedDotFrameLayout_anchorViewDpSize, dimensionPixelSize);
            obtainStyledAttributes.recycle();
        }
        int i2 = this.mRedDotMode;
        if (i2 != 0) {
            int i3 = this.mAnchorViewSize;
            if (i3 < dimensionPixelSize) {
                if (i2 == 1 || i2 == 4) {
                    this.mCouiDotDiameter = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_small_reddot_size);
                }
                if (this.mAnchorViewShapeType == 0) {
                    int i4 = this.mRedDotMode;
                    if (i4 == 2 || i4 == 5) {
                        this.mMarginTopAndLeftOfAnchorView = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_small_number_topend_margin_rectangle);
                    } else {
                        this.mMarginTopAndLeftOfAnchorView = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_small_icon_topend_margin_rectangle);
                    }
                } else {
                    int i5 = this.mRedDotMode;
                    if (i5 == 1 || i5 == 4) {
                        this.mMarginTopAndLeftOfReddot = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_small_icon_topend_margin_circle);
                    }
                }
            } else if (i3 >= dimensionPixelSize2) {
                if (i2 == 2 || i2 == 5) {
                    this.mCouiDotViewHeight = getResources().getDimensionPixelSize(R$dimen.coui_height_large);
                } else {
                    this.mCouiDotDiameter = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_large_reddot_size);
                }
                if (this.mAnchorViewShapeType == 0) {
                    int i6 = this.mRedDotMode;
                    if (i6 == 2 || i6 == 5) {
                        this.mMarginTopAndLeftOfAnchorView = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_large_number_topend_margin_rectangle);
                    } else {
                        this.mMarginTopAndLeftOfAnchorView = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_large_icon_topend_margin_rectangle);
                    }
                } else {
                    int i7 = this.mRedDotMode;
                    if (i7 == 1 || i7 == 4) {
                        this.mMarginTopAndLeftOfReddot = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_large_icon_topend_margin_circle);
                    }
                }
            } else {
                if (i2 == 1 || i2 == 4) {
                    this.mCouiDotDiameter = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_medium_reddot_size);
                }
                if (this.mAnchorViewShapeType == 0) {
                    int i8 = this.mRedDotMode;
                    if (i8 == 2 || i8 == 5) {
                        this.mMarginTopAndLeftOfAnchorView = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_medium_number_topend_margin_rectangle);
                    } else {
                        this.mMarginTopAndLeftOfAnchorView = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_medium_icon_topend_margin_rectangle);
                    }
                } else {
                    int i9 = this.mRedDotMode;
                    if (i9 == 1 || i9 == 4) {
                        this.mMarginTopAndLeftOfReddot = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_medium_icon_topend_margin_circle);
                    }
                }
            }
            if (this.mRedDotMode == 4) {
                this.mCouiDotDiameter = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_mode_stroke_extra_diameter) + this.mCouiDotDiameter;
            }
            if (this.mRedDotMode == 5) {
                this.mCouiDotViewHeight = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_mode_stroke_extra_diameter) + this.mCouiDotViewHeight;
            }
        }
    }

    private boolean isRtlMode() {
        if (getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    public /* synthetic */ void lambda$addRedDot$0(COUIHintRedDot cOUIHintRedDot) {
        addView(cOUIHintRedDot);
    }

    public /* synthetic */ void lambda$new$1() {
        requestLayout();
    }

    private void refresh() {
        removeCallbacks(this.mRequestLayoutRunnable);
        post(this.mRequestLayoutRunnable);
    }

    private void setChildView() {
        if (this.mRedDotView == null || this.mAnchorView == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt instanceof COUIHintRedDot) {
                    this.mRedDotView = (COUIHintRedDot) childAt;
                } else {
                    this.mAnchorView = childAt;
                }
            }
        }
    }

    public COUIHintRedDot getRedDotView() {
        return this.mRedDotView;
    }

    @Override // android.widget.FrameLayout, android.view.View, android.view.ViewGroup
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.mRedDotMode != 0) {
            View view = this.mAnchorView;
            if (view == null || this.mRedDotView == null) {
                if (view != null && this.mRedDotView == null) {
                    view.layout(0, 0, view.getMeasuredWidth() + 0, this.mAnchorView.getMeasuredHeight());
                }
            } else if (!isRtlMode()) {
                View view2 = this.mAnchorView;
                view2.layout(0, this.mMarginTopAndLeftOfAnchorView, view2.getMeasuredWidth() + 0, this.mAnchorView.getMeasuredHeight() + this.mMarginTopAndLeftOfAnchorView);
                COUIHintRedDot cOUIHintRedDot = this.mRedDotView;
                int width = getWidth() - this.mRedDotView.getWidth();
                int i5 = this.mMarginTopAndLeftOfReddot;
                int width2 = getWidth();
                int i6 = this.mMarginTopAndLeftOfReddot;
                cOUIHintRedDot.layout(width - i5, i5, width2 - i6, this.mRedDotView.getHeight() + i6);
            } else {
                View view3 = this.mAnchorView;
                int i7 = this.mMarginTopAndLeftOfAnchorView;
                view3.layout(i7, i7, view3.getMeasuredWidth() + i7, this.mAnchorView.getMeasuredHeight() + this.mMarginTopAndLeftOfAnchorView);
                COUIHintRedDot cOUIHintRedDot2 = this.mRedDotView;
                int i8 = this.mMarginTopAndLeftOfReddot;
                cOUIHintRedDot2.layout(i8, i8, cOUIHintRedDot2.getWidth() + i8, this.mRedDotView.getHeight() + this.mMarginTopAndLeftOfReddot);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.mRedDotMode != 0) {
            setChildView();
            View view = this.mAnchorView;
            if (view != null && this.mRedDotView != null) {
                setMeasuredDimension(getMeasuredWidth() + this.mMarginTopAndLeftOfAnchorView, getMeasuredHeight() + this.mMarginTopAndLeftOfAnchorView);
            } else if (view != null && this.mRedDotView == null) {
                setMeasuredDimension(view.getWidth(), this.mAnchorView.getHeight());
            }
        }
    }

    public void removeRedDot() {
        COUIHintRedDot cOUIHintRedDot = this.mRedDotView;
        if (cOUIHintRedDot != null) {
            removeView(cOUIHintRedDot);
            this.mRedDotView = null;
            refresh();
        }
    }

    public void showReddot(int i, String str) {
        showReddot(i, str, getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_medium_icon_size), 0);
    }

    public COUIRedDotFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIRedDotFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.TAG = "COUIRedDotFrameLayout";
        this.mRedDotMode = 0;
        this.mAnchorViewShapeType = 0;
        this.mCouiDotViewHeight = getResources().getDimensionPixelSize(R$dimen.coui_height);
        this.mRequestLayoutRunnable = new to4(this, 1);
        init(attributeSet, i);
        addRedDot();
    }

    public void showReddot(int i, String str, int i2, int i3) {
        this.mAnchorViewShapeType = i3;
        this.mAnchorViewSize = i2;
        this.mRedDotMode = i;
        this.mRedDotText = str;
        init(null, 0);
        addRedDot();
    }
}
