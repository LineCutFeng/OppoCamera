package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoPreHandler.kt */
/* loaded from: classes9.dex */
public final class rc9 extends Lambda implements Function0<String> {
    public static final rc9 INSTANCE = new rc9();

    public rc9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[doSubPreHandle] all deferred were added to the list, open the latch, let mainTask ride!";
    }
}
