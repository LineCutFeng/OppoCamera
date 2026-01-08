package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.baselib.database.ITapDatabase$InsertType;
import com.heytap.baselib.database.TapDatabase;
import com.heytap.common.bean.DnsType;
import com.heytap.httpdns.dnsList.AddressInfo;
import com.heytap.httpdns.domainUnit.DomainUnitEntity;
import com.heytap.httpdns.serverHost.ServerHostInfo;
import com.heytap.httpdns.whilteList.DomainWhiteEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okhttp3.httpdns.IpInfo;

/* compiled from: HttpDnsDao.kt */
/* loaded from: classes6.dex */
public final class w0a {
    public static volatile w0a f;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f11507a = LazyKt.lazy(new b(this));
    public final Lazy b = LazyKt.lazy(new a(this));
    public final Context c;
    public final j0c d;
    public final String e;

    /* compiled from: HttpDnsDao.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<TapDatabase> {
        final /* synthetic */ w0a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(w0a w0a) {
            super(0);
            this.this$0 = w0a;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TapDatabase invoke() {
            w0a w0a = this.this$0;
            Context context = w0a.c;
            String str = (String) w0a.f11507a.getValue();
            Class[] clsArr = {DomainUnitEntity.class, DomainWhiteEntity.class, ServerHostInfo.class, IpInfo.class, DomainUnitEntity.class, AddressInfo.class};
            Intrinsics.checkParameterIsNotNull(str, "dbName");
            Intrinsics.checkParameterIsNotNull(clsArr, "dbTableClasses");
            return new TapDatabase(context, new b75(str, 1, clsArr, new os5(), 0));
        }
    }

    /* compiled from: HttpDnsDao.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ w0a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(w0a w0a) {
            super(0);
            this.this$0 = w0a;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String str = this.this$0.e;
            return !(str == null || str.length() == 0) ? vdo.a(new StringBuilder("net_okhttp_v3_"), this.this$0.e, ".db") : "net_okhttp_v3.db";
        }
    }

    /* compiled from: HttpDnsDao.kt */
    /* loaded from: classes6.dex */
    public static final class c implements h8a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ AddressInfo f11508a;

        public c(AddressInfo addressInfo) {
            this.f11508a = addressInfo;
        }

        @Override // com.oplus.aiunit.vision.h8a
        public final void a(TapDatabase.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "db");
            StringBuilder sb = new StringBuilder("host = '");
            AddressInfo addressInfo = this.f11508a;
            sb.append(addressInfo.getHost());
            sb.append("' AND carrier = '");
            sb.append(addressInfo.getCarrier());
            sb.append("' AND dnsType = '");
            sb.append(addressInfo.getDnsType());
            sb.append('\'');
            bVar.a(AddressInfo.class, sb.toString());
            List<? extends Object> listOf = CollectionsKt.listOf(addressInfo);
            ITapDatabase$InsertType iTapDatabase$InsertType = ITapDatabase$InsertType.TYPE_INSERT_REPLACE_ON_CONFLICT;
            bVar.c(listOf, iTapDatabase$InsertType);
            bVar.a(IpInfo.class, "host = '" + addressInfo.getHost() + "' AND carrier = '" + addressInfo.getCarrier() + "' AND dnsType = '" + addressInfo.getDnsType() + '\'');
            bVar.c(addressInfo.getIpList(), iTapDatabase$InsertType);
        }
    }

    /* compiled from: HttpDnsDao.kt */
    /* loaded from: classes6.dex */
    public static final class d implements h8a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ w0a f11509a;
        public final /* synthetic */ DomainUnitEntity b;
        public final /* synthetic */ String c;

        public d(w0a w0a, DomainUnitEntity domainUnitEntity, String str) {
            this.f11509a = w0a;
            this.b = domainUnitEntity;
            this.c = str;
        }

        @Override // com.oplus.aiunit.vision.h8a
        public final void a(TapDatabase.b bVar) {
            boolean z;
            int i;
            Long l;
            Intrinsics.checkNotNullParameter(bVar, "db");
            DomainUnitEntity domainUnitEntity = this.b;
            String aug = domainUnitEntity.getAug();
            if (aug == null) {
                aug = "";
            }
            if (aug.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            String str = this.c;
            if (z) {
                i = bVar.a(DomainUnitEntity.class, "host = '" + str + '\'');
            } else {
                StringBuilder a2 = yxh.a("host='", str, "' and aug='");
                a2.append(domainUnitEntity.getAug());
                a2.append('\'');
                i = bVar.a(DomainUnitEntity.class, a2.toString());
            }
            Long[] c = bVar.c(CollectionsKt.listOf(domainUnitEntity), ITapDatabase$InsertType.TYPE_INSERT_REPLACE_ON_CONFLICT);
            j0c j0c = this.f11509a.d;
            if (j0c != null) {
                StringBuilder sb = new StringBuilder("updateDnUnitSet del ");
                sb.append(domainUnitEntity);
                sb.append(": ");
                sb.append(i);
                sb.append(" and insertRet:");
                if (c != null) {
                    l = (Long) ArraysKt.firstOrNull(c);
                } else {
                    l = null;
                }
                sb.append(l);
                j0c.b(j0c, "HttpDnsDao", sb.toString(), null, 12);
            }
        }
    }

    /* compiled from: HttpDnsDao.kt */
    /* loaded from: classes6.dex */
    public static final class e implements h8a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ List f11510a;

        public e(List list) {
            this.f11510a = list;
        }

        @Override // com.oplus.aiunit.vision.h8a
        public final void a(TapDatabase.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "db");
            bVar.a(DomainWhiteEntity.class, "");
            bVar.c(this.f11510a, ITapDatabase$InsertType.TYPE_INSERT_REPLACE_ON_CONFLICT);
        }
    }

    public w0a(Context context, j0c j0c, String str) {
        this.c = context;
        this.d = j0c;
        this.e = str;
    }

    public final TapDatabase a() {
        return (TapDatabase) this.b.getValue();
    }

    public final List<DomainWhiteEntity> b() {
        try {
            ArrayList f2 = a().f(new xai(null, null, null, "10000", 127), DomainWhiteEntity.class);
            if (f2 != null) {
                return f2;
            }
            return CollectionsKt.emptyList();
        } catch (Exception unused) {
            j0c j0c = this.d;
            if (j0c != null) {
                j0c.i("HttpDnsDao", "getWhiteDomainList sqlite error", null, new Object[0]);
            }
            return CollectionsKt.emptyList();
        }
    }

    public final ArrayList c(String str, DnsType dnsType, String str2) {
        Intrinsics.checkNotNullParameter(str, "host");
        Intrinsics.checkNotNullParameter(dnsType, "dnsType");
        Intrinsics.checkNotNullParameter(str2, "carrier");
        try {
            return a().f(new xai("host = ? AND dnsType = ? AND carrier = ?", new String[]{str, String.valueOf(dnsType.value()), str2}, null, "10000", 115), IpInfo.class);
        } catch (Exception unused) {
            j0c j0c = this.d;
            if (j0c != null) {
                j0c.i("HttpDnsDao", "queryIpInfoList sqlite error", null, new Object[0]);
            }
            return null;
        }
    }

    public final void d(AddressInfo addressInfo) {
        Intrinsics.checkNotNullParameter(addressInfo, "addressInfo");
        try {
            a().c(new c(addressInfo));
        } catch (Exception unused) {
            j0c j0c = this.d;
            if (j0c != null) {
                j0c.i("HttpDnsDao", "updateAddressInfos sqlite error", null, new Object[0]);
            }
        }
    }

    public final void e(DomainUnitEntity domainUnitEntity) {
        Intrinsics.checkNotNullParameter(domainUnitEntity, "setInfo");
        try {
            a().c(new d(this, domainUnitEntity, domainUnitEntity.getHost()));
        } catch (Exception unused) {
            j0c j0c = this.d;
            if (j0c != null) {
                j0c.i("HttpDnsDao", "updateDnUnitSet sqlite error", null, new Object[0]);
            }
        }
    }

    public final void f(List<DomainWhiteEntity> list) {
        Intrinsics.checkNotNullParameter(list, "dnList");
        try {
            a().c(new e(list));
        } catch (Exception unused) {
            j0c j0c = this.d;
            if (j0c != null) {
                j0c.i("HttpDnsDao", "updateWhiteDomainList sqlite error", null, new Object[0]);
            }
        }
    }
}
