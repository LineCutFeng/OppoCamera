package com.oplus.aiunit.vision;

import java.util.HashSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DelayRecycleScanner.kt */
/* loaded from: classes9.dex */
public final class pc5 extends Lambda implements Function0<String> {
    final /* synthetic */ HashSet<Long> $queryResultSet;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pc5(HashSet<Long> hashSet) {
        super(0);
        this.$queryResultSet = hashSet;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[queryRecentRecycleCshotId] queryResultSet size=" + this.$queryResultSet.size();
    }
}
