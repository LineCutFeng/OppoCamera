package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkFileOperation.kt */
/* loaded from: classes9.dex */
public final class hrn extends Lambda implements Function0<String> {
    final /* synthetic */ long $count;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hrn(long j) {
        super(0);
        this.$count = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[copyToFile] count is invalid! count: " + this.$count;
    }
}
