package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class a24 extends Lambda implements Function0<String> {
    final /* synthetic */ Boolean $isUpdateSuccess;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a24(Boolean bool) {
        super(0);
        this.$isUpdateSuccess = bool;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        Boolean bool = this.$isUpdateSuccess;
        return "[updateLivePhotoHdrTransformData] edit hdrTransformData, result=" + bool;
    }
}
