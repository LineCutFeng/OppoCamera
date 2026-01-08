package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveViewModel.kt */
/* loaded from: classes8.dex */
public final class rhg extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $slideFromUser;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rhg(boolean z) {
        super(0);
        this.$slideFromUser = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[playOLiveIfNeed] unsupported auto play, slideFromUser = " + this.$slideFromUser;
    }
}
