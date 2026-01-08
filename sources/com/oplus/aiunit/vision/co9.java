package com.oplus.aiunit.vision;

import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HardwareDisplayImpl.kt */
/* loaded from: classes9.dex */
public final class co9 extends Lambda implements Function0<String> {
    final /* synthetic */ String[] $propertyNames;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public co9(String[] strArr) {
        super(0);
        this.$propertyNames = strArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[loadDisplayCornerRadiusFromProperty] use fallback, propertyNames=");
        String arrays = Arrays.toString(this.$propertyNames);
        Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
        sb.append(arrays);
        return sb.toString();
    }
}
