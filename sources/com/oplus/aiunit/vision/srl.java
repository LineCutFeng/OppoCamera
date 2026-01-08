package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TableMonitor.kt */
/* loaded from: classes9.dex */
public final class srl extends Lambda implements Function0<String> {
    final /* synthetic */ ContentValues $newInsertRowItem;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public srl(ContentValues contentValues) {
        super(0);
        this.$newInsertRowItem = contentValues;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getInsertDiffValues: debug only, values:" + this.$newInsertRowItem;
    }
}
