package com.coui.appcompat.scroll;

import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes5.dex */
public class COUIFlingLocateHelper {
    private static final int CENTER_ALIGN = 2;
    private static final int INVALID_ALIGN = 0;
    private static final int INVALID_POSITION = -1;
    private static final float ONE = 1.0f;
    private static final int START_ALIGN = 1;
    private static final String TAG = "COUIFlingLocateHelper";
    private Context mContext;
    private OrientationHelper mHorizontalHelper;
    private RecyclerView.LayoutManager mLayoutManager;
    private OnCalculatePreChildDistanceListener mOnCalculatePreChildDistanceListener;
    private COUIRecyclerView mRecyclerView;
    private int mHorizontalItemAlign = 0;
    private boolean mEnableSnapToCenter = true;
    private Interpolator mCustomInterpolator = null;
    private int mCustomDuration = 0;
    private RecyclerView.OnScrollListener mAlignScrollListener = new RecyclerView.OnScrollListener() { // from class: com.coui.appcompat.scroll.COUIFlingLocateHelper.1
        boolean mScrolled = false;

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0 && this.mScrolled) {
                this.mScrolled = false;
                COUIFlingLocateHelper.this.snapToTargetExistingView();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            if (i != 0 || i2 != 0) {
                this.mScrolled = true;
            }
        }
    };

    /* loaded from: classes5.dex */
    public interface OnCalculatePreChildDistanceListener {
        int onCalculatePreChildDistance();

        int onCalculateTargetPosition(int i, int i2);
    }

    private float computeDistancePerChild(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
        int max;
        int childCount = layoutManager.getChildCount();
        if (childCount == 0) {
            return 1.0f;
        }
        View view = null;
        int i = Integer.MIN_VALUE;
        int i2 = Integer.MAX_VALUE;
        View view2 = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = layoutManager.getChildAt(i3);
            int position = layoutManager.getPosition(childAt);
            if (!(position == -1 || position == layoutManager.getItemCount() - 1 || position == 0)) {
                if (position < i2) {
                    view = childAt;
                    i2 = position;
                }
                if (position > i) {
                    view2 = childAt;
                    i = position;
                }
            }
        }
        if (view == null || view2 == null || (max = Math.max(orientationHelper.getDecoratedEnd(view), orientationHelper.getDecoratedEnd(view2)) - Math.min(orientationHelper.getDecoratedStart(view), orientationHelper.getDecoratedStart(view2))) == 0) {
            return 1.0f;
        }
        return (((float) max) * 1.0f) / ((float) ((i - i2) + 1));
    }

    private View findCenterView(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int totalSpace = (orientationHelper.getTotalSpace() / 2) + orientationHelper.getStartAfterPadding();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = layoutManager.getChildAt(i2);
            int abs = Math.abs(((layoutManager.getDecoratedMeasuredWidth(childAt) / 2) + layoutManager.getDecoratedLeft(childAt)) - totalSpace);
            if (abs < i) {
                view = childAt;
                i = abs;
            }
        }
        return view;
    }

    private View findStartView(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
        int i;
        int i2;
        boolean z;
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            boolean z2 = true;
            if (linearLayoutManager.findFirstCompletelyVisibleItemPosition() == layoutManager.getItemCount() - 1) {
                z = true;
            } else {
                z = false;
            }
            if (linearLayoutManager.findLastCompletelyVisibleItemPosition() != layoutManager.getItemCount() - 1) {
                z2 = false;
            }
            if (z || z2) {
                return null;
            }
        }
        if (isRtlMode(this.mContext)) {
            i = orientationHelper.getEndAfterPadding();
        } else {
            i = orientationHelper.getStartAfterPadding();
        }
        int i3 = Integer.MAX_VALUE;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = layoutManager.getChildAt(i4);
            if (isRtlMode(this.mContext)) {
                i2 = orientationHelper.getDecoratedEnd(childAt);
            } else {
                i2 = orientationHelper.getDecoratedStart(childAt);
            }
            int abs = Math.abs(i2 - i);
            if (abs < i3) {
                view = childAt;
                i3 = abs;
            }
        }
        return view;
    }

    private OrientationHelper getHorizontalHelper(@NonNull RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.mHorizontalHelper;
        if (orientationHelper == null || orientationHelper.getLayoutManager() != layoutManager) {
            this.mHorizontalHelper = OrientationHelper.createHorizontalHelper(layoutManager);
        }
        return this.mHorizontalHelper;
    }

    private RecyclerView.LayoutManager getLayoutManager() {
        RecyclerView.LayoutManager layoutManager = this.mLayoutManager;
        if (layoutManager == null || layoutManager != this.mRecyclerView.getLayoutManager()) {
            this.mLayoutManager = this.mRecyclerView.getLayoutManager();
        }
        return this.mLayoutManager;
    }

    private boolean isRtlMode(Context context) {
        if (context != null && context.getResources().getConfiguration().getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    private void smoothScrollBy(int i, int i2) {
        int i3;
        Interpolator interpolator = this.mCustomInterpolator;
        if (interpolator == null || (i3 = this.mCustomDuration) == 0) {
            this.mRecyclerView.smoothScrollBy(i, i2);
        } else {
            this.mRecyclerView.smoothScrollBy(i, i2, interpolator, i3);
        }
    }

    /* access modifiers changed from: private */
    public void snapToTargetExistingView() {
        RecyclerView.LayoutManager layoutManager;
        View findSnapView;
        int i;
        int i2;
        if ((this.mEnableSnapToCenter || this.mHorizontalItemAlign != 2) && (layoutManager = getLayoutManager()) != null && (findSnapView = findSnapView(layoutManager)) != null) {
            int i3 = this.mHorizontalItemAlign;
            if (i3 == 2) {
                int totalSpace = (getHorizontalHelper(layoutManager).getTotalSpace() / 2) + getHorizontalHelper(layoutManager).getStartAfterPadding();
                int itemCount = layoutManager.getItemCount() - 1;
                if (layoutManager.getPosition(findSnapView) == 0) {
                    if (isRtlMode(this.mContext)) {
                        totalSpace = getHorizontalHelper(layoutManager).getEndAfterPadding() - (getHorizontalHelper(layoutManager).getDecoratedMeasurement(findSnapView) / 2);
                    } else {
                        totalSpace = (getHorizontalHelper(layoutManager).getDecoratedMeasurement(findSnapView) / 2) + getHorizontalHelper(layoutManager).getStartAfterPadding();
                    }
                }
                if (layoutManager.getPosition(findSnapView) == itemCount) {
                    if (isRtlMode(this.mContext)) {
                        totalSpace = (getHorizontalHelper(layoutManager).getDecoratedMeasurement(findSnapView) / 2) + getHorizontalHelper(layoutManager).getStartAfterPadding();
                    } else {
                        totalSpace = getHorizontalHelper(layoutManager).getEndAfterPadding() - (getHorizontalHelper(layoutManager).getDecoratedMeasurement(findSnapView) / 2);
                    }
                }
                int decoratedMeasurement = ((getHorizontalHelper(layoutManager).getDecoratedMeasurement(findSnapView) / 2) + getHorizontalHelper(layoutManager).getDecoratedStart(findSnapView)) - totalSpace;
                if (((float) Math.abs(decoratedMeasurement)) > 1.0f) {
                    smoothScrollBy(decoratedMeasurement, 0);
                }
            } else if (i3 == 1) {
                if (isRtlMode(this.mContext)) {
                    i = getHorizontalHelper(layoutManager).getDecoratedEnd(findSnapView);
                    i2 = getHorizontalHelper(layoutManager).getEndAfterPadding();
                } else {
                    i = getHorizontalHelper(layoutManager).getDecoratedStart(findSnapView);
                    i2 = getHorizontalHelper(layoutManager).getStartAfterPadding();
                }
                int i4 = i - i2;
                if (((float) Math.abs(i4)) > 1.0f) {
                    smoothScrollBy(i4, 0);
                }
            }
        }
    }

    public void attachToRecyclerView(COUIRecyclerView cOUIRecyclerView) {
        this.mRecyclerView = cOUIRecyclerView;
        this.mContext = cOUIRecyclerView.getContext();
    }

    public void cancelHorizontalItemAlign() {
        this.mHorizontalItemAlign = 0;
        this.mRecyclerView.removeOnScrollListener(this.mAlignScrollListener);
    }

    public View findSnapView(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.canScrollHorizontally()) {
            int i = this.mHorizontalItemAlign;
            if (i == 2) {
                return findCenterView(layoutManager, getHorizontalHelper(layoutManager));
            }
            if (i == 1) {
                return findStartView(layoutManager, getHorizontalHelper(layoutManager));
            }
        }
        return null;
    }

    public int getHorizontalItemAlign() {
        return this.mHorizontalItemAlign;
    }

    public int getTargetViewDistance(int i) {
        View findSnapView;
        int i2;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        View view;
        int i7;
        int i8;
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        int itemCount = layoutManager.getItemCount();
        if (itemCount == 0 || (findSnapView = findSnapView(layoutManager)) == null) {
            return -1;
        }
        int position = layoutManager.getPosition(findSnapView);
        int i9 = itemCount - 1;
        PointF computeScrollVectorForPosition = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager).computeScrollVectorForPosition(i9);
        if (computeScrollVectorForPosition == null) {
            return -1;
        }
        if (layoutManager.canScrollHorizontally()) {
            OnCalculatePreChildDistanceListener onCalculatePreChildDistanceListener = this.mOnCalculatePreChildDistanceListener;
            if (onCalculatePreChildDistanceListener != null) {
                f = (float) onCalculatePreChildDistanceListener.onCalculatePreChildDistance();
            } else {
                f = computeDistancePerChild(layoutManager, getHorizontalHelper(layoutManager));
            }
            i2 = Math.round(((float) i) / f);
            if (computeScrollVectorForPosition.x < 0.0f) {
                i2 = -i2;
            }
        } else {
            f = 1.0f;
            i2 = 0;
        }
        OnCalculatePreChildDistanceListener onCalculatePreChildDistanceListener2 = this.mOnCalculatePreChildDistanceListener;
        if (onCalculatePreChildDistanceListener2 != null) {
            i3 = onCalculatePreChildDistanceListener2.onCalculateTargetPosition(position, i2);
        } else {
            i3 = i2 + position;
        }
        if (i3 != position && i3 >= 0 && i3 < itemCount) {
            int i10 = this.mHorizontalItemAlign;
            if (i10 == 2) {
                if (layoutManager.getPosition(findSnapView) != 0 || layoutManager.getChildCount() == 0) {
                    view = null;
                } else {
                    view = layoutManager.getChildAt(layoutManager.getChildCount() - 1);
                }
                if (layoutManager.getPosition(findSnapView) == i9 && layoutManager.getChildCount() != 0) {
                    view = layoutManager.getChildAt(0);
                }
                int totalSpace = (getHorizontalHelper(layoutManager).getTotalSpace() / 2) + getHorizontalHelper(layoutManager).getStartAfterPadding();
                if (view != null) {
                    if (isRtlMode(this.mContext)) {
                        i7 = -((int) (((float) (i3 - layoutManager.getPosition(view))) * f));
                    } else {
                        i7 = (int) (((float) (i3 - layoutManager.getPosition(view))) * f);
                    }
                    i8 = (getHorizontalHelper(layoutManager).getDecoratedMeasurement(view) / 2) + getHorizontalHelper(layoutManager).getDecoratedStart(view);
                } else {
                    if (isRtlMode(this.mContext)) {
                        i7 = -((int) (((float) (i3 - layoutManager.getPosition(findSnapView))) * f));
                    } else {
                        i7 = (int) (((float) (i3 - layoutManager.getPosition(findSnapView))) * f);
                    }
                    i8 = (getHorizontalHelper(layoutManager).getDecoratedMeasurement(findSnapView) / 2) + getHorizontalHelper(layoutManager).getDecoratedStart(findSnapView);
                }
                return (i8 + i7) - totalSpace;
            } else if (i10 == 1) {
                if (isRtlMode(this.mContext)) {
                    i4 = getHorizontalHelper(layoutManager).getEndAfterPadding();
                } else {
                    i4 = getHorizontalHelper(layoutManager).getStartAfterPadding();
                }
                if (isRtlMode(this.mContext)) {
                    i5 = getHorizontalHelper(layoutManager).getDecoratedEnd(findSnapView);
                } else {
                    i5 = getHorizontalHelper(layoutManager).getDecoratedStart(findSnapView);
                }
                int i11 = i3 - position;
                if (isRtlMode(this.mContext)) {
                    i6 = -((int) (((float) i11) * f));
                } else {
                    i6 = (int) (((float) i11) * f);
                }
                return (i5 + i6) - i4;
            }
        }
        return -1;
    }

    public void setCustomSmooth(Interpolator interpolator, int i) {
        this.mCustomInterpolator = interpolator;
        this.mCustomDuration = i;
    }

    public void setEnableSnapToCenter(boolean z) {
        this.mEnableSnapToCenter = z;
    }

    public void setHorizontalItemAlign(int i) {
        this.mHorizontalItemAlign = i;
        this.mRecyclerView.addOnScrollListener(this.mAlignScrollListener);
    }

    public void setOnCalculatePreChildDistanceListener(OnCalculatePreChildDistanceListener onCalculatePreChildDistanceListener) {
        this.mOnCalculatePreChildDistanceListener = onCalculatePreChildDistanceListener;
    }

    public void trySnapToTargetExistingView() {
        if (this.mHorizontalItemAlign != 0) {
            snapToTargetExistingView();
        }
    }
}
