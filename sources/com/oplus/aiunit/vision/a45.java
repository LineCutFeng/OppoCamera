package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataFilterStorage.kt */
/* loaded from: classes8.dex */
public final class a45 extends Lambda implements Function0<String> {
    final /* synthetic */ String $path;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a45(String str) {
        super(0);
        this.$path = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "clearAllFilters path:" + this.$path;
    }
}
