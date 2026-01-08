package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter;
import com.oplus.gallery.videoeditorpage.widget.viewholder.BaseRecycleViewHolder;
import java.util.List;

/* compiled from: BaseRecycleAdapter.java */
/* loaded from: classes11.dex */
public final class yt1 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseRecycleViewHolder f12705a;
    public final /* synthetic */ BaseRecycleAdapter b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public yt1(BaseRecycleAdapter baseRecycleAdapter, BaseRecycleViewHolder baseRecycleViewHolder) {
        this.b = baseRecycleAdapter;
        this.f12705a = baseRecycleViewHolder;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int layoutPosition = this.f12705a.getLayoutPosition();
        BaseRecycleAdapter baseRecycleAdapter = this.b;
        if (layoutPosition >= 0) {
            List<T> list = baseRecycleAdapter.f15907a;
            if (layoutPosition < list.size()) {
                if (hel.b()) {
                    z2c.a("onItemClicked isDoubleClick pos = ", layoutPosition, "BaseRecycleAdapter", null);
                    return;
                }
                view.getId();
                Object obj = list.get(layoutPosition);
                baseRecycleAdapter.f = true;
                baseRecycleAdapter.d.i(view, layoutPosition, obj);
                int i = baseRecycleAdapter.e;
                if (baseRecycleAdapter.f) {
                    if (i != layoutPosition) {
                        baseRecycleAdapter.e = layoutPosition;
                        baseRecycleAdapter.d.c(layoutPosition, view, obj);
                    } else {
                        baseRecycleAdapter.E();
                        baseRecycleAdapter.e = layoutPosition;
                    }
                    baseRecycleAdapter.getClass();
                    if (i != -1) {
                        baseRecycleAdapter.notifyItemChanged(i);
                    }
                    baseRecycleAdapter.notifyItemChanged(layoutPosition);
                    return;
                }
                return;
            }
        } else {
            baseRecycleAdapter.getClass();
        }
        kg8.e("BaseRecycleAdapter", "onItemClicked position is invalid", null);
    }
}
