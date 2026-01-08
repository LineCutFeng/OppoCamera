package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class srg extends Lambda implements Function0<String> {
    public static final srg INSTANCE = new srg();

    public srg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isVideoSpecificationSupported] photoItemViewData is error or mediaItem data wrong or size not match";
    }
}
