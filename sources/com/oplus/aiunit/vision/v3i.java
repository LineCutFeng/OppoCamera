package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyWatermarkAbility.kt */
/* loaded from: classes9.dex */
public final class v3i extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $hasScanned;
    final /* synthetic */ boolean $isCredentialPhoto;
    final /* synthetic */ qlc $mediaItem;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v3i(qlc qlc, boolean z, boolean z2) {
        super(0);
        this.$mediaItem = qlc;
        this.$hasScanned = z;
        this.$isCredentialPhoto = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updatePrivacyWatermarkState,masked path: " + que.b.a(this.$mediaItem.w()) + "; hasScanned: " + this.$hasScanned + "; isCredentialPhoto: " + this.$isCredentialPhoto;
    }
}
