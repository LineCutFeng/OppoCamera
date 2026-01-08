package com.oplus.aiunit.vision;

import com.oplus.aiunit.eraser.data.DefectResult;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetectingVM.kt */
/* loaded from: classes10.dex */
public final class ch5 extends Lambda implements Function0<String> {
    final /* synthetic */ DefectResult $defectResult;
    final /* synthetic */ long $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ch5(long j, DefectResult defectResult) {
        super(0);
        this.$start = j;
        this.$defectResult = defectResult;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[executePersonDetect] cost time:");
        long j = this.$start;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, "ms, result: ");
        sb.append(this.$defectResult);
        return sb.toString();
    }
}
