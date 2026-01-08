package com.oplus.aiunit.vision;

import android.text.TextUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateVM.kt */
/* loaded from: classes10.dex */
public final class u47 extends Lambda implements Function0<String> {
    final /* synthetic */ long $start;
    final /* synthetic */ f47 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u47(long j, f47 f47) {
        super(0);
        this.$start = j;
        this.this$0 = f47;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[performSegment] start = " + this.$start + ",allText is empty:" + TextUtils.isEmpty(this.this$0.E);
    }
}
