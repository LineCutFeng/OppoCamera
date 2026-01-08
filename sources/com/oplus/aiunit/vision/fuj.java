package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewTopFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionPreviewTopFragment.kt */
/* loaded from: classes8.dex */
public final class fuj extends Lambda implements Function2<Integer, Integer, Unit> {
    final /* synthetic */ SelectionPreviewTopFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fuj(SelectionPreviewTopFragment selectionPreviewTopFragment) {
        super(2);
        this.this$0 = selectionPreviewTopFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
        invoke(num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2) {
        this.this$0.C3().setVisibleRange(i, i2);
    }
}
