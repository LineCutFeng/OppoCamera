package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkOperator.kt */
/* loaded from: classes9.dex */
public final class hwn extends Lambda implements Function0<String> {
    public static final hwn INSTANCE = new hwn();

    public hwn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[hasWatermark] src_uri is not Uri";
    }
}
