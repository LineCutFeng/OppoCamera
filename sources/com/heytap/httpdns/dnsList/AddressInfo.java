package com.heytap.httpdns.dnsList;

import com.oplus.aiunit.vision.d75;
import com.oplus.aiunit.vision.e75;
import com.oplus.aiunit.vision.tmc;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;

/* compiled from: AddressInfo.kt */
@d75(addedVersion = 1, tableName = AddressInfo.TABLE)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b1\b\b\u0018\u0000 ;2\u00020\u0001:\u0001<BU\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b9\u0010:J\u0006\u0010\u0003\u001a\u00020\u0002J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\t\u0010\b\u001a\u00020\u0004HÆ\u0003J\t\u0010\n\u001a\u00020\tHÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010\u000f\u001a\u00020\tHÆ\u0003JW\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\t2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0016\u001a\u00020\tHÆ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u001b\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0011\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b&\u0010\u001e\"\u0004\b'\u0010 R\"\u0010\u0013\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\u0016\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010(\u001a\u0004\b7\u0010*\"\u0004\b8\u0010,¨\u0006="}, d2 = {"Lcom/heytap/httpdns/dnsList/AddressInfo;", "", "", "isAddressAvailable", "", "component1", "", "component2", "component3", "", "component4", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lokhttp3/httpdns/IpInfo;", "component5", "component6", "component7", "host", "dnsType", "carrier", AddressInfo.COLUMN_TIMESTAMP, "ipList", "latelyIp", "_id", "copy", "toString", "hashCode", "other", "equals", "Ljava/lang/String;", "getHost", "()Ljava/lang/String;", "setHost", "(Ljava/lang/String;)V", "I", "getDnsType", "()I", "setDnsType", "(I)V", "getCarrier", "setCarrier", "J", "getTimestamp", "()J", "setTimestamp", "(J)V", "Ljava/util/concurrent/CopyOnWriteArrayList;", "getIpList", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "setIpList", "(Ljava/util/concurrent/CopyOnWriteArrayList;)V", "Lokhttp3/httpdns/IpInfo;", "getLatelyIp", "()Lokhttp3/httpdns/IpInfo;", "setLatelyIp", "(Lokhttp3/httpdns/IpInfo;)V", "get_id", "set_id", "<init>", "(Ljava/lang/String;ILjava/lang/String;JLjava/util/concurrent/CopyOnWriteArrayList;Lokhttp3/httpdns/IpInfo;J)V", "Companion", com.baidu.mapauto.auth.net.a.b, "com.heytap.nearx.httpdns"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class AddressInfo {
    private static final float AVALIABLE_WEIGHT = 0.75f;
    public static final String COLUMN_CARRIER = "carrier";
    public static final String COLUMN_DNS_TYPE = "dnsType";
    public static final String COLUMN_HOST = "host";
    public static final String COLUMN_TIMESTAMP = "timestamp";
    public static final a Companion = new a();
    public static final String TABLE = "address_info";
    private long _id;
    @e75(dbColumnName = "carrier")
    private String carrier;
    @e75(dbColumnName = "dnsType")
    private int dnsType;
    @e75(dbColumnName = "host")
    private String host;
    private CopyOnWriteArrayList<IpInfo> ipList;
    private volatile IpInfo latelyIp;
    @e75(dbColumnName = COLUMN_TIMESTAMP)
    private long timestamp;

    /* compiled from: AddressInfo.kt */
    /* loaded from: classes6.dex */
    public static final class a {
    }

    public AddressInfo() {
        this(null, 0, null, 0, null, null, 0, 127, null);
    }

    public static /* synthetic */ AddressInfo copy$default(AddressInfo addressInfo, String str, int i, String str2, long j, CopyOnWriteArrayList copyOnWriteArrayList, IpInfo ipInfo, long j2, int i2, Object obj) {
        String str3;
        int i3;
        String str4;
        long j3;
        CopyOnWriteArrayList copyOnWriteArrayList2;
        IpInfo ipInfo2;
        long j4;
        if ((i2 & 1) != 0) {
            str3 = addressInfo.host;
        } else {
            str3 = str;
        }
        if ((i2 & 2) != 0) {
            i3 = addressInfo.dnsType;
        } else {
            i3 = i;
        }
        if ((i2 & 4) != 0) {
            str4 = addressInfo.carrier;
        } else {
            str4 = str2;
        }
        if ((i2 & 8) != 0) {
            j3 = addressInfo.timestamp;
        } else {
            j3 = j;
        }
        if ((i2 & 16) != 0) {
            copyOnWriteArrayList2 = addressInfo.ipList;
        } else {
            copyOnWriteArrayList2 = copyOnWriteArrayList;
        }
        if ((i2 & 32) != 0) {
            ipInfo2 = addressInfo.latelyIp;
        } else {
            ipInfo2 = ipInfo;
        }
        if ((i2 & 64) != 0) {
            j4 = addressInfo._id;
        } else {
            j4 = j2;
        }
        return addressInfo.copy(str3, i3, str4, j3, copyOnWriteArrayList2, ipInfo2, j4);
    }

    public final String component1() {
        return this.host;
    }

    public final int component2() {
        return this.dnsType;
    }

    public final String component3() {
        return this.carrier;
    }

    public final long component4() {
        return this.timestamp;
    }

    public final CopyOnWriteArrayList<IpInfo> component5() {
        return this.ipList;
    }

    public final IpInfo component6() {
        return this.latelyIp;
    }

    public final long component7() {
        return this._id;
    }

    public final AddressInfo copy(String str, int i, String str2, long j, CopyOnWriteArrayList<IpInfo> copyOnWriteArrayList, IpInfo ipInfo, long j2) {
        Intrinsics.checkNotNullParameter(str, "host");
        Intrinsics.checkNotNullParameter(str2, "carrier");
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "ipList");
        return new AddressInfo(str, i, str2, j, copyOnWriteArrayList, ipInfo, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddressInfo)) {
            return false;
        }
        AddressInfo addressInfo = (AddressInfo) obj;
        if (!Intrinsics.areEqual(this.host, addressInfo.host) || this.dnsType != addressInfo.dnsType || !Intrinsics.areEqual(this.carrier, addressInfo.carrier) || this.timestamp != addressInfo.timestamp || !Intrinsics.areEqual(this.ipList, addressInfo.ipList) || !Intrinsics.areEqual(this.latelyIp, addressInfo.latelyIp) || this._id != addressInfo._id) {
            return false;
        }
        return true;
    }

    public final String getCarrier() {
        return this.carrier;
    }

    public final int getDnsType() {
        return this.dnsType;
    }

    public final String getHost() {
        return this.host;
    }

    public final CopyOnWriteArrayList<IpInfo> getIpList() {
        return this.ipList;
    }

    public final IpInfo getLatelyIp() {
        return this.latelyIp;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final long get_id() {
        return this._id;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        String str = this.host;
        int i4 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i5 = ((i * 31) + this.dnsType) * 31;
        String str2 = this.carrier;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        long j = this.timestamp;
        int i6 = (((i5 + i2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        CopyOnWriteArrayList<IpInfo> copyOnWriteArrayList = this.ipList;
        if (copyOnWriteArrayList != null) {
            i3 = copyOnWriteArrayList.hashCode();
        } else {
            i3 = 0;
        }
        int i7 = (i6 + i3) * 31;
        IpInfo ipInfo = this.latelyIp;
        if (ipInfo != null) {
            i4 = ipInfo.hashCode();
        }
        long j2 = this._id;
        return ((i7 + i4) * 31) + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final boolean isAddressAvailable() {
        if (this.ipList.size() <= 0) {
            return false;
        }
        Iterator<IpInfo> it = this.ipList.iterator();
        while (it.hasNext()) {
            if (!IpInfo.isFailedRecently$default(it.next(), 0, 1, null)) {
                return true;
            }
        }
        return false;
    }

    public final void setCarrier(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.carrier = str;
    }

    public final void setDnsType(int i) {
        this.dnsType = i;
    }

    public final void setHost(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.host = str;
    }

    public final void setIpList(CopyOnWriteArrayList<IpInfo> copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<set-?>");
        this.ipList = copyOnWriteArrayList;
    }

    public final void setLatelyIp(IpInfo ipInfo) {
        this.latelyIp = ipInfo;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final void set_id(long j) {
        this._id = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AddressInfo(host=");
        sb.append(this.host);
        sb.append(", dnsType=");
        sb.append(this.dnsType);
        sb.append(", carrier=");
        sb.append(this.carrier);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(", ipList=");
        sb.append(this.ipList);
        sb.append(", latelyIp=");
        sb.append(this.latelyIp);
        sb.append(", _id=");
        return tmc.a(sb, this._id, ")");
    }

    public AddressInfo(String str, int i, String str2, long j, CopyOnWriteArrayList<IpInfo> copyOnWriteArrayList, IpInfo ipInfo, long j2) {
        Intrinsics.checkNotNullParameter(str, "host");
        Intrinsics.checkNotNullParameter(str2, "carrier");
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "ipList");
        this.host = str;
        this.dnsType = i;
        this.carrier = str2;
        this.timestamp = j;
        this.ipList = copyOnWriteArrayList;
        this.latelyIp = ipInfo;
        this._id = j2;
    }

    public /* synthetic */ AddressInfo(String str, int i, String str2, long j, CopyOnWriteArrayList copyOnWriteArrayList, IpInfo ipInfo, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? 0 : j, (i2 & 16) != 0 ? new CopyOnWriteArrayList() : copyOnWriteArrayList, (i2 & 32) != 0 ? null : ipInfo, (i2 & 64) != 0 ? 0 : j2);
    }
}
