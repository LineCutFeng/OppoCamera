package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OcrEmbeddingScanProviderHelper.kt */
/* loaded from: classes9.dex */
public final class mtd extends Lambda implements Function0<String> {
    public static final mtd INSTANCE = new mtd();

    public mtd() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "deleteOcrEmbeddingScanData, localMediaTableIds is empty!";
    }
}
