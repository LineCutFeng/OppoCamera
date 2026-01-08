package com.oplus.support.dmp.aiask.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

/* loaded from: classes8.dex */
public abstract class SectionedRecyclerViewAdapter<H extends RecyclerView.ViewHolder, VH extends RecyclerView.ViewHolder, F extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public int[] f16047a = null;
    public int[] b = null;
    public boolean[] c = null;
    public boolean[] d = null;
    public int e = 0;

    public abstract int A();

    public int B(int i) {
        return -3;
    }

    public abstract void C();

    public abstract boolean D(int i);

    public abstract void E(RecyclerView.ViewHolder viewHolder, int i);

    public abstract void F();

    public abstract void G(H h, int i);

    public abstract VH H(ViewGroup viewGroup, int i);

    public abstract void I();

    public abstract HeaderViewHolder J(ViewGroup viewGroup);

    public final void K(int i, int i2, int i3, boolean z, boolean z2) {
        this.c[i] = z;
        this.d[i] = z2;
        this.f16047a[i] = i2;
        this.b[i] = i3;
    }

    public final void L() {
        int A = A();
        int i = 0;
        for (int i2 = 0; i2 < A; i2++) {
            boolean D = D(i2);
            C();
            i += z(i2) + (D ? 1 : 0) + 0;
        }
        this.e = i;
        this.f16047a = new int[i];
        this.b = new int[i];
        this.c = new boolean[i];
        this.d = new boolean[i];
        int A2 = A();
        int i3 = 0;
        for (int i4 = 0; i4 < A2; i4++) {
            if (D(i4)) {
                K(i3, i4, 0, true, false);
                i3++;
            }
            for (int i5 = 0; i5 < z(i4); i5++) {
                K(i3, i4, i5, false, false);
                i3++;
            }
            C();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.f16047a == null) {
            L();
        }
        if (i < 0 || i >= getItemCount()) {
            return Integer.MIN_VALUE;
        }
        int i2 = this.f16047a[i];
        int i3 = this.b[i];
        if (this.c == null) {
            L();
        }
        if (this.c[i]) {
            return -1;
        }
        if (this.d == null) {
            L();
        }
        if (this.d[i]) {
            return -2;
        }
        return B(i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        L();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: androidx.recyclerview.widget.RecyclerView$ViewHolder */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = this.f16047a[i];
        int i3 = this.b[i];
        if (this.c == null) {
            L();
        }
        if (this.c[i]) {
            G(viewHolder, i2);
            return;
        }
        if (this.d == null) {
            L();
        }
        if (this.d[i]) {
            F();
        } else {
            E(viewHolder, i3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        boolean z;
        boolean z2 = true;
        if (i == -1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return J(viewGroup);
        }
        if (i != -2) {
            z2 = false;
        }
        if (!z2) {
            return H(viewGroup, i);
        }
        I();
        return null;
    }

    public abstract int z(int i);
}
