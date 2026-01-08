package com.oplus.gallery.videoeditorpage.video.business.sort;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.meicam.sdk.NvsIconGenerator;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.d1l;
import com.oplus.aiunit.vision.e31;
import com.oplus.aiunit.vision.ee6;
import com.oplus.aiunit.vision.er6;
import com.oplus.aiunit.vision.gr6;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.ir6;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.lr6;
import com.oplus.aiunit.vision.spa;
import com.oplus.aiunit.vision.uc3;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView;
import com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortUIController;
import com.oplus.gallery.videoeditorpage.video.business.sort.SortMenuDataAdapter;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import com.oplus.gallery.videoeditorpage.widget.HorizontalListView;
import com.oplus.gallery.videoeditorpage.widget.viewholder.BaseRecycleViewHolder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public class EditorSortUIController extends EditorBaseUIController<Object> implements SortMenuDataAdapter.c {
    public SortMenuDataAdapter A;
    public ipa B;
    public lr6 C;
    public final int s;
    public HorizontalListView t;
    public ItemTouchHelper u;
    public final ArrayList<uc3> v;
    public c w;
    public int x = -1;
    public int y = -1;
    public boolean z = false;

    /* loaded from: classes11.dex */
    public class b implements SortMenuDataAdapter.b {
        public b() {
        }
    }

    /* loaded from: classes11.dex */
    public interface c {
    }

    public EditorSortUIController(Context context, EditorControlView editorControlView, ee6 ee6, int i, ArrayList arrayList) {
        super(context, editorControlView, ee6);
        this.s = i;
        this.v = arrayList;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final int C(@NonNull AppUiResponder.b bVar) {
        if (kw6.t(bVar)) {
            return R$layout.videoeditor_sort_layout_landscape;
        }
        return R$layout.videoeditor_sort_layout;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void O() {
        super.O();
        this.t = (HorizontalListView) this.j.findViewById(R$id.sort_horizontal_list);
        SortMenuDataAdapter sortMenuDataAdapter = new SortMenuDataAdapter(this.c, this.v);
        this.A = sortMenuDataAdapter;
        sortMenuDataAdapter.F(this.s);
        SortMenuDataAdapter sortMenuDataAdapter2 = this.A;
        sortMenuDataAdapter2.i = this;
        this.t.setAdapter(sortMenuDataAdapter2);
        this.t.setMotionEventSplittingEnabled(false);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new a());
        this.u = itemTouchHelper;
        this.A.h = new b();
        itemTouchHelper.attachToRecyclerView(this.t);
        this.t.setVisibility(4);
        this.t.post(new e31(this, 9));
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void P() {
        NvsIconGenerator nvsIconGenerator;
        ArrayList arrayList;
        super.P();
        lr6 lr6 = this.C;
        if (lr6 != null) {
            this.t.removeOnChildAttachStateChangeListener(lr6);
        }
        if (this.A != null && (nvsIconGenerator = d1l.f3085a) != null) {
            d1l.b bVar = d1l.b;
            if (!(bVar == null || (arrayList = bVar.f3087a) == null)) {
                arrayList.clear();
            }
            nvsIconGenerator.setIconCallback(null);
            if (!nvsIconGenerator.isReleased()) {
                nvsIconGenerator.release();
            }
            d1l.f3085a = null;
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int Q() {
        return R$id.overlap_container;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int T() {
        return R$string.videoeditor_text_menu_sort;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final boolean Y() {
        return true;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void d0(@NonNull AppUiResponder.b bVar) {
        super.d0(bVar);
        this.t.setVisibility(4);
        this.t.post(new e31(this, 9));
    }

    public final void j0(boolean z, int i, int i2, gr6 gr6) {
        boolean z2;
        lr6 lr6;
        HorizontalListView horizontalListView = this.t;
        if (horizontalListView == null) {
            kg8.l("EditorSortUIController", 3, "[scrollToIndex] mHorizontalListView is null", null);
            return;
        }
        HorizontalListView.a aVar = horizontalListView.b;
        if (i2 < aVar.findFirstVisibleItemPosition() || i2 > aVar.findLastVisibleItemPosition()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 || gr6 == null) {
            if (gr6 != null) {
                ir6 ir6 = new ir6(i2, gr6);
                lr6 lr62 = this.C;
                if (lr62 != null) {
                    this.t.removeOnChildAttachStateChangeListener(lr62);
                }
                lr6 lr63 = new lr6(this, ir6);
                this.C = lr63;
                this.t.addOnChildAttachStateChangeListener(lr63);
                RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.t.findViewHolderForAdapterPosition(i2);
                if (!(findViewHolderForAdapterPosition == null || (lr6 = this.C) == null)) {
                    lr6.onChildViewAttachedToWindow(findViewHolderForAdapterPosition.itemView);
                }
            }
            this.t.post(new Runnable(i2, i, z) { // from class: com.oplus.aiunit.vision.jr6
                public final /* synthetic */ int b;
                public final /* synthetic */ int c;
                public final /* synthetic */ boolean d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    EditorSortUIController editorSortUIController = EditorSortUIController.this;
                    SortMenuDataAdapter sortMenuDataAdapter = (SortMenuDataAdapter) editorSortUIController.t.getAdapter();
                    if (sortMenuDataAdapter == null) {
                        kg8.l("EditorSortUIController", 3, "[scrollToIndex] adapter is null!", null);
                        return;
                    }
                    int itemCount = sortMenuDataAdapter.getItemCount() - 1;
                    int visibleItemNum = editorSortUIController.t.getVisibleItemNum();
                    int findFirstVisibleItemPosition = editorSortUIController.t.b.findFirstVisibleItemPosition();
                    int i3 = (findFirstVisibleItemPosition + visibleItemNum) - 1;
                    int i4 = this.b;
                    if (findFirstVisibleItemPosition - i4 == 1) {
                        i4 = findFirstVisibleItemPosition - 1;
                    } else if (i4 - i3 == 1) {
                        i4 = i3 + 1;
                    } else {
                        int i5 = this.c;
                        if (i4 > i5) {
                            i4 = Math.min((visibleItemNum / 2) + i4, itemCount);
                        } else if (i4 < i5) {
                            i4 = Math.max(0, i4 - (visibleItemNum / 2));
                        }
                    }
                    StringBuilder a2 = bl2.a("[scrollToIndex] visibleSize: ", visibleItemNum, ", maxIndex: ", itemCount, ", visibleFirstIndex: ");
                    u61.b(a2, findFirstVisibleItemPosition, ", visibleLastIndex: ", i3, ", targetIndex: ");
                    ij8.b(a2, i4, "EditorSortUIController", 3);
                    if (this.d) {
                        editorSortUIController.t.smoothScrollToPosition(Math.min(i4, itemCount));
                    } else {
                        editorSortUIController.t.scrollToPosition(Math.min(i4, itemCount));
                    }
                }
            });
            return;
        }
        gr6.run();
    }

    public final void k0(long j, long j2, boolean z, int i) {
        HorizontalListView horizontalListView = this.t;
        if (horizontalListView == null) {
            kg8.l("EditorSortUIController", 3, "[setSelectIndex] mHorizontalListView is null!", null);
            return;
        }
        SortMenuDataAdapter sortMenuDataAdapter = this.A;
        if (sortMenuDataAdapter == null) {
            kg8.o("EditorSortUIController", "[setSelectIndex] mSortMenuDataAdapter is null!", null);
            return;
        }
        int i2 = sortMenuDataAdapter.e;
        if (i != i2) {
            if (i != i2) {
                sortMenuDataAdapter.G(horizontalListView, i, false);
            }
            j0(z, i2, i, new gr6(this, j, j2));
            return;
        }
        j0(true, i2, i2, null);
        this.t.post(new Runnable(j, j2) { // from class: com.oplus.aiunit.vision.hr6
            public final /* synthetic */ long b;
            public final /* synthetic */ long c;

            {
                this.b = r2;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                BaseRecycleViewHolder baseRecycleViewHolder = EditorSortUIController.this.A.k;
                if (baseRecycleViewHolder == null) {
                    kg8.G(3, "SortMenuDataAdapter", "[currentItemView] mSelectedViewHolder is null.");
                    return;
                }
                EditorSortItemView editorSortItemView = (EditorSortItemView) baseRecycleViewHolder.itemView;
                editorSortItemView.n = this.b;
                editorSortItemView.o = this.c;
                editorSortItemView.f15793a = true;
                kg8.w("EditorSortItemView", 3, "[updateStartPlayPosition] startPlayPosition = " + editorSortItemView.n + ", startPlayInPoint = " + editorSortItemView.o + ", index = " + editorSortItemView.getCurrentIndex());
            }
        });
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    @NonNull
    public final List<Integer> r() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(R$id.bottom_action_bar));
        arrayList.add(Integer.valueOf(R$id.sort_horizontal_list));
        return arrayList;
    }

    /* loaded from: classes11.dex */
    public class a extends ItemTouchHelper.Callback {
        public a() {
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public final void clearView(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            int i;
            List<ipa> U;
            super.clearView(recyclerView, viewHolder);
            int adapterPosition = viewHolder.getAdapterPosition();
            EditorSortUIController editorSortUIController = EditorSortUIController.this;
            editorSortUIController.y = adapterPosition;
            if (editorSortUIController.z && editorSortUIController.w != null && (i = editorSortUIController.x) >= 0 && adapterPosition >= 0 && i != adapterPosition) {
                SortMenuDataAdapter sortMenuDataAdapter = editorSortUIController.A;
                int i2 = sortMenuDataAdapter.e;
                if (adapterPosition <= i2 && i > i2) {
                    sortMenuDataAdapter.e = i2 + 1;
                } else if (i < i2 && adapterPosition >= i2) {
                    sortMenuDataAdapter.e = i2 - 1;
                }
                int max = Math.max(i, adapterPosition);
                for (int min = Math.min(i, adapterPosition); min <= max; min++) {
                    BaseRecycleViewHolder baseRecycleViewHolder = (BaseRecycleViewHolder) recyclerView.findViewHolderForAdapterPosition(min);
                    if (baseRecycleViewHolder != null) {
                        View view = baseRecycleViewHolder.itemView;
                        if (view instanceof EditorSortItemView) {
                            ((EditorSortItemView) view).d(min);
                        }
                    }
                    sortMenuDataAdapter.notifyItemChanged(min);
                    kg8.b("SortMenuDataAdapter", 3, "[updateMovedIndexes] The viewHolder is not Displayed. position = " + min);
                }
                sortMenuDataAdapter.G(recyclerView, adapterPosition, true);
                c cVar = editorSortUIController.w;
                int i3 = editorSortUIController.x;
                int i4 = editorSortUIController.y;
                b bVar = (b) cVar;
                ch6 ch6 = bVar.f;
                if (ch6 == null) {
                    kg8.o("EditorSortState", "failed to move clip for editor engine is null", null);
                } else {
                    MeicamTimeline t = ch6.t();
                    if (t == null) {
                        kg8.o("EditorSortState", "failed to move clip for timeline is null", null);
                    } else {
                        spa videoTrack = t.getVideoTrack(0);
                        if (videoTrack == null) {
                            kg8.o("EditorSortState", "failed to move clip for video track is null", null);
                        } else {
                            List<ipa> s = videoTrack.s();
                            if (s == null) {
                                kg8.o("EditorSortState", " clips  is not allow null", null);
                            } else {
                                videoTrack.M3(i3, i4);
                                ch6.W(t, false);
                                int i5 = ((EditorSortUIController) bVar.f3646a).A.e;
                                if (i5 >= 0 && i5 < s.size() && (U = bVar.U()) != null && i5 < U.size() && i5 >= 0) {
                                    ipa ipa = U.get(i5);
                                    long inPoint = ipa.getInPoint();
                                    SortMenuDataAdapter sortMenuDataAdapter2 = ((EditorSortUIController) bVar.f3646a).A;
                                    if (sortMenuDataAdapter2 == null) {
                                        kg8.l("EditorSortUIController", 3, "[updateSelectedItemPositionInfo] mSortMenuDataAdapter is null!", null);
                                    } else {
                                        BaseRecycleViewHolder baseRecycleViewHolder2 = sortMenuDataAdapter2.k;
                                        if (baseRecycleViewHolder2 == null) {
                                            kg8.G(3, "SortMenuDataAdapter", "[currentItemView] mSelectedViewHolder is null.");
                                        } else {
                                            EditorSortItemView editorSortItemView = (EditorSortItemView) baseRecycleViewHolder2.itemView;
                                            editorSortItemView.n = 0;
                                            editorSortItemView.o = inPoint;
                                            editorSortItemView.f15793a = true;
                                            kg8.w("EditorSortItemView", 3, "[updateStartPlayPosition] startPlayPosition = " + editorSortItemView.n + ", startPlayInPoint = " + editorSortItemView.o + ", index = " + editorSortItemView.getCurrentIndex());
                                        }
                                    }
                                    bVar.c.b(ipa.getInPoint(), true);
                                    ch6.O(true);
                                }
                                bVar.m.forEach(new er6(t));
                                bVar.n = true;
                            }
                        }
                    }
                }
            }
            editorSortUIController.x = -1;
            editorSortUIController.y = -1;
            editorSortUIController.z = false;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public final int getMovementFlags(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            return ItemTouchHelper.Callback.makeMovementFlags(12, 0);
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public final boolean isLongPressDragEnabled() {
            return false;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public final boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder viewHolder2) {
            EditorSortUIController editorSortUIController = EditorSortUIController.this;
            SortMenuDataAdapter sortMenuDataAdapter = editorSortUIController.A;
            sortMenuDataAdapter.getClass();
            int adapterPosition = viewHolder.getAdapterPosition();
            int adapterPosition2 = viewHolder2.getAdapterPosition();
            kg8.b("SortMenuDataAdapter", 3, cfi.a("[onItemMove] fromPosition = ", adapterPosition, ", toPosition = ", adapterPosition2));
            int itemCount = sortMenuDataAdapter.getItemCount();
            if (adapterPosition2 >= itemCount) {
                kg8.G(3, "SortMenuDataAdapter", "[onItemMove] toPosition out of size, reset toPosition is size - 1");
                adapterPosition2 = itemCount - 1;
            }
            if (adapterPosition != adapterPosition2) {
                sortMenuDataAdapter.notifyItemMoved(adapterPosition, adapterPosition2);
                List<T> list = sortMenuDataAdapter.f15907a;
                if (adapterPosition < adapterPosition2) {
                    while (adapterPosition < adapterPosition2) {
                        int i = adapterPosition + 1;
                        Collections.swap(list, adapterPosition, i);
                        adapterPosition = i;
                    }
                } else {
                    while (adapterPosition > adapterPosition2) {
                        int i2 = adapterPosition - 1;
                        Collections.swap(list, adapterPosition, i2);
                        adapterPosition = i2;
                    }
                }
            }
            editorSortUIController.z = true;
            return true;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public final void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        }
    }
}
