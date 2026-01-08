package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TableMonitor.kt */
/* loaded from: classes9.dex */
public final class asl extends Lambda implements Function0<String> {
    final /* synthetic */ String $column;
    final /* synthetic */ String $funcType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public asl(String str, String str2) {
        super(0);
        this.$column = str;
        this.$funcType = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getUpdateRowValues: invalid (column, funcType): (");
        sb.append(this.$column);
        sb.append(", ");
        return q15.a(sb, this.$funcType, ')');
    }
}
