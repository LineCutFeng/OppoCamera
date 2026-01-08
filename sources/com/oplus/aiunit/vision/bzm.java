package com.oplus.aiunit.vision;

import android.database.Cursor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class bzm extends Lambda implements Function0<String> {
    final /* synthetic */ Cursor $it;
    final /* synthetic */ int $startTimeIdx;
    final /* synthetic */ int $yearIdx;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bzm(Cursor cursor, int i, int i2) {
        super(0);
        this.$it = cursor;
        this.$startTimeIdx = i;
        this.$yearIdx = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return this.$it.getLong(this.$startTimeIdx) + ", " + this.$it.getString(this.$yearIdx);
    }
}
