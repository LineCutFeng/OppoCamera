package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SessionProxy.kt */
/* loaded from: classes10.dex */
public final class r0k extends Lambda implements Function0<String> {
    final /* synthetic */ Map.Entry<yde, d4a> $it;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Map$Entry<? extends com.oplus.aiunit.vision.yde, ? extends com.oplus.aiunit.vision.d4a> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r0k(Map.Entry<? extends yde, ? extends d4a> entry) {
        super(0);
        this.$it = entry;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "trimDeadUsages: record = " + this.$it.getKey() + " , usage = " + this.$it.getValue();
    }
}
