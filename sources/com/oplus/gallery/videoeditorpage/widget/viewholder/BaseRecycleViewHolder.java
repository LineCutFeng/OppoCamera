package com.oplus.gallery.videoeditorpage.widget.viewholder;

import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes11.dex */
public class BaseRecycleViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public final SparseArray<View> f15920a = new SparseArray<>();

    public BaseRecycleViewHolder(View view) {
        super(view);
    }

    public final <T extends View> T D(int i) {
        SparseArray<View> sparseArray = this.f15920a;
        T t = (T) sparseArray.get(i);
        if (t != null) {
            return t;
        }
        T t2 = (T) this.itemView.findViewById(i);
        sparseArray.put(i, t2);
        return t2;
    }
}
