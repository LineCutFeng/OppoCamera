package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SetOliveStatusOperation.kt */
/* loaded from: classes8.dex */
public final class o1k extends Lambda implements Function0<String> {
    final /* synthetic */ Integer $countLocalMedia;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o1k(Integer num) {
        super(0);
        this.$countLocalMedia = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateProvider, countLocalMedia=" + this.$countLocalMedia;
    }
}
