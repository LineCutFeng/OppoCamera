package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelScanner.kt */
/* loaded from: classes9.dex */
public final class a1n extends Lambda implements Function0<String> {
    final /* synthetic */ List<Pair<String, Pair<Long, Long>>> $dtLocationAndTimeList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a1n(List<Pair<String, Pair<Long, Long>>> list) {
        super(0);
        this.$dtLocationAndTimeList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "mergeDtLocationAndTimePair, final dtLocationAndTimeList:" + this.$dtLocationAndTimeList;
    }
}
