package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ResolutionUtil.kt */
/* loaded from: classes11.dex */
public final class hwi extends Lambda implements Function0<String> {
    final /* synthetic */ int $maxSize;
    final /* synthetic */ fin $spec;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hwi(fin fin, int i) {
        super(0);
        this.$spec = fin;
        this.$maxSize = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getFpsDataList] spec: " + this.$spec + ", maxSize: " + this.$maxSize;
    }
}
