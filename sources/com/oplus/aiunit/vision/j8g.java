package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class j8g extends Lambda implements Function0<String> {
    final /* synthetic */ jsn $watermarkInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j8g(jsn jsn) {
        super(0);
        this.$watermarkInfo = jsn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("removeAiWatermarkMaster: hasWatermark = ");
        sb.append(this.$watermarkInfo.b != null);
        return sb.toString();
    }
}
