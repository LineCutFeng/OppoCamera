package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FunctionVariableRequest.kt */
/* loaded from: classes9.dex */
public final class kd8 extends Lambda implements Function0<Map<String, String>> {
    final /* synthetic */ x51 $appsSecurityData;
    final /* synthetic */ boolean $isOnePlusExport;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kd8(boolean z, x51 x51) {
        super(0);
        this.$isOnePlusExport = z;
        this.$appsSecurityData = x51;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Map<String, String> invoke() {
        LinkedHashMap a2 = f1a.a(this.$isOnePlusExport);
        a2.put("aesKey", this.$appsSecurityData.b);
        return a2;
    }
}
