package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataSessionManagerImpl.kt */
/* loaded from: classes9.dex */
public final class v55 extends Lambda implements Function0<String> {
    final /* synthetic */ Map.Entry<f45, Object> $entry;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v55(Map.Entry<f45, Object> entry) {
        super(0);
        this.$entry = entry;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[close] close data session failed, dataKey:" + this.$entry.getKey() + ", session:" + this.$entry.getValue();
    }
}
