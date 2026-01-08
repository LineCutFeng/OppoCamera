package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageSpecChecker.kt */
/* loaded from: classes11.dex */
public final class yxa extends Lambda implements Function0<String> {
    final /* synthetic */ String $filePath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yxa(String str) {
        super(0);
        this.$filePath = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkFileSize] cannot get file size or file not exists: " + this.$filePath;
    }
}
