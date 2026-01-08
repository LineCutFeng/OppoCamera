package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveSaveFileTask.kt */
/* loaded from: classes10.dex */
public final class dqd extends Lambda implements Function0<String> {
    final /* synthetic */ long $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dqd(long j) {
        super(0);
        this.$start = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<updateExifData> update sucess! costTime=");
        long j = this.$start;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
