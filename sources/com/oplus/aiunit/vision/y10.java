package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.l10;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterManager.kt */
/* loaded from: classes10.dex */
public final class y10 extends Lambda implements Function0<String> {
    final /* synthetic */ int $size;
    final /* synthetic */ l10.b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y10(int i, l10.b bVar) {
        super(0);
        this.$size = i;
        this.this$0 = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[LoadAiFiltersTask] calibrate json config, size=");
        sb.append(this.$size);
        sb.append(", newSize=");
        return dic.a(this.this$0.f, sb);
    }
}
