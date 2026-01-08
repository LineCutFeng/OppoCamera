package com.oplus.aiunit.vision;

import com.oplus.aiunit.eraser.client.AICompositionClient;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionProxyImpl.kt */
/* loaded from: classes10.dex */
public final class ux extends Lambda implements Function0<String> {
    public static final ux INSTANCE = new ux();

    public ux() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return bdj.b("execute. detectAiUnitOk? = ", AICompositionClient.class);
    }
}
