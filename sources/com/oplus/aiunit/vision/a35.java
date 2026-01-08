package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DTTravelApi.kt */
/* loaded from: classes9.dex */
public final class a35 extends Lambda implements Function0<String> {
    final /* synthetic */ StringBuilder $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a35(StringBuilder sb) {
        super(0);
        this.$result = sb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getDebugTravelAlbumFileData, jsonStr:" + ((Object) this.$result);
    }
}
