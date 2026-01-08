package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class sta extends Lambda implements Function0<String> {
    public static final sta INSTANCE = new sta();

    public sta() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadOplusUhdrGainmap] failed to update oplus uhdr gainmap";
    }
}
