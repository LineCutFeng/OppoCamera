package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelPermissionManager.kt */
/* loaded from: classes10.dex */
public final class j0n extends Lambda implements Function0<String> {
    final /* synthetic */ Boolean $travelPrivacy;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j0n(Boolean bool) {
        super(0);
        this.$travelPrivacy = bool;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getPermissionState. travelPrivacy: " + this.$travelPrivacy;
    }
}
