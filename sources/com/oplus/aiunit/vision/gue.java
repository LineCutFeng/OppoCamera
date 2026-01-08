package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PathClipDataConvert.kt */
/* loaded from: classes8.dex */
public final class gue extends Lambda implements Function0<String> {
    final /* synthetic */ StringBuilder $sbLog;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gue(StringBuilder sb) {
        super(0);
        this.$sbLog = sb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "convert,share data:[" + ((Object) this.$sbLog) + ']';
    }
}
