package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumDataCache.kt */
/* loaded from: classes8.dex */
public final class se0 extends Lambda implements Function0<String> {
    final /* synthetic */ long $startTime;
    final /* synthetic */ je0 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public se0(long j, je0 je0) {
        super(0);
        this.$startTime = j;
        this.this$0 = je0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[setItems-items] end. cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ", range merge failed! ");
        sb.append(this.this$0.d);
        return sb.toString();
    }
}
