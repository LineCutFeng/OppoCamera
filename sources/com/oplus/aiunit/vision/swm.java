package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelCoverBlurredHelper.kt */
/* loaded from: classes8.dex */
public final class swm extends Lambda implements Function0<String> {
    final /* synthetic */ String $travelId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public swm(String str) {
        super(0);
        this.$travelId = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "saveBlurredBitmap, result:true, travelId:" + this.$travelId;
    }
}
