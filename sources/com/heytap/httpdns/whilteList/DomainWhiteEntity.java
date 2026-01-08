package com.heytap.httpdns.whilteList;

import com.oplus.aiunit.vision.d75;
import com.oplus.aiunit.vision.e75;
import com.oplus.aiunit.vision.tmc;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DomainWhiteEntity.kt */
@d75(addedVersion = 1, tableName = DomainWhiteEntity.TABLE_NAME)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\b\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u001b\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/heytap/httpdns/whilteList/DomainWhiteEntity;", "", "", "component1", "", "component2", "host", "_id", "copy", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "getHost", "()Ljava/lang/String;", "setHost", "(Ljava/lang/String;)V", "J", "get_id", "()J", "set_id", "(J)V", "<init>", "(Ljava/lang/String;J)V", "Companion", com.baidu.mapauto.auth.net.a.b, "com.heytap.nearx.httpdns"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class DomainWhiteEntity {
    public static final a Companion = new a();
    public static final String TABLE_NAME = "dn_list";
    private long _id;
    @e75(dbColumnName = "host")
    private String host;

    /* compiled from: DomainWhiteEntity.kt */
    /* loaded from: classes6.dex */
    public static final class a {
    }

    public DomainWhiteEntity() {
        this(null, 0, 3, null);
    }

    public static /* synthetic */ DomainWhiteEntity copy$default(DomainWhiteEntity domainWhiteEntity, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = domainWhiteEntity.host;
        }
        if ((i & 2) != 0) {
            j = domainWhiteEntity._id;
        }
        return domainWhiteEntity.copy(str, j);
    }

    public final String component1() {
        return this.host;
    }

    public final long component2() {
        return this._id;
    }

    public final DomainWhiteEntity copy(String str, long j) {
        Intrinsics.checkNotNullParameter(str, "host");
        return new DomainWhiteEntity(str, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DomainWhiteEntity)) {
            return false;
        }
        DomainWhiteEntity domainWhiteEntity = (DomainWhiteEntity) obj;
        if (!Intrinsics.areEqual(this.host, domainWhiteEntity.host) || this._id != domainWhiteEntity._id) {
            return false;
        }
        return true;
    }

    public final String getHost() {
        return this.host;
    }

    public final long get_id() {
        return this._id;
    }

    public int hashCode() {
        int i;
        String str = this.host;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        long j = this._id;
        return (i * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final void setHost(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.host = str;
    }

    public final void set_id(long j) {
        this._id = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DomainWhiteEntity(host=");
        sb.append(this.host);
        sb.append(", _id=");
        return tmc.a(sb, this._id, ")");
    }

    public DomainWhiteEntity(String str, long j) {
        Intrinsics.checkNotNullParameter(str, "host");
        this.host = str;
        this._id = j;
    }

    public /* synthetic */ DomainWhiteEntity(String str, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? 0 : j);
    }
}
