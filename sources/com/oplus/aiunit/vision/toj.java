package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SecurityShareExecuteTask.kt */
/* loaded from: classes8.dex */
public final class toj extends Lambda implements Function0<String> {
    final /* synthetic */ jpj $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public toj(jpj jpj) {
        super(0);
        this.$this_apply = jpj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onExecute error =" + this.$this_apply.b;
    }
}
