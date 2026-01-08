package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SaveExifTask.kt */
/* loaded from: classes10.dex */
public final class qaj extends Lambda implements Function0<String> {
    final /* synthetic */ long $targetFileTagFlags;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qaj(long j) {
        super(0);
        this.$targetFileTagFlags = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "migrateExifData, targetTagFlags=" + this.$targetFileTagFlags + ", desc=" + rr4.a(Long.valueOf(this.$targetFileTagFlags));
    }
}
