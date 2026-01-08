package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DiffStage.kt */
/* loaded from: classes9.dex */
public final class dj5 extends Lambda implements Function0<String> {
    final /* synthetic */ z55<Object> $newSnapshot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dj5(z55<Object> z55) {
        super(0);
        this.$newSnapshot = z55;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[process] failed to process , cause newSnapshot is invalid , newSnapshot : " + this.$newSnapshot;
    }
}
