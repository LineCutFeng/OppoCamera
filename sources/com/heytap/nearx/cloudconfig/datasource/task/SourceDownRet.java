package com.heytap.nearx.cloudconfig.datasource.task;

import com.heytap.nearx.cloudconfig.bean.ConfigData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SourceDownRet.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/task/SourceDownRet;", "", "isDataValid", "", "tempConfigFile", "", "updateConfig", "Lcom/heytap/nearx/cloudconfig/bean/ConfigData;", "(ZLjava/lang/String;Lcom/heytap/nearx/cloudconfig/bean/ConfigData;)V", "()Z", "getTempConfigFile", "()Ljava/lang/String;", "getUpdateConfig", "()Lcom/heytap/nearx/cloudconfig/bean/ConfigData;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class SourceDownRet {
    private final boolean isDataValid;
    private final String tempConfigFile;
    private final ConfigData updateConfig;

    public SourceDownRet() {
        this(false, null, null, 7, null);
    }

    public static /* synthetic */ SourceDownRet copy$default(SourceDownRet sourceDownRet, boolean z, String str, ConfigData configData, int i, Object obj) {
        if ((i & 1) != 0) {
            z = sourceDownRet.isDataValid;
        }
        if ((i & 2) != 0) {
            str = sourceDownRet.tempConfigFile;
        }
        if ((i & 4) != 0) {
            configData = sourceDownRet.updateConfig;
        }
        return sourceDownRet.copy(z, str, configData);
    }

    public final boolean component1() {
        return this.isDataValid;
    }

    public final String component2() {
        return this.tempConfigFile;
    }

    public final ConfigData component3() {
        return this.updateConfig;
    }

    public final SourceDownRet copy(boolean z, String str, ConfigData configData) {
        return new SourceDownRet(z, str, configData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SourceDownRet)) {
            return false;
        }
        SourceDownRet sourceDownRet = (SourceDownRet) obj;
        if (this.isDataValid != sourceDownRet.isDataValid || !Intrinsics.areEqual(this.tempConfigFile, sourceDownRet.tempConfigFile) || !Intrinsics.areEqual(this.updateConfig, sourceDownRet.updateConfig)) {
            return false;
        }
        return true;
    }

    public final String getTempConfigFile() {
        return this.tempConfigFile;
    }

    public final ConfigData getUpdateConfig() {
        return this.updateConfig;
    }

    public int hashCode() {
        int i;
        boolean z = this.isDataValid;
        if (z) {
            z = true;
        }
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = i2 * 31;
        String str = this.tempConfigFile;
        int i6 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i7 = (i5 + i) * 31;
        ConfigData configData = this.updateConfig;
        if (configData != null) {
            i6 = configData.hashCode();
        }
        return i7 + i6;
    }

    public final boolean isDataValid() {
        return this.isDataValid;
    }

    public String toString() {
        return "SourceDownRet(isDataValid=" + this.isDataValid + ", tempConfigFile=" + this.tempConfigFile + ", updateConfig=" + this.updateConfig + ")";
    }

    public SourceDownRet(boolean z, String str, ConfigData configData) {
        this.isDataValid = z;
        this.tempConfigFile = str;
        this.updateConfig = configData;
    }

    public /* synthetic */ SourceDownRet(boolean z, String str, ConfigData configData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : configData);
    }
}
