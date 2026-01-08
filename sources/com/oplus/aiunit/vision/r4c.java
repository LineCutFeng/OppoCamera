package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MainTabAlbumSetModel.kt */
/* loaded from: classes8.dex */
public final class r4c extends Lambda implements Function0<String> {
    final /* synthetic */ long $consume;
    final /* synthetic */ StringBuilder $groupSb;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r4c(long j, StringBuilder sb) {
        super(0);
        this.$consume = j;
        this.$groupSb = sb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "reloadData. cost=" + this.$consume + " ms. group[" + ((Object) this.$groupSb) + ']';
    }
}
