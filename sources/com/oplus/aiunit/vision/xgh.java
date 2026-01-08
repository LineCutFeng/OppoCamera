package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PoiUpdateJob.kt */
/* loaded from: classes8.dex */
public final class xgh extends Lambda implements Function0<String> {
    final /* synthetic */ double $gpsKey;
    final /* synthetic */ List<Pair<Float, mgh>> $poiCacheAddresses;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xgh(double d, List<Pair<Float, mgh>> list) {
        super(0);
        this.$gpsKey = d;
        this.$poiCacheAddresses = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "1.geocoder by cache invalid," + this.$gpsKey + ", " + this.$poiCacheAddresses;
    }
}
