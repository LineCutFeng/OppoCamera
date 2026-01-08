package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OpenAbilityCallManager.kt */
/* loaded from: classes9.dex */
public final class uce extends Lambda implements Function0<String> {
    final /* synthetic */ Boolean $isUseHeytapChannel;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uce(Boolean bool) {
        super(0);
        this.$isUseHeytapChannel = bool;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[jumpToAlbumCloudSyncSettingPage] isUseHeytapChannel=" + this.$isUseHeytapChannel + ", not support jump setting! ";
    }
}
