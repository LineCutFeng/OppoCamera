package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaTrashedAbnormalDataProcessor.kt */
/* loaded from: classes10.dex */
public final class soc extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<Long> $list;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public soc(ArrayList<Long> arrayList) {
        super(0);
        this.$list = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return z53.b(this.$list, new StringBuilder("getIsTrashedMediaListFromMediaStore list.size = "));
    }
}
