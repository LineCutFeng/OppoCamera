package com.oplus.gallery.sharepage.sendbyoshare;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.COUILinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.kg8;

/* loaded from: classes10.dex */
public class OShareDeviceLinearLayoutManager extends COUILinearLayoutManager {
    public OShareDeviceLinearLayoutManager(Context context) {
        super(context, 0, false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (Exception e) {
            kg8.o("OShareDeviceLinearLayoutManager", "onLayoutChildren Exception, ", e);
        }
    }

    public OShareDeviceLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
