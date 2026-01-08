package com.oplus.aiunit.vision;

import android.os.Build;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BitmapDecodeErrorUtils.kt */
/* loaded from: classes9.dex */
public final class k32 extends Lambda implements Function0<String> {
    final /* synthetic */ String $path;
    final /* synthetic */ boolean $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k32(String str, boolean z) {
        super(0);
        this.$path = str;
        this.$result = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "checkBitmapDamage path: " + hma.l(this.$path) + " result:" + this.$result + " version: " + Build.VERSION.SDK_INT;
    }
}
