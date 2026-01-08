package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.y27;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Job;

/* compiled from: EliminateSheet.kt */
/* loaded from: classes10.dex */
public final class b37 extends Lambda implements Function0<String> {
    final /* synthetic */ int $destStackIndex;
    final /* synthetic */ Job $job;
    final /* synthetic */ y27.b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b37(int i, Job job, y27.b bVar) {
        super(0);
        this.$destStackIndex = i;
        this.$job = job;
        this.this$0 = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("handlePasserbyResult skip parse, destStackIndex:");
        sb.append(this.$destStackIndex);
        sb.append(", isCancelled:");
        sb.append(!Intrinsics.areEqual(this.$job, this.this$0.b));
        return sb.toString();
    }
}
