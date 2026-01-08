package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: QuickImageMapManager.kt */
/* loaded from: classes8.dex */
public final class cdi extends Lambda implements Function0<String> {
    final /* synthetic */ bw7 $newFileResponse;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cdi(bw7 bw7, long j) {
        super(0);
        this.$newFileResponse = bw7;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<migrateSrcFileToDstFile> saveToNewFile OK. fileResponse=");
        sb.append(this.$newFileResponse);
        sb.append(" cost time=");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
