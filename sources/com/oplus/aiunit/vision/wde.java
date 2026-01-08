package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingImporter.kt */
/* loaded from: classes10.dex */
public final class wde extends Lambda implements Function0<String> {
    final /* synthetic */ List<String> $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wde(List<String> list) {
        super(0);
        this.$it = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[import] stacks=" + this.$it;
    }
}
