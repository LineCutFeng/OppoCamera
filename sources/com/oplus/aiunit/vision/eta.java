package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageExtendedDataWriter.kt */
/* loaded from: classes9.dex */
public final class eta extends Lambda implements Function0<String> {
    final /* synthetic */ gta this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eta(gta gta) {
        super(0);
        this.this$0 = gta;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadData, not start yet, should not access source " + this.this$0.b;
    }
}
