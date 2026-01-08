package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FlawScanner.kt */
/* loaded from: classes9.dex */
public final class r28 extends Lambda implements Function0<String> {
    final /* synthetic */ int $oldVersion;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r28(int i) {
        super(0);
        this.$oldVersion = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "clearCacheWhenVersionChange, currentVersion:1 oldVersion:" + this.$oldVersion;
    }
}
