package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotFooterViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class dwk extends Lambda implements Function0<String> {
    final /* synthetic */ int $position;
    final /* synthetic */ uln $viewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dwk(int i, uln uln) {
        super(0);
        this.$position = i;
        this.$viewData = uln;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onBindViewHolder " + this.$position + ' ' + this.$viewData;
    }
}
