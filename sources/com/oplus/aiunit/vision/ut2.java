package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheCleanUpTask.kt */
/* loaded from: classes9.dex */
public final class ut2 extends Lambda implements Function0<String> {
    final /* synthetic */ bu2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ut2(bu2 bu2) {
        super(0);
        this.this$0 = bu2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calculateFilesTotalSize] targetCacheDir: " + this.this$0.f2522a.c() + ", no file found in dir";
    }
}
