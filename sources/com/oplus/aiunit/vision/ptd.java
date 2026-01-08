package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OcrEmbeddingScanProviderHelper.kt */
/* loaded from: classes9.dex */
public final class ptd extends Lambda implements Function0<String> {
    final /* synthetic */ Map<String, String> $ocrMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ptd(Map<String, String> map) {
        super(0);
        this.$ocrMap = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return nl.c(this.$ocrMap, new StringBuilder("getOcrDataList, count: "));
    }
}
