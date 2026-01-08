package com.oplus.aiunit.vision;

import android.content.Intent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareUtils.kt */
/* loaded from: classes8.dex */
public final class m9k extends Lambda implements Function0<String> {
    final /* synthetic */ Intent $intent;
    final /* synthetic */ boolean $isReShare;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m9k(Intent intent, boolean z) {
        super(0);
        this.$intent = intent;
        this.$isReShare = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[superShare] intent = " + this.$intent + ", isReShare = " + this.$isReShare;
    }
}
