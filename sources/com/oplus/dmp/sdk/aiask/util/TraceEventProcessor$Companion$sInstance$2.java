package com.oplus.dmp.sdk.aiask.util;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TraceEventProcessor.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/oplus/dmp/sdk/aiask/util/TraceEventProcessor;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TraceEventProcessor$Companion$sInstance$2 extends Lambda implements Function0<TraceEventProcessor> {
    public static final TraceEventProcessor$Companion$sInstance$2 INSTANCE = new TraceEventProcessor$Companion$sInstance$2();

    public TraceEventProcessor$Companion$sInstance$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final TraceEventProcessor invoke() {
        return new TraceEventProcessor();
    }
}
