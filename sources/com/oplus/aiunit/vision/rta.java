package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class rta extends Lambda implements Function0<String> {
    public static final rta INSTANCE = new rta();

    public rta() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[tryUpdateLocalHdrGainmap] failed to update lhdr gainmap";
    }
}
