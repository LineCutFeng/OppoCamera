package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PopoutMenuCalculator.kt */
/* loaded from: classes8.dex */
public final class iih extends Lambda implements Function0<String> {
    public static final iih INSTANCE = new iih();

    public iih() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calculateItemState] device doesn't support popout bounds";
    }
}
