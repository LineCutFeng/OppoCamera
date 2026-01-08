package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class yff extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $needVisible;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yff(boolean z) {
        super(0);
        this.$needVisible = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[changePreTransitionViewVisibility] needVisible:" + this.$needVisible;
    }
}
