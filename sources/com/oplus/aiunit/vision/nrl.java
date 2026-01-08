package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TableMonitor.kt */
/* loaded from: classes9.dex */
public final class nrl extends Lambda implements Function0<String> {
    final /* synthetic */ String $column;
    final /* synthetic */ ContentValues $other;
    final /* synthetic */ ContentValues $this_equalContent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nrl(String str, ContentValues contentValues, ContentValues contentValues2) {
        super(0);
        this.$column = str;
        this.$this_equalContent = contentValues;
        this.$other = contentValues2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "equalContent: " + this.$column + " changed, new values: " + this.$this_equalContent.get(this.$column) + " old values: " + this.$other.get(this.$column);
    }
}
