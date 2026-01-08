package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineReloadInfo.kt */
/* loaded from: classes8.dex */
public final class bdm extends Lambda implements Function0<String> {
    final /* synthetic */ long $newVersion;
    final /* synthetic */ cdm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bdm(long j, cdm cdm) {
        super(0);
        this.$newVersion = j;
        this.this$0 = cdm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "checkUpdateRequirement, update version, newVersion: " + this.$newVersion + ", reloadVersion: " + this.this$0.f2743a;
    }
}
