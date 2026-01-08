package com.oplus.aiunit.vision;

import android.database.MatrixCursor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DmpQuery.kt */
/* loaded from: classes9.dex */
public final class xn5 extends Lambda implements Function0<String> {
    final /* synthetic */ MatrixCursor $matrixCursor;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xn5(long j, MatrixCursor matrixCursor) {
        super(0);
        this.$startTime = j;
        this.$matrixCursor = matrixCursor;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("querySearchInfoForDmp, cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ", size:");
        sb.append(this.$matrixCursor.getCount());
        return sb.toString();
    }
}
