package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CopyResourceFileToDataDirTask.kt */
/* loaded from: classes10.dex */
public final class mv4 extends Lambda implements Function0<String> {
    final /* synthetic */ bw7 $response;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mv4(bw7 bw7) {
        super(0);
        this.$response = bw7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "copyFileToDataDir, response=" + this.$response;
    }
}
