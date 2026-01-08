package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class kyf extends Lambda implements Function0<String> {
    final /* synthetic */ tkb $launchParams;
    final /* synthetic */ yrb $lnSResultData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kyf(yrb yrb, tkb tkb) {
        super(0);
        this.$lnSResultData = yrb;
        this.$launchParams = tkb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onLnSViewDataChanged] lns whole process cost total time = ");
        long j = this.$lnSResultData.f12681a;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ", launchLnsResultPage ");
        sb.append(this.$launchParams);
        return sb.toString();
    }
}
