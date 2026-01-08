package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyWatermarkFuncFactory.kt */
/* loaded from: classes8.dex */
public final class a4i extends Lambda implements Function0<String> {
    public static final a4i INSTANCE = new a4i();

    public a4i() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isSupport, does not support privacy watermark editing because mediaItem is Drm";
    }
}
