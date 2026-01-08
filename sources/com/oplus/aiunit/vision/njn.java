package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoTransformChannel.kt */
/* loaded from: classes6.dex */
public final class njn extends Lambda implements Function0<String> {
    public static final njn INSTANCE = new njn();

    public njn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "start: datasource should be set before start.";
    }
}
