package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class nkg extends Lambda implements Function0<String> {
    final /* synthetic */ int $state;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nkg(int i) {
        super(0);
        this.$state = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updatePhotoPagerScrollState:" + this.$state;
    }
}
