package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageSpecChecker.kt */
/* loaded from: classes11.dex */
public final class zxa extends Lambda implements Function0<String> {
    final /* synthetic */ long $fileSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zxa(long j) {
        super(0);
        this.$fileSize = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return tmc.a(new StringBuilder("[checkFileSize] file size out of range: "), this.$fileSize, " bytes, range: 1024-83886080");
    }
}
