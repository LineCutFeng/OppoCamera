package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class n8g extends Lambda implements Function0<String> {
    final /* synthetic */ nwn $params;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n8g(nwn nwn) {
        super(0);
        this.$params = nwn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("removeWatermark: hasWatermark = ");
        sb.append(this.$params != null);
        return sb.toString();
    }
}
