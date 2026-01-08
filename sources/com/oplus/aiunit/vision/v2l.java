package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SpawnSystem.kt */
/* loaded from: classes8.dex */
public final class v2l extends Lambda implements Function0<String> {
    public static final v2l INSTANCE = new v2l();

    public v2l() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[destroyRenderTargets] no renderingManager to destroy RenderTargets";
    }
}
