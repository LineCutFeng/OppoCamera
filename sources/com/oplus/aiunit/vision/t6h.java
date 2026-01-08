package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickedYearMonthAlbum.kt */
/* loaded from: classes8.dex */
public final class t6h extends Lambda implements Function0<String> {
    final /* synthetic */ int $pickedImageCount;
    final /* synthetic */ int $pickedVideoCount;
    final /* synthetic */ List<List<Integer>> $specifiedCount;
    final /* synthetic */ long $startTime;
    final /* synthetic */ int $totalPickedCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t6h(int i, int i2, int i3, List<List<Integer>> list, long j) {
        super(0);
        this.$totalPickedCount = i;
        this.$pickedImageCount = i2;
        this.$pickedVideoCount = i3;
        this.$specifiedCount = list;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("updatePageState. total:");
        sb.append(this.$totalPickedCount);
        sb.append(", image:");
        sb.append(this.$pickedImageCount);
        sb.append(", video:");
        sb.append(this.$pickedVideoCount);
        sb.append(", bundle:");
        sb.append(this.$specifiedCount);
        sb.append(", consume=");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
