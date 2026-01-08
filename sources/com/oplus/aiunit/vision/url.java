package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TableMonitor.kt */
/* loaded from: classes9.dex */
public final class url extends Lambda implements Function0<String> {
    final /* synthetic */ List<String> $columnFieldList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public url(List<String> list) {
        super(0);
        this.$columnFieldList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$columnFieldList, new StringBuilder("getUpdateDiffValues: size is not same fieldCount="));
    }
}
