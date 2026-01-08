package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelScanner.kt */
/* loaded from: classes9.dex */
public final class v0n extends Lambda implements Function0<String> {
    final /* synthetic */ List<zzm> $data;
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v0n(List<zzm> list, long j, long j2) {
        super(0);
        this.$data = list;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("generateForeignTravelAlbum, size:");
        nd5.a(this.$data, sb, ", startTime:");
        sb.append(this.$startTime);
        sb.append(", endTime:");
        sb.append(this.$endTime);
        return sb.toString();
    }
}
