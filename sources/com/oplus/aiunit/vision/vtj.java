package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import android.widget.CheckBox;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewBottomFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionPreviewBottomFragment.kt */
/* loaded from: classes8.dex */
public final class vtj extends Lambda implements Function1<vbb, Unit> {
    final /* synthetic */ SelectionPreviewBottomFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vtj(SelectionPreviewBottomFragment selectionPreviewBottomFragment) {
        super(1);
        this.this$0 = selectionPreviewBottomFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(vbb vbb) {
        invoke(vbb);
        return Unit.INSTANCE;
    }

    public final void invoke(vbb vbb) {
        boolean c = ew7.c(vbb);
        boolean d = ew7.d(vbb);
        CheckBox checkBox = this.this$0.q0;
        if (checkBox != null) {
            checkBox.setEnabled(d);
        }
        ViewGroup viewGroup = this.this$0.r0;
        if (viewGroup != null) {
            viewGroup.setEnabled(d);
        }
        this.this$0.I3(c, false);
    }
}
