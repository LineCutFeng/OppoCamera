package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SnapCalculator.kt */
/* loaded from: classes9.dex */
public final class izk extends Lambda implements Function0<String> {
    public static final izk INSTANCE = new izk();

    public izk() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "calculateDistance : distance is zero, please check";
    }
}
