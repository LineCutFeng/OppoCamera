package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelScanner.kt */
/* loaded from: classes9.dex */
public final class q0n extends Lambda implements Function0<String> {
    final /* synthetic */ List<zzm> $existData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q0n(List<zzm> list) {
        super(0);
        this.$existData = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$existData, new StringBuilder("clearExistTravelAlbum, existData size:"));
    }
}
