package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HDFaceScanner.kt */
/* loaded from: classes9.dex */
public final class sl9 extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<xn7> $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sl9(ArrayList<xn7> arrayList) {
        super(0);
        this.$result = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("isLowPowerConsumptionStopScan result.size:");
        ArrayList<xn7> arrayList = this.$result;
        sb.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
        return sb.toString();
    }
}
