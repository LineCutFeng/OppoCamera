package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoCache.kt */
/* loaded from: classes9.dex */
public final class cb9 extends Lambda implements Function0<String> {
    final /* synthetic */ byte[] $it;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cb9(byte[] bArr, long j) {
        super(0);
        this.$it = bArr;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<getFaceDataFromCache> result size: ");
        sb.append(this.$it.length);
        sb.append(", costTime=");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, "ms");
    }
}
