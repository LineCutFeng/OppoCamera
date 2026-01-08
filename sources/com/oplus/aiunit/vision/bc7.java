package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.errorhandling.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ErrorHandler.kt */
/* loaded from: classes9.dex */
public final class bc7 extends Lambda implements Function0<String> {
    final /* synthetic */ d $errorHandlingStrategy;
    final /* synthetic */ lnl $syncResult;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bc7(lnl lnl, d dVar) {
        super(0);
        this.$syncResult = lnl;
        this.$errorHandlingStrategy = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "handleError, syncResult=" + this.$syncResult + ", errorHandlingStrategy=" + this.$errorHandlingStrategy;
    }
}
