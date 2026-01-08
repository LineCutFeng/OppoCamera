package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.yvh;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class m14 extends Lambda implements Function0<String> {
    final /* synthetic */ yvh.a $it;
    final /* synthetic */ yvh $this_run;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m14(yvh.a aVar, yvh yvh) {
        super(0);
        this.$it = aVar;
        this.$this_run = yvh;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        int i = this.$it.c;
        long j = this.$this_run.e;
        return "[refreshOliveVideoLength] containerLength=" + i + ", oLiveVideoLength=" + j;
    }
}
