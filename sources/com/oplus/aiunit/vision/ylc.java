package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaMetaDataExt.kt */
/* loaded from: classes8.dex */
public final class ylc extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $except;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ylc(Throwable th) {
        super(0);
        this.$except = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        this.$except.printStackTrace();
        Unit unit = Unit.INSTANCE;
        return "[extractMetadataFromBitmapFactory] failed, please check the stack:" + unit;
    }
}
