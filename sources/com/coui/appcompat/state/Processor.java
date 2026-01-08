package com.coui.appcompat.state;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes5.dex */
public abstract class Processor<T, V extends View> implements ComponentCallbacks {
    private SparseArray<T> mSparseArray;
    private final int mState;
    protected V mView;

    public Processor(int i, @NonNull SparseArray<T> sparseArray) {
        this(null, i, sparseArray);
    }

    public SparseArray<T> getSparseArray() {
        return this.mSparseArray;
    }

    public int getState() {
        return this.mState;
    }

    public boolean isLoadedView() {
        if (this.mView != null) {
            return true;
        }
        return false;
    }

    public abstract void onProcess(@Nullable V v, int i, SparseArray<T> sparseArray);

    public void process() {
        process(this.mView);
    }

    public void release() {
        this.mView = null;
        this.mSparseArray.clear();
        this.mSparseArray = null;
    }

    public void setView(@NonNull V v) {
        if (v != null) {
            this.mView = v;
            return;
        }
        throw new IllegalArgumentException("Processor: setView() params cannot be null!");
    }

    public Processor(@Nullable V v, int i, @NonNull SparseArray<T> sparseArray) {
        if (sparseArray != null) {
            this.mView = v;
            this.mState = i;
            this.mSparseArray = sparseArray;
            return;
        }
        throw new IllegalArgumentException("Processor: the params cannot be null!");
    }

    public void process(V v) {
        if (v != null) {
            onProcess(v, this.mState, this.mSparseArray);
        } else {
            Log.e(getClass().getSimpleName(), "Processor: the parameter mView == null");
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
    }
}
