package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class vee extends Lambda implements Function0<String> {
    final /* synthetic */ int $pageLevel;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vee(int i) {
        super(0);
        this.$pageLevel = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "exitSubPage: level = " + this.$pageLevel;
    }
}
