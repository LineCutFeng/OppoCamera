package com.oplus.aiunit.vision;

import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final class ooi extends Lambda implements Function0<String> {
    final /* synthetic */ oz1[] $localResult;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ooi(oz1[] oz1Arr) {
        super(0);
        this.$localResult = oz1Arr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[deleteCShotFileFromLocalMedia]: update gallery cshotId, local size = ");
        sb.append(this.$localResult.length);
        sb.append(" localResult: ");
        String arrays = Arrays.toString(this.$localResult);
        Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
        sb.append(arrays);
        return sb.toString();
    }
}
