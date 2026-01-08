package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EntityParser.kt */
/* loaded from: classes7.dex */
public final class ob7 extends Lambda implements Function0<Unit> {
    final /* synthetic */ String $line;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ob7(String str) {
        super(0);
        this.$line = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        String str = this.$line;
        yzb.a("EntityParser", "wrong condition :" + str);
    }
}
