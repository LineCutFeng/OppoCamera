package com.oplus.aiunit.vision;

import com.heytap.baselib.database.ITapDatabase$InsertType;
import com.heytap.baselib.database.TapDatabase;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;

/* compiled from: HttpDnsDao.kt */
/* loaded from: classes6.dex */
public final class x0a implements h8a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f11922a;

    public x0a(List list) {
        this.f11922a = list;
    }

    @Override // com.oplus.aiunit.vision.h8a
    public final void a(TapDatabase.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "db");
        List<? extends Object> list = this.f11922a;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            IpInfo ipInfo = (IpInfo) it.next();
            bVar.a(IpInfo.class, "host = '" + ipInfo.getHost() + "' AND carrier = '" + ipInfo.getCarrier() + "' AND dnsType = '" + ipInfo.getDnsType() + '\'');
        }
        bVar.c(list, ITapDatabase$InsertType.TYPE_INSERT_REPLACE_ON_CONFLICT);
    }
}
