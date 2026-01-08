package com.oplus.aiunit.vision;

import androidx.fragment.app.Fragment;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewFragment;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionPreviewFragment.kt */
/* loaded from: classes8.dex */
public final class wtj extends Lambda implements Function0<Unit> {
    final /* synthetic */ SelectionPreviewFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wtj(SelectionPreviewFragment selectionPreviewFragment) {
        super(0);
        this.this$0 = selectionPreviewFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Fragment parentFragment = this.this$0.getParentFragment();
        Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.ui.panel.PanelFragment");
        ((PanelFragment) parentFragment).dismiss();
    }
}
