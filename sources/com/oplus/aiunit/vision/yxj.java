package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SeniorSelectScanner.kt */
/* loaded from: classes9.dex */
public final class yxj extends Lambda implements Function0<String> {
    public static final yxj INSTANCE = new yxj();

    public yxj() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "scanVideo. No labeled video. Skip.";
    }
}
