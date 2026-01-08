package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoTransformChannel.kt */
/* loaded from: classes6.dex */
public final class hjn extends Lambda implements Function0<String> {
    public static final hjn INSTANCE = new hjn();

    public hjn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "start: engine is null, init failed or not init yet.";
    }
}
