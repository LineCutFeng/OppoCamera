package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RotateOperation.kt */
/* loaded from: classes8.dex */
public final class f6j extends Lambda implements Function0<String> {
    final /* synthetic */ long $newLastModified;
    final /* synthetic */ long $oldModifyTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f6j(long j, long j2) {
        super(0);
        this.$oldModifyTime = j;
        this.$newLastModified = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateProvider oldLastModified:" + this.$oldModifyTime + ", newLastModified:" + this.$newLastModified;
    }
}
