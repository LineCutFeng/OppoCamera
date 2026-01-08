package com.oplus.aiunit.vision;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewBottomFragment;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.view.SelectionPreviewRecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class rtj implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SelectionPreviewBottomFragment.a f9623a;

    public /* synthetic */ rtj(SelectionPreviewBottomFragment.a aVar) {
        this.f9623a = aVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        SelectionPreviewBottomFragment.a aVar = this.f9623a;
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        Intrinsics.checkNotNull(view);
        SelectionPreviewRecyclerView selectionPreviewRecyclerView = aVar.g;
        if (selectionPreviewRecyclerView.getChildLayoutPosition(view) == 0) {
            aVar.w(selectionPreviewRecyclerView.getPaddingStart(), i, i3);
        }
        int childLayoutPosition = selectionPreviewRecyclerView.getChildLayoutPosition(view);
        RecyclerView.Adapter adapter = selectionPreviewRecyclerView.getAdapter();
        Intrinsics.checkNotNull(adapter);
        if (childLayoutPosition == adapter.getItemCount() - 1) {
            aVar.w(selectionPreviewRecyclerView.getPaddingEnd(), i, i3);
        }
    }
}
