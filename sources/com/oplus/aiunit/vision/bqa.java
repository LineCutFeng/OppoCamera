package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IWatermarkDownloadLoader.kt */
/* loaded from: classes9.dex */
public final class bqa extends Lambda implements Function0<String> {
    final /* synthetic */ tt7 $fontsDirectory;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bqa(tt7 tt7) {
        super(0);
        this.$fontsDirectory = tt7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getDownloadDirectory] fontsDirectory: " + que.b.a(this.$fontsDirectory.f()) + ", mkdirs failed";
    }
}
