package com.heytap.httpdns.serverHost;

import com.oplus.aiunit.vision.d75;
import com.oplus.aiunit.vision.e75;
import com.oplus.aiunit.vision.jqa;
import com.oplus.aiunit.vision.ram;
import com.oplus.aiunit.vision.tmc;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: ServerHostInfo.kt */
@d75(addedVersion = 1, tableName = ServerHostInfo.TABLE)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b#\b\b\u0018\u0000 =2\u00020\u0001:\u0001>B[\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0010¢\u0006\u0004\b;\u0010<J\b\u0010\u0003\u001a\u00020\u0002H\u0016J#\u0010\n\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000b\u001a\u00020\u0004HÆ\u0003J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0010HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0010HÆ\u0003J]\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00102\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u0010HÆ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u001e\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R$\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R$\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001f\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R\"\u0010\u0016\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010*\u001a\u0004\b4\u0010,\"\u0004\b5\u0010.R\"\u0010\u0018\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010/\u001a\u0004\b6\u00101\"\u0004\b7\u00103R\u0011\u00108\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b8\u00109R\u0011\u0010:\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b:\u00109¨\u0006?"}, d2 = {"Lcom/heytap/httpdns/serverHost/ServerHostInfo;", "Lcom/oplus/aiunit/vision/jqa;", "", "weight", "", ServerHostInfo.COLUMN_PRESET_HOST, "carrier", "", "isMatched$com_heytap_nearx_httpdns", "(Ljava/lang/String;Ljava/lang/String;)Z", "isMatched", "component1", "component2", "component3", "component4", "component5", "", "component6", "component7", "component8", ServerHostInfo.COLUMN_SCHEMA, "host", "port", "expiredAt", "_id", "copy", "toString", "hashCode", "", "other", "equals", "Ljava/lang/String;", "getPresetHost", "()Ljava/lang/String;", "setPresetHost", "(Ljava/lang/String;)V", "getCarrier", "setCarrier", "getScheme", "setScheme", "getHost", "setHost", "I", "getPort", "()I", "setPort", "(I)V", "J", "getExpiredAt", "()J", "setExpiredAt", "(J)V", "getWeight", "setWeight", "get_id", "set_id", "isValid", "()Z", "isExpired", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJIJ)V", "Companion", com.baidu.mapauto.auth.net.a.b, "com.heytap.nearx.httpdns"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class ServerHostInfo implements jqa {
    public static final String COLUMN_CARRIER = "carrier";
    public static final String COLUMN_EXPIRE = "expiredAt";
    public static final String COLUMN_HOST = "host";
    public static final String COLUMN_PORT = "port";
    public static final String COLUMN_PRESET_HOST = "presetHost";
    public static final String COLUMN_SCHEMA = "scheme";
    public static final String COLUMN_WEIGHT = "weight";
    public static final a Companion = new a();
    public static final String TABLE = "server_host";
    private long _id;
    @e75(dbColumnName = "carrier")
    private String carrier;
    @e75(dbColumnName = "expiredAt")
    private long expiredAt;
    @e75(dbColumnName = "host")
    private String host;
    @e75(dbColumnName = "port")
    private int port;
    @e75(dbColumnName = COLUMN_PRESET_HOST)
    private String presetHost;
    @e75(dbColumnName = COLUMN_SCHEMA)
    private String scheme;
    @e75(dbColumnName = "weight")
    private int weight;

    /* compiled from: ServerHostInfo.kt */
    /* loaded from: classes6.dex */
    public static final class a {
    }

    public ServerHostInfo() {
        this(null, null, null, null, 0, 0, 0, 0, 255, null);
    }

    public static /* synthetic */ ServerHostInfo copy$default(ServerHostInfo serverHostInfo, String str, String str2, String str3, String str4, int i, long j, int i2, long j2, int i3, Object obj) {
        String str5;
        String str6;
        String str7;
        String str8;
        int i4;
        long j3;
        int i5;
        long j4;
        if ((i3 & 1) != 0) {
            str5 = serverHostInfo.presetHost;
        } else {
            str5 = str;
        }
        if ((i3 & 2) != 0) {
            str6 = serverHostInfo.carrier;
        } else {
            str6 = str2;
        }
        if ((i3 & 4) != 0) {
            str7 = serverHostInfo.scheme;
        } else {
            str7 = str3;
        }
        if ((i3 & 8) != 0) {
            str8 = serverHostInfo.host;
        } else {
            str8 = str4;
        }
        if ((i3 & 16) != 0) {
            i4 = serverHostInfo.port;
        } else {
            i4 = i;
        }
        if ((i3 & 32) != 0) {
            j3 = serverHostInfo.expiredAt;
        } else {
            j3 = j;
        }
        if ((i3 & 64) != 0) {
            i5 = serverHostInfo.weight;
        } else {
            i5 = i2;
        }
        if ((i3 & 128) != 0) {
            j4 = serverHostInfo._id;
        } else {
            j4 = j2;
        }
        return serverHostInfo.copy(str5, str6, str7, str8, i4, j3, i5, j4);
    }

    public final String component1() {
        return this.presetHost;
    }

    public final String component2() {
        return this.carrier;
    }

    public final String component3() {
        return this.scheme;
    }

    public final String component4() {
        return this.host;
    }

    public final int component5() {
        return this.port;
    }

    public final long component6() {
        return this.expiredAt;
    }

    public final int component7() {
        return this.weight;
    }

    public final long component8() {
        return this._id;
    }

    public final ServerHostInfo copy(String str, String str2, String str3, String str4, int i, long j, int i2, long j2) {
        Intrinsics.checkNotNullParameter(str, COLUMN_PRESET_HOST);
        Intrinsics.checkNotNullParameter(str2, "carrier");
        return new ServerHostInfo(str, str2, str3, str4, i, j, i2, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServerHostInfo)) {
            return false;
        }
        ServerHostInfo serverHostInfo = (ServerHostInfo) obj;
        if (!Intrinsics.areEqual(this.presetHost, serverHostInfo.presetHost) || !Intrinsics.areEqual(this.carrier, serverHostInfo.carrier) || !Intrinsics.areEqual(this.scheme, serverHostInfo.scheme) || !Intrinsics.areEqual(this.host, serverHostInfo.host) || this.port != serverHostInfo.port || this.expiredAt != serverHostInfo.expiredAt || this.weight != serverHostInfo.weight || this._id != serverHostInfo._id) {
            return false;
        }
        return true;
    }

    public final String getCarrier() {
        return this.carrier;
    }

    public final long getExpiredAt() {
        return this.expiredAt;
    }

    public final String getHost() {
        return this.host;
    }

    public final int getPort() {
        return this.port;
    }

    public final String getPresetHost() {
        return this.presetHost;
    }

    public final String getScheme() {
        return this.scheme;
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
        String str = this.presetHost;
        int i4 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i5 = i * 31;
        String str2 = this.carrier;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i6 = (i5 + i2) * 31;
        String str3 = this.scheme;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int i7 = (i6 + i3) * 31;
        String str4 = this.host;
        if (str4 != null) {
            i4 = str4.hashCode();
        }
        long j = this.expiredAt;
        long j2 = this._id;
        return ((((((((i7 + i4) * 31) + this.port) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.weight) * 31) + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final boolean isExpired() {
        if (this.expiredAt < ram.a()) {
            return true;
        }
        return false;
    }

    public final boolean isMatched$com_heytap_nearx_httpdns(String str, String str2) {
        if (str == null || !(StringsKt__StringsJVMKt.equals(str, this.presetHost, true)) || str2 == null || !(StringsKt__StringsJVMKt.equals(str2, this.carrier, true))) {
            return false;
        }
        return true;
    }

    public final boolean isValid() {
        String str;
        String str2 = this.scheme;
        if (str2 != null) {
            Intrinsics.checkNotNull(str2);
            if (str2.length() > 0 && (str = this.host) != null) {
                Intrinsics.checkNotNull(str);
                if (str.length() > 0 && this.port > 0 && this.weight > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void setCarrier(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.carrier = str;
    }

    public final void setExpiredAt(long j) {
        this.expiredAt = j;
    }

    public final void setHost(String str) {
        this.host = str;
    }

    public final void setPort(int i) {
        this.port = i;
    }

    public final void setPresetHost(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.presetHost = str;
    }

    public final void setScheme(String str) {
        this.scheme = str;
    }

    public final void setWeight(int i) {
        this.weight = i;
    }

    public final void set_id(long j) {
        this._id = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ServerHostInfo(presetHost=");
        sb.append(this.presetHost);
        sb.append(", carrier=");
        sb.append(this.carrier);
        sb.append(", scheme=");
        sb.append(this.scheme);
        sb.append(", host=");
        sb.append(this.host);
        sb.append(", port=");
        sb.append(this.port);
        sb.append(", expiredAt=");
        sb.append(this.expiredAt);
        sb.append(", weight=");
        sb.append(this.weight);
        sb.append(", _id=");
        return tmc.a(sb, this._id, ")");
    }

    @Override // com.oplus.aiunit.vision.jqa
    public int weight() {
        return this.weight;
    }

    public ServerHostInfo(String str, String str2, String str3, String str4, int i, long j, int i2, long j2) {
        Intrinsics.checkNotNullParameter(str, COLUMN_PRESET_HOST);
        Intrinsics.checkNotNullParameter(str2, "carrier");
        this.presetHost = str;
        this.carrier = str2;
        this.scheme = str3;
        this.host = str4;
        this.port = i;
        this.expiredAt = j;
        this.weight = i2;
        this._id = j2;
    }

    public /* synthetic */ ServerHostInfo(String str, String str2, String str3, String str4, int i, long j, int i2, long j2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? null : str3, (i3 & 8) != 0 ? null : str4, (i3 & 16) != 0 ? 0 : i, (i3 & 32) != 0 ? 0 : j, (i3 & 64) != 0 ? 0 : i2, (i3 & 128) != 0 ? 0 : j2);
    }
}
