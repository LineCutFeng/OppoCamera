package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrExtendRequester.kt */
/* loaded from: classes9.dex */
public final class vo9 extends Lambda implements Function0<String> {
    public static final vo9 INSTANCE = new vo9();

    public vo9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "requestLocalHdrResource Gray image is null when parse from the file.";
    }
}
