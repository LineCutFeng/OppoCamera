package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveCoverProXDRInterceptors.kt */
/* loaded from: classes10.dex */
public final class ywd extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isDownloadAllowed;
    final /* synthetic */ boolean $isValidated;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ywd(boolean z, boolean z2) {
        super(0);
        this.$isDownloadAllowed = z;
        this.$isValidated = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[Network.onStateChange]: download not allowed, isDownloadAllowed = ");
        sb.append(this.$isDownloadAllowed);
        sb.append(", isValidated = ");
        return c21.b(sb, this.$isValidated, " .");
    }
}
