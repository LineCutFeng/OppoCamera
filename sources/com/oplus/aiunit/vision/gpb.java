package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnSCacheManager.kt */
/* loaded from: classes8.dex */
public final class gpb extends Lambda implements Function0<String> {
    final /* synthetic */ byte[] $it;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gpb(byte[] bArr, long j) {
        super(0);
        this.$it = bArr;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[cacheLnsDrawableToDisk] lnsDrawableToByteArray data=");
        sb.append(this.$it);
        sb.append(", costTime=");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, "ms");
    }
}
