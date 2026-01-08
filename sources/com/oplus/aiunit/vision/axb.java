package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: LocalSyncDataVisitor.kt */
/* loaded from: classes9.dex */
public final class axb extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $trackFailDeleteTotalCount;
    final /* synthetic */ ArrayList<String> $trackFailFilePathList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public axb(Ref.IntRef intRef, ArrayList<String> arrayList) {
        super(0);
        this.$trackFailDeleteTotalCount = intRef;
        this.$trackFailFilePathList = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "batchDeleteDataIsInvalid trackFailDeleteCount:" + this.$trackFailDeleteTotalCount.element + ", , trackFailFilePathList:" + this.$trackFailFilePathList;
    }
}
