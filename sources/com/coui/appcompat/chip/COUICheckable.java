package com.coui.appcompat.chip;

import android.widget.Checkable;
import androidx.annotation.IdRes;
import androidx.annotation.Nullable;
import com.coui.appcompat.chip.COUICheckable;

/* loaded from: classes5.dex */
public interface COUICheckable<T extends COUICheckable<T>> extends Checkable {

    /* loaded from: classes5.dex */
    public interface OnCheckedChangeListener<C> {
        void onCheckedChanged(C c, boolean z);
    }

    @IdRes
    int getId();

    void setInternalOnCheckedChangeListener(@Nullable OnCheckedChangeListener<T> onCheckedChangeListener);
}
