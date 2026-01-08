package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageCacheRequest.kt */
/* loaded from: classes8.dex */
public final class qra extends Lambda implements Function0<String> {
    final /* synthetic */ String $debugTag;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qra(String str) {
        super(0);
        this.$debugTag = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "decodeOriginalAndSaveCache orig failed, bmp is null. debugTag=" + this.$debugTag;
    }
}
