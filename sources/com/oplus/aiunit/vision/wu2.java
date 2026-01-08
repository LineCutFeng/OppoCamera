package com.oplus.aiunit.vision;

import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheModuleImpl.kt */
/* loaded from: classes9.dex */
public final class wu2 extends Lambda implements Function0<String> {
    final /* synthetic */ dw7<File> $fileResult;
    final /* synthetic */ vu2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wu2(vu2 vu2, dw7<File> dw7) {
        super(0);
        this.this$0 = vu2;
        this.$fileResult = dw7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[createRootDir] create file cache root directory ('" + ((String) this.this$0.d.getValue()) + "') failed caused by: code=" + this.$fileResult.b + " msg=" + this.$fileResult.c + " throwable=" + this.$fileResult.d;
    }
}
