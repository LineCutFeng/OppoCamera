package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class x99 extends Lambda implements Function0<String> {
    final /* synthetic */ ykh $frameFaceFeatureList;
    final /* synthetic */ int $i;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x99(ykh ykh, int i) {
        super(0);
        this.$frameFaceFeatureList = ykh;
        this.$i = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[extraFramePreHandle] extraFrame face detect done, resultListSize=");
        nd5.a(this.$frameFaceFeatureList.f12589a, sb, ", frameIndex=");
        return cic.a(sb, this.$i, ". ");
    }
}
