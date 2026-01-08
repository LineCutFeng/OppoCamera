package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingCodec.kt */
/* loaded from: classes10.dex */
public final class gdb extends Lambda implements Function0<String> {
    final /* synthetic */ int $end;
    final /* synthetic */ int $i;
    final /* synthetic */ String $this_logJson;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gdb(String str, int i, int i2) {
        super(0);
        this.$this_logJson = str;
        this.$i = i;
        this.$end = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("write: ");
        String substring = this.$this_logJson.substring(this.$i, this.$end);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        sb.append(substring);
        return sb.toString();
    }
}
