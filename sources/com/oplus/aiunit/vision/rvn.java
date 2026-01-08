package com.oplus.aiunit.vision;

import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterVM.kt */
/* loaded from: classes10.dex */
public final class rvn extends Lambda implements Function0<String> {
    final /* synthetic */ Pair<con, String> $params;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.Pair<? extends com.oplus.aiunit.vision.con, java.lang.String> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rvn(Pair<? extends con, String> pair) {
        super(0);
        this.$params = pair;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("refreshAddressByLatLngArray ");
        que que = que.b;
        Pair<con, String> pair = this.$params;
        return q62.a(que, pair != null ? pair.getSecond() : null, sb);
    }
}
