package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSTouchEventHandler.kt */
/* loaded from: classes9.dex */
public final class o0g extends Lambda implements Function0<String> {
    public static final o0g INSTANCE = new o0g();

    public o0g() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[processShortLongEvent] intercept=true, since shouldInterceptActionDown is true.";
    }
}
