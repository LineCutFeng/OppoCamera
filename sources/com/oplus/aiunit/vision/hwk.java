package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotGesture.kt */
/* loaded from: classes10.dex */
public final class hwk extends Lambda implements Function0<String> {
    final /* synthetic */ gwk this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hwk(gwk gwk) {
        super(0);
        this.this$0 = gwk;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "Slot[" + this.this$0.e.invoke().intValue() + ']';
    }
}
