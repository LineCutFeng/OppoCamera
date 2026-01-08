package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OcrEmbeddingScanProviderHelper.kt */
/* loaded from: classes9.dex */
public final class otd extends Lambda implements Function0<String> {
    public static final otd INSTANCE = new otd();

    public otd() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getOcrDataList error cursor is null or cursor count is lower 0";
    }
}
