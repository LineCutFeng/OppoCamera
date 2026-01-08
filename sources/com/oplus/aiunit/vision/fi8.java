package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.gstartup.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GStartup.kt */
/* loaded from: classes9.dex */
public final class fi8 extends Lambda implements Function0<String> {
    final /* synthetic */ int $entrance;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fi8(int i) {
        super(0);
        this.$entrance = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "dispatchTaskWhenCPUIdle. entrance=" + this.$entrance + ", isCPUIdled=" + a.n;
    }
}
