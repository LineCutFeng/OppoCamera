package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExpandParseManager.kt */
/* loaded from: classes9.dex */
public final class se7 extends Lambda implements Function0<String> {
    final /* synthetic */ int $newVersion;
    final /* synthetic */ int $oldVersion;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public se7(int i, int i2) {
        super(0);
        this.$oldVersion = i;
        this.$newVersion = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onVersionChanged old:" + this.$oldVersion + ", new:" + this.$newVersion;
    }
}
