package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ProcessOriginFileTask.kt */
/* loaded from: classes10.dex */
public final class z4i extends Lambda implements Function0<String> {
    final /* synthetic */ Integer $dbUpdateCount;
    final /* synthetic */ boolean $fileDeleteResult;
    final /* synthetic */ String $filePath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z4i(boolean z, Integer num, String str) {
        super(0);
        this.$fileDeleteResult = z;
        this.$dbUpdateCount = num;
        this.$filePath = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "processDelete, fileResult = " + this.$fileDeleteResult + ", dbResult = " + this.$dbUpdateCount + ", file = " + que.b.a(this.$filePath) + ')';
    }
}
