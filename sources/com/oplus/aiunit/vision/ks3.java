package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: CloudSyncFileOperation.kt */
/* loaded from: classes9.dex */
public final class ks3 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $count;
    final /* synthetic */ List<String> $pathList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ks3(Ref.IntRef intRef, List<String> list) {
        super(0);
        this.$count = intRef;
        this.$pathList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[syncRecycleOperationRestore] refactor_db_batch count=");
        sb.append(this.$count.element);
        sb.append(" success=");
        sb.append(this.$count.element == this.$pathList.size());
        return sb.toString();
    }
}
