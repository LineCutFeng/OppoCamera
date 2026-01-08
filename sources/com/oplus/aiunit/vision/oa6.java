package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditingVM.kt */
/* loaded from: classes10.dex */
public final class oa6 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isLanguageChanged;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oa6(boolean z) {
        super(0);
        this.$isLanguageChanged = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[shouldForceLoadPluginMeta] isLanguageChanged=" + this.$isLanguageChanged;
    }
}
