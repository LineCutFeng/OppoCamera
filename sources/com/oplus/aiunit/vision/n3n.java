package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: UhdrBitmapRegionDecoder.kt */
/* loaded from: classes9.dex */
public final class n3n extends Lambda implements Function0<String> {
    final /* synthetic */ long $offsetDecodeConsume;
    final /* synthetic */ long $start;
    final /* synthetic */ j3n $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n3n(j3n j3n, long j, long j2) {
        super(0);
        this.$this_runCatching = j3n;
        this.$start = j;
        this.$offsetDecodeConsume = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("generateGainDecoderIfNeed. gainmap=");
        sb.append(this.$this_runCatching.f);
        sb.append('x');
        sb.append(this.$this_runCatching.g);
        sb.append(", consume=");
        long j = this.$start;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ", offsetDecodeConsume=");
        sb.append(this.$offsetDecodeConsume);
        return sb.toString();
    }
}
