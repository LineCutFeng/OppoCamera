package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumTimelineFragment.kt */
/* loaded from: classes10.dex */
public final class yfk extends Lambda implements Function0<String> {
    final /* synthetic */ zhk $state;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yfk(zhk zhk) {
        super(0);
        this.$state = zhk;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "handleTimelineAlertState state = " + this.$state + ", title = " + this.$state.f13008a;
    }
}
