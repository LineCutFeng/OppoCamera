package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.heytap.baselib.database.TapDatabase;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;

/* compiled from: HttpDnsDao.kt */
/* loaded from: classes6.dex */
public final class y0a implements h8a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w0a f12342a;
    public final /* synthetic */ List b;

    public y0a(w0a w0a, ArrayList arrayList) {
        this.f12342a = w0a;
        this.b = arrayList;
    }

    @Override // com.oplus.aiunit.vision.h8a
    public final void a(TapDatabase.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "db");
        for (IpInfo ipInfo : this.b) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(IpInfo.COLUMN_FAIL_COUNT, Integer.valueOf(ipInfo.getFailCount()));
            contentValues.put(IpInfo.COLUMN_FAIL_TIME, Long.valueOf(ipInfo.getFailTime()));
            contentValues.put(IpInfo.COLUMN_FAIL_MSG, ipInfo.getFailMsg());
            bVar.e(contentValues, "host = '" + ipInfo.getHost() + "' AND carrier = '" + ipInfo.getCarrier() + "' AND dnsType = '" + ipInfo.getDnsType() + "' AND ip = '" + ipInfo.getIp() + "' AND port = '" + ipInfo.getPort() + "' AND dn_unit_set = '" + ipInfo.getDnUnitSet() + '\'', IpInfo.class);
            j0c j0c = this.f12342a.d;
            if (j0c != null) {
                j0c.i("HttpDnsDao", "updateIpInfo " + ipInfo + " result 0", null, new Object[0]);
            }
        }
    }
}
