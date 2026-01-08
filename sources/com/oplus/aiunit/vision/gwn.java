package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.watermark.WatermarkDefinition$MediaType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkOperator.kt */
/* loaded from: classes9.dex */
public final class gwn extends Lambda implements Function0<String> {
    final /* synthetic */ WatermarkDefinition$MediaType $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gwn(WatermarkDefinition$MediaType watermarkDefinition$MediaType) {
        super(0);
        this.$it = watermarkDefinition$MediaType;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[hasWatermark] mediaType = " + this.$it;
    }
}
