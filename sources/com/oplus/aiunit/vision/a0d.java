package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MetadataRecoveryProcessor.kt */
/* loaded from: classes9.dex */
public final class a0d extends Lambda implements Function0<String> {
    final /* synthetic */ String $filePath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a0d(String str) {
        super(0);
        this.$filePath = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return q62.a(que.b, this.$filePath, new StringBuilder("[repairOriginalDataByData], filePath:"));
    }
}
