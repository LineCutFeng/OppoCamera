package com.oplus.gallery.cobox.systems.fallback;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FallbackSystem.kt */
/* loaded from: classes8.dex */
public final class c extends Lambda implements Function0<String> {
    public static final c INSTANCE = new c();

    public c() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[fallbackAssetState] renderTarget is null, skip fallbackAssetPresentationState";
    }
}
