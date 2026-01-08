package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView;
import com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortUIController;
import com.oplus.gallery.videoeditorpage.widget.viewholder.BaseRecycleViewHolder;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class gr6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorSortUIController f4713a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;

    public /* synthetic */ gr6(EditorSortUIController editorSortUIController, long j, long j2) {
        this.f4713a = editorSortUIController;
        this.b = j;
        this.c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j = this.b;
        long j2 = this.c;
        EditorSortUIController editorSortUIController = this.f4713a;
        editorSortUIController.t.post(new Runnable(j, j2) { // from class: com.oplus.aiunit.vision.kr6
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
}
