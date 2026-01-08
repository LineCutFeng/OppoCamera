package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RotateOperation.kt */
/* loaded from: classes8.dex */
public final class g6j extends Lambda implements Function0<String> {
    final /* synthetic */ Integer $countLocalMedia;
    final /* synthetic */ Integer $countMediaStore;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g6j(Integer num, Integer num2) {
        super(0);
        this.$countMediaStore = num;
        this.$countLocalMedia = num2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateProvider, countMediaStore=" + this.$countMediaStore + ", countLocalMedia=" + this.$countLocalMedia;
    }
}
