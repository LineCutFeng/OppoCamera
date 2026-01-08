package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsPanelSection.kt */
/* loaded from: classes9.dex */
public final class iqf extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iqf(boolean z) {
        super(0);
        this.$it = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[doOnEnterDetailsMode.changed] detailsMode = " + this.$it;
    }
}
