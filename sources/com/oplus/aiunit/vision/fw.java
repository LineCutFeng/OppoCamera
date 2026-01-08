package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.adjustment.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AdjustmentVM.kt */
/* loaded from: classes10.dex */
public final class fw extends Lambda implements Function0<String> {
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fw(a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyQueryAdjustAlgo]: configMap = " + this.this$0.k;
    }
}
