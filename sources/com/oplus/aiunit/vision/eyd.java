package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveDrawableLoader.kt */
/* loaded from: classes8.dex */
public final class eyd extends Lambda implements Function0<Boolean> {
    final /* synthetic */ zxd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eyd(zxd zxd) {
        super(0);
        this.this$0 = zxd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        zxd zxd = this.this$0;
        List<String> list = zxd.v;
        return Boolean.valueOf(zxd.j());
    }
}
