package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoTypeUtils.kt */
/* loaded from: classes11.dex */
public final class zjn extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $displaySupportHdr;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zjn(boolean z) {
        super(0);
        this.$displaySupportHdr = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getVideoEditorType, displayHDRSupported == " + this.$displaySupportHdr;
    }
}
