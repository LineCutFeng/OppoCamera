package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssembler.kt */
/* loaded from: classes9.dex */
public final class w68 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $hasHdr2SdrAlgorithm;
    final /* synthetic */ boolean $is3ChannelUhdr;
    final /* synthetic */ boolean $uhdrInfoValid;
    final /* synthetic */ n68 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w68(n68 n68, boolean z, boolean z2, boolean z3) {
        super(0);
        this.this$0 = n68;
        this.$uhdrInfoValid = z;
        this.$is3ChannelUhdr = z2;
        this.$hasHdr2SdrAlgorithm = z3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[getAssembleExpectedDisplayMode], sessionName = ");
        sb.append(this.this$0.b.f8285a);
        sb.append(", uhdrInfoValid = ");
        sb.append(this.$uhdrInfoValid);
        sb.append(", is3ChannelUhdr = ");
        sb.append(this.$is3ChannelUhdr);
        sb.append(", hasHdr2SdrAlgorithm = ");
        return c21.b(sb, this.$hasHdr2SdrAlgorithm, " }");
    }
}
