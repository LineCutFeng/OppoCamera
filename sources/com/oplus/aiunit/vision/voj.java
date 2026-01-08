package com.oplus.aiunit.vision;

import android.net.Uri;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SecurityShareExecuteTask.kt */
/* loaded from: classes8.dex */
public final class voj extends Lambda implements Function0<String> {
    final /* synthetic */ HashMap<fue, Uri> $resultMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public voj(HashMap<fue, Uri> hashMap) {
        super(0);
        this.$resultMap = hashMap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return String.valueOf(this.$resultMap.values());
    }
}
