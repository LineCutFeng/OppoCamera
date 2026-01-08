package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionBRComponent.kt */
/* loaded from: classes9.dex */
public final class i03 extends Lambda implements Function0<String> {
    final /* synthetic */ List<l03> $all;
    final /* synthetic */ Map<String, List<l03>> $map;
    final /* synthetic */ j03 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i03(j03 j03, List<l03> list, Map<String, List<l03>> map) {
        super(0);
        this.this$0 = j03;
        this.$all = list;
        this.$map = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("parseDataList ");
        sb.append(this.this$0.d);
        sb.append(' ');
        List<l03> list = this.$all;
        sb.append(list != null ? Integer.valueOf(list.size()) : null);
        sb.append("->");
        return nl.c(this.$map, sb);
    }
}
