package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TableMonitor.kt */
/* loaded from: classes9.dex */
public final class xrl extends Lambda implements Function0<String> {
    final /* synthetic */ ContentValues $oldUpdateRow;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xrl(ContentValues contentValues) {
        super(0);
        this.$oldUpdateRow = contentValues;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getUpdateDiffValues: debug only, old values: " + this.$oldUpdateRow;
    }
}
