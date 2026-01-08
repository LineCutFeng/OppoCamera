package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.grid.COUIPercentWidthRecyclerView;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.oplus.aiunit.vision.ci5;
import com.support.grid.R$styleable;
import java.util.Arrays;

/* loaded from: classes.dex */
public class COUIGridRecyclerView extends COUIPercentWidthRecyclerView {
    private static final boolean DEBUG = false;
    public static final int GRID_MODE = 0;
    private static final int LARGE_MARGIN = 0;
    private static final int SMALL_MARGIN = 1;
    public static final int SPECIFIC_GAP_MODE = 1;
    public static final int SPECIFIC_SIZE_MODE = 2;
    private static final String TAG = "COUIGridRecyclerView";
    private int mChildGridNumber;
    private float mChildHeight;
    private float mChildMinHeight;
    private float mChildMinWidth;
    private float mChildWidth;
    private int mColumn;
    private int mGridMarginType;
    private int mGridPadding;
    private float mHorizontalGap;
    private boolean mIsIgnoreChildMargin = true;
    private float mMinHorizontalGap;
    private int mType;
    private float mVerticalGap;

    /* loaded from: classes.dex */
    public class GridItemDecoration extends RecyclerView.ItemDecoration {
        public GridItemDecoration() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            if (recyclerView.getChildAdapterPosition(view) % COUIGridRecyclerView.this.mColumn != COUIGridRecyclerView.this.mColumn - 1) {
                float childAdapterPosition = ((float) (recyclerView.getChildAdapterPosition(view) % COUIGridRecyclerView.this.mColumn)) + 1.0f;
                int round = Math.round((float) Math.round(COUIGridRecyclerView.this.mHorizontalGap + ((COUIGridRecyclerView.this.mHorizontalGap * childAdapterPosition) - ((float) Math.round(COUIGridRecyclerView.this.mHorizontalGap * childAdapterPosition)))));
                if (COUIGridRecyclerView.this.isLayoutRTL()) {
                    rect.left = round;
                } else {
                    rect.right = round;
                }
                Log.d(COUIGridRecyclerView.TAG, "   mHorizontalGap = " + COUIGridRecyclerView.this.mHorizontalGap + " horizontalGap = " + round + " getChildAdapterPosition = " + recyclerView.getChildAdapterPosition(view) + " outRect = " + rect);
            }
            if (recyclerView.getChildAdapterPosition(view) < (((int) Math.ceil((double) (((float) recyclerView.mAdapter.getItemCount()) / ((float) COUIGridRecyclerView.this.mColumn)))) - 1) * COUIGridRecyclerView.this.mColumn) {
                rect.bottom = (int) COUIGridRecyclerView.this.mVerticalGap;
            }
        }
    }

    public COUIGridRecyclerView(@NonNull Context context) {
        super(context);
    }

    private void initAttr(AttributeSet attributeSet, int i) {
        if (getContext() != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIGridRecyclerView, i, 0);
            this.mHorizontalGap = obtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_couiHorizontalGap, 0.0f);
            this.mMinHorizontalGap = obtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_minHorizontalGap, 0.0f);
            this.mVerticalGap = obtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_couiVerticalGap, 0.0f);
            this.mChildMinWidth = obtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_childMinWidth, 0.0f);
            this.mChildMinHeight = obtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_childMinHeight, 0.0f);
            this.mChildHeight = obtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_childHeight, 0.0f);
            this.mChildWidth = obtainStyledAttributes.getDimension(R$styleable.COUIGridRecyclerView_childWidth, 0.0f);
            this.mChildGridNumber = obtainStyledAttributes.getInteger(R$styleable.COUIGridRecyclerView_childGridNumber, 0);
            this.mGridMarginType = obtainStyledAttributes.getInteger(R$styleable.COUIGridRecyclerView_gridMarginType, 1);
            this.mType = obtainStyledAttributes.getInteger(R$styleable.COUIGridRecyclerView_specificType, -1);
            obtainStyledAttributes.recycle();
        }
    }

    private void initGrid() {
        setLayoutManager(new COUIGridLayoutManager(getContext()));
        addItemDecoration(new GridItemDecoration());
        setPercentIndentEnabled(false);
    }

    /* access modifiers changed from: private */
    public boolean isLayoutRTL() {
        if (getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.coui.appcompat.grid.COUIPercentWidthRecyclerView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        invalidateItemDecorations();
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

    /* loaded from: classes.dex */
    public class COUIGridLayoutManager extends GridLayoutManager {
        public COUIGridLayoutManager(Context context) {
            super(context, 1);
        }

        private float calculateChildHeight() {
            if (COUIGridRecyclerView.this.mChildHeight != 0.0f) {
                return COUIGridRecyclerView.this.mChildHeight;
            }
            if (COUIGridRecyclerView.this.mChildMinHeight == 0.0f) {
                return 0.0f;
            }
            return COUIGridRecyclerView.this.mChildWidth * (COUIGridRecyclerView.this.mChildMinHeight / COUIGridRecyclerView.this.mChildMinWidth);
        }

        private void calculateInGridMode() {
            MarginType marginType;
            if (COUIGridRecyclerView.this.mGridMarginType == 1) {
                marginType = MarginType.MARGIN_SMALL;
            } else {
                marginType = MarginType.MARGIN_LARGE;
            }
            ResponsiveUIModel chooseMargin = new ResponsiveUIModel(COUIGridRecyclerView.this.getContext(), COUIGridRecyclerView.this.getMeasuredWidth(), UIUtil.getScreenHeightMetrics(COUIGridRecyclerView.this.getContext())).chooseMargin(marginType);
            chooseMargin.chooseMargin(marginType);
            COUIGridRecyclerView cOUIGridRecyclerView = COUIGridRecyclerView.this;
            cOUIGridRecyclerView.mChildWidth = (float) chooseMargin.width(0, cOUIGridRecyclerView.mChildGridNumber - 1);
            COUIGridRecyclerView.this.mHorizontalGap = (float) chooseMargin.gutter();
            COUIGridRecyclerView.this.mGridPadding = chooseMargin.margin();
            COUIGridRecyclerView.this.mColumn = chooseMargin.columnCount() / COUIGridRecyclerView.this.mChildGridNumber;
            StringBuilder sb = new StringBuilder("mChildWidth = ");
            sb.append(COUIGridRecyclerView.this.mChildWidth);
            sb.append(" mHorizontalGap = ");
            sb.append(COUIGridRecyclerView.this.mHorizontalGap);
            sb.append(" mColumn = ");
            sb.append(COUIGridRecyclerView.this.mColumn);
            sb.append(" mGridPadding = ");
            sb.append(COUIGridRecyclerView.this.mGridPadding);
            sb.append(" getWidthWithoutPadding() = ");
            ci5.a(sb, getWidthWithoutPadding(), COUIGridRecyclerView.TAG);
        }

        private void calculateInSpecificGapMode() {
            int widthWithoutPadding = (int) ((COUIGridRecyclerView.this.mHorizontalGap + ((float) getWidthWithoutPadding())) / (COUIGridRecyclerView.this.mChildMinWidth + COUIGridRecyclerView.this.mHorizontalGap));
            COUIGridRecyclerView.this.mColumn = Math.max(1, widthWithoutPadding);
            COUIGridRecyclerView.this.mChildWidth = (((float) getWidthWithoutPadding()) - (COUIGridRecyclerView.this.mHorizontalGap * ((float) (COUIGridRecyclerView.this.mColumn - 1)))) / ((float) COUIGridRecyclerView.this.mColumn);
            COUIGridRecyclerView.this.mChildHeight = calculateChildHeight();
        }

        private void calculateInSpecificSizeMode() {
            int widthWithoutPadding = (int) ((COUIGridRecyclerView.this.mMinHorizontalGap + ((float) getWidthWithoutPadding())) / (COUIGridRecyclerView.this.mChildWidth + COUIGridRecyclerView.this.mMinHorizontalGap));
            COUIGridRecyclerView.this.mColumn = Math.max(1, widthWithoutPadding);
            COUIGridRecyclerView.this.mHorizontalGap = (((float) getWidthWithoutPadding()) - (COUIGridRecyclerView.this.mChildWidth * ((float) COUIGridRecyclerView.this.mColumn))) / ((float) (COUIGridRecyclerView.this.mColumn - 1));
        }

        private int getWidthWithoutPadding() {
            return (getWidth() - getPaddingStart()) - getPaddingEnd();
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager
        public View findReferenceChild(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z, boolean z2) {
            return super.findReferenceChild(recycler, state, z, z2);
        }

        public float getChildWidth() {
            return COUIGridRecyclerView.this.mChildWidth;
        }

        public int getColumnCount() {
            return COUIGridRecyclerView.this.mColumn;
        }

        public float getHorizontalGap() {
            return COUIGridRecyclerView.this.mHorizontalGap;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager
        public void layoutChunk(RecyclerView.Recycler recycler, RecyclerView.State state, LinearLayoutManager.LayoutState layoutState, LinearLayoutManager.LayoutChunkResult layoutChunkResult) {
            boolean z;
            int i;
            int i2;
            int i3;
            int i4;
            boolean z2;
            int i5;
            int i6;
            View next;
            int paddingStart = COUIGridRecyclerView.this.mGridPadding + getPaddingStart();
            View[] viewArr = this.mSet;
            if (viewArr == null || viewArr.length != COUIGridRecyclerView.this.mColumn) {
                this.mSet = new View[COUIGridRecyclerView.this.mColumn];
            }
            int i7 = 0;
            int i8 = 0;
            while (i8 < COUIGridRecyclerView.this.mColumn && layoutState.hasMore(state) && (next = layoutState.next(recycler)) != null) {
                this.mSet[i8] = next;
                i8++;
            }
            if (i8 == 0) {
                layoutChunkResult.mFinished = true;
                return;
            }
            if (layoutState.mItemDirection == 1) {
                z = true;
            } else {
                z = false;
            }
            float f = 0.0f;
            int i9 = 0;
            int i10 = 0;
            float f2 = 0.0f;
            while (i9 < COUIGridRecyclerView.this.mColumn) {
                View view = this.mSet[i9];
                if (view != null) {
                    if (layoutState.mScrapList == null) {
                        if (z) {
                            addView(view);
                        } else {
                            addView(view, i7);
                        }
                    } else if (z) {
                        addDisappearingView(view);
                    } else {
                        addDisappearingView(view, i7);
                    }
                    calculateItemDecorationsForChild(view, this.mDecorInsets);
                    GridLayoutManager.LayoutParams layoutParams = (GridLayoutManager.LayoutParams) view.getLayoutParams();
                    Rect rect = layoutParams.mDecorInsets;
                    int i11 = rect.top + rect.bottom;
                    if (COUIGridRecyclerView.this.mIsIgnoreChildMargin) {
                        i5 = i7;
                    } else {
                        i5 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                    }
                    int i12 = i11 + i5;
                    int i13 = rect.left + rect.right;
                    if (COUIGridRecyclerView.this.mIsIgnoreChildMargin) {
                        i6 = i7;
                    } else {
                        i6 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    }
                    int i14 = i13 + i6;
                    if (COUIGridRecyclerView.this.mChildHeight == f) {
                        COUIGridRecyclerView.this.mChildHeight = (float) ((ViewGroup.MarginLayoutParams) layoutParams).height;
                    }
                    float round = (float) Math.round(COUIGridRecyclerView.this.mChildWidth + f2);
                    float f3 = COUIGridRecyclerView.this.mChildWidth - round;
                    z2 = z;
                    int childMeasureSpec = RecyclerView.LayoutManager.getChildMeasureSpec((int) (round + ((float) rect.left) + ((float) rect.right)), this.mOrientationHelper.getModeInOther(), i14, ((ViewGroup.MarginLayoutParams) layoutParams).width, false);
                    view.measure(childMeasureSpec, RecyclerView.LayoutManager.getChildMeasureSpec(this.mOrientationHelper.getTotalSpace(), getHeightMode(), i12, (int) COUIGridRecyclerView.this.mChildHeight, true));
                    int decoratedMeasurement = this.mOrientationHelper.getDecoratedMeasurement(view);
                    Log.d(COUIGridRecyclerView.TAG, "childWidthSpec = " + View.MeasureSpec.getSize(childMeasureSpec) + " horizontalInsets = " + i14 + " lp.leftMargin = " + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + "  lp.rightMargin = " + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + " decorInsets = " + rect.left + " - " + rect.right + " mCurrentPosition = " + layoutState.mCurrentPosition + " x = " + paddingStart);
                    if (decoratedMeasurement > i10) {
                        i10 = decoratedMeasurement;
                    }
                    f2 = f3;
                } else {
                    z2 = z;
                }
                i9++;
                z = z2;
                i7 = 0;
                f = 0.0f;
            }
            layoutChunkResult.mConsumed = i10;
            int i15 = paddingStart;
            float f4 = 0.0f;
            float f5 = 0.0f;
            for (int i16 = 0; i16 < COUIGridRecyclerView.this.mColumn; i16++) {
                View view2 = this.mSet[i16];
                if (view2 != null) {
                    GridLayoutManager.LayoutParams layoutParams2 = (GridLayoutManager.LayoutParams) view2.getLayoutParams();
                    if (isLayoutRTL()) {
                        int width = getWidth() - i15;
                        i = width;
                        i2 = width - this.mOrientationHelper.getDecoratedMeasurementInOther(view2);
                    } else {
                        i = this.mOrientationHelper.getDecoratedMeasurementInOther(view2) + i15;
                        i2 = i15;
                    }
                    if (layoutState.mLayoutDirection == -1) {
                        int i17 = layoutState.mOffset;
                        i3 = i17;
                        i4 = i17 - layoutChunkResult.mConsumed;
                    } else {
                        int i18 = layoutState.mOffset;
                        i4 = i18;
                        i3 = layoutChunkResult.mConsumed + i18;
                    }
                    layoutDecoratedWithMargins(view2, i2, i4, i, i3);
                    int round2 = Math.round(COUIGridRecyclerView.this.mChildWidth + f4);
                    float f6 = COUIGridRecyclerView.this.mChildWidth - ((float) round2);
                    int round3 = Math.round(COUIGridRecyclerView.this.mHorizontalGap + f5);
                    float f7 = COUIGridRecyclerView.this.mHorizontalGap - ((float) round3);
                    i15 = i15 + round3 + round2;
                    if (layoutParams2.isItemRemoved() || layoutParams2.isItemChanged()) {
                        layoutChunkResult.mIgnoreConsumed = true;
                    }
                    layoutChunkResult.mFocusable |= view2.hasFocusable();
                    f4 = f6;
                    f5 = f7;
                }
            }
            Arrays.fill(this.mSet, (Object) null);
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
            int i = COUIGridRecyclerView.this.mType;
            if (i == 0) {
                calculateInGridMode();
            } else if (i == 1) {
                calculateInSpecificGapMode();
            } else if (i == 2) {
                calculateInSpecificSizeMode();
            }
            if (COUIGridRecyclerView.this.mColumn > 0 && this.mSpanCount != COUIGridRecyclerView.this.mColumn) {
                setSpanCount(COUIGridRecyclerView.this.mColumn);
            }
            super.onLayoutChildren(recycler, state);
        }

        public COUIGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
            super(context, attributeSet, i, i2);
        }

        public COUIGridLayoutManager(Context context, int i) {
            super(context, i);
        }

        public COUIGridLayoutManager(Context context, int i, int i2, boolean z) {
            super(context, i, i2, z);
        }
    }

    public COUIGridRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initAttr(attributeSet, 0);
        initGrid();
    }

    public COUIGridRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initAttr(attributeSet, i);
        initGrid();
    }
}
