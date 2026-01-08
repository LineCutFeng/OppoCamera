package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: DiskCacheImpl.kt */
/* loaded from: classes9.dex */
public final class zk5 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $actualTrimmedCount;
    final /* synthetic */ Ref.IntRef $actualTrimmedSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zk5(Ref.IntRef intRef, Ref.IntRef intRef2) {
        super(0);
        this.$actualTrimmedCount = intRef;
        this.$actualTrimmedSize = intRef2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "trimOldestCache, actualTrimmedCount:" + this.$actualTrimmedCount.element + " actualTrimmedSize:" + this.$actualTrimmedSize.element;
    }
}
