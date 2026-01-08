package com.oplus.aiunit.vision;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewTopFragment;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.view.SelectionPreviewRecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class duj implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SelectionPreviewTopFragment.a f3424a;

    public /* synthetic */ duj(SelectionPreviewTopFragment.a aVar) {
        this.f3424a = aVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        SelectionPreviewTopFragment.a aVar = this.f3424a;
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        if (i4 - i2 != i8 - i6) {
            aVar.w((float) aVar.g.getWidth(), (float) aVar.g.getHeight());
        }
        Intrinsics.checkNotNull(view);
        SelectionPreviewRecyclerView selectionPreviewRecyclerView = aVar.g;
        if (selectionPreviewRecyclerView.getChildLayoutPosition(view) == 0) {
            aVar.x(selectionPreviewRecyclerView.getPaddingStart(), view);
        }
        int childLayoutPosition = selectionPreviewRecyclerView.getChildLayoutPosition(view);
        RecyclerView.Adapter adapter = selectionPreviewRecyclerView.getAdapter();
        Intrinsics.checkNotNull(adapter);
        if (childLayoutPosition == adapter.getItemCount() - 1) {
            aVar.x(selectionPreviewRecyclerView.getPaddingEnd(), view);
        }
    }
}
