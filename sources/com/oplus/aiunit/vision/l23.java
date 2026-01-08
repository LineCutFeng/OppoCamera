package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: CaptionScanProviderHelper.kt */
/* loaded from: classes9.dex */
public final class l23 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $size;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l23(Ref.IntRef intRef, long j) {
        super(0);
        this.$size = intRef;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getLocalMediaTableIdEqualZeroSize ");
        sb.append(this.$size.element);
        sb.append(", cost time = ");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
