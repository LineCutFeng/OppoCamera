package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class jmf extends Lambda implements Function0<String> {
    final /* synthetic */ fue $coverPath;
    final /* synthetic */ pga $operator;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jmf(fue fue, pga pga) {
        super(0);
        this.$coverPath = fue;
        this.$operator = pga;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setCover]skip set cover , cause not default operator , coverPath : " + this.$coverPath + " , operator : " + this.$operator;
    }
}
