package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelPermissionManager.kt */
/* loaded from: classes10.dex */
public final class i0n extends Lambda implements Function0<String> {
    final /* synthetic */ String $packageName;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i0n(String str) {
        super(0);
        this.$packageName = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getApplicationUid. pkg: " + this.$packageName;
    }
}
