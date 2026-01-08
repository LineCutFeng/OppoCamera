package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickedDayAlbum.kt */
/* loaded from: classes8.dex */
public final class w4h extends Lambda implements Function0<String> {
    final /* synthetic */ Bundle $bundle;
    final /* synthetic */ int $pickedImageCount;
    final /* synthetic */ int $pickedVideoCount;
    final /* synthetic */ long $startTime;
    final /* synthetic */ int $totalPickedCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w4h(int i, int i2, int i3, Bundle bundle, long j) {
        super(0);
        this.$totalPickedCount = i;
        this.$pickedImageCount = i2;
        this.$pickedVideoCount = i3;
        this.$bundle = bundle;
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
        sb.append(this.$bundle);
        sb.append(", consume=");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
