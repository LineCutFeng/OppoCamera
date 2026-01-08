package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseOliveEditingTask.kt */
/* loaded from: classes10.dex */
public final class us1 extends Lambda implements Function0<String> {
    final /* synthetic */ m1e $oliveSaveData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public us1(m1e m1e) {
        super(0);
        this.$oliveSaveData = m1e;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<obtainTask> oliveSaveData=" + this.$oliveSaveData;
    }
}
