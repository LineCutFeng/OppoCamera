package com.oplus.aiunit.vision;

import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestoreTask.kt */
/* loaded from: classes9.dex */
public final class fzi extends Lambda implements Function0<String> {
    final /* synthetic */ Set<lse> $existEntitySet;
    final /* synthetic */ oz1[] $insertResult;
    final /* synthetic */ oz1[] $updateResult;
    final /* synthetic */ mzi this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fzi(mzi mzi, Set<lse> set, oz1[] oz1Arr, oz1[] oz1Arr2) {
        super(0);
        this.this$0 = mzi;
        this.$existEntitySet = set;
        this.$updateResult = oz1Arr;
        this.$insertResult = oz1Arr2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("restoreDatabase, restoreDataList = ");
        nd5.a(this.this$0.d, sb, ", existDataSet = ");
        sb.append(this.$existEntitySet.size());
        sb.append(", updateResult = ");
        sb.append(oz1.b(this.$updateResult));
        sb.append(", insertResult = ");
        sb.append(oz1.b(this.$insertResult));
        return sb.toString();
    }
}
