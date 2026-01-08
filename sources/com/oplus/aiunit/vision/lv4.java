package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CopyResourceFileToDataDirTask.kt */
/* loaded from: classes10.dex */
public final class lv4 extends Lambda implements Function0<String> {
    final /* synthetic */ String $srcPath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lv4(String str) {
        super(0);
        this.$srcPath = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return vdo.a(new StringBuilder("copyFileToDataDir, srcPath="), this.$srcPath, " is null, return");
    }
}
