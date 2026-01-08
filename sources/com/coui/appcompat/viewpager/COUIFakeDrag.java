package com.coui.appcompat.viewpager;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes5.dex */
public class COUIFakeDrag {
    private int mActualDraggedDistance;
    private final COUIScrollEventAdapter mCOUIScrollEventAdapter;
    private long mFakeDragBeginTime;
    private int mMaximumVelocity;
    private final RecyclerView mRecyclerView;
    private float mRequestedDragDistance;
    private VelocityTracker mVelocityTracker;
    private final COUIViewPager2 mViewPager;

    public COUIFakeDrag(COUIViewPager2 cOUIViewPager2, COUIScrollEventAdapter cOUIScrollEventAdapter, RecyclerView recyclerView) {
        this.mViewPager = cOUIViewPager2;
        this.mCOUIScrollEventAdapter = cOUIScrollEventAdapter;
        this.mRecyclerView = recyclerView;
    }

    private void addFakeMotionEvent(long j, int i, float f, float f2) {
        MotionEvent obtain = MotionEvent.obtain(this.mFakeDragBeginTime, j, i, f, f2, 0);
        this.mVelocityTracker.addMovement(obtain);
        obtain.recycle();
    }

    private void beginFakeVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
            this.mMaximumVelocity = ViewConfiguration.get(this.mViewPager.getContext()).getScaledMaximumFlingVelocity();
            return;
        }
        velocityTracker.clear();
    }

    @UiThread
    public boolean beginFakeDrag() {
        if (this.mCOUIScrollEventAdapter.isDragging()) {
            return false;
        }
        this.mActualDraggedDistance = 0;
        this.mRequestedDragDistance = (float) 0;
        this.mFakeDragBeginTime = SystemClock.uptimeMillis();
        beginFakeVelocityTracker();
        this.mCOUIScrollEventAdapter.notifyBeginFakeDrag();
        if (!this.mCOUIScrollEventAdapter.isIdle()) {
            this.mRecyclerView.stopScroll();
        }
        addFakeMotionEvent(this.mFakeDragBeginTime, 0, 0.0f, 0.0f);
        return true;
    }

    @UiThread
    public boolean endFakeDrag() {
        if (!this.mCOUIScrollEventAdapter.isFakeDragging()) {
            return false;
        }
        this.mCOUIScrollEventAdapter.notifyEndFakeDrag();
        VelocityTracker velocityTracker = this.mVelocityTracker;
        velocityTracker.computeCurrentVelocity(1000, (float) this.mMaximumVelocity);
        if (this.mRecyclerView.fling((int) velocityTracker.getXVelocity(), (int) velocityTracker.getYVelocity())) {
            return true;
        }
        this.mViewPager.snapToPageOpen();
        return true;
    }

    @UiThread
    public boolean fakeDragBy(float f) {
        boolean z;
        int i;
        float f2;
        int i2 = 0;
        if (!this.mCOUIScrollEventAdapter.isFakeDragging()) {
            return false;
        }
        float f3 = this.mRequestedDragDistance - f;
        this.mRequestedDragDistance = f3;
        int round = Math.round(f3 - ((float) this.mActualDraggedDistance));
        this.mActualDraggedDistance += round;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.mViewPager.getOrientation() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = round;
        } else {
            i = 0;
        }
        if (!z) {
            i2 = round;
        }
        float f4 = 0.0f;
        if (z) {
            f2 = this.mRequestedDragDistance;
        } else {
            f2 = 0.0f;
        }
        if (!z) {
            f4 = this.mRequestedDragDistance;
        }
        this.mRecyclerView.scrollBy(i, i2);
        addFakeMotionEvent(uptimeMillis, 2, f2, f4);
        return true;
    }

    public boolean isFakeDragging() {
        return this.mCOUIScrollEventAdapter.isFakeDragging();
    }
}
