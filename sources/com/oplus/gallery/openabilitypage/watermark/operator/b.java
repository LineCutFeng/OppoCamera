package com.oplus.gallery.openabilitypage.watermark.operator;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveWatermarkOperator.kt */
/* loaded from: classes9.dex */
public final class b extends Lambda implements Function0<String> {
    final /* synthetic */ Long $videoLength;
    final /* synthetic */ long $videoOffset;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(Long l, long j) {
        super(0);
        this.$videoLength = l;
        this.$videoOffset = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getSubVideoInfo] failed to get subVideoInfo, len=" + this.$videoLength + ", offset=" + this.$videoOffset;
    }
}
