package com.oplus.aiunit.vision;

import com.heytap.httpdns.serverHost.ServerHostInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ServerHostManager.kt */
/* loaded from: classes6.dex */
public final class wyj extends Lambda implements Function0<List<? extends ServerHostInfo>> {
    final /* synthetic */ String $presetHost;
    final /* synthetic */ tyj this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wyj(tyj tyj, String str) {
        super(0);
        this.this$0 = tyj;
        this.$presetHost = str;
    }

    /* Return type fixed from 'java.util.List<com.heytap.httpdns.serverHost.ServerHostInfo>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final List<? extends ServerHostInfo> invoke() {
        ArrayList arrayList;
        w0a w0a = this.this$0.i;
        String str = this.$presetHost;
        w0a.getClass();
        Intrinsics.checkNotNullParameter(str, "host");
        try {
            arrayList = w0a.a().f(new xai("presetHost = ?", new String[]{str}, null, "10000", 115), ServerHostInfo.class);
        } catch (Exception unused) {
            arrayList = null;
            j0c j0c = w0a.d;
            if (j0c != null) {
                j0c.i("HttpDnsDao", "queryServerListByHost sqlite error", null, new Object[0]);
            }
        }
        return arrayList != null ? arrayList : CollectionsKt.emptyList();
    }
}
