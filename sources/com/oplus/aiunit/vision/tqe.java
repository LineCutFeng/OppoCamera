package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PagingStage.kt */
/* loaded from: classes9.dex */
public final class tqe extends Lambda implements Function0<String> {
    public static final tqe INSTANCE = new tqe();

    public tqe() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateActiveAndCacheRangeIfNeed] failed , cause window range is empty";
    }
}
