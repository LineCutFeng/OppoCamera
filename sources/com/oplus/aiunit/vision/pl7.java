package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.nl7;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExtOrderIdsPictureAlbum.kt */
/* loaded from: classes8.dex */
public final class pl7 extends Lambda implements Function0<String> {
    final /* synthetic */ long $startTime;
    final /* synthetic */ Set<Long> $validLocalIdSet;
    final /* synthetic */ nl7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pl7(Set<Long> set, nl7 nl7, long j) {
        super(0);
        this.$validLocalIdSet = set;
        this.this$0 = nl7;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[reloadList] update, valid size = ");
        sb.append(this.$validLocalIdSet.size());
        sb.append(", origin size = ");
        nl7 nl7 = this.this$0;
        int i = nl7.C;
        nl7.a K0 = nl7.K0();
        sb.append(K0 != null ? Integer.valueOf(new ArrayList(K0.f7640a).size()) : null);
        sb.append(", costTime = ");
        return gg8.a(System.currentTimeMillis(), this.$startTime, sb);
    }
}
