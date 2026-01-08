package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TableMonitor.kt */
/* loaded from: classes9.dex */
public final class wrl extends Lambda implements Function0<String> {
    final /* synthetic */ ContentValues $newUpdateRow;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wrl(ContentValues contentValues) {
        super(0);
        this.$newUpdateRow = contentValues;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getUpdateDiffValues: debug only, new values: " + this.$newUpdateRow;
    }
}
