package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.y27;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Job;

/* compiled from: EliminateSheet.kt */
/* loaded from: classes10.dex */
public final class z27 extends Lambda implements Function0<String> {
    final /* synthetic */ y27.b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z27(y27.b bVar) {
        super(0);
        this.this$0 = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[cancel] detectJob:");
        sb.append(this.this$0.b);
        sb.append(", isActive:");
        Job job = this.this$0.b;
        sb.append(job != null ? Boolean.valueOf(job.isActive()) : null);
        return sb.toString();
    }
}
