package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.so2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotMenuActionExportCShotRule.kt */
/* loaded from: classes8.dex */
public final class cp2 extends Lambda implements Function0<String> {
    final /* synthetic */ xo2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cp2(xo2 xo2) {
        super(0);
        this.this$0 = xo2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        Bundle bundle;
        String string;
        so2.a value = this.this$0.c.W().d.getValue();
        return (value == null || (bundle = value.e) == null || (string = bundle.getString("cshot-origin_set_path")) == null) ? "" : string;
    }
}
