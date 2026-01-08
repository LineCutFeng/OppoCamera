package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastCaptureBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class tq7 extends Lambda implements Function0<String> {
    final /* synthetic */ bv2 $result;
    final /* synthetic */ long $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tq7(bv2 bv2, long j) {
        super(0);
        this.$result = bv2;
        this.$start = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<saveBitmapToCache> result=");
        sb.append(this.$result);
        sb.append(", consume=");
        long j = this.$start;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, "ms");
    }
}
