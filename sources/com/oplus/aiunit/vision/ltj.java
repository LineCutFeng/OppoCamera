package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionPanelDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionPanelDialog.kt */
/* loaded from: classes8.dex */
public final class ltj extends Lambda implements Function1<Bundle, Unit> {
    final /* synthetic */ boolean $executeAnim;
    final /* synthetic */ SelectionPanelDialog this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ltj(SelectionPanelDialog selectionPanelDialog, boolean z) {
        super(1);
        this.this$0 = selectionPanelDialog;
        this.$executeAnim = z;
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
        SelectionPanelDialog selectionPanelDialog = this.this$0;
        selectionPanelDialog.x = bundle;
        selectionPanelDialog.dismiss(this.$executeAnim);
    }
}
