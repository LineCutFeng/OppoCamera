package com.coui.appcompat.state;

import android.util.SparseArray;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;

/* loaded from: classes5.dex */
public class PaddingProcessor extends Processor<Integer, View> {
    public static final int KEY_BOTTOM_PADDING = 2;
    public static final int KEY_END_PADDING = 3;
    public static final int KEY_START_PADDING = 1;
    public static final int KEY_TOP_PADDING = 0;

    /* loaded from: classes5.dex */
    public static class Builder {
        SparseArray<Integer> mSparseArray = new SparseArray<>();
        int mState;
        View mView;

        public Builder(int i) {
            this.mState = i;
        }

        public PaddingProcessor create() {
            return new PaddingProcessor(this.mView, this.mState, this.mSparseArray);
        }

        public Builder setPaddingBottom(int i) {
            this.mSparseArray.put(2, Integer.valueOf(i));
            return this;
        }

        public Builder setPaddingEnd(int i) {
            this.mSparseArray.put(3, Integer.valueOf(i));
            return this;
        }

        public Builder setPaddingStart(int i) {
            this.mSparseArray.put(1, Integer.valueOf(i));
            return this;
        }

        public Builder setPaddingTop(int i) {
            this.mSparseArray.put(0, Integer.valueOf(i));
            return this;
        }

        public Builder with(View view) {
            this.mView = view;
            return this;
        }
    }

    @Override // com.coui.appcompat.state.Processor
    public void onProcess(View view, int i, SparseArray<Integer> sparseArray) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (sparseArray.get(1) != null) {
            i2 = sparseArray.get(1).intValue();
        } else {
            i2 = view.getPaddingStart();
        }
        if (sparseArray.get(0) != null) {
            i3 = sparseArray.get(0).intValue();
        } else {
            i3 = view.getPaddingTop();
        }
        if (sparseArray.get(2) != null) {
            i4 = sparseArray.get(2).intValue();
        } else {
            i4 = view.getPaddingBottom();
        }
        if (sparseArray.get(3) != null) {
            i5 = sparseArray.get(3).intValue();
        } else {
            i5 = view.getPaddingEnd();
        }
        ViewCompat.setPaddingRelative(view, i2, i3, i5, i4);
    }

    private PaddingProcessor(@Nullable View view, int i, SparseArray<Integer> sparseArray) {
        super(view, i, sparseArray);
    }
}
