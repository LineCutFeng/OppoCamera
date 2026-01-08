package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SuperTextSelectionLayout.kt */
/* loaded from: classes8.dex */
public final class njl extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $textToolShowing;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public njl(boolean z) {
        super(0);
        this.$textToolShowing = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "processShowTextToolConditionsBeforeDown set isTextToolVisibleBeforeActionDown " + this.$textToolShowing;
    }
}
