package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class oog extends Lambda implements Function0<String> {
    final /* synthetic */ ay0 $finalPose;
    final /* synthetic */ boolean $it;
    final /* synthetic */ ay0 $snapbackPose;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oog(boolean z, ay0 ay0, ay0 ay02) {
        super(0);
        this.$it = z;
        this.$snapbackPose = ay0;
        this.$finalPose = ay02;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isPhotoSlotScaledByFactor] result: " + this.$it + ", snapback: (" + this.$snapbackPose.Q() + ", " + this.$snapbackPose.X() + "), final: (" + this.$finalPose.Q() + ", " + this.$finalPose.X() + ')';
    }
}
