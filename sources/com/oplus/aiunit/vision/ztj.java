package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.FragmentKt;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewPanelDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionPreviewPanelDialog.kt */
@SourceDebugExtension({"SMAP\nSelectionPreviewPanelDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionPreviewPanelDialog.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/preview/ui/SelectionPreviewPanelDialog$dealSave$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,149:1\n1#2:150\n*E\n"})
/* loaded from: classes8.dex */
public final class ztj extends Lambda implements Function1<Bundle, Unit> {
    final /* synthetic */ SelectionPreviewPanelDialog this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ztj(SelectionPreviewPanelDialog selectionPreviewPanelDialog) {
        super(1);
        this.this$0 = selectionPreviewPanelDialog;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
        invoke(bundle);
        return Unit.INSTANCE;
    }

    public final void invoke(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        SelectionPreviewPanelDialog selectionPreviewPanelDialog = this.this$0;
        String str = selectionPreviewPanelDialog.u;
        bundle.putInt(FontsContractCompat.Columns.RESULT_CODE, -1);
        Unit unit = Unit.INSTANCE;
        FragmentKt.setFragmentResult(selectionPreviewPanelDialog, str, bundle);
        this.this$0.dismiss();
    }
}
