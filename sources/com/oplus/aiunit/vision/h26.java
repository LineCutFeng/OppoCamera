package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditInfoScanner.kt */
/* loaded from: classes9.dex */
public final class h26 extends Lambda implements Function0<String> {
    final /* synthetic */ String $fileColumns;
    final /* synthetic */ Integer $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h26(String str, Integer num) {
        super(0);
        this.$fileColumns = str;
        this.$it = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "safeDeleteFile, fileColumns=" + this.$fileColumns + ", count=" + this.$it;
    }
}
