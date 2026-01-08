package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbnailTransitionDrawable.kt */
/* loaded from: classes9.dex */
public final class q6m extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isUpdated;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q6m(boolean z) {
        super(0);
        this.$isUpdated = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkStateWhenPushDrawable] drawable info is changed while the transition is running or waiting, updateTransitionStateToEndIfNeed = " + this.$isUpdated;
    }
}
