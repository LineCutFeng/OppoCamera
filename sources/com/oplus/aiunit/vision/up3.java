package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudPortraitGenerator.kt */
/* loaded from: classes10.dex */
public final class up3 extends Lambda implements Function0<String> {
    public static final up3 INSTANCE = new up3();

    public up3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[requestCloud] requestPortrait failed! response.portraitMap is empty!";
    }
}
