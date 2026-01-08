package com.oplus.gallery.questionnaire.data.entity;

import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.lzb;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.ra3;
import com.oplus.aiunit.vision.sn4;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ServiceContentsInfo.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0006\u0010\u0017\u001a\u00020\u0018J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/entity/ServiceContentsInfo;", "", "content", "", "serviceId", "", "version", "(Ljava/lang/String;II)V", "getContent", "()Ljava/lang/String;", "getServiceId", "()I", "getVersion", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "mapperContent", "Lcom/oplus/gallery/questionnaire/data/entity/ServiceContentsInfo$Content;", "mapperToServiceInfoParams", "Lcom/oplus/gallery/questionnaire/data/entity/ServiceContentsInfo$ServiceInfoParams;", "toString", "Content", "ServiceInfoParams", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ServiceContentsInfo {
    @SerializedName("content")
    private final String content;
    @SerializedName("serviceId")
    private final int serviceId;
    @SerializedName("version")
    private final int version;

    /* compiled from: ServiceContentsInfo.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003JC\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/entity/ServiceContentsInfo$Content;", "", "attributes", "", "desc", "", "operatePositions", "", "Lcom/oplus/gallery/questionnaire/data/entity/OperatePosition;", "picUrl", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;)V", "getAttributes", "()Ljava/lang/String;", "getDesc", "()Ljava/util/Map;", "getOperatePositions", "()Ljava/util/List;", "getPicUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class Content {
        private final String attributes;
        private final Map<String, String> desc;
        private final List<OperatePosition> operatePositions;
        private final String picUrl;

        public Content(String str, Map<String, String> map, List<OperatePosition> list, String str2) {
            Intrinsics.checkNotNullParameter(str, "attributes");
            Intrinsics.checkNotNullParameter(map, "desc");
            Intrinsics.checkNotNullParameter(list, "operatePositions");
            Intrinsics.checkNotNullParameter(str2, "picUrl");
            this.attributes = str;
            this.desc = map;
            this.operatePositions = list;
            this.picUrl = str2;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.questionnaire.data.entity.ServiceContentsInfo$Content */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Content copy$default(Content content, String str, Map map, List list, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = content.attributes;
            }
            if ((i & 2) != 0) {
                map = content.desc;
            }
            if ((i & 4) != 0) {
                list = content.operatePositions;
            }
            if ((i & 8) != 0) {
                str2 = content.picUrl;
            }
            return content.copy(str, map, list, str2);
        }

        public final String component1() {
            return this.attributes;
        }

        public final Map<String, String> component2() {
            return this.desc;
        }

        public final List<OperatePosition> component3() {
            return this.operatePositions;
        }

        public final String component4() {
            return this.picUrl;
        }

        public final Content copy(String str, Map<String, String> map, List<OperatePosition> list, String str2) {
            Intrinsics.checkNotNullParameter(str, "attributes");
            Intrinsics.checkNotNullParameter(map, "desc");
            Intrinsics.checkNotNullParameter(list, "operatePositions");
            Intrinsics.checkNotNullParameter(str2, "picUrl");
            return new Content(str, map, list, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Content)) {
                return false;
            }
            Content content = (Content) obj;
            if (Intrinsics.areEqual(this.attributes, content.attributes) && Intrinsics.areEqual(this.desc, content.desc) && Intrinsics.areEqual(this.operatePositions, content.operatePositions) && Intrinsics.areEqual(this.picUrl, content.picUrl)) {
                return true;
            }
            return false;
        }

        public final String getAttributes() {
            return this.attributes;
        }

        public final Map<String, String> getDesc() {
            return this.desc;
        }

        public final List<OperatePosition> getOperatePositions() {
            return this.operatePositions;
        }

        public final String getPicUrl() {
            return this.picUrl;
        }

        public int hashCode() {
            int hashCode = this.desc.hashCode();
            return this.picUrl.hashCode() + ra3.a(this.operatePositions, (hashCode + (this.attributes.hashCode() * 31)) * 31, 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Content(attributes=");
            sb.append(this.attributes);
            sb.append(", desc=");
            sb.append(this.desc);
            sb.append(", operatePositions=");
            sb.append(this.operatePositions);
            sb.append(", picUrl=");
            return q15.a(sb, this.picUrl, ')');
        }
    }

    /* compiled from: ServiceContentsInfo.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/entity/ServiceContentsInfo$ServiceInfoParams;", "", "serviceId", "", "version", "", "(Ljava/lang/String;I)V", "getServiceId", "()Ljava/lang/String;", "getVersion", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class ServiceInfoParams {
        private final String serviceId;
        private final int version;

        public ServiceInfoParams() {
            this(null, 0, 3, null);
        }

        public static /* synthetic */ ServiceInfoParams copy$default(ServiceInfoParams serviceInfoParams, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = serviceInfoParams.serviceId;
            }
            if ((i2 & 2) != 0) {
                i = serviceInfoParams.version;
            }
            return serviceInfoParams.copy(str, i);
        }

        public final String component1() {
            return this.serviceId;
        }

        public final int component2() {
            return this.version;
        }

        public final ServiceInfoParams copy(String str, int i) {
            Intrinsics.checkNotNullParameter(str, "serviceId");
            return new ServiceInfoParams(str, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ServiceInfoParams)) {
                return false;
            }
            ServiceInfoParams serviceInfoParams = (ServiceInfoParams) obj;
            if (Intrinsics.areEqual(this.serviceId, serviceInfoParams.serviceId) && this.version == serviceInfoParams.version) {
                return true;
            }
            return false;
        }

        public final String getServiceId() {
            return this.serviceId;
        }

        public final int getVersion() {
            return this.version;
        }

        public int hashCode() {
            return Integer.hashCode(this.version) + (this.serviceId.hashCode() * 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ServiceInfoParams(serviceId=");
            sb.append(this.serviceId);
            sb.append(", version=");
            return kj1.a(sb, this.version, ')');
        }

        public ServiceInfoParams(String str, int i) {
            Intrinsics.checkNotNullParameter(str, "serviceId");
            this.serviceId = str;
            this.version = i;
        }

        public /* synthetic */ ServiceInfoParams(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0 : i);
        }
    }

    public ServiceContentsInfo(String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "content");
        this.content = str;
        this.serviceId = i;
        this.version = i2;
    }

    public static /* synthetic */ ServiceContentsInfo copy$default(ServiceContentsInfo serviceContentsInfo, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = serviceContentsInfo.content;
        }
        if ((i3 & 2) != 0) {
            i = serviceContentsInfo.serviceId;
        }
        if ((i3 & 4) != 0) {
            i2 = serviceContentsInfo.version;
        }
        return serviceContentsInfo.copy(str, i, i2);
    }

    public final String component1() {
        return this.content;
    }

    public final int component2() {
        return this.serviceId;
    }

    public final int component3() {
        return this.version;
    }

    public final ServiceContentsInfo copy(String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "content");
        return new ServiceContentsInfo(str, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceContentsInfo)) {
            return false;
        }
        ServiceContentsInfo serviceContentsInfo = (ServiceContentsInfo) obj;
        if (Intrinsics.areEqual(this.content, serviceContentsInfo.content) && this.serviceId == serviceContentsInfo.serviceId && this.version == serviceContentsInfo.version) {
            return true;
        }
        return false;
    }

    public final String getContent() {
        return this.content;
    }

    public final int getServiceId() {
        return this.serviceId;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Integer.hashCode(this.version) + l65.a(this.serviceId, this.content.hashCode() * 31, 31);
    }

    public final Content mapperContent() {
        boolean z;
        if (this.content.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                return (Content) new Gson().fromJson(this.content, new TypeToken<Content>() { // from class: com.oplus.gallery.questionnaire.data.entity.ServiceContentsInfo$mapperContent$contentType$1
                }.getType());
            } catch (Exception e) {
                int i = lzb.f6985a;
                String a2 = sn4.a("mapperContent has error -> ", e);
                if (lzb.f6985a <= 6) {
                    Log.e("question::", lzb.c(a2));
                }
            }
        }
        return null;
    }

    public final ServiceInfoParams mapperToServiceInfoParams() {
        return new ServiceInfoParams(String.valueOf(this.serviceId), this.version);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ServiceContentsInfo(content=");
        sb.append(this.content);
        sb.append(", serviceId=");
        sb.append(this.serviceId);
        sb.append(", version=");
        return kj1.a(sb, this.version, ')');
    }
}
