package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class xog extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $enable;
    final /* synthetic */ String $reason;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xog(boolean z, String str) {
        super(0);
        this.$enable = z;
        this.$reason = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setUserInputEnable] enable=" + this.$enable + " reason=" + this.$reason;
    }
}
