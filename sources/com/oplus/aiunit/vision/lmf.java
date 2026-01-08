package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class lmf extends Lambda implements Function0<String> {
    final /* synthetic */ fue $coverPath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lmf(fue fue) {
        super(0);
        this.$coverPath = fue;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setCover]skip set cover , cause data session is null , coverPath : " + this.$coverPath;
    }
}
