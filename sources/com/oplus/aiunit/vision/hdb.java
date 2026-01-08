package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingCodec.kt */
/* loaded from: classes10.dex */
public final class hdb extends Lambda implements Function0<String> {
    final /* synthetic */ String $commandStr;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hdb(String str) {
        super(0);
        this.$commandStr = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return q15.a(new StringBuilder("read:"), this.$commandStr, ' ');
    }
}
