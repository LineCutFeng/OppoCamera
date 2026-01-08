package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveDrawableLoader.kt */
/* loaded from: classes8.dex */
public final class czd extends Lambda implements Function0<String> {
    final /* synthetic */ long $coverJobCost;
    final /* synthetic */ long $videoJobCost;
    final /* synthetic */ zxd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public czd(long j, long j2, zxd zxd) {
        super(0);
        this.$coverJobCost = j;
        this.$videoJobCost = j2;
        this.this$0 = zxd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onCreateLoadJob.call] coverCost = ");
        sb.append(this.$coverJobCost);
        sb.append("ms, videoCost = ");
        sb.append(this.$videoJobCost);
        sb.append("ms, id:");
        zxd zxd = this.this$0;
        List<String> list = zxd.v;
        sb.append(zxd.f10488a.z());
        return sb.toString();
    }
}
