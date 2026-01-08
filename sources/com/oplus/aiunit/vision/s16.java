package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditInfoBRComponent.kt */
/* loaded from: classes9.dex */
public final class s16 extends Lambda implements Function0<String> {
    final /* synthetic */ d5i $defaultResult;
    final /* synthetic */ d5i $originResResult;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s16(d5i d5i, d5i d5i2) {
        super(0);
        this.$defaultResult = d5i;
        this.$originResResult = d5i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "backup, defaultResult=" + this.$defaultResult + ",originResResult=" + this.$originResResult;
    }
}
