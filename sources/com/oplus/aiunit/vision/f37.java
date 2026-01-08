package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateSheet.kt */
/* loaded from: classes10.dex */
public final class f37 extends Lambda implements Function0<Unit> {
    final /* synthetic */ y27 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f37(y27 y27) {
        super(0);
        this.this$0 = y27;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.k0(new v37(EliminateState.WAIT_DETECT_INFO, null, null, 510));
    }
}
