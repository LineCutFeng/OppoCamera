package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSTouchEventHandler.kt */
/* loaded from: classes9.dex */
public final class p0g extends Lambda implements Function0<String> {
    public static final p0g INSTANCE = new p0g();

    public p0g() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[processShortLongEvent] intercept=true, short long pressed and time enough.";
    }
}
