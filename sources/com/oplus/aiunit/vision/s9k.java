package com.oplus.aiunit.vision;

import android.content.Intent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareUtils.kt */
/* loaded from: classes8.dex */
public final class s9k extends Lambda implements Function0<String> {
    final /* synthetic */ Intent $intent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s9k(Intent intent) {
        super(0);
        this.$intent = intent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "wrapTransmitReadyIntent[Finished] intent = " + this.$intent.getExtras();
    }
}
