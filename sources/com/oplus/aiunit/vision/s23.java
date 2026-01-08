package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: CaptionScanProviderHelper.kt */
/* loaded from: classes9.dex */
public final class s23 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<Map<Long, d13>> $result;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s23(Ref.ObjectRef<Map<Long, d13>> objectRef, long j) {
        super(0);
        this.$result = objectRef;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getNeedEmbeddingForLocation, size:");
        q62.b(this.$result.element, sb, ", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
