package okhttp3.httpdns;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.d75;
import com.oplus.aiunit.vision.e75;
import com.oplus.aiunit.vision.jqa;
import com.oplus.aiunit.vision.ram;
import com.oplus.aiunit.vision.tmc;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.CloudLocationEvent;
import java.net.InetAddress;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IpInfo.kt */
@d75(addedVersion = 1, tableName = IpInfo.TABLE)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b3\b\b\u0018\u0000 b2\u00020\u0001:\u0001bB­\u0001\u0012\b\b\u0002\u0010\"\u001a\u00020\n\u0012\b\b\u0002\u0010#\u001a\u00020\u0002\u0012\b\b\u0002\u0010$\u001a\u00020\b\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010&\u001a\u00020\n\u0012\b\b\u0002\u0010'\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010*\u001a\u00020\b\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u001d\u0012\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001f\u0012\b\b\u0002\u0010-\u001a\u00020\b¢\u0006\u0004\b`\u0010aJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nJ\u0010\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\bJ\b\u0010\u0010\u001a\u00020\nH\u0016J\t\u0010\u0011\u001a\u00020\nHÆ\u0003J\t\u0010\u0012\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u0015\u001a\u00020\nHÆ\u0003J\t\u0010\u0016\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0002HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001fHÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J¯\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020\n2\b\b\u0002\u0010#\u001a\u00020\u00022\b\b\u0002\u0010$\u001a\u00020\b2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010&\u001a\u00020\n2\b\b\u0002\u0010'\u001a\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010*\u001a\u00020\b2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u001d2\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001f2\b\b\u0002\u0010-\u001a\u00020\bHÆ\u0001J\t\u0010/\u001a\u00020\u0002HÖ\u0001J\u0013\u00102\u001a\u00020\u00042\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003R\"\u0010\"\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\"\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010#\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010$\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010%\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b%\u00103\u001a\u0004\bB\u00105\"\u0004\bC\u00107R\"\u0010&\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b&\u00103\u001a\u0004\bD\u00105\"\u0004\bE\u00107R\"\u0010'\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b'\u00108\u001a\u0004\bF\u0010:\"\u0004\bG\u0010<R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u00108\u001a\u0004\bH\u0010:\"\u0004\bI\u0010<R$\u0010(\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b(\u00103\u001a\u0004\bJ\u00105\"\u0004\bK\u00107R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u00108\u001a\u0004\bL\u0010:\"\u0004\bM\u0010<R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010=\u001a\u0004\bN\u0010?\"\u0004\bO\u0010AR$\u0010)\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u00103\u001a\u0004\bP\u00105\"\u0004\bQ\u00107R\"\u0010*\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b*\u0010=\u001a\u0004\bR\u0010?\"\u0004\bS\u0010AR$\u0010+\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b+\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR*\u0010,\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010-\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b-\u0010=\u001a\u0004\b^\u0010?\"\u0004\b_\u0010A¨\u0006c"}, d2 = {"Lokhttp3/httpdns/IpInfo;", "Lcom/oplus/aiunit/vision/jqa;", "", "weight", "", "isExpire", "markSuccess", IpInfo.COLUMN_FAIL_COUNT, "", IpInfo.COLUMN_FAIL_TIME, "", NotificationCompat.CATEGORY_MESSAGE, "", "markFailed", "failExpireTime", "isFailedRecently", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "Ljava/net/InetAddress;", "component13", "Ljava/util/concurrent/CopyOnWriteArrayList;", "component14", "component15", "host", "dnsType", IpInfo.COLUMN_TTL, "carrier", IpInfo.COLUMN_IP, "port", "dnUnitSet", IpInfo.COLUMN_FAIL_MSG, CloudLocationEvent.BUNDLE_KEY_EXPIRE, "inetAddress", "inetAddressList", "_id", "copy", "hashCode", "", "other", "equals", "Ljava/lang/String;", "getHost", "()Ljava/lang/String;", "setHost", "(Ljava/lang/String;)V", "I", "getDnsType", "()I", "setDnsType", "(I)V", "J", "getTtl", "()J", "setTtl", "(J)V", "getCarrier", "setCarrier", "getIp", "setIp", "getPort", "setPort", "getWeight", "setWeight", "getDnUnitSet", "setDnUnitSet", "getFailCount", "setFailCount", "getFailTime", "setFailTime", "getFailMsg", "setFailMsg", "getExpire", "setExpire", "Ljava/net/InetAddress;", "getInetAddress", "()Ljava/net/InetAddress;", "setInetAddress", "(Ljava/net/InetAddress;)V", "Ljava/util/concurrent/CopyOnWriteArrayList;", "getInetAddressList", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "setInetAddressList", "(Ljava/util/concurrent/CopyOnWriteArrayList;)V", "get_id", "set_id", "<init>", "(Ljava/lang/String;IJLjava/lang/String;Ljava/lang/String;IILjava/lang/String;IJLjava/lang/String;JLjava/net/InetAddress;Ljava/util/concurrent/CopyOnWriteArrayList;J)V", "Companion", "com.heytap.nearx.common"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class IpInfo implements jqa {
    public static final String COLUMN_CARRIER = "carrier";
    public static final String COLUMN_DNS_TYPE = "dnsType";
    public static final String COLUMN_DN_UNIT_SET = "dn_unit_set";
    public static final String COLUMN_EXPIRED_AT = "expireAt";
    public static final String COLUMN_FAIL_COUNT = "failCount";
    public static final String COLUMN_FAIL_MSG = "failMsg";
    public static final String COLUMN_FAIL_TIME = "failTime";
    public static final String COLUMN_HOST = "host";
    public static final String COLUMN_IP = "ip";
    public static final String COLUMN_PORT = "port";
    public static final String COLUMN_TTL = "ttl";
    public static final String COLUMN_WEIGHT = "weight";
    public static final Companion Companion = new Companion(null);
    public static final String TABLE = "ip_list_info";
    private long _id;
    @e75(dbColumnName = "carrier")
    private String carrier;
    @e75(dbColumnName = "dn_unit_set")
    private String dnUnitSet;
    @e75(dbColumnName = "dnsType")
    private int dnsType;
    @e75(dbColumnName = COLUMN_EXPIRED_AT)
    private long expire;
    @e75(dbColumnName = COLUMN_FAIL_COUNT)
    private int failCount;
    @e75(dbColumnName = COLUMN_FAIL_MSG)
    private String failMsg;
    @e75(dbColumnName = COLUMN_FAIL_TIME)
    private long failTime;
    @e75(dbColumnName = "host")
    private String host;
    private InetAddress inetAddress;
    private CopyOnWriteArrayList<InetAddress> inetAddressList;
    @e75(dbColumnName = COLUMN_IP)
    private String ip;
    @e75(dbColumnName = "port")
    private int port;
    @e75(dbColumnName = COLUMN_TTL)
    private long ttl;
    @e75(dbColumnName = "weight")
    private int weight;

    /* compiled from: IpInfo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lokhttp3/httpdns/IpInfo$Companion;", "", "()V", "COLUMN_CARRIER", "", "COLUMN_DNS_TYPE", "COLUMN_DN_UNIT_SET", "COLUMN_EXPIRED_AT", "COLUMN_FAIL_COUNT", "COLUMN_FAIL_MSG", "COLUMN_FAIL_TIME", "COLUMN_HOST", "COLUMN_IP", "COLUMN_PORT", "COLUMN_TTL", "COLUMN_WEIGHT", "TABLE", "com.heytap.nearx.common"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public IpInfo() {
        this(null, 0, 0, null, null, 0, 0, null, 0, 0, null, 0, null, null, 0, 32767, null);
    }

    public static /* synthetic */ boolean isFailedRecently$default(IpInfo ipInfo, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 1800000;
        }
        return ipInfo.isFailedRecently(j);
    }

    public final String component1() {
        return this.host;
    }

    public final long component10() {
        return this.failTime;
    }

    public final String component11() {
        return this.failMsg;
    }

    public final long component12() {
        return this.expire;
    }

    public final InetAddress component13() {
        return this.inetAddress;
    }

    public final CopyOnWriteArrayList<InetAddress> component14() {
        return this.inetAddressList;
    }

    public final long component15() {
        return this._id;
    }

    public final int component2() {
        return this.dnsType;
    }

    public final long component3() {
        return this.ttl;
    }

    public final String component4() {
        return this.carrier;
    }

    public final String component5() {
        return this.ip;
    }

    public final int component6() {
        return this.port;
    }

    public final int component7() {
        return this.weight;
    }

    public final String component8() {
        return this.dnUnitSet;
    }

    public final int component9() {
        return this.failCount;
    }

    public final IpInfo copy(String str, int i, long j, String str2, String str3, int i2, int i3, String str4, int i4, long j2, String str5, long j3, InetAddress inetAddress, CopyOnWriteArrayList<InetAddress> copyOnWriteArrayList, long j4) {
        Intrinsics.checkNotNullParameter(str, "host");
        Intrinsics.checkNotNullParameter(str3, COLUMN_IP);
        return new IpInfo(str, i, j, str2, str3, i2, i3, str4, i4, j2, str5, j3, inetAddress, copyOnWriteArrayList, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IpInfo)) {
            return false;
        }
        IpInfo ipInfo = (IpInfo) obj;
        if (Intrinsics.areEqual(this.host, ipInfo.host) && this.dnsType == ipInfo.dnsType && this.ttl == ipInfo.ttl && Intrinsics.areEqual(this.carrier, ipInfo.carrier) && Intrinsics.areEqual(this.ip, ipInfo.ip) && this.port == ipInfo.port && this.weight == ipInfo.weight && Intrinsics.areEqual(this.dnUnitSet, ipInfo.dnUnitSet) && this.failCount == ipInfo.failCount && this.failTime == ipInfo.failTime && Intrinsics.areEqual(this.failMsg, ipInfo.failMsg) && this.expire == ipInfo.expire && Intrinsics.areEqual(this.inetAddress, ipInfo.inetAddress) && Intrinsics.areEqual(this.inetAddressList, ipInfo.inetAddressList) && this._id == ipInfo._id) {
            return true;
        }
        return false;
    }

    public final String getCarrier() {
        return this.carrier;
    }

    public final String getDnUnitSet() {
        return this.dnUnitSet;
    }

    public final int getDnsType() {
        return this.dnsType;
    }

    public final long getExpire() {
        return this.expire;
    }

    public final int getFailCount() {
        return this.failCount;
    }

    public final String getFailMsg() {
        return this.failMsg;
    }

    public final long getFailTime() {
        return this.failTime;
    }

    public final String getHost() {
        return this.host;
    }

    public final InetAddress getInetAddress() {
        return this.inetAddress;
    }

    public final CopyOnWriteArrayList<InetAddress> getInetAddressList() {
        return this.inetAddressList;
    }

    public final String getIp() {
        return this.ip;
    }

    public final int getPort() {
        return this.port;
    }

    public final long getTtl() {
        return this.ttl;
    }

    public final int getWeight() {
        return this.weight;
    }

    public final long get_id() {
        return this._id;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        String str = this.host;
        int i7 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        long j = this.ttl;
        int i8 = ((((i * 31) + this.dnsType) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.carrier;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i9 = (i8 + i2) * 31;
        String str3 = this.ip;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int i10 = (((((i9 + i3) * 31) + this.port) * 31) + this.weight) * 31;
        String str4 = this.dnUnitSet;
        if (str4 != null) {
            i4 = str4.hashCode();
        } else {
            i4 = 0;
        }
        long j2 = this.failTime;
        int i11 = (((((i10 + i4) * 31) + this.failCount) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str5 = this.failMsg;
        if (str5 != null) {
            i5 = str5.hashCode();
        } else {
            i5 = 0;
        }
        long j3 = this.expire;
        int i12 = (((i11 + i5) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        InetAddress inetAddress = this.inetAddress;
        if (inetAddress != null) {
            i6 = inetAddress.hashCode();
        } else {
            i6 = 0;
        }
        int i13 = (i12 + i6) * 31;
        CopyOnWriteArrayList<InetAddress> copyOnWriteArrayList = this.inetAddressList;
        if (copyOnWriteArrayList != null) {
            i7 = copyOnWriteArrayList.hashCode();
        }
        long j4 = this._id;
        return ((i13 + i7) * 31) + ((int) (j4 ^ (j4 >>> 32)));
    }

    public final boolean isExpire() {
        if (this.expire < ram.a()) {
            return true;
        }
        return false;
    }

    public final boolean isFailedRecently(long j) {
        if (this.failCount <= 0 || ram.a() - this.failTime >= j) {
            return false;
        }
        return true;
    }

    public final synchronized void markFailed(int i, long j, String str) {
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        this.failCount = i;
        this.failTime = j;
        this.failMsg = str;
    }

    public final synchronized boolean markSuccess() {
        if (this.failCount == 0) {
            return false;
        }
        this.failCount = 0;
        this.failTime = 0;
        this.failMsg = null;
        return true;
    }

    public final void setCarrier(String str) {
        this.carrier = str;
    }

    public final void setDnUnitSet(String str) {
        this.dnUnitSet = str;
    }

    public final void setDnsType(int i) {
        this.dnsType = i;
    }

    public final void setExpire(long j) {
        this.expire = j;
    }

    public final void setFailCount(int i) {
        this.failCount = i;
    }

    public final void setFailMsg(String str) {
        this.failMsg = str;
    }

    public final void setFailTime(long j) {
        this.failTime = j;
    }

    public final void setHost(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.host = str;
    }

    public final void setInetAddress(InetAddress inetAddress) {
        this.inetAddress = inetAddress;
    }

    public final void setInetAddressList(CopyOnWriteArrayList<InetAddress> copyOnWriteArrayList) {
        this.inetAddressList = copyOnWriteArrayList;
    }

    public final void setIp(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ip = str;
    }

    public final void setPort(int i) {
        this.port = i;
    }

    public final void setTtl(long j) {
        this.ttl = j;
    }

    public final void setWeight(int i) {
        this.weight = i;
    }

    public final void set_id(long j) {
        this._id = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IpInfo(host='");
        sb.append(this.host);
        sb.append("', dnsType=");
        sb.append(this.dnsType);
        sb.append(", ttl=");
        sb.append(this.ttl);
        sb.append(", carrier=");
        sb.append(this.carrier);
        sb.append(", ip='");
        sb.append(this.ip);
        sb.append("', port=");
        sb.append(this.port);
        sb.append(", weight=");
        sb.append(this.weight);
        sb.append(", dnUnitSet=");
        sb.append(this.dnUnitSet);
        sb.append(", failCount=");
        sb.append(this.failCount);
        sb.append(", failTime=");
        sb.append(this.failTime);
        sb.append(", failMsg=");
        sb.append(this.failMsg);
        sb.append(", expire=");
        return tmc.a(sb, this.expire, ")");
    }

    @Override // com.oplus.aiunit.vision.jqa
    public int weight() {
        return this.weight;
    }

    public IpInfo(String str, int i, long j, String str2, String str3, int i2, int i3, String str4, int i4, long j2, String str5, long j3, InetAddress inetAddress, CopyOnWriteArrayList<InetAddress> copyOnWriteArrayList, long j4) {
        Intrinsics.checkNotNullParameter(str, "host");
        Intrinsics.checkNotNullParameter(str3, COLUMN_IP);
        this.host = str;
        this.dnsType = i;
        this.ttl = j;
        this.carrier = str2;
        this.ip = str3;
        this.port = i2;
        this.weight = i3;
        this.dnUnitSet = str4;
        this.failCount = i4;
        this.failTime = j2;
        this.failMsg = str5;
        this.expire = j3;
        this.inetAddress = inetAddress;
        this.inetAddressList = copyOnWriteArrayList;
        this._id = j4;
        if (j3 <= 0) {
            this.expire = (this.ttl * ((long) 1000)) + ram.a();
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ IpInfo(java.lang.String r19, int r20, long r21, java.lang.String r23, java.lang.String r24, int r25, int r26, java.lang.String r27, int r28, long r29, java.lang.String r31, long r32, java.net.InetAddress r34, java.util.concurrent.CopyOnWriteArrayList r35, long r36, int r38, kotlin.jvm.internal.DefaultConstructorMarker r39) {
        /*
            r18 = this;
            r0 = r38
            r1 = r0 & 1
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r1 = r2
            goto L_0x000c
        L_0x000a:
            r1 = r19
        L_0x000c:
            r3 = r0 & 2
            r4 = 0
            if (r3 == 0) goto L_0x0013
            r3 = r4
            goto L_0x0015
        L_0x0013:
            r3 = r20
        L_0x0015:
            r5 = r0 & 4
            if (r5 == 0) goto L_0x001c
            r8 = 0
            goto L_0x001e
        L_0x001c:
            r8 = r21
        L_0x001e:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0024
            r5 = r2
            goto L_0x0026
        L_0x0024:
            r5 = r23
        L_0x0026:
            r10 = r0 & 16
            if (r10 == 0) goto L_0x002c
            r10 = r2
            goto L_0x002e
        L_0x002c:
            r10 = r24
        L_0x002e:
            r11 = r0 & 32
            if (r11 == 0) goto L_0x0034
            r11 = r4
            goto L_0x0036
        L_0x0034:
            r11 = r25
        L_0x0036:
            r12 = r0 & 64
            if (r12 == 0) goto L_0x003c
            r12 = r4
            goto L_0x003e
        L_0x003c:
            r12 = r26
        L_0x003e:
            r13 = r0 & 128(0x80, float:1.8E-43)
            if (r13 == 0) goto L_0x0044
            r13 = r2
            goto L_0x0046
        L_0x0044:
            r13 = r27
        L_0x0046:
            r14 = r0 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L_0x004b
            goto L_0x004d
        L_0x004b:
            r4 = r28
        L_0x004d:
            r14 = r0 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L_0x0054
            r14 = 0
            goto L_0x0056
        L_0x0054:
            r14 = r29
        L_0x0056:
            r6 = r0 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L_0x005b
            goto L_0x005d
        L_0x005b:
            r2 = r31
        L_0x005d:
            r6 = r0 & 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L_0x0064
            r6 = 0
            goto L_0x0066
        L_0x0064:
            r6 = r32
        L_0x0066:
            r32 = r6
            r6 = r0 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L_0x006e
            r6 = 0
            goto L_0x0070
        L_0x006e:
            r6 = r34
        L_0x0070:
            r7 = r0 & 8192(0x2000, float:1.148E-41)
            if (r7 == 0) goto L_0x0076
            r7 = 0
            goto L_0x0078
        L_0x0076:
            r7 = r35
        L_0x0078:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L_0x007f
            r16 = 0
            goto L_0x0081
        L_0x007f:
            r16 = r36
        L_0x0081:
            r19 = r1
            r20 = r3
            r21 = r8
            r23 = r5
            r24 = r10
            r25 = r11
            r26 = r12
            r27 = r13
            r28 = r4
            r29 = r14
            r31 = r2
            r34 = r6
            r35 = r7
            r36 = r16
            r18.<init>(r19, r20, r21, r23, r24, r25, r26, r27, r28, r29, r31, r32, r34, r35, r36)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.httpdns.IpInfo.<init>(java.lang.String, int, long, java.lang.String, java.lang.String, int, int, java.lang.String, int, long, java.lang.String, long, java.net.InetAddress, java.util.concurrent.CopyOnWriteArrayList, long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
