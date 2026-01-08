package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SpawnSystem.kt */
/* loaded from: classes8.dex */
public final class w2l extends Lambda implements Function0<String> {
    public static final w2l INSTANCE = new w2l();

    public w2l() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[destroyRenderTargets] no taskManager to provide destroying RenderTargets task";
    }
}
