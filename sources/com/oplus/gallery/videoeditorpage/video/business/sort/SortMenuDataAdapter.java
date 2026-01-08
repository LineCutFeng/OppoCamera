package com.oplus.gallery.videoeditorpage.video.business.sort;

import android.content.Context;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.uc3;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView;
import com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortUIController;
import com.oplus.gallery.videoeditorpage.video.business.sort.SortMenuDataAdapter;
import com.oplus.gallery.videoeditorpage.video.business.sort.b;
import com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter;
import com.oplus.gallery.videoeditorpage.widget.viewholder.BaseRecycleViewHolder;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class SortMenuDataAdapter extends BaseRecycleAdapter<uc3> {
    public c i;
    public final Vibrator j;
    public BaseRecycleViewHolder k;
    public final ArrayList<Integer> g = new ArrayList<>();
    public b h = null;
    public boolean l = true;

    /* loaded from: classes11.dex */
    public class a implements View.OnLongClickListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ BaseRecycleViewHolder f15797a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(BaseRecycleViewHolder baseRecycleViewHolder) {
            this.f15797a = baseRecycleViewHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            SortMenuDataAdapter sortMenuDataAdapter = SortMenuDataAdapter.this;
            if (sortMenuDataAdapter.j != null) {
                sortMenuDataAdapter.j.vibrate(VibrationEffect.createOneShot(70, -1));
            }
            b bVar = sortMenuDataAdapter.h;
            if (bVar == null) {
                return true;
            }
            EditorSortUIController editorSortUIController = EditorSortUIController.this;
            if (editorSortUIController.u == null) {
                return true;
            }
            BaseRecycleViewHolder baseRecycleViewHolder = this.f15797a;
            editorSortUIController.x = baseRecycleViewHolder.getAbsoluteAdapterPosition();
            editorSortUIController.u.startDrag(baseRecycleViewHolder);
            return true;
        }
    }

    /* loaded from: classes11.dex */
    public interface b {
    }

    /* loaded from: classes11.dex */
    public interface c {
    }

    public SortMenuDataAdapter(Context context, ArrayList arrayList) {
        super(context, arrayList);
        this.j = (Vibrator) context.getSystemService("vibrator");
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter
    public final int B() {
        return R$layout.videoeditor_sort_item_layout;
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter
    /* renamed from: D */
    public final void onBindViewHolder(@NonNull BaseRecycleViewHolder baseRecycleViewHolder, int i) {
        super.onBindViewHolder(baseRecycleViewHolder, i);
        baseRecycleViewHolder.itemView.measure(0, 0);
        int measuredWidth = baseRecycleViewHolder.itemView.getMeasuredWidth();
        ArrayList<Integer> arrayList = this.g;
        if (i < arrayList.size()) {
            arrayList.set(i, Integer.valueOf(measuredWidth));
        } else {
            arrayList.add(Integer.valueOf(measuredWidth));
        }
        baseRecycleViewHolder.itemView.setOnClickListener(new View.OnClickListener(baseRecycleViewHolder) { // from class: com.oplus.aiunit.vision.f1l
            public final /* synthetic */ BaseRecycleViewHolder b;

            {
                this.b = r2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SortMenuDataAdapter sortMenuDataAdapter = SortMenuDataAdapter.this;
                sortMenuDataAdapter.getClass();
                if (!hel.b()) {
                    BaseRecycleViewHolder baseRecycleViewHolder2 = this.b;
                    int adapterPosition = baseRecycleViewHolder2.getAdapterPosition();
                    view.getId();
                    boolean z = false;
                    if (sortMenuDataAdapter.e != adapterPosition) {
                        BaseRecycleViewHolder baseRecycleViewHolder3 = sortMenuDataAdapter.k;
                        if (baseRecycleViewHolder3 != null) {
                            baseRecycleViewHolder3.itemView.setSelected(false);
                        }
                        sortMenuDataAdapter.e = adapterPosition;
                        sortMenuDataAdapter.getClass();
                        sortMenuDataAdapter.k = baseRecycleViewHolder2;
                        EditorSortItemView editorSortItemView = (EditorSortItemView) baseRecycleViewHolder2.itemView;
                        editorSortItemView.setSelected(true);
                        editorSortItemView.setNeedDrawTimelineAxis(true);
                    }
                    SortMenuDataAdapter.c cVar = sortMenuDataAdapter.i;
                    if (cVar != null) {
                        baseRecycleViewHolder2.getBindingAdapterPosition();
                        EditorSortUIController.c cVar2 = ((EditorSortUIController) cVar).w;
                        if (cVar2 != null) {
                            b bVar = (b) cVar2;
                            ch6 ch6 = bVar.f;
                            if (ch6 != null && ch6.J()) {
                                z = true;
                            }
                            if (ch6 != null) {
                                ch6.n0();
                            }
                            List<ipa> U = bVar.U();
                            if (U == null) {
                                kg8.o("EditorSortState", "get current engine timeline is null", null);
                                return;
                            }
                            int i2 = ((EditorSortUIController) bVar.f3646a).A.e;
                            if (i2 >= 0 && i2 < U.size()) {
                                ipa ipa = U.get(i2);
                                long inPoint = ipa.getInPoint();
                                SortMenuDataAdapter sortMenuDataAdapter2 = ((EditorSortUIController) bVar.f3646a).A;
                                if (sortMenuDataAdapter2 == null) {
                                    kg8.l("EditorSortUIController", 3, "[updateSelectedItemPositionInfo] mSortMenuDataAdapter is null!", null);
                                } else {
                                    BaseRecycleViewHolder baseRecycleViewHolder4 = sortMenuDataAdapter2.k;
                                    if (baseRecycleViewHolder4 == null) {
                                        kg8.G(3, "SortMenuDataAdapter", "[currentItemView] mSelectedViewHolder is null.");
                                    } else {
                                        EditorSortItemView editorSortItemView2 = (EditorSortItemView) baseRecycleViewHolder4.itemView;
                                        editorSortItemView2.n = 0;
                                        editorSortItemView2.o = inPoint;
                                        editorSortItemView2.f15793a = true;
                                        kg8.w("EditorSortItemView", 3, "[updateStartPlayPosition] startPlayPosition = " + editorSortItemView2.n + ", startPlayInPoint = " + editorSortItemView2.o + ", index = " + editorSortItemView2.getCurrentIndex());
                                    }
                                }
                                bVar.c.b(ipa.getInPoint() + SDKConfig.CWR_TIME, true);
                                if (z) {
                                    bVar.o0();
                                }
                            }
                        }
                    }
                }
            }
        });
        baseRecycleViewHolder.itemView.setOnLongClickListener(new a(baseRecycleViewHolder));
    }

    public final void F(int i) {
        this.e = i;
        notifyDataSetChanged();
        this.l = true;
    }

    public final void G(@NonNull RecyclerView recyclerView, int i, boolean z) {
        int i2 = this.e;
        if (i != i2) {
            if (!H(recyclerView, i2, false, z)) {
                notifyItemChanged(this.e);
            }
            if (!H(recyclerView, i, true, z)) {
                this.e = i;
                this.l = z;
                notifyItemChanged(i);
            }
        }
    }

    public final boolean H(@NonNull RecyclerView recyclerView, int i, boolean z, boolean z2) {
        BaseRecycleViewHolder baseRecycleViewHolder = (BaseRecycleViewHolder) recyclerView.findViewHolderForAdapterPosition(i);
        if (baseRecycleViewHolder == null) {
            kg8.j(3, "SortMenuDataAdapter", "[updateSelectIndex] The viewHolder is not Displayed. position = " + i);
            return false;
        }
        EditorSortItemView editorSortItemView = (EditorSortItemView) baseRecycleViewHolder.itemView;
        editorSortItemView.d(i);
        editorSortItemView.setNeedDrawTimelineAxis(z2);
        editorSortItemView.setSelected(z);
        if (!z) {
            return true;
        }
        this.e = i;
        editorSortItemView.getId();
        this.k = baseRecycleViewHolder;
        return true;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(@NonNull BaseRecycleViewHolder baseRecycleViewHolder) {
        BaseRecycleViewHolder baseRecycleViewHolder2 = baseRecycleViewHolder;
        super.onViewRecycled(baseRecycleViewHolder2);
        ((EditorSortItemView) baseRecycleViewHolder2.itemView).f();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.videoeditorpage.widget.viewholder.BaseRecycleViewHolder, int, java.lang.Object] */
    @Override // com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter
    public final void z(@NonNull BaseRecycleViewHolder baseRecycleViewHolder, int i, @NonNull uc3 uc3) {
        boolean z;
        uc3 uc32 = uc3;
        StringBuilder sb = new StringBuilder("[bindData] position = ");
        sb.append(baseRecycleViewHolder.getAdapterPosition());
        sb.append(", selected = ");
        boolean z2 = true;
        if (i == this.e) {
            z = true;
        } else {
            z = false;
        }
        al2.b(sb, z, "SortMenuDataAdapter", 3);
        EditorSortItemView editorSortItemView = (EditorSortItemView) baseRecycleViewHolder.itemView;
        editorSortItemView.c(uc32, i);
        if (i != this.e) {
            z2 = false;
        }
        editorSortItemView.setSelected(z2);
        editorSortItemView.setNeedDrawTimelineAxis(this.l);
        if (i == this.e) {
            editorSortItemView.getId();
            this.k = baseRecycleViewHolder;
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter
    @Nullable
    public final void A() {
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter
    public final void C() {
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter
    public final void E() {
    }
}
