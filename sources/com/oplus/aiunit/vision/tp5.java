package com.oplus.aiunit.vision;

import com.heytap.httpdns.serverHost.ServerHostInfo;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: DnsServerHostGet.kt */
/* loaded from: classes6.dex */
public final class tp5 extends Lambda implements Function1<String, List<? extends ServerHostInfo>> {
    public static final tp5 INSTANCE = new tp5();

    public tp5() {
        super(1);
    }

    public final List<ServerHostInfo> invoke(String str) {
        return CollectionsKt.emptyList();
    }
}
