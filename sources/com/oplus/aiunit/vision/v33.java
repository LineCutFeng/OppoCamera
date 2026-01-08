package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionScanner.kt */
/* loaded from: classes9.dex */
public final class v33 extends Lambda implements Function0<String> {
    final /* synthetic */ List<d13> $result;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v33(List<d13> list, long j) {
        super(0);
        this.$result = list;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("convertImageToVector, size:");
        nd5.a(this.$result, sb, ", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
