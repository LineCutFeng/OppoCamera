package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnSCacheManager.kt */
/* loaded from: classes8.dex */
public final class jpb extends Lambda implements Function0<String> {
    final /* synthetic */ tpb $it;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jpb(long j, tpb tpb) {
        super(0);
        this.$startTime = j;
        this.$it = tpb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        List<zob> list;
        StringBuilder sb = new StringBuilder("[getLnSDrawableDataFromDiskCache] lnSDrawableCodec.bytesBufferToLnSDrawable costTime=");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, "ms, result=");
        sb.append(this.$it);
        sb.append(" result.children.size=");
        tpb tpb = this.$it;
        sb.append((tpb == null || (list = tpb.c) == null) ? null : Integer.valueOf(list.size()));
        return sb.toString();
    }
}
