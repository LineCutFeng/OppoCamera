package com.oplus.gallery.questionnaire.data.remote;

import com.heytap.httpdns.dnsList.AddressInfo;
import com.oplus.gallery.questionnaire.data.entity.ServiceContentsInfo;
import com.oplus.stdmpp.pixelatesdk.cmm.BaseRequestParam;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InputServiceInfoParams.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013J6\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/oplus/gallery/questionnaire/data/remote/InputServiceInfoParams;", "", "moduleId", "", BaseRequestParam.ACTION_GET_SEV_INFO, "", "Lcom/oplus/gallery/questionnaire/data/entity/ServiceContentsInfo$ServiceInfoParams;", AddressInfo.COLUMN_TIMESTAMP, "", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;)V", "getModuleId", "()Ljava/lang/String;", "setModuleId", "(Ljava/lang/String;)V", "getServiceInfo", "()Ljava/util/List;", "setServiceInfo", "(Ljava/util/List;)V", "getTimestamp", "()Ljava/lang/Long;", "setTimestamp", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;)Lcom/oplus/gallery/questionnaire/data/remote/InputServiceInfoParams;", "equals", "", "other", "hashCode", "", "toString", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class InputServiceInfoParams {
    private String moduleId;
    private List<ServiceContentsInfo.ServiceInfoParams> serviceInfo;
    private Long timestamp;

    public InputServiceInfoParams(String str, List<ServiceContentsInfo.ServiceInfoParams> list, Long l) {
        Intrinsics.checkNotNullParameter(str, "moduleId");
        this.moduleId = str;
        this.serviceInfo = list;
        this.timestamp = l;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.questionnaire.data.remote.InputServiceInfoParams */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InputServiceInfoParams copy$default(InputServiceInfoParams inputServiceInfoParams, String str, List list, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = inputServiceInfoParams.moduleId;
        }
        if ((i & 2) != 0) {
            list = inputServiceInfoParams.serviceInfo;
        }
        if ((i & 4) != 0) {
            l = inputServiceInfoParams.timestamp;
        }
        return inputServiceInfoParams.copy(str, list, l);
    }

    public final String component1() {
        return this.moduleId;
    }

    public final List<ServiceContentsInfo.ServiceInfoParams> component2() {
        return this.serviceInfo;
    }

    public final Long component3() {
        return this.timestamp;
    }

    public final InputServiceInfoParams copy(String str, List<ServiceContentsInfo.ServiceInfoParams> list, Long l) {
        Intrinsics.checkNotNullParameter(str, "moduleId");
        return new InputServiceInfoParams(str, list, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InputServiceInfoParams)) {
            return false;
        }
        InputServiceInfoParams inputServiceInfoParams = (InputServiceInfoParams) obj;
        if (Intrinsics.areEqual(this.moduleId, inputServiceInfoParams.moduleId) && Intrinsics.areEqual(this.serviceInfo, inputServiceInfoParams.serviceInfo) && Intrinsics.areEqual(this.timestamp, inputServiceInfoParams.timestamp)) {
            return true;
        }
        return false;
    }

    public final String getModuleId() {
        return this.moduleId;
    }

    public final List<ServiceContentsInfo.ServiceInfoParams> getServiceInfo() {
        return this.serviceInfo;
    }

    public final Long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int i;
        int hashCode = this.moduleId.hashCode() * 31;
        List<ServiceContentsInfo.ServiceInfoParams> list = this.serviceInfo;
        int i2 = 0;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        int i3 = (hashCode + i) * 31;
        Long l = this.timestamp;
        if (l != null) {
            i2 = l.hashCode();
        }
        return i3 + i2;
    }

    public final void setModuleId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.moduleId = str;
    }

    public final void setServiceInfo(List<ServiceContentsInfo.ServiceInfoParams> list) {
        this.serviceInfo = list;
    }

    public final void setTimestamp(Long l) {
        this.timestamp = l;
    }

    public String toString() {
        return "InputServiceInfoParams(moduleId=" + this.moduleId + ", serviceInfo=" + this.serviceInfo + ", timestamp=" + this.timestamp + ')';
    }
}
