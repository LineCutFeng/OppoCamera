package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionScanner.kt */
/* loaded from: classes9.dex */
public final class s33 extends Lambda implements Function0<String> {
    final /* synthetic */ d13 $info;
    final /* synthetic */ long $processCaptionsTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s33(long j, d13 d13) {
        super(0);
        this.$processCaptionsTime = j;
        this.$info = d13;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("convertImageToVector, processCaptions cost time:");
        long j = this.$processCaptionsTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ", embeddingContent0:");
        sb.append(this.$info.s);
        sb.append(", embeddingContent1:");
        sb.append(this.$info.u);
        sb.append(", embeddingContent2:");
        sb.append(this.$info.u);
        sb.append(", embeddingContent3:");
        sb.append(this.$info.v);
        return sb.toString();
    }
}
