package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotCoverAnimManager.kt */
/* loaded from: classes8.dex */
public final class ao2 extends Lambda implements Function0<String> {
    public static final ao2 INSTANCE = new ao2();

    public ao2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[startPresent] start present cover mask fail, cause coverPreview bitmap is recycled!";
    }
}
