package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SecurityShareExecuteTask.kt */
/* loaded from: classes8.dex */
public final class soj extends Lambda implements Function0<String> {
    final /* synthetic */ mpj $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public soj(mpj mpj) {
        super(0);
        this.$this_apply = mpj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[call] generate uri from open file, packName==null: ");
        sb.append(this.$this_apply.f7274a == null);
        return sb.toString();
    }
}
