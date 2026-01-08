package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContinuationPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class skf extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $needTryStartPage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public skf(boolean z) {
        super(0);
        this.$needTryStartPage = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setneedTryStartPage] needTryStartPage=" + this.$needTryStartPage;
    }
}
