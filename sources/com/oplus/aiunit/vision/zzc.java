package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MetadataRecoveryProcessor.kt */
/* loaded from: classes9.dex */
public final class zzc extends Lambda implements Function0<String> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ String $originalPath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zzc(String str, String str2) {
        super(0);
        this.$filePath = str;
        this.$originalPath = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[repairOriginalDataByData], filePath:");
        que que = que.b;
        xr4.c(que, this.$filePath, sb, ", originalPath:");
        return q62.a(que, this.$originalPath, sb);
    }
}
