package com.heytap.addon.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ColorResolverGallery;
import android.widget.OplusResolverGallery;
import android.widget.RelativeLayout;
import android.widget.SpinnerAdapter;
import com.heytap.addon.utils.VersionUtils;

/* loaded from: classes6.dex */
public class OplusResolverGallery extends RelativeLayout {
    private ColorResolverGallery mColorResolverGalleryQ;
    private android.widget.OplusResolverGallery mOplusResolverGalleryR;

    /* loaded from: classes6.dex */
    public interface OnGalleryScrollListener {

        /* loaded from: classes6.dex */
        public static class OnGalleryScrollListenerQ implements ColorResolverGallery.OnColorGalleryScrollListener {
            OnGalleryScrollListener mOnGalleryScrollListener;
            OplusResolverGallery mOplusResolverGallery;

            public void onScroll(ColorResolverGallery colorResolverGallery) {
                OnGalleryScrollListener onGalleryScrollListener = this.mOnGalleryScrollListener;
                if (onGalleryScrollListener != null) {
                    onGalleryScrollListener.onScroll(this.mOplusResolverGallery);
                }
            }

            private OnGalleryScrollListenerQ(OnGalleryScrollListener onGalleryScrollListener, OplusResolverGallery oplusResolverGallery) {
                this.mOnGalleryScrollListener = onGalleryScrollListener;
                this.mOplusResolverGallery = oplusResolverGallery;
            }
        }

        /* loaded from: classes6.dex */
        public static class OnGalleryScrollListenerR implements OplusResolverGallery.OnGalleryScrollListener {
            OnGalleryScrollListener mOnGalleryScrollListener;
            OplusResolverGallery mOplusResolverGallery;

            public void onScroll(android.widget.OplusResolverGallery oplusResolverGallery) {
                OnGalleryScrollListener onGalleryScrollListener = this.mOnGalleryScrollListener;
                if (onGalleryScrollListener != null) {
                    onGalleryScrollListener.onScroll(this.mOplusResolverGallery);
                }
            }

            private OnGalleryScrollListenerR(OnGalleryScrollListener onGalleryScrollListener, OplusResolverGallery oplusResolverGallery) {
                this.mOnGalleryScrollListener = onGalleryScrollListener;
                this.mOplusResolverGallery = oplusResolverGallery;
            }
        }

        void onScroll(OplusResolverGallery oplusResolverGallery);
    }

    public OplusResolverGallery(Context context) {
        super(context);
        this.mOplusResolverGalleryR = null;
        this.mColorResolverGalleryQ = null;
    }

    public View getInnerChildAt(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusResolverGalleryR.getChildAt(i);
        }
        return this.mColorResolverGalleryQ.getChildAt(i);
    }

    public int getInnerChildCount() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusResolverGalleryR.getChildCount();
        }
        return this.mColorResolverGalleryQ.getChildCount();
    }

    public final int getInnerHeight() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusResolverGalleryR.getHeight();
        }
        return this.mColorResolverGalleryQ.getHeight();
    }

    public final int getInnerLeft() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusResolverGalleryR.getLeft();
        }
        return this.mColorResolverGalleryQ.getLeft();
    }

    public final int getInnerRight() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusResolverGalleryR.getRight();
        }
        return this.mColorResolverGalleryQ.getRight();
    }

    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusResolverGalleryR.setAdapter(spinnerAdapter);
        } else {
            this.mColorResolverGalleryQ.setAdapter(spinnerAdapter);
        }
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusResolverGalleryR.setOnItemClickListener(onItemClickListener);
        } else {
            this.mColorResolverGalleryQ.setOnItemClickListener(onItemClickListener);
        }
    }

    public void setOnScrollListener(OnGalleryScrollListener onGalleryScrollListener) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusResolverGalleryR.setOnScrollListener(new OnGalleryScrollListener.OnGalleryScrollListenerR(this));
        } else {
            this.mColorResolverGalleryQ.setOnScrollListener(new OnGalleryScrollListener.OnGalleryScrollListenerQ(this));
        }
    }

    public void setSelection(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusResolverGalleryR.setSelection(i);
        } else {
            this.mColorResolverGalleryQ.setSelection(i);
        }
    }

    public OplusResolverGallery(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mOplusResolverGalleryR = null;
        this.mColorResolverGalleryQ = null;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (VersionUtils.greaterOrEqualsToR()) {
            android.widget.OplusResolverGallery oplusResolverGallery = new android.widget.OplusResolverGallery(context, (AttributeSet) null);
            this.mOplusResolverGalleryR = oplusResolverGallery;
            oplusResolverGallery.setSpacing((int) TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics()));
            addView((View) this.mOplusResolverGalleryR, (ViewGroup.LayoutParams) layoutParams);
            return;
        }
        ColorResolverGallery colorResolverGallery = new ColorResolverGallery(context, (AttributeSet) null);
        this.mColorResolverGalleryQ = colorResolverGallery;
        colorResolverGallery.setSpacing((int) TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics()));
        addView((View) this.mColorResolverGalleryQ, (ViewGroup.LayoutParams) layoutParams);
    }

    public OplusResolverGallery(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mOplusResolverGalleryR = null;
        this.mColorResolverGalleryQ = null;
    }

    public OplusResolverGallery(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mOplusResolverGalleryR = null;
        this.mColorResolverGalleryQ = null;
    }
}
