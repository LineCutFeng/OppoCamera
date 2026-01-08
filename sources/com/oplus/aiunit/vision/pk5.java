package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DiskCache.kt */
/* loaded from: classes9.dex */
public final class pk5 extends Lambda implements Function0<Unit> {
    final /* synthetic */ qk5 $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pk5(qk5 qk5) {
        super(0);
        this.$this_runCatching = qk5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.l("ByteArrayDiskCache", 3, "put, diskLruCache is " + this.$this_runCatching.c + ", edit is null", null);
    }
}
