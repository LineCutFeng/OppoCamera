package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotMenuActionExportCShotRule.kt */
/* loaded from: classes8.dex */
public final class ep2 extends Lambda implements Function0<String> {
    final /* synthetic */ int $which;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ep2(int i) {
        super(0);
        this.$which = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[performExportSelectedCShotPics] unknown list dialog item pos: " + this.$which;
    }
}
