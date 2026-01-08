package com.oplus.aiunit.vision;

import com.oplus.gallery.addon.oshare.OShareServiceManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OneTouchShareViewModel.kt */
/* loaded from: classes10.dex */
public final class dce extends Lambda implements Function0<String> {
    final /* synthetic */ OShareServiceManager $oShareServiceManager;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dce(OShareServiceManager oShareServiceManager) {
        super(0);
        this.$oShareServiceManager = oShareServiceManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[enableOneTouchShare] oShareServiceManager = " + this.$oShareServiceManager;
    }
}
