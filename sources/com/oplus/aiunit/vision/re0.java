package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: AlbumDataCache.kt */
/* loaded from: classes8.dex */
public final class re0 extends Lambda implements Function0<String> {
    final /* synthetic */ IntRange $range;
    final /* synthetic */ long $startTime;
    final /* synthetic */ je0 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public re0(long j, IntRange intRange, je0 je0) {
        super(0);
        this.$startTime = j;
        this.$range = intRange;
        this.this$0 = je0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[setItems-items] end. cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ", update range:");
        sb.append(this.$range);
        sb.append(' ');
        sb.append(this.this$0.d);
        return sb.toString();
    }
}
