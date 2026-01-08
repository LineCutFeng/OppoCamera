package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExecuteMonitor.kt */
/* loaded from: classes9.dex */
public final class jd7 extends Lambda implements Function0<String> {
    final /* synthetic */ String $groupName;
    final /* synthetic */ kd7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jd7(String str, kd7 kd7) {
        super(0);
        this.$groupName = str;
        this.this$0 = kd7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("TaskGroup[");
        sb.append(this.$groupName);
        sb.append("] cost time: ");
        return tmc.a(sb, this.this$0.c, " ms");
    }
}
