package com.oplus.gallery.framework.mapability.network;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseResponseVO.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0004H\u0016R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR \u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/oplus/gallery/framework/mapability/network/MapConfigVO;", "", "()V", "mapConfigId", "", "getMapConfigId", "()Ljava/lang/String;", "setMapConfigId", "(Ljava/lang/String;)V", "mapConfigMd5", "getMapConfigMd5", "setMapConfigMd5", "mapConfigUrl", "getMapConfigUrl", "setMapConfigUrl", "version", "getVersion", "setVersion", "hasUrl", "", "toString", "mapability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class MapConfigVO {
    @SerializedName("mapConfigId")
    private String mapConfigId;
    @SerializedName("version")
    private String version;
    @SerializedName("mapConfigUrl")
    private String mapConfigUrl = "";
    @SerializedName("mapConfigMd5")
    private String mapConfigMd5 = "";

    public final String getMapConfigId() {
        return this.mapConfigId;
    }

    public final String getMapConfigMd5() {
        return this.mapConfigMd5;
    }

    public final String getMapConfigUrl() {
        return this.mapConfigUrl;
    }

    public final String getVersion() {
        return this.version;
    }

    public final boolean hasUrl() {
        if (this.mapConfigUrl.length() > 0) {
            return true;
        }
        return false;
    }

    public final void setMapConfigId(String str) {
        this.mapConfigId = str;
    }

    public final void setMapConfigMd5(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mapConfigMd5 = str;
    }

    public final void setMapConfigUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mapConfigUrl = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MapConfigVO(version=");
        sb.append(this.version);
        sb.append(", configId=");
        sb.append(this.mapConfigId);
        sb.append(", configFileUrl=");
        sb.append(this.mapConfigUrl);
        sb.append(", configFileMd5=");
        return q15.a(sb, this.mapConfigMd5, ')');
    }
}
