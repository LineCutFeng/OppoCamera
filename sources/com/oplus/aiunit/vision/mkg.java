package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class mkg extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isVisible;
    final /* synthetic */ String $reason;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mkg(String str, boolean z) {
        super(0);
        this.$reason = str;
        this.$isVisible = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateFunctionAreaVisibleState] reason:" + this.$reason + ", isVisible:" + this.$isVisible;
    }
}
