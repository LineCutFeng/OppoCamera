package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class af9 extends Lambda implements Function0<String> {
    final /* synthetic */ int $closedFaceCnt;
    final /* synthetic */ int $resultCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public af9(int i, int i2) {
        super(0);
        this.$resultCode = i;
        this.$closedFaceCnt = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[faceDetectFinished] resultCode=" + this.$resultCode + ", closedFaceCnt=" + this.$closedFaceCnt;
    }
}
