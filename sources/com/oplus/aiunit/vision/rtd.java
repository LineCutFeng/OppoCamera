package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OcrEmbeddingScanner.kt */
/* loaded from: classes9.dex */
public final class rtd extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<qlc> $mediaItems;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rtd(ArrayList<qlc> arrayList) {
        super(0);
        this.$mediaItems = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return z53.b(this.$mediaItems, new StringBuilder("processImage, mediaItems.size = "));
    }
}
