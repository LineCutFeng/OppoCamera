package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateVM.kt */
/* loaded from: classes10.dex */
public final class j57 extends Lambda implements Function0<String> {
    final /* synthetic */ String $key;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j57(String str) {
        super(0);
        this.$key = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return vdo.a(new StringBuilder("get: key="), this.$key, ", match lastSegmentData");
    }
}
