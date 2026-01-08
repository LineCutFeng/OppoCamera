package com.oplus.aiunit.vision;

import com.heytap.common.bean.DnsType;
import com.heytap.httpdns.dnsList.AddressInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okhttp3.httpdns.IpInfo;

/* compiled from: DnsIPServiceLogic.kt */
/* loaded from: classes6.dex */
public final class hp5 extends Lambda implements Function0<List<? extends AddressInfo>> {
    final /* synthetic */ String $carrier;
    final /* synthetic */ String $host;
    final /* synthetic */ gp5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hp5(gp5 gp5, String str, String str2) {
        super(0);
        this.this$0 = gp5;
        this.$host = str;
        this.$carrier = str2;
    }

    /* Return type fixed from 'java.util.List<com.heytap.httpdns.dnsList.AddressInfo>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final List<? extends AddressInfo> invoke() {
        w0a w0a = this.this$0.e;
        String str = this.$host;
        DnsType dnsType = DnsType.TYPE_HTTP;
        String str2 = this.$carrier;
        if (str2 == null) {
            str2 = "";
        }
        w0a.getClass();
        Intrinsics.checkNotNullParameter(str, "host");
        Intrinsics.checkNotNullParameter(dnsType, "dnsType");
        Intrinsics.checkNotNullParameter(str2, "carrier");
        AddressInfo addressInfo = null;
        try {
            ArrayList f = w0a.a().f(new xai("host = ? AND dnsType = ? AND carrier = ?", new String[]{str, String.valueOf(dnsType.value()), str2}, null, "10000", 115), AddressInfo.class);
            AddressInfo addressInfo2 = f != null ? (AddressInfo) CollectionsKt.firstOrNull((List<? extends Object>) f) : null;
            ArrayList c = w0a.c(str, dnsType, str2);
            if (addressInfo2 != null) {
                CopyOnWriteArrayList<IpInfo> ipList = addressInfo2.getIpList();
                if (c != null) {
                    ipList.clear();
                    ipList.addAll(c);
                }
            }
            addressInfo = addressInfo2;
        } catch (Exception unused) {
            j0c j0c = w0a.d;
            if (j0c != null) {
                j0c.i("HttpDnsDao", "queryAddressInfoList sqlite error", null, new Object[0]);
            }
        }
        return addressInfo == null ? CollectionsKt.emptyList() : CollectionsKt.listOf(addressInfo);
    }
}
