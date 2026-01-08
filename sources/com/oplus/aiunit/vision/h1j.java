package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class h1j extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $e;
    final /* synthetic */ String $styleId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h1j(String str, Throwable th) {
        super(0);
        this.$styleId = str;
        this.$e = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getStyleUnDownloadedResource, styleId:");
        sb.append(this.$styleId);
        sb.append(", error:");
        return hb5.b(this.$e, sb);
    }
}
