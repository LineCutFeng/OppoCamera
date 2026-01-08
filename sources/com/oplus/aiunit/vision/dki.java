package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecycleBinAutoCleaner.kt */
/* loaded from: classes10.dex */
public final class dki extends Lambda implements Function0<String> {
    final /* synthetic */ List<wli> $recycleOperationEntryList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dki(List<wli> list) {
        super(0);
        this.$recycleOperationEntryList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$recycleOperationEntryList, new StringBuilder("autoDeleteExpiredFile, recycleOperationEntryList size: "));
    }
}
