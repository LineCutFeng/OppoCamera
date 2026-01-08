package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MetadataBackupProcessor.kt */
/* loaded from: classes9.dex */
public final class fzc extends Lambda implements Function0<String> {
    final /* synthetic */ List<Integer> $bucketIdList;
    final /* synthetic */ int $originInvalid;
    final /* synthetic */ int $targetInvalid;
    final /* synthetic */ Integer $updateCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fzc(int i, int i2, List<Integer> list, Integer num) {
        super(0);
        this.$originInvalid = i;
        this.$targetInvalid = i2;
        this.$bucketIdList = list;
        this.$updateCount = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[updateInvalid] ");
        sb.append(this.$originInvalid);
        sb.append(" to ");
        sb.append(this.$targetInvalid);
        sb.append(", bucketIdList: ");
        nd5.a(this.$bucketIdList, sb, ", updateCount: ");
        sb.append(this.$updateCount);
        return sb.toString();
    }
}
