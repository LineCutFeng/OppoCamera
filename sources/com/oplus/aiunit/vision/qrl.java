package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TableMonitor.kt */
/* loaded from: classes9.dex */
public final class qrl extends Lambda implements Function0<String> {
    final /* synthetic */ List<String> $columnFieldList;
    final /* synthetic */ String $customRowFields;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qrl(List<String> list, String str) {
        super(0);
        this.$columnFieldList = list;
        this.$customRowFields = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getDeleteDiffValues: parse err return " + this.$columnFieldList.size() + ' ' + this.$customRowFields;
    }
}
