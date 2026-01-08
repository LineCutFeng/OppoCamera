package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseRecycleViewHolder.kt */
/* loaded from: classes8.dex */
public final class zt1 {
    public static final void a(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "<this>");
        if (viewHolder instanceof qz9) {
            ((qz9) viewHolder).onViewRecycled(viewHolder);
        } else {
            kg8.o("BaseRecycleViewHolder", viewHolder.getClass().getSimpleName().concat(" need impl interface HolderViewRecycled"), null);
        }
    }

    public static final void b(RecyclerView.ViewHolder viewHolder, int i) {
        Intrinsics.checkNotNullParameter(viewHolder, "<this>");
        if (viewHolder instanceof krj) {
            ((krj) viewHolder).setSelectedState(i);
        } else {
            kg8.o("BaseRecycleViewHolder", viewHolder.getClass().getSimpleName().concat(" need impl interface Checkable"), null);
        }
    }
}
