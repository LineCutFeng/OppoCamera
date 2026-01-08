package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PoiCacheService.kt */
/* loaded from: classes8.dex */
public final class dfh extends Lambda implements Function0<String> {
    public static final dfh INSTANCE = new dfh();

    public dfh() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "failed to writePoiGridBatch, SQLException is  ";
    }
}
