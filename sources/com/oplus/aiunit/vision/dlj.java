package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GalleryLinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: SearchResultFragment.java */
/* loaded from: classes10.dex */
public final class dlj extends GalleryLinearLayoutManager {
    public dlj(Context context) {
        super(context, 1, false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void calculateExtraLayoutSpace(@NonNull RecyclerView.State state, @NonNull int[] iArr) {
        iArr[0] = 20000;
        iArr[1] = 20000;
    }
}
