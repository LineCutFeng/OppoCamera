package com.oplus.aiunit.vision;

import androidx.fragment.app.Fragment;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionPanelDialog;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionSortPreviewFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionSortPreviewFragment.kt */
/* loaded from: classes8.dex */
public final class ouj extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ SelectionSortPreviewFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ouj(SelectionSortPreviewFragment selectionSortPreviewFragment) {
        super(1);
        this.this$0 = selectionSortPreviewFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        if (i == -3) {
            SelectionSortPreviewFragment selectionSortPreviewFragment = this.this$0;
            int i2 = SelectionSortPreviewFragment.R;
            Fragment parentFragment = selectionSortPreviewFragment.getParentFragment();
            SelectionPanelDialog selectionPanelDialog = parentFragment instanceof SelectionPanelDialog ? (SelectionPanelDialog) parentFragment : null;
            if (selectionPanelDialog != null) {
                selectionPanelDialog.dismiss();
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}
