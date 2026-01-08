package com.oplus.aiunit.vision;

import android.database.MatrixCursor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SearchImpl.kt */
/* loaded from: classes9.dex */
public final class qjj extends Lambda implements Function0<String> {
    final /* synthetic */ MatrixCursor $resultCursor;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qjj(MatrixCursor matrixCursor, long j) {
        super(0);
        this.$resultCursor = matrixCursor;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[buildCursor] resultCursor=");
        sb.append(this.$resultCursor.getCount());
        sb.append(" costTime=");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
