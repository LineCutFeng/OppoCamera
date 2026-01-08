package com.oplus.gallery.questionnaire.data.entity;

import com.google.gson.annotations.SerializedName;
import com.heytap.httpdns.dnsList.AddressInfo;
import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.nl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Data.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/entity/Data;", "", "code", "", "moduleId", "", AddressInfo.COLUMN_TIMESTAMP, "serviceContentsInfos", "", "Lcom/oplus/gallery/questionnaire/data/entity/ServiceContentsInfo;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getCode", "()I", "getModuleId", "()Ljava/lang/String;", "getServiceContentsInfos", "()Ljava/util/List;", "getTimestamp", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class Data {
    @SerializedName("code")
    private final int code;
    @SerializedName("moduleId")
    private final String moduleId;
    @SerializedName("serviceContentsInfos")
    private final List<ServiceContentsInfo> serviceContentsInfos;
    @SerializedName(AddressInfo.COLUMN_TIMESTAMP)
    private final String timestamp;

    public Data(int i, String str, String str2, List<ServiceContentsInfo> list) {
        Intrinsics.checkNotNullParameter(str, "moduleId");
        Intrinsics.checkNotNullParameter(list, "serviceContentsInfos");
        this.code = i;
        this.moduleId = str;
        this.timestamp = str2;
        this.serviceContentsInfos = list;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.questionnaire.data.entity.Data */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Data copy$default(Data data, int i, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = data.code;
        }
        if ((i2 & 2) != 0) {
            str = data.moduleId;
        }
        if ((i2 & 4) != 0) {
            str2 = data.timestamp;
        }
        if ((i2 & 8) != 0) {
            list = data.serviceContentsInfos;
        }
        return data.copy(i, str, str2, list);
    }

    public final int component1() {
        return this.code;
    }

    public final String component2() {
        return this.moduleId;
    }

    public final String component3() {
        return this.timestamp;
    }

    public final List<ServiceContentsInfo> component4() {
        return this.serviceContentsInfos;
    }

    public final Data copy(int i, String str, String str2, List<ServiceContentsInfo> list) {
        Intrinsics.checkNotNullParameter(str, "moduleId");
        Intrinsics.checkNotNullParameter(list, "serviceContentsInfos");
        return new Data(i, str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Data)) {
            return false;
        }
        Data data = (Data) obj;
        if (this.code == data.code && Intrinsics.areEqual(this.moduleId, data.moduleId) && Intrinsics.areEqual(this.timestamp, data.timestamp) && Intrinsics.areEqual(this.serviceContentsInfos, data.serviceContentsInfos)) {
            return true;
        }
        return false;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getModuleId() {
        return this.moduleId;
    }

    public final List<ServiceContentsInfo> getServiceContentsInfos() {
        return this.serviceContentsInfos;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int i;
        int b = nl.b(this.moduleId, Integer.hashCode(this.code) * 31, 31);
        String str = this.timestamp;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return this.serviceContentsInfos.hashCode() + ((b + i) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Data(code=");
        sb.append(this.code);
        sb.append(", moduleId=");
        sb.append(this.moduleId);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(", serviceContentsInfos=");
        return irl.a(sb, this.serviceContentsInfos, ')');
    }
}
