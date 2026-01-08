package com.oplus.aiunit.vision;

import android.database.Cursor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalMediaDataHelper.kt */
/* loaded from: classes8.dex */
public final class gwb extends Lambda implements Function0<String> {
    final /* synthetic */ Cursor $cursor;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gwb(Cursor cursor) {
        super(0);
        this.$cursor = cursor;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "preloadMediaItem, failed! cursor.count=" + this.$cursor.getCount();
    }
}
