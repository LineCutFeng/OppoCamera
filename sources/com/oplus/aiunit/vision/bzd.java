package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveDrawableLoader.kt */
/* loaded from: classes8.dex */
public final class bzd extends Lambda implements Function0<String> {
    final /* synthetic */ zxd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bzd(zxd zxd) {
        super(0);
        this.this$0 = zxd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onCreateLoadJob] job canceled for ");
        zxd zxd = this.this$0;
        List<String> list = zxd.v;
        sb.append(zxd.f10488a.z());
        sb.append(" after load videoDrawable, will not load.");
        return sb.toString();
    }
}
