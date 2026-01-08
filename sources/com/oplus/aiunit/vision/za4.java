package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageInputArgumentViewModel.kt */
/* loaded from: classes8.dex */
public final class za4 extends Lambda implements Function0<String> {
    final /* synthetic */ String $collageType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public za4(String str) {
        super(0);
        this.$collageType = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[tryCollectCollageType] collageType=" + this.$collageType;
    }
}
