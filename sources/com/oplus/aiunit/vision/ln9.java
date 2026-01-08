package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HandlerThreadWrapper.kt */
/* loaded from: classes9.dex */
public final class ln9 extends Lambda implements Function0<String> {
    public static final ln9 INSTANCE = new ln9();

    public ln9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[post], post message error, handler is null.";
    }
}
