package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OcrEmbeddingScanner.kt */
/* loaded from: classes9.dex */
public final class aud extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<cq1> $allMediaList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aud(ArrayList<cq1> arrayList) {
        super(0);
        this.$allMediaList = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return z53.b(this.$allMediaList, new StringBuilder("allMediaList, size:"));
    }
}
