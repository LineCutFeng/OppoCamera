package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DmpAbility.kt */
/* loaded from: classes9.dex */
public final class in5 extends Lambda implements Function0<String> {
    final /* synthetic */ HashMap<String, HashSet<String>> $cnCustomDict;
    final /* synthetic */ HashMap<String, HashSet<String>> $cnHighFreqCustomDict;
    final /* synthetic */ HashMap<String, HashSet<String>> $englishCustomDict;
    final /* synthetic */ long $startTime;
    final /* synthetic */ jn5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public in5(long j, jn5 jn5, HashMap<String, HashSet<String>> hashMap, HashMap<String, HashSet<String>> hashMap2, HashMap<String, HashSet<String>> hashMap3) {
        super(0);
        this.$startTime = j;
        this.this$0 = jn5;
        this.$cnCustomDict = hashMap;
        this.$cnHighFreqCustomDict = hashMap2;
        this.$englishCustomDict = hashMap3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("addCustomDict, cost time = ");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - j);
        sb.append(", region=");
        sb.append(ps7.d());
        sb.append(", isMainland=");
        sb.append(xxb.d(this.this$0.f5962a));
        sb.append(", isEnglish=");
        sb.append(xxb.h(this.this$0.f5962a));
        sb.append(", cnCustomDict=");
        sb.append(jn5.b(this.this$0, this.$cnCustomDict));
        sb.append(", cnHighFreqCustomDict=");
        sb.append(jn5.b(this.this$0, this.$cnHighFreqCustomDict));
        sb.append(", englishCustomDict=");
        sb.append(jn5.b(this.this$0, this.$englishCustomDict));
        return sb.toString();
    }
}
