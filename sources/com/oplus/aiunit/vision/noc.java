package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaTrashedAbnormalDataProcessor.kt */
/* loaded from: classes10.dex */
public final class noc extends Lambda implements Function0<String> {
    public static final noc INSTANCE = new noc();

    public noc() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "deleteRecycleRecord after remove recycleMediaIdsFromDB is null ";
    }
}
