package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalHdrBitmapRegionDecoder.kt */
/* loaded from: classes9.dex */
public final class hvb extends Lambda implements Function0<String> {
    final /* synthetic */ nvb $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hvb(nvb nvb) {
        super(0);
        this.$this_runCatching = nvb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("decodeGainRegion. Invalid size. image=");
        sb.append(this.$this_runCatching.d);
        sb.append('x');
        sb.append(this.$this_runCatching.e);
        sb.append(". gainmap=");
        sb.append(this.$this_runCatching.f);
        sb.append('x');
        return cic.a(sb, this.$this_runCatching.g, ". Skip.");
    }
}
