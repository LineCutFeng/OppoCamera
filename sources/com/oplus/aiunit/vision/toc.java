package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaTrashedAbnormalDataProcessor.kt */
/* loaded from: classes10.dex */
public final class toc extends Lambda implements Function0<String> {
    public static final toc INSTANCE = new toc();

    public toc() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getRecycledMediaIdToFilePathPairs cursor . count <= 0  ";
    }
}
