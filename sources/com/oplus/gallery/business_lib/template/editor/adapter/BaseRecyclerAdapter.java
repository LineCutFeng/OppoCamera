package com.oplus.gallery.business_lib.template.editor.adapter;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.au1;
import com.oplus.aiunit.vision.bc3;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.fy1;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mz4;
import com.oplus.aiunit.vision.rga;
import com.oplus.aiunit.vision.zt1;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class BaseRecyclerAdapter<T extends fy1> extends RecyclerView.Adapter<BaseRecycleViewHolder> implements rga {
    public List<T> c;
    public final Context d;
    public final LayoutInflater e;
    public a<T> f;

    /* renamed from: a  reason: collision with root package name */
    public boolean f13607a = false;
    public int b = -1;
    public boolean g = true;
    public final boolean h = true;
    public final SparseIntArray i = new SparseIntArray();
    public boolean j = false;
    public int k = -1;
    public boolean l = true;
    public boolean m = false;
    public int n = 0;

    /* loaded from: classes8.dex */
    public interface a<T> {
        void H(View view, int i, T t);

        void J(View view, int i, T t);

        void i(View view, int i, T t);
    }

    public BaseRecyclerAdapter(Context context, List<T> list) {
        this.d = context;
        this.e = LayoutInflater.from(context);
        if (list != null && !list.isEmpty()) {
            for (T t : list) {
                t.setSelected(false);
            }
        }
        this.c = list;
    }

    public static boolean H(int i, List list) {
        if (list == null || i < 0 || i >= list.size()) {
            return false;
        }
        return true;
    }

    public static void M(View view, boolean z) {
        if (!(view == null || view.isEnabled() == z)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    M(childAt, z);
                    childAt.setEnabled(z);
                }
                return;
            }
            view.setEnabled(z);
        }
    }

    public static void N(View view, boolean z) {
        if (view.isSelected() != z) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    childAt.setSelected(z);
                    N(childAt, z);
                }
                return;
            }
            view.setSelected(z);
        }
    }

    public boolean A(int i) {
        if (this.f13607a || bc3.a() || i != this.b) {
            return false;
        }
        if (EditorLinearListView.D) {
            StringBuilder a2 = be8.a("onClick, viewId: ", i, ", mLastClickViewId: ");
            a2.append(this.b);
            a2.append(", mIsFastClickEnabled: ");
            mz4.c(a2, this.f13607a, "BaseRecycleAdapter");
            return true;
        }
        kg8.d("BaseRecycleAdapter", "onClick, fast click or repeat click, ignore this one!");
        return true;
    }

    public void B() {
        if (!this.l) {
            this.l = true;
            List<T> list = this.c;
            if (list != null && !list.isEmpty()) {
                for (int i = 0; i < this.c.size(); i++) {
                    if (this.c.get(i).isSelected()) {
                        L(i);
                    }
                }
            }
            this.k = -1;
            this.l = false;
        }
    }

    public BaseRecycleViewHolder C(int i, @NonNull View view) {
        return new BaseRecycleViewHolder(view);
    }

    public abstract int D(int i);

    public final T E(int i) {
        int i2;
        List<T> list = this.c;
        if (H(i, list)) {
            return list.get(i);
        }
        if (list != null) {
            i2 = list.size();
        } else {
            i2 = -1;
        }
        kg8.e("BaseRecycleAdapter", cfi.a("getMenuData IndexOutOfBounds index:", i, " mData.size", i2), null);
        return null;
    }

    public final int F() {
        if (this.j) {
            return -1;
        }
        return this.k;
    }

    public final boolean G() {
        List<T> list = this.c;
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < this.c.size(); i++) {
                if (this.c.get(i).isSelected()) {
                    return true;
                }
            }
        }
        return false;
    }

    public void I(int i, int i2, View view) {
        if (i < 0 || i >= getItemCount()) {
            kg8.I("BaseRecycleAdapter", "<itemClickEvent> position outside expectations!");
            return;
        }
        T t = this.c.get(i);
        if (t != null) {
            a<T> aVar = this.f;
            if (aVar != null) {
                aVar.i(view, i, t);
            }
            P(view, i, t);
        }
        Q(i);
    }

    /* renamed from: J */
    public void onBindViewHolder(BaseRecycleViewHolder baseRecycleViewHolder, int i) {
        boolean z;
        if (i < 0 || i >= getItemCount()) {
            StringBuilder a2 = be8.a("onBindViewHolder Array Index Out Of Bounds, position = ", i, ", size = ");
            a2.append(getItemCount());
            kg8.l("BaseRecycleAdapter", 3, a2.toString(), null);
            return;
        }
        T t = this.c.get(i);
        this.i.put(baseRecycleViewHolder.itemView.getId(), i);
        View view = baseRecycleViewHolder.itemView;
        boolean isSelected = t.isSelected();
        if (view != null) {
            view.setSelected(isSelected);
            N(view, isSelected);
        }
        View view2 = baseRecycleViewHolder.itemView;
        if (!this.g || !t.isEnable()) {
            z = false;
        } else {
            z = true;
        }
        if (view2 != null) {
            M(view2, z);
            view2.setEnabled(z);
        }
        View view3 = baseRecycleViewHolder.itemView;
        if (view3 != null) {
            view3.setClickable(this.h);
        }
        z(baseRecycleViewHolder, i, t);
    }

    /* renamed from: K */
    public BaseRecycleViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view;
        if (D(i) != 0) {
            view = this.e.inflate(D(i), viewGroup, false);
        } else {
            view = null;
        }
        BaseRecycleViewHolder C = C(i, view);
        C.itemView.setOnClickListener(new au1(0, this, C));
        return C;
    }

    public void L(int i) {
        T t;
        List<T> list = this.c;
        if (list != null && !list.isEmpty() && i <= this.c.size() - 1 && i >= 0 && (t = this.c.get(i)) != null) {
            P(null, i, t);
        }
    }

    public void O(List<T> list) {
        if (list != null && !list.isEmpty()) {
            for (T t : list) {
                t.setSelected(false);
            }
        }
        this.c = list;
        notifyDataSetChanged();
    }

    public final void P(View view, int i, T t) {
        int i2;
        List<T> list;
        T t2;
        if (t.isSelectable()) {
            if (!t.isSelected()) {
                if (!this.j && (i2 = this.k) != -1 && (list = this.c) != null && i2 < list.size() && (t2 = this.c.get(this.k)) != null && t2.isSelected() && t2.isSelectable()) {
                    t2.setSelected(false);
                    a<T> aVar = this.f;
                    if (!(aVar == null || view == null)) {
                        aVar.H(view, this.k, t2);
                    }
                    Q(this.k);
                }
                t.setSelected(true);
                this.k = i;
                Q(i);
                a<T> aVar2 = this.f;
                if (!(aVar2 == null || view == null)) {
                    aVar2.J(view, i, t);
                }
            } else if (this.l) {
                t.setSelected(false);
                this.k = -1;
                Q(i);
                a<T> aVar3 = this.f;
                if (!(aVar3 == null || view == null)) {
                    aVar3.H(view, i, t);
                }
            }
            if (this.m) {
                VibratorUtils.e(this.d, VibratorUtils.EffectType.VIBRATE_TYPE_WEAKEST, true);
            }
        }
    }

    public final void Q(int i) {
        if (E(i) != null) {
            notifyItemChanged(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<T> list = this.c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return (long) i;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(@NonNull BaseRecycleViewHolder baseRecycleViewHolder) {
        BaseRecycleViewHolder baseRecycleViewHolder2 = baseRecycleViewHolder;
        super.onViewRecycled(baseRecycleViewHolder2);
        zt1.a(baseRecycleViewHolder2);
    }

    @Override // com.oplus.aiunit.vision.rga
    public final void setOrientation(int i) {
        if (this.n != i) {
            this.n = i;
            notifyDataSetChanged();
        }
    }

    public abstract void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, T t);
}
