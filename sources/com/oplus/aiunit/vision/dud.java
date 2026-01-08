package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OcrEmbeddingScanner.kt */
/* loaded from: classes9.dex */
public final class dud extends Lambda implements Function0<String> {
    final /* synthetic */ List<jtd> $lastScannedImageList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dud(List<jtd> list) {
        super(0);
        this.$lastScannedImageList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$lastScannedImageList, new StringBuilder("getLastScannedImageList lastScannedImageList size = "));
    }
}
