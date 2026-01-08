package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyWatermarkAbility.kt */
/* loaded from: classes9.dex */
public final class s3i extends Lambda implements Function0<String> {
    final /* synthetic */ List<Integer> $sceneIds;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s3i(List<Integer> list) {
        super(0);
        this.$sceneIds = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "detectPrivacyWatermarkEditableState: queryLabelsFromDB sceneIds = " + this.$sceneIds;
    }
}
