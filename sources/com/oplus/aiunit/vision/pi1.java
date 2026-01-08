package com.oplus.aiunit.vision;

import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AvTrackCompositor.kt */
/* loaded from: classes9.dex */
public final class pi1 extends Lambda implements Function0<ConcurrentLinkedQueue<mb8>> {
    public static final pi1 INSTANCE = new pi1();

    public pi1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final ConcurrentLinkedQueue<mb8> invoke() {
        return new ConcurrentLinkedQueue<>();
    }
}
