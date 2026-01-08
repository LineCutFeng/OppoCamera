package com.oplus.aiunit.vision;

import android.database.Cursor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SyncLinkTrackProcessor.kt */
/* loaded from: classes9.dex */
public final class inl extends Lambda implements Function0<String> {
    final /* synthetic */ Cursor $cursor;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public inl(Cursor cursor) {
        super(0);
        this.$cursor = cursor;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "queryAggregate, cursor=" + this.$cursor.getCount() + ", no data";
    }
}
