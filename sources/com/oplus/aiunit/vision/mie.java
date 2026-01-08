package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.addon.app.OplusWhiteListManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OplusWhiteListManagerWrapper.kt */
/* loaded from: classes6.dex */
public final class mie extends Lambda implements Function0<OplusWhiteListManager> {
    final /* synthetic */ Context $context;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mie(Context context) {
        super(0);
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final OplusWhiteListManager invoke() {
        return new OplusWhiteListManager(this.$context);
    }
}
