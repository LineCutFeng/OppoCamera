package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class oa9 extends Lambda implements Function0<String> {
    final /* synthetic */ ykh $frameFaceFeatureList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oa9(ykh ykh) {
        super(0);
        this.$frameFaceFeatureList = ykh;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$frameFaceFeatureList.f12589a, new StringBuilder("[startMultipleMainPreHandle] mainFrame faceDetect success! resultList.size="));
    }
}
