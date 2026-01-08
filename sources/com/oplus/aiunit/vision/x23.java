package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionScanProviderHelper.kt */
/* loaded from: classes9.dex */
public final class x23 extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<d13> $result;
    final /* synthetic */ long $startTime;
    final /* synthetic */ String $whereClause;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x23(ArrayList<d13> arrayList, long j, String str) {
        super(0);
        this.$result = arrayList;
        this.$startTime = j;
        this.$whereClause = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getNeedEmbeddingForScanState, size:");
        u4c.b(this.$result, sb, ", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ", whereClause:");
        sb.append(this.$whereClause);
        return sb.toString();
    }
}
