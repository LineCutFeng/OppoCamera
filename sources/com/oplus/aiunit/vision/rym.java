package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class rym extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<int[]> $result;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rym(Ref.ObjectRef<int[]> objectRef, long j) {
        super(0);
        this.$result = objectRef;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("loadTravelAlbumCount, result:");
        sb.append(this.$result.element);
        sb.append(", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
