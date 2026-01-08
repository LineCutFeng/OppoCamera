package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MeicamExportVideoEngine.kt */
/* loaded from: classes6.dex */
public final class hqc extends Lambda implements Function0<String> {
    final /* synthetic */ int $bitDepth;
    final /* synthetic */ Boolean $changeStatus;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hqc(int i, Boolean bool) {
        super(0);
        this.$bitDepth = i;
        this.$changeStatus = bool;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[resetTimelineBitDepth] changeVideoBitDepth to " + this.$bitDepth + ", status: " + this.$changeStatus;
    }
}
