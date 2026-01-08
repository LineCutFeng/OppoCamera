package com.oplus.gallery.pictureeditorpage.common.adapter;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.mla;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.zt1;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;
import com.oplus.gallery.pictureeditorpage.common.adapter.BaseEditRecycleAdapter;
import java.util.ArrayList;
import java.util.List;

@Deprecated
/* loaded from: classes10.dex */
public abstract class BaseEditRecycleAdapter<T> extends RecyclerView.Adapter<BaseRecycleViewHolder> {
    public List<T> d;
    public final Context e;
    public final LayoutInflater f;
    public a<T> g;

    /* renamed from: a  reason: collision with root package name */
    public boolean f15322a = false;
    public int b = -1;
    public int c = -1;
    public final boolean h = true;
    public final boolean i = true;
    public final SparseIntArray j = new SparseIntArray();

    /* loaded from: classes10.dex */
    public interface a<T> {
        void a(Object obj);

        void b(int i, Object obj);
    }

    public BaseEditRecycleAdapter(Context context, ArrayList arrayList) {
        this.e = context;
        this.f = LayoutInflater.from(context);
        this.d = arrayList;
    }

    public static void D(View view, boolean z) {
        if (view.isClickable() != z) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    childAt.setClickable(z);
                    D(childAt, z);
                }
                return;
            }
            view.setClickable(z);
        }
    }

    private static void E(View view, boolean z) {
        if (view.isEnabled() != z) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    childAt.setEnabled(z);
                    E(childAt, z);
                }
                return;
            }
            view.setEnabled(z);
        }
    }

    public BaseRecycleViewHolder A(int i, View view) {
        EditorAnimViewHolder editorAnimViewHolder = new EditorAnimViewHolder(view, (mla) null, new go6());
        G(editorAnimViewHolder);
        return editorAnimViewHolder;
    }

    public abstract int B(int i);

    public abstract void C();

    public final void F(int i) {
        int i2 = this.c;
        this.c = i;
        if (i2 != -1) {
            notifyItemChanged(i2);
        }
        if (i != -1) {
            notifyItemChanged(i);
        }
    }

    public final void G(EditorAnimViewHolder editorAnimViewHolder) {
        View view;
        View view2 = editorAnimViewHolder.itemView;
        if (!(view2 instanceof ViewGroup) || (view = view2.findViewById(R$id.base_editorMenuItem_item_icon)) == null) {
            view = view2;
        }
        editorAnimViewHolder.j(view);
        view2.setOnTouchListener(new View.OnTouchListener(editorAnimViewHolder) { // from class: com.oplus.aiunit.vision.vo1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ BaseRecycleViewHolder f11353a;

            {
                this.f11353a = r1;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                BaseRecycleViewHolder baseRecycleViewHolder = this.f11353a;
                if (action == 0) {
                    ((zia) baseRecycleViewHolder).e();
                    return false;
                } else if (action != 1 && action != 3) {
                    return false;
                } else {
                    ((zia) baseRecycleViewHolder).l();
                    return false;
                }
            }
        });
    }

    public abstract void H();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<T> list = this.d;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(BaseRecycleViewHolder baseRecycleViewHolder, int i) {
        boolean z;
        BaseRecycleViewHolder baseRecycleViewHolder2 = baseRecycleViewHolder;
        z(baseRecycleViewHolder2, i, this.d.get(i));
        this.j.put(baseRecycleViewHolder2.itemView.getId(), i);
        View view = baseRecycleViewHolder2.itemView;
        if (i == this.c) {
            C();
            z = true;
        } else {
            z = false;
        }
        view.setSelected(z);
        View view2 = baseRecycleViewHolder2.itemView;
        if (view2 != null) {
            boolean z2 = this.h;
            view2.setEnabled(z2);
            E(view2, z2);
        }
        View view3 = baseRecycleViewHolder2.itemView;
        if (view3 != null) {
            boolean z3 = this.i;
            view3.setClickable(z3);
            D(view3, z3);
        }
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final BaseRecycleViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        BaseRecycleViewHolder A = A(i, this.f.inflate(B(i), viewGroup, false));
        if (this.g != null) {
            A.itemView.setOnClickListener(new View.OnClickListener(A) { // from class: com.oplus.aiunit.vision.uo1
                public final /* synthetic */ BaseRecycleViewHolder b;

                {
                    this.b = r2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    boolean z;
                    BaseEditRecycleAdapter baseEditRecycleAdapter = BaseEditRecycleAdapter.this;
                    baseEditRecycleAdapter.getClass();
                    int id = view.getId();
                    if (baseEditRecycleAdapter.f15322a || bc3.a() || id == -1 || id != baseEditRecycleAdapter.b) {
                        z = false;
                    } else {
                        if (wp4.a.f11802a) {
                            StringBuilder a2 = be8.a("onClick, viewId: ", id, ", mLastClickViewId: ");
                            a2.append(baseEditRecycleAdapter.b);
                            a2.append(", mIsFastClickEnabled: ");
                            k3c.a(a2, baseEditRecycleAdapter.f15322a, "BaseEditRecycleAdapter", null);
                        } else {
                            kg8.e("BaseEditRecycleAdapter", "onClick, fast click or repeat click, ignore this one!", null);
                        }
                        z = true;
                    }
                    if (!z) {
                        if (wp4.a.f11802a) {
                            sum.a("onClick, viewId: ", id, "BaseEditRecycleAdapter", null);
                        }
                        baseEditRecycleAdapter.b = id;
                        int layoutPosition = this.b.getLayoutPosition();
                        view.getId();
                        Object obj = baseEditRecycleAdapter.d.get(layoutPosition);
                        if (obj != null) {
                            int i2 = baseEditRecycleAdapter.c;
                            baseEditRecycleAdapter.g.b(layoutPosition, obj);
                            if (baseEditRecycleAdapter.c != layoutPosition) {
                                baseEditRecycleAdapter.c = layoutPosition;
                                baseEditRecycleAdapter.g.a(obj);
                            } else {
                                baseEditRecycleAdapter.H();
                                baseEditRecycleAdapter.c = layoutPosition;
                            }
                            baseEditRecycleAdapter.getClass();
                            if (i2 != -1) {
                                baseEditRecycleAdapter.notifyItemChanged(i2);
                            }
                            int i3 = baseEditRecycleAdapter.c;
                            if (i3 != -1) {
                                baseEditRecycleAdapter.notifyItemChanged(i3);
                            }
                        }
                    }
                }
            });
        }
        return A;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(@NonNull BaseRecycleViewHolder baseRecycleViewHolder) {
        BaseRecycleViewHolder baseRecycleViewHolder2 = baseRecycleViewHolder;
        super.onViewRecycled(baseRecycleViewHolder2);
        zt1.a(baseRecycleViewHolder2);
    }

    public abstract void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, T t);
}
