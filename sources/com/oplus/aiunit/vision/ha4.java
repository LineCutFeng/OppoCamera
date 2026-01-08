package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageFloatActionBarViewModel.kt */
/* loaded from: classes8.dex */
public final class ha4 extends Lambda implements Function0<String> {
    final /* synthetic */ oa4 $item;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ha4(oa4 oa4) {
        super(0);
        this.$item = oa4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onFloatActionBarItemClick]: " + this.$item;
    }
}
