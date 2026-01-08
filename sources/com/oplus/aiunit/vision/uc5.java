package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DeleteProtectHelper.kt */
/* loaded from: classes9.dex */
public final class uc5 extends Lambda implements Function0<String> {
    final /* synthetic */ Bundle $extras;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uc5(Bundle bundle) {
        super(0);
        this.$extras = bundle;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "insertRecycleBin, extras = " + this.$extras;
    }
}
