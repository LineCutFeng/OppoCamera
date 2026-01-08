package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okhttp3.httpdns.IpInfo;

/* compiled from: DnsNearX.kt */
/* loaded from: classes6.dex */
public final class jp5 extends Lambda implements Function1<String, List<? extends IpInfo>> {
    final /* synthetic */ ip5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jp5(ip5 ip5) {
        super(1);
        this.this$0 = ip5;
    }

    public final List<IpInfo> invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        ((j0c) this.this$0.f5585a.getValue()).f("DnsNearX", "fall back to local dns", null, new Object[0]);
        return CollectionsKt.emptyList();
    }
}
