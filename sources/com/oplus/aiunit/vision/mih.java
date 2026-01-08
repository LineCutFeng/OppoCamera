package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PopoutMenuCalculator.kt */
/* loaded from: classes8.dex */
public final class mih extends Lambda implements Function0<String> {
    public static final mih INSTANCE = new mih();

    public mih() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calculateItemState] mediaItem is null!! check your logic";
    }
}
