package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: StatHandler.kt */
/* loaded from: classes6.dex */
public final class e7l extends Lambda implements Function0<Integer> {
    final /* synthetic */ f7l this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e7l(f7l f7l) {
        super(0);
        this.this$0 = f7l;
    }

    /* Return type fixed from 'int' to match base method */
    /* JADX WARN: Type inference failed for: r0v2, types: [int, java.lang.Integer] */
    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        try {
            return this.this$0.c.getPackageManager().getPackageInfo(this.this$0.c.getPackageName(), 0).versionCode;
        } catch (Throwable unused) {
            return null;
        }
    }
}
