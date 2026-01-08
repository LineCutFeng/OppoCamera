package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CopyToOperation.kt */
/* loaded from: classes8.dex */
public final class yv4 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ boolean $isVideoFiltered;
    final /* synthetic */ z3j $resultEntry;
    final /* synthetic */ zv4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yv4(zv4 zv4, Context context, z3j z3j, boolean z) {
        super(0);
        this.this$0 = zv4;
        this.$context = context;
        this.$resultEntry = z3j;
        this.$isVideoFiltered = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.A(this.$context, this.$resultEntry, this.$isVideoFiltered);
    }
}
