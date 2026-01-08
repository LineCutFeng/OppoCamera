package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SecurityShareExecuteTask.kt */
/* loaded from: classes8.dex */
public final class roj extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isUseFileProviderUri;
    final /* synthetic */ mpj $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public roj(boolean z, mpj mpj) {
        super(0);
        this.$isUseFileProviderUri = z;
        this.$this_apply = mpj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isUseFileProviderUri = " + this.$isUseFileProviderUri + ", packName = " + this.$this_apply.f7274a;
    }
}
