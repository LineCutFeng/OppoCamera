package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CopyFileOperation.kt */
/* loaded from: classes8.dex */
public final class wu4 extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<Integer> $quickMediaIdList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wu4(ArrayList<Integer> arrayList) {
        super(0);
        this.$quickMediaIdList = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return z53.b(this.$quickMediaIdList, new StringBuilder("[checkNormalQuickImage]: quickMediaIdList size = "));
    }
}
