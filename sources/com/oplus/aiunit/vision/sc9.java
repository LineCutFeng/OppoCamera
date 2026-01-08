package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoPreHandler.kt */
/* loaded from: classes9.dex */
public final class sc9 extends Lambda implements Function0<String> {
    public static final sc9 INSTANCE = new sc9();

    public sc9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[doSubPreHandle] not all deferred added, close the latch, let mainTask wait!";
    }
}
