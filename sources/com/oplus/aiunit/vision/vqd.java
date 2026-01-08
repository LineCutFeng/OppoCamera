package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveTrimView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveTrimView.kt */
/* loaded from: classes10.dex */
public final class vqd extends Lambda implements Function0<String> {
    final /* synthetic */ OLiveTrimView this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vqd(OLiveTrimView oLiveTrimView) {
        super(0);
        this.this$0 = oLiveTrimView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[drawSelectView] isShowSelectBox: ");
        sb.append(this.this$0.B);
        sb.append(", currentSelectPos: ");
        return cic.a(sb, this.this$0.v, ", No need draw");
    }
}
