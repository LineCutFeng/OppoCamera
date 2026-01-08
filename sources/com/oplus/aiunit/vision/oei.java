package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: RamCacheImpl.kt */
/* loaded from: classes9.dex */
public final class oei extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $hasTrimmedCount;
    final /* synthetic */ Ref.LongRef $hasTrimmedSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oei(Ref.IntRef intRef, Ref.LongRef longRef) {
        super(0);
        this.$hasTrimmedCount = intRef;
        this.$hasTrimmedSize = longRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "trimOldestCache, trimmedCount:" + this.$hasTrimmedCount.element + " trimmedSize:" + this.$hasTrimmedSize.element;
    }
}
