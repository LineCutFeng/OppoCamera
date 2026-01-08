package com.oplus.gallery.videoeditorpage.widget.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.yt1;
import com.oplus.gallery.videoeditorpage.widget.viewholder.BaseRecycleViewHolder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class BaseRecycleAdapter<T> extends RecyclerView.Adapter<BaseRecycleViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final List<T> f15907a;
    public final Context b;
    public final LayoutInflater c;
    public a<T> d;
    public int e = -1;
    public boolean f = true;

    /* loaded from: classes11.dex */
    public interface a<T> {
        void c(int i, View view, Object obj);

        void i(View view, int i, T t);
    }

    public BaseRecycleAdapter(Context context, ArrayList arrayList) {
        this.b = context;
        this.c = LayoutInflater.from(context);
        this.f15907a = arrayList;
    }

    public abstract int B();

    public abstract void C();

    /* renamed from: D */
    public void onBindViewHolder(BaseRecycleViewHolder baseRecycleViewHolder, int i) {
        boolean z;
        z(baseRecycleViewHolder, i, this.f15907a.get(i));
        View view = baseRecycleViewHolder.itemView;
        if (i == this.e) {
            C();
            z = true;
        } else {
            z = false;
        }
        view.setSelected(z);
    }

    public abstract void E();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<T> list = this.f15907a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return (long) i;
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final BaseRecycleViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        A();
        BaseRecycleViewHolder baseRecycleViewHolder = new BaseRecycleViewHolder(this.c.inflate(B(), viewGroup, false));
        if (this.d != null) {
            baseRecycleViewHolder.itemView.setOnClickListener(new yt1(this, baseRecycleViewHolder));
        }
        return baseRecycleViewHolder;
    }

    public abstract void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, T t);

    public void A() {
    }
}
