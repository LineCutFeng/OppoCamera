package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionDataConvertUtil.kt */
/* loaded from: classes10.dex */
public final class cx extends Lambda implements Function0<String> {
    final /* synthetic */ String $arrayString;
    final /* synthetic */ Throwable $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cx(Throwable th, String str) {
        super(0);
        this.$it = th;
        this.$arrayString = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "rebuildCropInfoList.stringToIntArray, E: " + this.$it + ", arrayString=" + this.$arrayString;
    }
}
