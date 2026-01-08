package com.heytap.nearx.cloudconfig.bean;

import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.l65;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConfigData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000b\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/ConfigData;", "", "configId", "", "configType", "", "configVersion", "(Ljava/lang/String;II)V", "getConfigId", "()Ljava/lang/String;", "getConfigType", "()I", "getConfigVersion", "setConfigVersion", "(I)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class ConfigData {
    private final String configId;
    private final int configType;
    private int configVersion;

    public ConfigData(String str, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(str, "configId");
        this.configId = str;
        this.configType = i;
        this.configVersion = i2;
    }

    public static /* synthetic */ ConfigData copy$default(ConfigData configData, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = configData.configId;
        }
        if ((i3 & 2) != 0) {
            i = configData.configType;
        }
        if ((i3 & 4) != 0) {
            i2 = configData.configVersion;
        }
        return configData.copy(str, i, i2);
    }

    public final String component1() {
        return this.configId;
    }

    public final int component2() {
        return this.configType;
    }

    public final int component3() {
        return this.configVersion;
    }

    public final ConfigData copy(String str, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(str, "configId");
        return new ConfigData(str, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigData)) {
            return false;
        }
        ConfigData configData = (ConfigData) obj;
        if (Intrinsics.areEqual(this.configId, configData.configId) && this.configType == configData.configType && this.configVersion == configData.configVersion) {
            return true;
        }
        return false;
    }

    public final String getConfigId() {
        return this.configId;
    }

    public final int getConfigType() {
        return this.configType;
    }

    public final int getConfigVersion() {
        return this.configVersion;
    }

    public int hashCode() {
        int i;
        String str = this.configId;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return Integer.hashCode(this.configVersion) + l65.a(this.configType, i * 31, 31);
    }

    public final void setConfigVersion(int i) {
        this.configVersion = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ConfigData(configId=");
        sb.append(this.configId);
        sb.append(", configType=");
        sb.append(this.configType);
        sb.append(", configVersion=");
        return cic.a(sb, this.configVersion, ")");
    }

    public /* synthetic */ ConfigData(String str, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
    }
}
