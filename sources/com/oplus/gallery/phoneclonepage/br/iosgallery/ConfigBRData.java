package com.oplus.gallery.phoneclonepage.br.iosgallery;

import com.oplus.aiunit.vision.wr3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConfigBRData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ>\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/oplus/gallery/phoneclonepage/br/iosgallery/ConfigBRData;", "", "deviceName", "", "iOSVersion", "protocolVersion", "", "fileCount", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getDeviceName", "()Ljava/lang/String;", "getFileCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getIOSVersion", "getProtocolVersion", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/oplus/gallery/phoneclonepage/br/iosgallery/ConfigBRData;", "equals", "", "other", "hashCode", "toString", "phoneclonepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ConfigBRData {
    private final String deviceName;
    private final Integer fileCount;
    private final String iOSVersion;
    private final Integer protocolVersion;

    public ConfigBRData(String str, String str2, Integer num, Integer num2) {
        this.deviceName = str;
        this.iOSVersion = str2;
        this.protocolVersion = num;
        this.fileCount = num2;
    }

    public static /* synthetic */ ConfigBRData copy$default(ConfigBRData configBRData, String str, String str2, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = configBRData.deviceName;
        }
        if ((i & 2) != 0) {
            str2 = configBRData.iOSVersion;
        }
        if ((i & 4) != 0) {
            num = configBRData.protocolVersion;
        }
        if ((i & 8) != 0) {
            num2 = configBRData.fileCount;
        }
        return configBRData.copy(str, str2, num, num2);
    }

    public final String component1() {
        return this.deviceName;
    }

    public final String component2() {
        return this.iOSVersion;
    }

    public final Integer component3() {
        return this.protocolVersion;
    }

    public final Integer component4() {
        return this.fileCount;
    }

    public final ConfigBRData copy(String str, String str2, Integer num, Integer num2) {
        return new ConfigBRData(str, str2, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigBRData)) {
            return false;
        }
        ConfigBRData configBRData = (ConfigBRData) obj;
        if (Intrinsics.areEqual(this.deviceName, configBRData.deviceName) && Intrinsics.areEqual(this.iOSVersion, configBRData.iOSVersion) && Intrinsics.areEqual(this.protocolVersion, configBRData.protocolVersion) && Intrinsics.areEqual(this.fileCount, configBRData.fileCount)) {
            return true;
        }
        return false;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final Integer getFileCount() {
        return this.fileCount;
    }

    public final String getIOSVersion() {
        return this.iOSVersion;
    }

    public final Integer getProtocolVersion() {
        return this.protocolVersion;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        String str = this.deviceName;
        int i4 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i5 = i * 31;
        String str2 = this.iOSVersion;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        Integer num = this.protocolVersion;
        if (num == null) {
            i3 = 0;
        } else {
            i3 = num.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        Integer num2 = this.fileCount;
        if (num2 != null) {
            i4 = num2.hashCode();
        }
        return i7 + i4;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ConfigBRData(deviceName=");
        sb.append(this.deviceName);
        sb.append(", iOSVersion=");
        sb.append(this.iOSVersion);
        sb.append(", protocolVersion=");
        sb.append(this.protocolVersion);
        sb.append(", fileCount=");
        return wr3.b(sb, this.fileCount, ')');
    }
}
