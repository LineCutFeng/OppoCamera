package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BrightenSession.kt */
/* loaded from: classes9.dex */
public final class ye2 extends Lambda implements Function0<String> {
    final /* synthetic */ EdrFlags $edrFlags;
    final /* synthetic */ xe2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ye2(xe2 xe2, EdrFlags edrFlags) {
        super(0);
        this.this$0 = xe2;
        this.$edrFlags = edrFlags;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "setEdrFlag scene -> " + this.this$0.f12072a + ", flag -> " + this.$edrFlags;
    }
}
