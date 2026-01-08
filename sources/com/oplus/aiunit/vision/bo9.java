package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HardwareDisplayImpl.kt */
/* loaded from: classes9.dex */
public final class bo9 extends Lambda implements Function0<String> {
    final /* synthetic */ Float $it;
    final /* synthetic */ String $propertyName;
    final /* synthetic */ String $propertyValue;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bo9(String str, String str2, Float f) {
        super(0);
        this.$propertyName = str;
        this.$propertyValue = str2;
        this.$it = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadDisplayCornerRadiusFromProperty] propertyName=" + this.$propertyName + ", propertyValue:" + this.$propertyValue + ", radius=" + this.$it;
    }
}
