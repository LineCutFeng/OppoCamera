package com.oplus.aiunit.vision;

import android.content.Intent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareInnerViewModel.kt */
/* loaded from: classes10.dex */
public final class c8k extends Lambda implements Function0<String> {
    final /* synthetic */ Intent $shareIntent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c8k(Intent intent) {
        super(0);
        this.$shareIntent = intent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("updateVideoUriIfNeed: before=");
        Intent intent = this.$shareIntent;
        sb.append(intent != null ? intent.getExtras() : null);
        return sb.toString();
    }
}
