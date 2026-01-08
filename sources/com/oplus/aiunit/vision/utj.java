package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewBottomFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionPreviewBottomFragment.kt */
/* loaded from: classes8.dex */
public final class utj extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ SelectionPreviewBottomFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public utj(SelectionPreviewBottomFragment selectionPreviewBottomFragment) {
        super(1);
        this.this$0 = selectionPreviewBottomFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        this.this$0.C3().isActive = z;
    }
}
