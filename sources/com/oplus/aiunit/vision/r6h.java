package com.oplus.aiunit.vision;

import android.database.Cursor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickedYearMonthAlbum.kt */
/* loaded from: classes8.dex */
public final class r6h extends Lambda implements Function0<String> {
    final /* synthetic */ Cursor $cursor;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r6h(Cursor cursor) {
        super(0);
        this.$cursor = cursor;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "addNextTimeNode: end year empty afterLast=" + this.$cursor.isAfterLast();
    }
}
