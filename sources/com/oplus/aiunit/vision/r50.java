package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiIDPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class r50 extends Lambda implements Function0<String> {
    final /* synthetic */ m50 $this_run;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r50(m50 m50) {
        super(0);
        this.$this_run = m50;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return c21.b(new StringBuilder("[recover] imagePack is null: "), this.$this_run.c0() == null, ", bitmap: null");
    }
}
