package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LabelGraphSearchAbility.kt */
/* loaded from: classes9.dex */
public final class mib extends Lambda implements Function0<String> {
    final /* synthetic */ String $singleKeyword;
    final /* synthetic */ long $time;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mib(String str, long j) {
        super(0);
        this.$singleKeyword = str;
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("accurateSearch, End accurateSearch. ");
        sb.append(this.$singleKeyword);
        sb.append(" cost time is ");
        return gg8.a(System.currentTimeMillis(), this.$time, sb);
    }
}
