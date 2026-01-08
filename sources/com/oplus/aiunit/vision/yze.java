package com.oplus.aiunit.vision;

import android.database.Cursor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetDataHelper.kt */
/* loaded from: classes8.dex */
public final class yze extends Lambda implements Function0<String> {
    final /* synthetic */ Cursor $cursor;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yze(Cursor cursor) {
        super(0);
        this.$cursor = cursor;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadPetItemFromDb.  resultCount=" + this.$cursor.getCount();
    }
}
