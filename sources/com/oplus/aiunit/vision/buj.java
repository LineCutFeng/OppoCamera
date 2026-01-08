package com.oplus.aiunit.vision;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.view.SelectionPreviewRecyclerView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 SelectionPreviewRecyclerView.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/preview/view/SelectionPreviewRecyclerView\n*L\n1#1,432:1\n58#2,7:433\n*E\n"})
/* loaded from: classes8.dex */
public final class buj implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SelectionPreviewRecyclerView f2530a;

    public buj(SelectionPreviewRecyclerView selectionPreviewRecyclerView) {
        this.f2530a = selectionPreviewRecyclerView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        SelectionPreviewRecyclerView selectionPreviewRecyclerView = this.f2530a;
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = selectionPreviewRecyclerView.findViewHolderForAdapterPosition(selectionPreviewRecyclerView.getCurrentPosition());
        if (findViewHolderForAdapterPosition != null) {
            View view2 = findViewHolderForAdapterPosition.itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            int right = ((view2.getRight() + view2.getLeft()) / 2) - ((selectionPreviewRecyclerView.getRight() + selectionPreviewRecyclerView.getLeft()) / 2);
            if (right != 0) {
                selectionPreviewRecyclerView.scrollBy(right, 0);
            }
        }
    }
}
