package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: PoiCacheService.kt */
/* loaded from: classes8.dex */
public final class cfh extends Lambda implements Function0<String> {
    final /* synthetic */ List<mgh> $resolvedLocations;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cfh(List<mgh> list, long j) {
        super(0);
        this.$resolvedLocations = list;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        return dob.a(new Object[]{Integer.valueOf(this.$resolvedLocations.size()), Long.valueOf(System.currentTimeMillis() - this.$startTime)}, 2, Locale.ENGLISH, "[writePoiBatch] Batch write %d records to PoiCache, duration: %dms", "format(...)");
    }
}
