package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class xxm extends Lambda implements Function0<String> {
    final /* synthetic */ int $limit;
    final /* synthetic */ Ref.ObjectRef<List<uwm>> $result;
    final /* synthetic */ long $startTime;
    final /* synthetic */ String $version;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xxm(Ref.ObjectRef<List<uwm>> objectRef, int i, String str, long j) {
        super(0);
        this.$result = objectRef;
        this.$limit = i;
        this.$version = str;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getScanCoverData, result:");
        nd5.a(this.$result.element, sb, ", limit:");
        sb.append(this.$limit);
        sb.append(", version:");
        sb.append(this.$version);
        sb.append(", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
