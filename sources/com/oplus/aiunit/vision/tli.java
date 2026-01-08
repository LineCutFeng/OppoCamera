package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecycleOperation.kt */
/* loaded from: classes10.dex */
public final class tli extends Lambda implements Function0<String> {
    final /* synthetic */ Integer $delCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tli(Integer num) {
        super(0);
        this.$delCount = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateLockedPicturesTab] delCount = " + this.$delCount;
    }
}
