package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalMediaDataHelper.kt */
/* loaded from: classes8.dex */
public final class iwb extends Lambda implements Function0<String> {
    final /* synthetic */ long $mediaId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iwb(long j) {
        super(0);
        this.$mediaId = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return tmc.a(new StringBuilder("preLoadMediaItem, getItemCursor failed! mediaId="), this.$mediaId, ", return null");
    }
}
