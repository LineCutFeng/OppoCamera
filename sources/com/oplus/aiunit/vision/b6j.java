package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RotateOperation.kt */
/* loaded from: classes8.dex */
public final class b6j extends Lambda implements Function0<String> {
    public static final b6j INSTANCE = new b6j();

    public b6j() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateOcrResultCache, don't support ocr or image text is not available, return";
    }
}
