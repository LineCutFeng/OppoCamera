package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SendByAppsFragment.kt */
/* loaded from: classes10.dex */
public final class mvj extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $actionChanged;
    final /* synthetic */ boolean $mimeTypeChanged;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mvj(boolean z, boolean z2) {
        super(0);
        this.$mimeTypeChanged = z;
        this.$actionChanged = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateShareIntent mimeTypeChanged=" + this.$mimeTypeChanged + " actionChanged=" + this.$actionChanged;
    }
}
