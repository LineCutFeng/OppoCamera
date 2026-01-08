package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SingleGainRender.kt */
/* loaded from: classes9.dex */
public final class zrk extends Lambda implements Function0<String> {
    public static final zrk INSTANCE = new zrk();

    public zrk() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "attempt to render when singleGainRender has been released";
    }
}
